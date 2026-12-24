package com.mfrachet.rn;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;

/* JADX INFO: loaded from: classes2.dex */
public class RNNativePortalsModule extends ReactContextBaseJavaModule {
    private final ReactApplicationContext reactContext;

    public RNNativePortalsModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNNativePortals";
    }
}
