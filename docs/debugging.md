# 调试指南

## 1. 起一个可调试的服务端

```powershell
pwsh ./scripts/run-server.ps1 -DebugPort 5005
```

脚本会：

1. 把 `local/dist/Matrix-7.20.1-licensed-1234qwer.jar` 复制成 `local/server/plugins/Matrix.jar`；
2. 用 `-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=127.0.0.1:5005` 启动 `paper.jar`。

手工等价命令：

```bash
java -Xms512M -Xmx1536M \
  -agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=127.0.0.1:5005 \
  -jar paper.jar --nogui
```

需要等断点时用 `-Suspend`（或 `suspend=y`）。

## 2. 准备 Paper

```bash
mkdir -p local/server/plugins
cd local/server
# Paper 1.20.4 build 499（示例直链，构建号可能已更新）
curl -L -o paper.jar https://fill-data.papermc.io/v1/objects/<sha>/paper-1.20.4-499.jar
printf 'eula=true\n' > eula.txt
cat > server.properties <<'EOF'
online-mode=false
level-type=minecraft:flat
view-distance=4
simulation-distance=4
max-players=5
EOF
```

## 3. IDE 连接

**IntelliJ IDEA**：Run → Edit Configurations → `+` → Remote JVM Debug →
Host `localhost`，Port `5005`，Transport `Socket`，Debugger mode `Attach to remote JVM`。

**VS Code**（Java 扩展）：

```json
{
  "type": "java",
  "name": "Matrix Debug",
  "request": "attach",
  "hostName": "localhost",
  "port": 5005
}
```

## 4. 源码与运行时名字对不上怎么办

运行时栈帧显示混淆名（`me.rerere.matrix._.zd.a`），源码里是合法化名
（`C_zd_*` / `m_a_*`）。用映射表对照：

```bash
grep -E '^(CLASS|METHOD|FIELD) .*zd' data/normalize.map
```

映射表格式：

```
CLASS  me/rerere/matrix/_/zd -> me/rerere/matrix/C__/C_zd_123
METHOD me/rerere/matrix/_/zd#a#(JLjava/lang/Object;)V -> m_a_456
FIELD  me/rerere/matrix/_/zd#6#I -> fd_6_789
```

注意：**运行 jar 保留的是混淆名**，所以在混淆名上下断点才能命中；读逻辑时看源码。
如果想在源码上下断点，需要自行把 `src/main/java` 编译成 jar 并解决第 3 节提到的
反射分派问题（当前未做）。

## 5. 常用断点

| 位置 | 用途 |
|---|---|
| `Matrix.onEnable` / `onDisable` | 插件生命周期、检查项注册 |
| `Matrix.6(String)` / `6()` | 授权状态位写入/读取 |
| `_` 包下 `m_6_*`（原 `6(...)`） | 各类检测回调（PacketEvents 事件） |
| `misc.compatibility.*` | 版本适配分支 |

## 6. 看日志

* 服务端日志：`local/server/logs/latest.log`
* Matrix 自身日志：`local/server/plugins/Matrix/logs/`
* 实测样例：[`report/paper-boot-licensed.log`](../report/paper-boot-licensed.log)

## 7. 常见问题

| 现象 | 原因 |
|---|---|
| `NoSuchMethodException ... 1([Ljava/lang/Object;)` | 用了重命名后的类（`normalized.jar`），反射分派失效 |
| `Invalid token, please check your config.yml` | 用的保留校验版本但 token 无效 |
| `Failed to load Matrix AntiCheat, PLS Check Your Network Connection` | 原生库无法联网校验 |
| `ERROR: No key layers in MapLike[{}]` | `level-type=minecraft:flat` 的空配置，与插件无关 |
| `Unsupported class file major version` | 服务端 Java 版本太低（1.20.4 需要 17+） |
