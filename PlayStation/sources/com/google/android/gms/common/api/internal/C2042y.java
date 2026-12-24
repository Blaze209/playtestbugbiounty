package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import p213n8.C3023m;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2042y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f26686a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f26687b = Collections.synchronizedMap(new WeakHashMap());

    private final void h(boolean z10, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (this.f26686a) {
            map = new HashMap(this.f26686a);
        }
        synchronized (this.f26687b) {
            map2 = new HashMap(this.f26687b);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z10 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).e(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z10 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C3023m) entry2.getKey()).d(new L7.b(status));
            }
        }
    }

    final void c(BasePendingResult basePendingResult, boolean z10) {
        this.f26686a.put(basePendingResult, Boolean.valueOf(z10));
        basePendingResult.b(new C2040w(this, basePendingResult));
    }

    final void d(C3023m c3023m, boolean z10) {
        this.f26687b.put(c3023m, Boolean.valueOf(z10));
        c3023m.a().c(new C2041x(this, c3023m));
    }

    final void e(int i10, String str) {
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i10 == 1) {
            sb2.append(" due to service disconnection.");
        } else if (i10 == 3) {
            sb2.append(" due to dead object exception.");
        }
        if (str != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(str);
        }
        h(true, new Status(20, sb2.toString()));
    }

    public final void f() {
        h(false, C2023g.f26603I);
    }

    final boolean g() {
        return (this.f26686a.isEmpty() && this.f26687b.isEmpty()) ? false : true;
    }
}
