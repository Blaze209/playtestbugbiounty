package com.google.android.gms.common.api.internal;

import M7.C0860j;
import android.os.DeadObjectException;
import android.util.Log;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class r0 extends v0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final AbstractC2017d f26660b;

    public r0(int i10, AbstractC2017d abstractC2017d) {
        super(i10);
        this.f26660b = (AbstractC2017d) C0860j.m(abstractC2017d, "Null methods are not runnable.");
    }

    @Override // com.google.android.gms.common.api.internal.v0
    public final void a(Status status) {
        try {
            this.f26660b.q(status);
        } catch (IllegalStateException e10) {
            Log.w("ApiCallRunner", "Exception reporting failure", e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.v0
    public final void b(Exception exc) {
        try {
            this.f26660b.q(new Status(10, exc.getClass().getSimpleName() + ": " + exc.getLocalizedMessage()));
        } catch (IllegalStateException e10) {
            Log.w("ApiCallRunner", "Exception reporting failure", e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.v0
    public final void c(N n10) throws DeadObjectException {
        try {
            this.f26660b.o(n10.t());
        } catch (RuntimeException e10) {
            b(e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.v0
    public final void d(C2042y c2042y, boolean z10) {
        c2042y.c(this.f26660b, z10);
    }
}
