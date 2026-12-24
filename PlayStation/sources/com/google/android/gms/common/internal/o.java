package com.google.android.gms.common.internal;

import M7.C0860j;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class o extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f26797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ a f26798h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(a aVar, int i10, IBinder iBinder, Bundle bundle) {
        super(aVar, i10, bundle);
        this.f26798h = aVar;
        this.f26797g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.i
    protected final void f(com.google.android.gms.common.a aVar) {
        if (this.f26798h.f26740O != null) {
            this.f26798h.f26740O.h0(aVar);
        }
        this.f26798h.K(aVar);
    }

    @Override // com.google.android.gms.common.internal.i
    protected final boolean g() {
        try {
            IBinder iBinder = this.f26797g;
            C0860j.l(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if (!this.f26798h.D().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + this.f26798h.D() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceE = this.f26798h.e(this.f26797g);
            if (iInterfaceE == null || !(a.e0(this.f26798h, 2, 4, iInterfaceE) || a.e0(this.f26798h, 3, 4, iInterfaceE))) {
                return false;
            }
            this.f26798h.f26744S = null;
            a aVar = this.f26798h;
            Bundle bundleW = aVar.w();
            if (aVar.f26739N == null) {
                return true;
            }
            this.f26798h.f26739N.o0(bundleW);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
