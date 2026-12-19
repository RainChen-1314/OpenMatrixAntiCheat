# 混淆结构分析与逆向要点

目标：`Matrix-7.20.1.jar`（13.5 MB）＝ 539 个插件类 + 3569 个 shade 进来的第三方类，
plugins.yml 声明 `main: me.rerere.matrix.Matrix`，支持 1.8–1.20 的服务端。

---

## 1. 混淆层次

| 层 | 表现 | 处理 |
|---|---|---|
| 标识符加密 | 类名 `0`、`6W`、`4K`；字段 `6`、`6C`；方法 `1(...)`、`h(...)` | `Normalize2`：`C_<name>_<id>` / `fd_<name>_<id>` / `m_<name>_<id>` |
| 大小写双份类 | 120 组 `X.class` 与 `x.class`，内部名分别为 `X` / `x`，内容不同 | 全流程直接读 zip 流，禁止文件系统中转 |
| 伪泛型 | `Signature` 里塞 `<"l">`、`<"q">` | 清空所有 `Signature`，残留文本 `<"x">` 正则删除 |
| JvmDowngrader 后处理 | `xyz.wagyourtail.jvmdg.*` 注解、`jvmdowngrader$concat$*` 合成方法 | 注解清除，合成方法保留 |
| 控制流平坦化 | `while(true){switch(...)}` 状态机 + 异常表跳转 | 无通用解，靠双反编译器择优 |
| 字符串表 | 每个类 `<clinit>` 用 DES-CBC 解出 `String[]` | 见第 4 节 |
| 反射分派 | `Matrix.a(...)` → `MethodHandles.lookup().findStatic(cls, "1", type)` | 见第 3 节 |
| 原生授权 | `nativebridge/Loader` 释放 + `System.load` DLL | 见第 5 节 |

---

## 2. 为什么不能落盘

原 jar 有 4108 个 class 条目，其中 120 组是“同名不同大小写”的成对类：

```
me/rerere/matrix/_/6W.class  → 内部名 me/rerere/matrix/_/6W  (9066 B)
me/rerere/matrix/_/6w.class  → 内部名 me/rerere/matrix/_/6w  (8503 B)
```

在 NTFS / APFS / 默认 ext4（casefold 关闭时区分大小写，但 jar 工具会覆盖）上解压再打包，
必然丢一份，于是所有引用会大面积 `cannot find symbol`。工具链的 `Normalize2`、`SplitJar`、
`GenStubs` 都直接对 `JarFile` 流操作，且把重命名后的类名做成**全局唯一**（追加序号），
避免在大小写不敏感的文件系统上再次碰撞。

---

## 3. 为什么运行 jar 不能重命名成员

`Matrix` 的方法体里大量出现这种模式：

```java
// 反编译后
Intrinsics.throwUninitializedPropertyAccessException(a(11790, 8019119439879615039L ^ var2));
```

而 `a(int, long)` 的字节码其实是通过字符串表得到方法名再反射调用：

```
sipush 11790; ldc2_w 8019119...; lload_2; lxor
invokedynamic  #1:a:(IJ)Ljava/lang/String;
invokestatic   Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
```

运行期 `Matrix.a(...)` 内部按字符串 `"1"`（或 `"8"`）查 `getDeclaredMethod`。把 `1` 改名成
`m_1_xxx` 后立刻：

```
RuntimeException: NoSuchMethodException in me.rerere.matrix.Matrix
    java.lang.String 1([Ljava/lang/Object;)
```

因此：

* `src/main/java` 的合法化命名只用于**阅读与定位**；
* `scripts/build.ps1` 打包时用**原始 jar**（可选去授权校验），保留混淆名；
* 混淆名 ↔ 源码名 由 `data/normalize.map` 对照。

---

## 4. 字符串表与 `interface + static {}`

Zelix 的字符串表模式（每个类一份）：

```java
static {
    long key = aq.a(<seed>, <seed2>, MethodHandles.lookup().lookupClass()).a(<x>) ^ <mask>;
    Cipher c = Cipher.getInstance("DES/CBC/PKCS5Padding");
    ... c.init(DECRYPT, new DESKeySpec(keyBytes), new IvParameterSpec(new byte[8]));
    String[] table = new String[15];
    // 逐段解密、a(byte[]) 还原 UTF-8、intern()
    fd_2_1316 = table[8]; fd_5_1320 = table[11]; ...
}
```

问题是这些类不少是 `interface`（用来当常量池），而 **Java 不允许接口里有 `static {}` 初始化块**。
`tools/FixStrTable2.java` 做结构化改写：

```java
public interface h {
    String fd_0_1312 = _T.V[4];      // 接口字段改成读内部持有者
    ...
    final class _T {                 // clinit 与私有静态辅助方法搬进来
        static String[] V;
        static { /* 原始解密逻辑，末尾 V = table; */ }
        private static String a(byte[] b) { ... }
    }
}
```

初始化顺序是安全的：任何入口先触发接口初始化 → 字段初始化触发 `_T` 初始化 → `_T` 回读
接口里已赋值的常量（如 `e.b`）。

---

## 5. 原生授权校验

* 资源：`nativebridge/x64-windows.dll`（另含 linux/macos/arm64 共 4 份）。
* 触发点：`me.rerere.matrix._.wz` / `.lq` 的 `<clinit>` →
  `Loader.registerNativesForClass(n, cls)` + `Hidden0.special_clinit_*`。
* 接口：`POST https://cp.rerere.me/api/pub/v1/verifyplus`（DLL 内明文），
  密钥派生 `MatrixKDFv1`，token 来自 `config.yml` 的 `access_token` 或 jar 内 `.auth`。
* 失败文案（`Invalid token ...` / `502 Bad Gateway ...`）全部在 DLL 里，不在 Java 常量池。
* Java 侧状态位：`Matrix.6i`（String）与 `Matrix.6q`（boolean）。

`tools/LicensePatcher.java` 的处理：移除 4 个原生库与 `.auth`，把 `wz`/`lq` 换成空实现
（`<clinit>` 不再 registerNatives），授权位常量化为 `1234qwer`。执行后插件不联网、不读 token。

> 仅供本地实验。生产环境请使用正版授权。

---

## 6. 反编译质量统计

| 错误类型 | 数量 | 归属 |
|---|---|---|
| `return outside method` | 252 | CFG 还原失败 |
| `void cannot be dereferenced` | 219 | 返回值重载歧义 |
| `flexible constructors is not supported in -source 8` | 109 | 构造逻辑早于 `super()` |
| `int cannot be converted to boolean` | 104 | boolean 被压成 int |
| 其余 | — | 长尾 |

`tools/MergeSources.java` 会把 Vineflower 与 CFR 的输出各编译一遍，逐类取“能编译”的那一套：
Vineflower 失败 395 个，CFR 失败 402 个，并集后仍有 362 个两类都编不过，落进
`needs-bytecode`。
