# 贡献指南

感谢关注。这个仓库的目标是**把一份混淆得很彻底的 Java 插件还原成可读、可验证、可复现的源码**，
并且让工具链本身保持可构建。

## 可以贡献什么

1. **让 `needs-bytecode` 的类变成可编译**——最有价值。当前 362 个类卡在：
   * `return outside method`（CFG 还原）
   * `void cannot be dereferenced`（返回值重载歧义）
   * `flexible constructors`（构造逻辑早于 `super()`）
   * `int cannot be converted to boolean`（boolean 被压成 int 栈操作）
2. 更多反编译器的接入（Procyon / JADX / Fernflower 变体），扩展 `MergeSources` 的择优范围。
3. 跨版本验证：1.8.8 / 1.12.2 / 1.16.5 / 1.19.4 / 1.20.4 上跑通加载。
4. 文档纠错、映射表补全。

## 开发约定

```bash
mvn -f tools/pom.xml package     # 工具链必须能过
```

* 工具类放在 `matrix.tools` 包，纯静态入口，`main(String[])`，不引入除 ASM 外的依赖。
* 任何改变字节码的工具，必须保证输出能被 `CheckClassAdapter` 验证（见 `Normalize2` 的约束）。
* 不要提交：`local/`、`build/`、`target/`、任何 jar、任何原始插件二进制。
* 提交信息用中文或英文均可，格式建议 `tools: 修复 xxx` / `src: 让 N 个类可编译`。

## 提 PR 前自检

1. `mvn -f tools/pom.xml package` 通过。
2. `scripts/decompile.ps1`（或 `.sh`）能跑完，`report/source-status.tsv` 的
   `compiles` 数量不下降。
3. 没有新增二进制文件（`git status` 检查）。

## 报告问题

请附：服务端版本、Java 版本、复现命令、日志片段（`latest.log` 里 Matrix 相关行）。
安全/授权相关问题请先读 [LICENSE](../LICENSE)。
