package com.autolua.plugin.test;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import com.autolua.plugin.PluginEntry;
import com.example.plugin.hello.R;

public class PluginTestActivity extends Activity {

    private PluginEntry plugin;
    private StringBuilder log = new StringBuilder();
    private TextView tvLog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_plugin_test);
        tvLog = findViewById(R.id.tvLog);

        findViewById(R.id.btnCreate).setOnClickListener(v -> {
            plugin = new PluginEntry();
            plugin.onCreate(getApplicationContext());
            append(getString(R.string.log_on_create));
        });

        findViewById(R.id.btnDestroy).setOnClickListener(v -> {
            if (plugin == null) { append(getString(R.string.log_not_created)); return; }
            plugin.onDestroy();
            plugin = null;
            append(getString(R.string.log_on_destroy));
        });

        findViewById(R.id.btnGreet).setOnClickListener(v -> {
            if (plugin == null) { append(getString(R.string.log_not_created)); return; }
            try {
                Object api = plugin.getLuaApi();
                String result = (String) api.getClass()
                        .getMethod("Greet", String.class)
                        .invoke(api, "AutoLua");
                append(getString(R.string.log_greet, result));
            } catch (Exception e) {
                append(getString(R.string.log_err, "Greet", e.getMessage()));
            }
        });

        findViewById(R.id.btnAdd).setOnClickListener(v -> {
            if (plugin == null) { append(getString(R.string.log_not_created)); return; }
            try {
                Object api = plugin.getLuaApi();
                int result = (int) api.getClass()
                        .getMethod("Add", int.class, int.class)
                        .invoke(api, 1, 2);
                append(getString(R.string.log_add, result));
            } catch (Exception e) {
                append(getString(R.string.log_err, "Add", e.getMessage()));
            }
        });

        findViewById(R.id.btnGreetNative).setOnClickListener(v -> {
            if (plugin == null) { append(getString(R.string.log_not_created)); return; }
            try {
                String result = PluginEntry.GreetNative("World");
                append(getString(R.string.log_greet_native, result));
            } catch (Exception e) {
                append(getString(R.string.log_err, "GreetNative", e.getMessage()));
            }
        });

        findViewById(R.id.btnAddNative).setOnClickListener(v -> {
            if (plugin == null) { append(getString(R.string.log_not_created)); return; }
            try {
                int result = PluginEntry.AddNative(10, 20);
                append(getString(R.string.log_add_native, result));
            } catch (Exception e) {
                append(getString(R.string.log_err, "AddNative", e.getMessage()));
            }
        });

        findViewById(R.id.btnClear).setOnClickListener(v -> {
            log.setLength(0);
            tvLog.setText("");
        });
    }

    private void append(String msg) {
        log.append(msg).append("\n");
        tvLog.setText(log.toString());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (plugin != null) {
            plugin.onDestroy();
            plugin = null;
        }
    }
}
