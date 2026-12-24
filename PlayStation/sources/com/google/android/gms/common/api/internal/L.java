package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class L implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ M f26540q;

    L(M m10) {
        this.f26540q = m10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        N n10 = this.f26540q.f26542a;
        n10.f26550u.j(n10.f26550u.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
