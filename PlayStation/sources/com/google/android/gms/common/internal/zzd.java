package com.google.android.gms.common.internal;

import M7.C0860j;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzd extends zzac {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f26830q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f26831u;

    public zzd(a aVar, int i10) {
        this.f26830q = aVar;
        this.f26831u = i10;
    }

    @Override // M7.InterfaceC0855e
    public final void Z3(int i10, IBinder iBinder, q qVar) {
        a aVar = this.f26830q;
        C0860j.m(aVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        C0860j.l(qVar);
        a.a0(aVar, qVar);
        p2(i10, iBinder, qVar.f26800q);
    }

    @Override // M7.InterfaceC0855e
    public final void p2(int i10, IBinder iBinder, Bundle bundle) {
        C0860j.m(this.f26830q, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f26830q.M(i10, iBinder, bundle, this.f26831u);
        this.f26830q = null;
    }

    @Override // M7.InterfaceC0855e
    public final void y1(int i10, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }
}
