package com.autolua.plugin;

import android.content.Context;
import android.util.Log;

// IAutoLuaPlugin 同包，无需 import

/**
 * HelloWorld 插件（Hello Plugin）—— 含 native 方法示例。
 *
 * -- 加载插件
 * local hello = require("plugin.com.example.hello")
 *
 * -- Java 方法
 * print(hello.Greet("AutoLua"))        -- "Hello from plugin, AutoLua!"
 * print(hello.Add(1, 2))               -- 3
 *
 * -- Native 方法（JNI）
 * print(hello.GreetNative("World"))    -- native 打招呼
 * print(hello.AddNative(10, 20))       -- 30
 *
 * 约定：onCreate / getLuaApi / onDestroy 三个入口方法。
 * ctx 是宿主包装的 ContextWrapper；so 自动从 APK lib/<abi>/ 加载。
 */
public class PluginEntry implements IAutoLuaPlugin {

    static {
        System.loadLibrary("hello");
    }

    private Context ctx;

    public void onCreate(Context ctx) {
        this.ctx = ctx;
        Log.i("Plugin", "HelloWorld onCreate");
    }

    public Object getLuaApi() {
        return new HelloApi();
    }

    public void onDestroy() {
        Log.i("Plugin", "disabled");
    }

    // ====== Native 方法 ======

    /** native 版本打招呼 */
    public static native String GreetNative(String name);

    /** native 版本加法（演示值透传） */
    public static native int AddNative(int a, int b);

    // ====== Lua API ======

    public static class HelloApi {
        public String Greet(String name) {
            return "Hello from plugin, " + name + "!";
        }
        public int Add(int a, int b) {
            return a + b;
        }
        /** Lua 侧直接调 native */
        public String GreetNative(String name) {
            return PluginEntry.GreetNative(name);
        }
        public int AddNative(int a, int b) {
            return PluginEntry.AddNative(a, b);
        }
    }
}
