package com.google.android.gms.common.api.internal;

import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class s0 extends p0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2020e0 f26661c;

    public s0(C2020e0 c2020e0, C3023m c3023m) {
        super(3, c3023m);
        this.f26661c = c2020e0;
    }

    @Override // com.google.android.gms.common.api.internal.W
    public final boolean f(N n10) {
        return this.f26661c.f26599a.f();
    }

    @Override // com.google.android.gms.common.api.internal.W
    public final com.google.android.gms.common.c[] g(N n10) {
        return this.f26661c.f26599a.c();
    }

    @Override // com.google.android.gms.common.api.internal.p0
    public final void h(N n10) {
        this.f26661c.f26599a.d(n10.t(), this.f26659b);
        C2028j.a aVarB = this.f26661c.f26599a.b();
        if (aVarB != null) {
            n10.v().put(aVarB, this.f26661c);
        }
    }

    @Override // com.google.android.gms.common.api.internal.v0
    public final /* bridge */ /* synthetic */ void d(C2042y c2042y, boolean z10) {
    }
}
