# AutoLua Plugin Template

[中文](README.md) | English

AutoLua plugin development template with Gradle + CMake, supporting Java / Native (JNI).

### 1. Entry Class

Implement `IAutoLuaPlugin`:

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

### 2. Config

`plugin.json` (id / version / versionCode / entry required, others optional):

```json
{
    "id": "com.example.hello",           // unique id, Lua: require("plugin.<id>")
    "version": "1.0.0",                  // semver
    "versionCode": 1,                    // integer version, used for comparison & directory naming
    "entry": "com.autolua.plugin.PluginEntry",  // IAutoLuaPlugin impl class
    "name": "Hello Plugin",              // display name
    "description": "A sample plugin"     // description
}
```

### 3. Build

```bash
./gradlew :plugin-hello:assembleDebug    # runs standalone for debugging
./gradlew :plugin-hello:assembleRelease  # no test code included
```

### 4. Install & Call

Import the APK via the host app's plugin management page.

Lua:

```lua
local hello = require("plugin.com.example.hello")
print(hello.Greet("AutoLua"))  -- "Hello from plugin, AutoLua!"
```
