package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class A0 extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected volatile boolean f26497u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected final AtomicReference f26498v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Handler f26499w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected final com.google.android.gms.common.d f26500x;

    A0(InterfaceC2027i interfaceC2027i, com.google.android.gms.common.d dVar) {
        super(interfaceC2027i);
        this.f26498v = new AtomicReference(null);
        this.f26499w = new Z7.i(Looper.getMainLooper());
        this.f26500x = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(com.google.android.gms.common.a aVar, int i10) {
        this.f26498v.set(null);
        m(aVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        this.f26498v.set(null);
        n();
    }

    private static final int p(x0 x0Var) {
        if (x0Var == null) {
            return -1;
        }
        return x0Var.a();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void e(int i10, int i11, Intent intent) {
        x0 x0Var = (x0) this.f26498v.get();
        if (i10 != 1) {
            if (i10 == 2) {
                int iG = this.f26500x.g(b());
                if (iG == 0) {
                    o();
                    return;
                } else {
                    if (x0Var == null) {
                        return;
                    }
                    if (x0Var.b().i() == 18 && iG == 18) {
                        return;
                    }
                }
            }
        } else if (i11 == -1) {
            o();
            return;
        } else if (i11 == 0) {
            if (x0Var != null) {
                l(new com.google.android.gms.common.a(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, x0Var.b().toString()), p(x0Var));
                return;
            }
            return;
        }
        if (x0Var != null) {
            l(x0Var.b(), x0Var.a());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void f(Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.f26498v.set(bundle.getBoolean("resolving_error", false) ? new x0(new com.google.android.gms.common.a(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void i(Bundle bundle) {
        super.i(bundle);
        x0 x0Var = (x0) this.f26498v.get();
        if (x0Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", x0Var.a());
        bundle.putInt("failed_status", x0Var.b().i());
        bundle.putParcelable("failed_resolution", x0Var.b().r());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void j() {
        super.j();
        this.f26497u = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void k() {
        super.k();
        this.f26497u = false;
    }

    protected abstract void m(com.google.android.gms.common.a aVar, int i10);

    protected abstract void n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l(new com.google.android.gms.common.a(13, null), p((x0) this.f26498v.get()));
    }

    public final void s(com.google.android.gms.common.a aVar, int i10) {
        AtomicReference atomicReference;
        x0 x0Var = new x0(aVar, i10);
        do {
            atomicReference = this.f26498v;
            if (p068e0.i.a(atomicReference, null, x0Var)) {
                this.f26499w.post(new z0(this, x0Var));
                return;
            }
        } while (atomicReference.get() == null);
    }
}
