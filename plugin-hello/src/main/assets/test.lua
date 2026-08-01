-- 加载插件
local hello = require("plugin.com.example.hello")

-- Java 方法
print(hello.Greet("AutoLua"))        -- "Hello from plugin, AutoLua!"
print(hello.Add(1, 2))               -- 3

-- Native 方法（JNI）
print(hello.GreetNative("World"))    -- native 打招呼
print(hello.AddNative(10, 20))       -- 30