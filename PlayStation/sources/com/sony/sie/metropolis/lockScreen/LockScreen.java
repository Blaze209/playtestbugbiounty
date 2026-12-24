package com.sony.sie.metropolis.lockScreen;

import android.app.KeyguardManager;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;

/* JADX INFO: loaded from: classes2.dex */
public class LockScreen extends ReactContextBaseJavaModule {
    private static final String NAME = "LockScreen";

    public LockScreen(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void isLockScreenEnabled(Promise promise) {
        try {
            promise.resolve(Boolean.valueOf(((KeyguardManager) getReactApplicationContext().getSystemService("keyguard")).isDeviceSecure()));
        } catch (RuntimeException e10) {
            promise.reject("fail", e10);
        }
    }
}
