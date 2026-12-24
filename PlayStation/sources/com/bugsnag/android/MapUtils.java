package com.bugsnag.android;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class MapUtils {
    MapUtils() {
    }

    static Integer getInt(Map<String, Object> map, String str) {
        Number number = (Number) getOrNull(map, str);
        if (number != null) {
            return Integer.valueOf(number.intValue());
        }
        return null;
    }

    static Long getLong(Map<String, Object> map, String str) {
        Number number = (Number) getOrNull(map, str);
        if (number != null) {
            return Long.valueOf(number.longValue());
        }
        return null;
    }

    static <T> T getOrNull(Map<String, Object> map, String str) {
        T t10 = (T) map.get(str);
        if (t10 != null) {
            return t10;
        }
        return null;
    }

    static <T> T getOrThrow(Map<String, Object> map, String str) {
        T t10 = (T) map.get(str);
        if (t10 != null) {
            return t10;
        }
        throw new IllegalArgumentException("Missing required parameter " + str);
    }
}
