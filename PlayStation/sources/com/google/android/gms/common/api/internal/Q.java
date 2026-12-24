package com.google.android.gms.common.api.internal;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class Q implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.a f26558q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ S f26559u;

    Q(S s10, com.google.android.gms.common.a aVar) {
        this.f26559u = s10;
        this.f26558q = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        S s10 = this.f26559u;
        N n10 = (N) s10.f26565f.f26609C.get(s10.f26561b);
        if (n10 == null) {
            return;
        }
        if (!this.f26558q.t()) {
            n10.F(this.f26558q, null);
            return;
        }
        this.f26559u.f26564e = true;
        if (this.f26559u.f26560a.s()) {
            this.f26559u.i();
            return;
        }
        try {
            S s11 = this.f26559u;
            s11.f26560a.i(null, s11.f26560a.h());
        } catch (SecurityException e10) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e10);
            this.f26559u.f26560a.j("Failed to get service from broker.");
            n10.F(new com.google.android.gms.common.a(10), null);
        }
    }
}
