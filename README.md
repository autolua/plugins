# AutoLua Plugin Template

[English](README_EN.md) | 中文

AutoLua 插件开发模板，基于 Gradle + CMake，支持 Java / Native (JNI) 混合开发。

### 1. 实现入口

实现 `IAutoLuaPlugin` 接口：

```java
public class PluginEntry implements IAutoLuaPlugin {
    public void onCreate(Context ctx) { }
    public Object getLuaApi() { return new HelloApi(); }
    public void onDestroy() { }

    public static class HelloApi {
        public String Greet(String name) {
            return "Hello from plugin, " + name + "!";
        }
    }
}
```

### 2. 配置

`plugin.json`（id / version / versionCode / entry 必填，其余可选）：

```json
{
    "id": "com.example.hello",           // 全局唯一标识，Lua require("plugin.<id>")
    "version": "1.0.0",                  // 语义化版本
    "versionCode": 1,                    // 整数版本号，用于版本比较与目录命名
    "entry": "com.autolua.plugin.PluginEntry",  // IAutoLuaPlugin 实现类
    "name": "Hello Plugin",              // 显示名称
    "description": "示例插件"             // 功能描述
}
```

### 3. 构建

```bash
./gradlew :plugin-hello:assembleDebug    # 可独立运行调试
./gradlew :plugin-hello:assembleRelease  # 不含测试代码
```

### 4. 加载与调用

将 APK 通过宿主插件管理页面本地导入安装。

Lua 侧调用：

```lua
local hello = require("plugin.com.example.hello")
print(hello.Greet("AutoLua"))  -- "Hello from plugin, AutoLua!"
```
