#include <jni.h>
#include <string.h>
#include <stdio.h>

JNIEXPORT jstring JNICALL
Java_com_autolua_plugin_PluginEntry_GreetNative(JNIEnv *env, jclass clazz, jstring name) {
    const char *name_c = (*env)->GetStringUTFChars(env, name, NULL);
    char buf[256];
    snprintf(buf, sizeof(buf), "Hello from native, %s!", name_c);
    (*env)->ReleaseStringUTFChars(env, name, name_c);
    return (*env)->NewStringUTF(env, buf);
}

JNIEXPORT jint JNICALL
Java_com_autolua_plugin_PluginEntry_AddNative(JNIEnv *env, jclass clazz, jint a, jint b) {
    return a + b;
}
