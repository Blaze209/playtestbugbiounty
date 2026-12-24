package com.playstation.systeminfo;

import Ca.c;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class DeviceInfoModule extends ReactContextBaseJavaModule {
    private static final String MODULE = "PSMDeviceInfo";
    private c deviceInfo;
    private final ReactApplicationContext reactContext;

    public DeviceInfoModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
        this.deviceInfo = new c(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put("isEmulator", Boolean.valueOf(this.deviceInfo.q()));
        map.put("isTablet", Boolean.valueOf(this.deviceInfo.r()));
        map.put("uniqueID", this.deviceInfo.p());
        map.put("systemVersion", this.deviceInfo.m());
        map.put("systemVersionShort", this.deviceInfo.n());
        map.put("model", this.deviceInfo.i());
        map.put("manufacturer", this.deviceInfo.g());
        map.put("brand", this.deviceInfo.b());
        map.put("deviceLocale", this.deviceInfo.e());
        map.put("deviceCountry", this.deviceInfo.d());
        return map;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return MODULE;
    }

    @ReactMethod
    public void getPerformanceClass(Promise promise) {
        promise.resolve(this.deviceInfo.k());
    }

    @ReactMethod
    public void getTimeFormat(Promise promise) {
        promise.resolve(Integer.valueOf(this.deviceInfo.o(this.reactContext)));
    }
}
