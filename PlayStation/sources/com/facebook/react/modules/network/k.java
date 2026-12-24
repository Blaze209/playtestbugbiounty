package com.facebook.react.modules.network;

import java.util.Collections;
import java.util.Map;
import ke.t;
import ke.z;

/* JADX INFO: compiled from: OkHttpCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class k {
    public static a a(z zVar) {
        return (a) zVar.getCookieJar();
    }

    public static t b(Map<String, String> map) {
        return map == null ? t.o(Collections.emptyMap()) : t.o(map);
    }
}
