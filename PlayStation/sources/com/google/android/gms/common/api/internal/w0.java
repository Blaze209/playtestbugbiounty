package com.google.android.gms.common.api.internal;

import java.util.Set;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p145j0.a f26677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p145j0.a f26678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C3023m f26679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f26680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f26681e;

    public final Set a() {
        return this.f26677a.keySet();
    }

    public final void b(C2013b c2013b, com.google.android.gms.common.a aVar, String str) {
        this.f26677a.put(c2013b, aVar);
        this.f26678b.put(c2013b, str);
        this.f26680d--;
        if (!aVar.t()) {
            this.f26681e = true;
        }
        if (this.f26680d == 0) {
            if (!this.f26681e) {
                this.f26679c.c(this.f26678b);
            } else {
                this.f26679c.b(new L7.c(this.f26677a));
            }
        }
    }
}
