package com.facebook.react.uimanager;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: renamed from: com.facebook.react.uimanager.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReactStylesDiffMap.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1979t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ReadableMap f25571a;

    public C1979t0(ReadableMap readableMap) {
        this.f25571a = readableMap;
    }

    public boolean a(String str, boolean z10) {
        return this.f25571a.isNull(str) ? z10 : this.f25571a.getBoolean(str);
    }

    public String b(String str) {
        return this.f25571a.getString(str);
    }

    public boolean c(String str) {
        return this.f25571a.hasKey(str);
    }

    public String toString() {
        return "{ " + getClass().getSimpleName() + ": " + this.f25571a.toString() + " }";
    }
}
