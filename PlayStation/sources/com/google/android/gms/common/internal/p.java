package com.google.android.gms.common.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ a f26799g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(a aVar, int i10, Bundle bundle) {
        super(aVar, i10, null);
        this.f26799g = aVar;
    }

    @Override // com.google.android.gms.common.internal.i
    protected final void f(com.google.android.gms.common.a aVar) {
        if (this.f26799g.f() && a.f0(this.f26799g)) {
            a.b0(this.f26799g, 16);
        } else {
            this.f26799g.f26734I.a(aVar);
            this.f26799g.K(aVar);
        }
    }

    @Override // com.google.android.gms.common.internal.i
    protected final boolean g() {
        this.f26799g.f26734I.a(com.google.android.gms.common.a.f26475x);
        return true;
    }
}
