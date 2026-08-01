package com.autolua.plugin;

import android.content.Context;

/**
 * 插件入口接口。
 * 每个插件必须提供此接口的实现，并在 plugin.json 中声明 entry 类名。
 */
public interface IAutoLuaPlugin {

    /**
     * 插件加载时调用，在 ClassLoader 创建之后、注册之前。
     */
    void onCreate(Context context);

    /**
     * 返回暴露给 Lua 侧的 API 对象。为 null 时插件无 Lua API。
     */
    Object getLuaApi();

    /**
     * 插件销毁时调用，用于资源清理。
     */
    void onDestroy();
}
