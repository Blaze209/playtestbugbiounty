package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class t0 extends W {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC2037t f26669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C3023m f26670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f26671d;

    public t0(int i10, AbstractC2037t abstractC2037t, C3023m c3023m, r rVar) {
        super(i10);
        this.f26670c = c3023m;
        this.f26669b = abstractC2037t;
        this.f26671d = rVar;
        if (i10 == 2 && abstractC2037t.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.v0
    public final void a(Status status) {
        this.f26670c.d(this.f26671d.a(status));
    }

    @Override // com.google.android.gms.common.api.internal.v0
    public final void b(Exception exc) {
        this.f26670c.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.v0
    public final void c(N n10) throws DeadObjectException {
        try {
            this.f26669b.b(n10.t(), this.f26670c);
        } catch (DeadObjectException e10) {
            throw e10;
        } catch (RemoteException e11) {
            a(v0.e(e11));
        } catch (RuntimeException e12) {
            this.f26670c.d(e12);
        }
    }

    @Override // com.google.android.gms.common.api.internal.v0
    public final void d(C2042y c2042y, boolean z10) {
        c2042y.d(this.f26670c, z10);
    }

    @Override // com.google.android.gms.common.api.internal.W
    public final boolean f(N n10) {
        return this.f26669b.c();
    }

    @Override // com.google.android.gms.common.api.internal.W
    public final com.google.android.gms.common.c[] g(N n10) {
        return this.f26669b.e();
    }
}
