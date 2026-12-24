package com.reactnativecommunity.cameraroll;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReactModuleWithSpec;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NativeCameraRollPermissionModuleSpec extends ReactContextBaseJavaModule implements ReactModuleWithSpec, TurboModule {
    public NativeCameraRollPermissionModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    @p042c6.a
    public abstract void addListener(String str);

    @ReactMethod
    @p042c6.a
    public abstract void checkPermission(String str, Promise promise);

    @ReactMethod
    @p042c6.a
    public abstract void refreshPhotoSelection(Promise promise);

    @ReactMethod
    @p042c6.a
    public abstract void removeListeners(double d10);

    @ReactMethod
    @p042c6.a
    public abstract void requestAddOnlyPermission(Promise promise);

    @ReactMethod
    @p042c6.a
    public abstract void requestReadWritePermission(Promise promise);
}
