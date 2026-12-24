package com.google.android.gms.common.api.internal;

import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class u0 extends p0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2028j.a f26672c;

    public u0(C2028j.a aVar, C3023m c3023m) {
        super(4, c3023m);
        this.f26672c = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.W
    public final boolean f(N n10) {
        C2020e0 c2020e0 = (C2020e0) n10.v().get(this.f26672c);
        return c2020e0 != null && c2020e0.f26599a.f();
    }

    @Override // com.google.android.gms.common.api.internal.W
    public final com.google.android.gms.common.c[] g(N n10) {
        C2020e0 c2020e0 = (C2020e0) n10.v().get(this.f26672c);
        if (c2020e0 == null) {
            return null;
        }
        return c2020e0.f26599a.c();
    }

    @Override // com.google.android.gms.common.api.internal.p0
    public final void h(N n10) {
        C2020e0 c2020e0 = (C2020e0) n10.v().remove(this.f26672c);
        if (c2020e0 == null) {
            this.f26659b.e(Boolean.FALSE);
            return;
        }
        c2020e0.f26600b.b(n10.t(), this.f26659b);
        c2020e0.f26599a.a();
    }

    @Override // com.google.android.gms.common.api.internal.v0
    public final /* bridge */ /* synthetic */ void d(C2042y c2042y, boolean z10) {
    }
}
