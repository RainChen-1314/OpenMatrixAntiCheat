# 构建流程

本仓库有两种“构建”含义，别混：

| 目标 | 命令 | 产物 |
|---|---|---|
| 构建工具链 | `mvn -f tools/pom.xml package` | `tools/target/matrix-tools.jar` |
| 重建源码树 | `scripts/decompile.ps1` 或 `scripts/decompile.sh` | `src/main/java/**` + `report/source-status.tsv` |
| 构建可运行插件 | `scripts/build.ps1` / `build.sh` | `local/dist/Matrix-7.20.1-build.jar` |

---

## 1. 环境

* JDK 17+（脚本里的 `--release 8` 用于插件源码，编译器本身需要 17+）
* Maven 3.9+
* PowerShell 7（Windows）或 bash + perl（Linux / macOS）

---

## 2. 离线依赖准备

仓库只提交**源码与文本**，所有二进制都被 `.gitignore` 排除。首次构建前补齐：

```
local/
├── Matrix-7.20.1.original.jar        # 原始插件（构建/反编译输入）
├── libs/                             # 编译期真实依赖
│   ├── paper-api-1.20.4-R0.1-SNAPSHOT.jar
│   ├── bungeecord-api-1.20-R0.2.jar
│   ├── velocity-api-3.3.0-SNAPSHOT.jar
│   └── （Guava / Gson / Netty / Adventure 等传递依赖）
├── thirdparty-inner.jar              # 已补 InnerClasses 的 shade 第三方类
├── stubs.jar                         # NMS / CraftBukkit / Geyser 编译期桩（由 GenStubs 生成）
├── normalized-plugin.jar             # 规范化后的插件类（由 decompile 生成）
├── license-patcher.jar               # 可选：预编译的 LicensePatcher
└── dist/                             # 构建产物
vendor/
├── vineflower-1.12.0.jar
└── cfr-0.152.jar
```

反编译器可以一键拉取：

```bash
./scripts/fetch-vendor.sh          # 或 pwsh ./scripts/fetch-vendor.ps1
```

`libs/` 用仓库自带的 `tools/deps-pom.xml` 拉取：

```bash
mvn -f tools/deps-pom.xml dependency:copy-dependencies -DoutputDirectory=../local/libs
```

需要的坐标：

```xml
<dependency><groupId>io.papermc.paper</groupId><artifactId>paper-api</artifactId>
  <version>1.20.4-R0.1-SNAPSHOT</version></dependency>
<dependency><groupId>net.md-5</groupId><artifactId>bungeecord-api</artifactId>
  <version>1.20-R0.2</version></dependency>
<dependency><groupId>com.velocitypowered</groupId><artifactId>velocity-api</artifactId>
  <version>3.3.0-SNAPSHOT</version></dependency>
```

仓库需包含 `papermc`（`https://repo.papermc.io/repository/maven-public/`）、
`sonatype`、`opencollab` 等仓库。

---

## 3. 反编译（重建源码）

```powershell
mvn -f tools/pom.xml package
pwsh ./scripts/decompile.ps1 -InputJar local/Matrix-7.20.1.original.jar
```

脚本内部 7 步：

1. `Normalize2`：非法标识符→合法唯一名；清 `Signature`；清 `jvmdg` 注解；
   `81fcb497-…` 包迁移为 `nativebridge`；返回类型重载按返回类型重命名。
2. `SplitJar`：拆出 539 个插件类（第三方类不反编译）。
3. Vineflower 1.12 全量反编译。
4. CFR 0.152 全量反编译（`--renameillegalidents --ignoreexceptions`）。
5. 清理两套输出的 `<"x">` 伪记号；`me.rerere.matrix._.e/.h` 走 `FixStrTable2` 改写。
6. `GenStubs` 生成 NMS/CraftBukkit/Geyser 桩；`AddInnerClasses` 补第三方 jar 的
   `InnerClasses`；`MergeSources` 逐类择优合并。
7. 写 `report/source-status.tsv`，并把 `local/normalized-plugin.jar`、`data/normalize.map`
   更新为本次结果。

耗时参考：约 10–15 分钟（主要花在两次全量反编译 + 两次全量 javac）。

---

## 4. 打包可运行 jar

```powershell
pwsh ./scripts/build.ps1                     # 保留原生授权校验（需要有效 token）
pwsh ./scripts/build.ps1 -NeutralizeLicense  # 去授权校验（固定密钥 1234qwer，仅本地实验）
```

为什么打包不重新编译源码：

> Matrix 用 Zelix 字符串表把调用改成按方法名字符串的反射分派。合法化命名后
> `onEnable()` 会抛 `NoSuchMethodException`。因此运行 jar 必须保留原始混淆名。

---

## 5. 校验产物

```bash
java -jar local/dist/Matrix-7.20.1-build.jar   # 会打印用法/参数说明，说明入口可加载
unzip -l local/dist/Matrix-7.20.1-build.jar | grep -E 'plugin.yml|nativebridge'
```

实测（Paper 1.20.4 / git-Paper-499，去授权版）：

```
[Matrix] Server Version: V1_20_R3
[Matrix] Enabled 14 checks, Disabled 1 checks
[Matrix] Welcome to Matrix!
Done (31.914s)!
```
