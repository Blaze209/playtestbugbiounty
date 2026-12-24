package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class K implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ int f26538q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ N f26539u;

    K(N n10, int i10) {
        this.f26539u = n10;
        this.f26538q = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f26539u.i(this.f26538q);
    }
}
