package com.google.android.gms.auth.api.signin.internal;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class j extends k {
    j(L7.g gVar) {
        super(gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.AbstractC2017d
    protected final /* bridge */ /* synthetic */ void m(L7.a.b bVar) {
        h hVar = (h) bVar;
        ((p) hVar.C()).o0(new zbj(this), hVar.k0());
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final /* bridge */ /* synthetic */ L7.m d(Status status) {
        return status;
    }
}
