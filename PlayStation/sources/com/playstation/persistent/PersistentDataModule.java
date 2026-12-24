package com.playstation.persistent;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class PersistentDataModule extends ReactContextBaseJavaModule {
    private static final String RN_MODULE_NAME = "PersistentData";
    private final a mPersistentDataManager;

    public PersistentDataModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mPersistentDataManager = new a(reactApplicationContext);
    }

    @ReactMethod
    private void clearAllPersistentData(Promise promise) {
        promise.resolve(this.mPersistentDataManager.a());
    }

    @ReactMethod
    private void clearAllPersistentDataFromFile(String str, Promise promise) {
        promise.resolve(this.mPersistentDataManager.b(str));
    }

    private WritableMap makeSerializable(Map<String, ?> map) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                writableMapCreateMap.putNull(key);
            } else if (value instanceof String) {
                writableMapCreateMap.putString(key, (String) value);
            } else if (value instanceof Boolean) {
                writableMapCreateMap.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof Integer) {
                writableMapCreateMap.putInt(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                writableMapCreateMap.putDouble(key, ((Long) value).doubleValue());
            } else if (value instanceof Float) {
                writableMapCreateMap.putDouble(key, ((Float) value).doubleValue());
            } else if (value instanceof Set) {
                WritableArray writableArrayCreateArray = Arguments.createArray();
                for (Object obj : (Set) value) {
                    if (obj instanceof String) {
                        writableArrayCreateArray.pushString((String) obj);
                    }
                }
                writableMapCreateMap.putArray(key, writableArrayCreateArray);
            } else {
                writableMapCreateMap.putString(key, value.toString());
            }
        }
        return writableMapCreateMap;
    }

    @ReactMethod
    private void removePersistentData(String str, Promise promise) {
        promise.resolve(this.mPersistentDataManager.i(str));
    }

    @ReactMethod
    private void removePersistentDataFromFile(String str, String str2, Promise promise) {
        promise.resolve(this.mPersistentDataManager.j(str, str2));
    }

    @ReactMethod
    public void getAllPersistentData(Promise promise) {
        promise.resolve(makeSerializable(this.mPersistentDataManager.c()));
    }

    @ReactMethod
    public void getAllPersistentDataFromFile(String str, Promise promise) {
        promise.resolve(makeSerializable(this.mPersistentDataManager.d(str)));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return RN_MODULE_NAME;
    }

    @ReactMethod
    public void getPersistentData(String str, Promise promise) {
        promise.resolve(this.mPersistentDataManager.f(str));
    }

    @ReactMethod
    public void getPersistentDataFromFile(String str, String str2, Promise promise) {
        promise.resolve(this.mPersistentDataManager.g(str, str2));
    }

    @ReactMethod
    public void setPersistentData(String str, String str2, Promise promise) {
        promise.resolve(this.mPersistentDataManager.k(str, str2));
    }

    @ReactMethod
    public void setPersistentDataFromFile(String str, String str2, String str3, Promise promise) {
        promise.resolve(this.mPersistentDataManager.l(str, str2, str3));
    }
}
