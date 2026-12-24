package com.bugsnag.android;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
interface MapDeserializer<T> {
    T deserialize(Map<String, Object> map);
}
