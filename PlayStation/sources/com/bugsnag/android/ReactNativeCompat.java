package com.bugsnag.android;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class ReactNativeCompat {
    private ReactNativeCompat() {
    }

    static WritableArray toWritableArray(Collection<? extends Object> collection) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        if (collection == null) {
            return writableArrayCreateArray;
        }
        for (Object obj : collection) {
            if (obj instanceof String) {
                writableArrayCreateArray.pushString((String) obj);
            } else if (obj instanceof Integer) {
                writableArrayCreateArray.pushInt(((Integer) obj).intValue());
            } else if (obj instanceof Number) {
                writableArrayCreateArray.pushDouble(((Number) obj).doubleValue());
            } else if (obj instanceof Boolean) {
                writableArrayCreateArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Map) {
                writableArrayCreateArray.pushMap(toWritableMap((Map) obj));
            } else if (obj instanceof Collection) {
                writableArrayCreateArray.pushArray(toWritableArray((Collection) obj));
            } else if (obj == null) {
                writableArrayCreateArray.pushNull();
            }
        }
        return writableArrayCreateArray;
    }

    static WritableMap toWritableMap(Map<String, ? extends Object> map) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (map == null) {
            return writableMapCreateMap;
        }
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                writableMapCreateMap.putString(key, (String) value);
            } else if (value instanceof Integer) {
                writableMapCreateMap.putInt(key, ((Integer) value).intValue());
            } else if (value instanceof Number) {
                writableMapCreateMap.putDouble(key, ((Number) value).doubleValue());
            } else if (value instanceof Boolean) {
                writableMapCreateMap.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof Map) {
                writableMapCreateMap.putMap(key, toWritableMap((Map) value));
            } else if (value instanceof Collection) {
                writableMapCreateMap.putArray(key, toWritableArray((Collection) value));
            } else if (value == null) {
                writableMapCreateMap.putNull(key);
            }
        }
        return writableMapCreateMap;
    }
}
