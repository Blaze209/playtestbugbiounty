package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class l0 implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ p183l8.j f26642q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ zact f26643u;

    l0(zact zactVar, p183l8.j jVar) {
        this.f26643u = zactVar;
        this.f26642q = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zact.G4(this.f26643u, this.f26642q);
    }
}
