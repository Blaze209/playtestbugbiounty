package com.playstation.systeminfo;

import Ca.b;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AppInfoModule extends ReactContextBaseJavaModule {
    private static final String MODULE = "PSMAppInfo";
    private final ReactApplicationContext reactContext;

    public AppInfoModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        b bVar = new b(this.reactContext);
        map.put("bundleID", bVar.e());
        map.put("buildNumber", bVar.d());
        map.put("appVersion", bVar.b());
        map.put("buildEnv", bVar.c());
        map.put("isProdLineProp", bVar.h());
        return map;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return MODULE;
    }
}
