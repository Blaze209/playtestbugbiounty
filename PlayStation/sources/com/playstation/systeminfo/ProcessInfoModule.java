package com.playstation.systeminfo;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ProcessInfoModule extends ReactContextBaseJavaModule {
    private static final String MODULE = "PSMProcessInfo";
    private static String mConfigExtra;
    private final ReactApplicationContext reactContext;

    public ProcessInfoModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
    }

    public static String getConfigExtra() {
        return mConfigExtra;
    }

    public static void setConfigExtra(String str) {
        mConfigExtra = str;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put("configExtra", mConfigExtra);
        return map;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return MODULE;
    }
}
