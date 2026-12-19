# Matrix 7.20.1 — 反编译源码与工具链

> 对 Minecraft 反作弊插件 **Matrix AntiCheat 7.20.1** 的 Java 字节码反编译成果，以及为完成这次
> 反编译而写的一套工具：字节码规范化、双反编译器择优合并、编译期依赖补全、去授权校验。
>
> 539 个插件类全部产出可读源码；177 个可独立编译，其余因 Zelix 控制流平坦化只能停留在字节码层。
> 工具链本身是可构建的 Maven 工程，`mvn -f tools/pom.xml package` 即可产出全部工具。

[![CI](https://github.com/USER/REPO/actions/workflows/ci.yml/badge.svg)](https://github.com/USER/REPO/actions/workflows/ci.yml)

---

## ⚠️ 声明

本仓库源码是第三方商业插件的衍生内容，**未授予任何许可**，仅供互操作性与安全研究使用。
完整条款见 [LICENSE](LICENSE)，第三方组件见 [NOTICE](NOTICE)。
运行 jar / 原始 jar / 反编译器二进制都**不在仓库内**（`.gitignore` 已排除），需自行获取。

---

## 仓库结构

```
.
├── src/main/java/               # 539 个反编译类（me.rerere.matrix.* / nativebridge.*）
├── tools/                       # Maven 模块：反编译工具链（依赖 ASM 9.7.1）
│   ├── pom.xml                  #   工具链构建
│   ├── deps-pom.xml             #   拉取编译期 Paper/Bungee/Velocity 依赖
│   └── src/main/java/matrix/tools/
│       ├── Normalize2.java      #   字节码规范化：非法标识符 / 伪泛型 / jvmdg 注解 / 包迁移
│       ├── MergeSources.java    #   双反编译器按“能否编译”逐类择优合并
│       ├── GenStubs.java        #   从字节码挖掘 NMS 引用，生成编译期桩
│       ├── AddInnerClasses.java #   补回被 ProGuard 抹掉的 InnerClasses 属性
│       ├── FixStrTable2.java    #   interface+static{} 字符串表改写为 Java 8 合法形式
│       ├── SplitJar.java        #   拆分插件类 / 第三方类
│       ├── CompileCheck.java    #   单文件编译探测
│       └── LicensePatcher.java  #   移除原生库授权校验（本地实验用）
├── scripts/                     # 一键脚本（PowerShell + Bash）
│   ├── fetch-vendor.ps1 / .sh   #   下载 Vineflower / CFR 到 vendor/
│   ├── decompile.ps1 / .sh      #   从原始 jar 重新生成 src/main/java
│   ├── build.ps1 / .sh          #   打包可运行 jar
│   └── run-server.ps1           #   Paper + JDWP 调试起服
├── docs/
│   ├── obfuscation.md           #   混淆结构分析与逆向要点
│   ├── build.md                 #   完整构建流程（含离线依赖准备）
│   └── debugging.md             #   断点调试与混淆名→源码名对照
├── data/normalize.map           # 混淆名 → 源码名 映射（CLASS 310 / FIELD 1827 / METHOD 3924）
├── report/source-status.tsv     # 逐类编译状态
└── local/                       # （git-ignored）原始 jar、依赖、产物
```

---

## 快速开始

### 1. 准备

```bash
# 需要 JDK 17+ 与 Maven
./scripts/fetch-vendor.sh             # 或 pwsh ./scripts/fetch-vendor.ps1，拉取反编译器
mvn -f tools/pom.xml package          # 产出 tools/target/matrix-tools.jar
mvn -f tools/deps-pom.xml dependency:copy-dependencies -DoutputDirectory=local/libs

mkdir -p local
# 把官方的 Matrix-7.20.1.jar 放到 local/Matrix-7.20.1.original.jar
```

### 2. 反编译（重建 `src/main/java`）

```powershell
pwsh ./scripts/decompile.ps1
```

```bash
./scripts/decompile.sh
```

流程：规范化字节码 → 拆出插件类 → Vineflower + CFR 双路反编译 → 清理伪泛型记号 →
修复字符串表接口 → 以“能否编译”为标准逐类择优合并 → 生成状态报告。

### 3. 构建可运行 jar

```powershell
pwsh ./scripts/build.ps1                     # 保留原生授权校验
pwsh ./scripts/build.ps1 -NeutralizeLicense  # 去授权校验（固定密钥 1234qwer）
```

```bash
./scripts/build.sh        # 保留校验
./scripts/build.sh -n     # 去校验
```

### 4. 调试

```powershell
pwsh ./scripts/run-server.ps1 -DebugPort 5005
```

详见 [docs/debugging.md](docs/debugging.md)。

---

## 反编译质量

| 指标 | 数值 |
|---|---|
| 插件类总数 | 539 |
| 产出源码 | 539 个 `.java` |
| 可独立 `javac --release 8` 编译 | **177（32.8%）** |
| 需要字节码回退 | 362 |

362 个类无法编译的主因（一次统计，供参考）：

| 错误 | 数量 | 原因 |
|---|---|---|
| `return outside method` | 252 | 控制流平坦化后块结构失真 |
| `void cannot be dereferenced` | 219 | 同名不同返回值重载的解析歧义 |
| `flexible constructors is not supported in -source 8` | 109 | 反编译器把构造逻辑提到 `super()` 之前 |
| `int cannot be converted to boolean` | 104 | 混淆器把 boolean 运算压成 int 栈操作 |

逐类清单见 [`report/source-status.tsv`](report/source-status.tsv)。

---

## 逆向要点（摘要）

1. **同类名双份**：原 jar 有 120 组同名、仅大小写不同的类（`_/6W` 与 `_/6w`，内部名与内容均不同）。
   任何“解压到文件系统再打包”的流程都会丢掉其中一份——工具链因此全部直接从 zip 流读写。
2. **成员名不能改**：Matrix 用 Zelix 字符串表把调用改成按名字反射分派
   （`lookup().findStatic(cls, "1", type)`），重命名成员后 `onEnable()` 直接
   `NoSuchMethodException`。所以运行 jar 保留混淆名，源码用合法名，映射表做桥梁。
3. **字符串表接口**：大量类在 `<clinit>` 里 DES-CBC 解密字符串表；其中 `interface` 版本
   带 `static {}`，Java 8 里非法，需要搬进内部 `_T` 类。
4. **伪泛型签名**：`Signature` 属性里有 `<"l">` 这种非法类型参数，导致反编译输出
   `a<"k">(...)` 语法错误，必须清空。
5. **授权校验全在原生库**：`nativebridge/Loader` 释放并 `System.load` DLL，
   `wz`/`lq` 的 `<clinit>` 触发 HTTPS 校验，Java 层没有算法。

完整分析见 [docs/obfuscation.md](docs/obfuscation.md)。

---

## 已知限制

* 不能直接用合法化命名后的源码产出可运行 jar（反射分派按原始名字查表）。
* 362 个类只能改字节码（`tools/Normalize2` 的 pattern + ASM），源码仅供阅读。
* `local/` 下的编译期桩 jar **绝不能**打进插件 jar，否则会遮蔽服务端真实 NMS 类。

---

## 贡献

见 [CONTRIBUTING.md](CONTRIBUTING.md)。欢迎补充：更高质量的反编译修复（让 362 个类可编译）、
跨版本兼容性验证、文档纠错。

## 许可

见 [LICENSE](LICENSE)（Research Use Only，不授予许可）。
