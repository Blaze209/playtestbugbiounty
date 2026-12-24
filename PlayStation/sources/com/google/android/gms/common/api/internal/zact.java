package com.google.android.gms.common.api.internal;

import M7.C0852b;
import M7.C0860j;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.google.android.gms.signin.internal.zac;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zact extends zac implements L7.g.a, L7.g.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final L7.a.AbstractC0076a f26695A = p168k8.e.f38147c;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f26696q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Handler f26697u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final L7.a.AbstractC0076a f26698v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Set f26699w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final C0852b f26700x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private p168k8.f f26701y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private m0 f26702z;

    public zact(Context context, Handler handler, C0852b c0852b) {
        L7.a.AbstractC0076a abstractC0076a = f26695A;
        this.f26696q = context;
        this.f26697u = handler;
        this.f26700x = (C0852b) C0860j.m(c0852b, "ClientSettings must not be null");
        this.f26699w = c0852b.g();
        this.f26698v = abstractC0076a;
    }

    static /* bridge */ /* synthetic */ void G4(zact zactVar, p183l8.j jVar) {
        com.google.android.gms.common.a aVarI = jVar.i();
        if (aVarI.t()) {
            com.google.android.gms.common.internal.g gVar = (com.google.android.gms.common.internal.g) C0860j.l(jVar.p());
            com.google.android.gms.common.a aVarI2 = gVar.i();
            if (!aVarI2.t()) {
                String strValueOf = String.valueOf(aVarI2);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                zactVar.f26702z.b(aVarI2);
                zactVar.f26701y.a();
                return;
            }
            zactVar.f26702z.c(gVar.p(), zactVar.f26699w);
        } else {
            zactVar.f26702z.b(aVarI);
        }
        zactVar.f26701y.a();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [L7.a$f, k8.f] */
    public final void H4(m0 m0Var) {
        p168k8.f fVar = this.f26701y;
        if (fVar != null) {
            fVar.a();
        }
        this.f26700x.k(Integer.valueOf(System.identityHashCode(this)));
        L7.a.AbstractC0076a abstractC0076a = this.f26698v;
        Context context = this.f26696q;
        Handler handler = this.f26697u;
        C0852b c0852b = this.f26700x;
        this.f26701y = abstractC0076a.a(context, handler.getLooper(), c0852b, c0852b.h(), this, this);
        this.f26702z = m0Var;
        Set set = this.f26699w;
        if (set == null || set.isEmpty()) {
            this.f26697u.post(new k0(this));
        } else {
            this.f26701y.c();
        }
    }

    public final void I4() {
        p168k8.f fVar = this.f26701y;
        if (fVar != null) {
            fVar.a();
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2021f
    public final void Z(int i10) {
        this.f26702z.d(i10);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2031m
    public final void h0(com.google.android.gms.common.a aVar) {
        this.f26702z.b(aVar);
    }

    @Override // com.google.android.gms.signin.internal.zac, p183l8.d
    public final void n3(p183l8.j jVar) {
        this.f26697u.post(new l0(this, jVar));
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2021f
    public final void o0(Bundle bundle) {
        this.f26701y.b(this);
    }
}
