package com.playstation.nativeperformance;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.defaults.a;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.HashMap;
import java.util.Map;
import p185la.b;
import p185la.c;
import p185la.e;
import p185la.f;

/* JADX INFO: loaded from: classes2.dex */
public class NativePerformanceModule extends ReactContextBaseJavaModule implements c {
    private final ReactApplicationContext reactContext;

    public NativePerformanceModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
        b.b().e(this);
    }

    @ReactMethod
    public void collectNativePerformanceLogs(Promise promise) {
        if (a.a()) {
            promise.resolve(Arguments.fromArray(f.INSTANCE.f()));
        } else {
            promise.resolve(Arguments.fromArray(e.INSTANCE.f()));
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put("appStartTime", Long.valueOf(b.b().a()));
        return map;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "PSMNativePerformance";
    }

    @Override // p185la.c
    public void onAppStartTimeChange() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("appStartTime", b.b().a());
        if (this.reactContext.hasActiveReactInstance()) {
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("onAppStartTimeChange", writableMapCreateMap);
        }
    }

    @ReactMethod
    public void addListener(String str) {
    }

    @ReactMethod
    public void removeListeners(Integer num) {
    }
}
