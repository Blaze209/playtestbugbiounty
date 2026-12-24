package com.sony.sie.metropolis.secure;

import Ua.b;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SecureResourceReactModule extends ReactContextBaseJavaModule {
    private static final String NAME = "SecureResource";

    public SecureResourceReactModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        b.c().d(reactApplicationContext.getApplicationContext());
    }

    @ReactMethod
    public void get(String str, Promise promise) {
        try {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString(str, b.c().a(str));
            promise.resolve(writableMapCreateMap);
        } catch (GeneralSecurityException e10) {
            promise.reject("fail", e10);
        }
    }

    @ReactMethod
    public void getAll(ReadableArray readableArray, Promise promise) {
        try {
            promise.resolve(b.c().b(readableArray));
        } catch (GeneralSecurityException e10) {
            promise.reject("fail", e10);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put("CLIENT_INFO_KEY", "client_info");
        return map;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }
}
