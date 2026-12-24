package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class j extends P8.f {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ C3023m f28486u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ k f28487v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j(k kVar, C3023m c3023m, C3023m c3023m2) {
        super(c3023m);
        this.f28487v = kVar;
        this.f28486u = c3023m2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [P8.c, android.os.IInterface] */
    @Override // P8.f
    protected final void a() {
        try {
            ?? E10 = this.f28487v.f28489a.e();
            String str = this.f28487v.f28490b;
            Bundle bundleA = l.a();
            k kVar = this.f28487v;
            E10.t2(str, bundleA, new zzh(kVar, this.f28486u, kVar.f28490b));
        } catch (RemoteException e10) {
            k.f28488c.c(e10, "error requesting in-app review for %s", this.f28487v.f28490b);
            this.f28486u.d(new RuntimeException(e10));
        }
    }
}
