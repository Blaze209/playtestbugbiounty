package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class p0 extends W {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final C3023m f26659b;

    public p0(int i10, C3023m c3023m) {
        super(i10);
        this.f26659b = c3023m;
    }

    @Override // com.google.android.gms.common.api.internal.v0
    public final void a(Status status) {
        this.f26659b.d(new L7.b(status));
    }

    @Override // com.google.android.gms.common.api.internal.v0
    public final void b(Exception exc) {
        this.f26659b.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.v0
    public final void c(N n10) throws DeadObjectException {
        try {
            h(n10);
        } catch (DeadObjectException e10) {
            a(v0.e(e10));
            throw e10;
        } catch (RemoteException e11) {
            a(v0.e(e11));
        } catch (RuntimeException e12) {
            this.f26659b.d(e12);
        }
    }

    protected abstract void h(N n10);
}
