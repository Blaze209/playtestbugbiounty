package com.google.android.gms.common.api.internal;

import M7.C0860j;
import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class z0 implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final x0 f26692q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ A0 f26693u;

    z0(A0 a10, x0 x0Var) {
        this.f26693u = a10;
        this.f26692q = x0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f26693u.f26497u) {
            com.google.android.gms.common.a aVarB = this.f26692q.b();
            if (aVarB.s()) {
                A0 a10 = this.f26693u;
                a10.f26541q.startActivityForResult(GoogleApiActivity.a(a10.b(), (PendingIntent) C0860j.l(aVarB.r()), this.f26692q.a(), false), 1);
                return;
            }
            A0 a11 = this.f26693u;
            if (a11.f26500x.b(a11.b(), aVarB.i(), null) != null) {
                A0 a12 = this.f26693u;
                a12.f26500x.x(a12.b(), a12.f26541q, aVarB.i(), 2, this.f26693u);
                return;
            }
            if (aVarB.i() != 18) {
                this.f26693u.l(aVarB, this.f26692q.a());
                return;
            }
            A0 a13 = this.f26693u;
            Dialog dialogS = a13.f26500x.s(a13.b(), a13);
            A0 a14 = this.f26693u;
            a14.f26500x.t(a14.b().getApplicationContext(), new y0(this, dialogS));
        }
    }
}
