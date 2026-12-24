package com.bugsnag.android;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: loaded from: classes.dex */
public class BugsnagReactNative extends ReactContextBaseJavaModule {
    private final BugsnagReactNativeImpl impl;

    public BugsnagReactNative(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.impl = new BugsnagReactNativeImpl(reactApplicationContext);
    }

    @ReactMethod
    void addFeatureFlag(String str, String str2) {
        this.impl.addFeatureFlag(str, str2);
    }

    @ReactMethod
    void addFeatureFlags(ReadableArray readableArray) {
        this.impl.addFeatureFlags(readableArray);
    }

    @ReactMethod
    void addMetadata(String str, ReadableMap readableMap) {
        this.impl.addMetadata(str, readableMap);
    }

    @ReactMethod
    void clearFeatureFlag(String str) {
        this.impl.clearFeatureFlag(str);
    }

    @ReactMethod
    void clearFeatureFlags() {
        this.impl.clearFeatureFlags();
    }

    @ReactMethod
    void clearMetadata(String str, String str2) {
        this.impl.clearMetadata(str, str2);
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public WritableMap configure(ReadableMap readableMap) {
        return this.impl.configure(readableMap);
    }

    @ReactMethod
    public void configureAsync(ReadableMap readableMap, Promise promise) {
        this.impl.configureAsync(readableMap, promise);
    }

    @ReactMethod
    boolean dispatch(ReadableMap readableMap) {
        return this.impl.dispatch(readableMap);
    }

    @ReactMethod
    void dispatchAsync(ReadableMap readableMap, Promise promise) {
        this.impl.dispatchAsync(readableMap, promise);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "BugsnagReactNative";
    }

    @ReactMethod
    WritableMap getPayloadInfo(ReadableMap readableMap) {
        return this.impl.getPayloadInfo(readableMap);
    }

    @ReactMethod
    void getPayloadInfoAsync(ReadableMap readableMap, Promise promise) {
        this.impl.getPayloadInfoAsync(readableMap, promise);
    }

    @ReactMethod
    void leaveBreadcrumb(ReadableMap readableMap) {
        this.impl.leaveBreadcrumb(readableMap);
    }

    @ReactMethod
    void pauseSession() {
        this.impl.pauseSession();
    }

    @ReactMethod
    void resumeSession() {
        this.impl.resumeSession();
    }

    @ReactMethod
    public void resumeSessionOnStartup() {
        this.impl.resumeSessionOnStartup();
    }

    @ReactMethod
    void startSession() {
        this.impl.startSession();
    }

    @ReactMethod
    void updateCodeBundleId(String str) {
        this.impl.updateCodeBundleId(str);
    }

    @ReactMethod
    void updateContext(String str) {
        this.impl.updateContext(str);
    }

    @ReactMethod
    void updateUser(String str, String str2, String str3) {
        this.impl.updateUser(str, str2, str3);
    }
}
