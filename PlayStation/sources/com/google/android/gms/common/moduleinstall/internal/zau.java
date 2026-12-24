package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2029k;
import com.google.android.gms.common.api.internal.C2038u;
import java.util.concurrent.atomic.AtomicReference;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zau extends zaa {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ AtomicReference f26864q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ C3023m f26865u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ P7.a f26866v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final /* synthetic */ n f26867w;

    zau(n nVar, AtomicReference atomicReference, C3023m c3023m, P7.a aVar) {
        this.f26867w = nVar;
        this.f26864q = atomicReference;
        this.f26865u = c3023m;
        this.f26866v = aVar;
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.e
    public final void N2(Status status, P7.g gVar) {
        if (gVar != null) {
            this.f26864q.set(gVar);
        }
        C2038u.c(status, null, this.f26865u);
        if (!status.t() || (gVar != null && gVar.p())) {
            this.f26867w.n(C2029k.c(this.f26866v, P7.a.class.getSimpleName()), 27306);
        }
    }
}
