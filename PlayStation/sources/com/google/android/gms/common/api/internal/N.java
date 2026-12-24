package com.google.android.gms.common.api.internal;

import M7.C0858h;
import M7.C0860j;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class N implements L7.g.a, L7.g.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final zact f26543A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f26544B;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    final /* synthetic */ C2023g f26548F;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final L7.a.f f26550u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final C2013b f26551v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final C2042y f26552w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f26555z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Queue f26549q = new LinkedList();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Set f26553x = new HashSet();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Map f26554y = new HashMap();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final List f26545C = new ArrayList();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private com.google.android.gms.common.a f26546D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f26547E = 0;

    public N(C2023g c2023g, L7.f fVar) {
        this.f26548F = c2023g;
        L7.a.f fVarX = fVar.x(c2023g.f26613G.getLooper(), this);
        this.f26550u = fVarX;
        this.f26551v = fVar.r();
        this.f26552w = new C2042y();
        this.f26555z = fVar.w();
        if (fVarX.s()) {
            this.f26543A = fVar.y(c2023g.f26619x, c2023g.f26613G);
        } else {
            this.f26543A = null;
        }
    }

    static /* bridge */ /* synthetic */ void A(N n10, P p10) {
        com.google.android.gms.common.c[] cVarArrG;
        if (n10.f26545C.remove(p10)) {
            n10.f26548F.f26613G.removeMessages(15, p10);
            n10.f26548F.f26613G.removeMessages(16, p10);
            com.google.android.gms.common.c cVar = p10.f26557b;
            ArrayList arrayList = new ArrayList(n10.f26549q.size());
            for (v0 v0Var : n10.f26549q) {
                if ((v0Var instanceof W) && (cVarArrG = ((W) v0Var).g(n10)) != null && T7.b.b(cVarArrG, cVar)) {
                    arrayList.add(v0Var);
                }
            }
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                v0 v0Var2 = (v0) arrayList.get(i10);
                n10.f26549q.remove(v0Var2);
                v0Var2.b(new L7.o(cVar));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final com.google.android.gms.common.c c(com.google.android.gms.common.c[] cVarArr) {
        if (cVarArr != null && cVarArr.length != 0) {
            com.google.android.gms.common.c[] cVarArrQ = this.f26550u.q();
            if (cVarArrQ == null) {
                cVarArrQ = new com.google.android.gms.common.c[0];
            }
            p145j0.a aVar = new p145j0.a(cVarArrQ.length);
            for (com.google.android.gms.common.c cVar : cVarArrQ) {
                aVar.put(cVar.i(), Long.valueOf(cVar.p()));
            }
            for (com.google.android.gms.common.c cVar2 : cVarArr) {
                Long l10 = (Long) aVar.get(cVar2.i());
                if (l10 == null || l10.longValue() < cVar2.p()) {
                    return cVar2;
                }
            }
        }
        return null;
    }

    private final void d(com.google.android.gms.common.a aVar) {
        Iterator it = this.f26553x.iterator();
        while (it.hasNext()) {
            ((w0) it.next()).b(this.f26551v, aVar, C0858h.b(aVar, com.google.android.gms.common.a.f26475x) ? this.f26550u.l() : null);
        }
        this.f26553x.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Status status) {
        C0860j.d(this.f26548F.f26613G);
        f(status, null, false);
    }

    private final void f(Status status, Exception exc, boolean z10) {
        C0860j.d(this.f26548F.f26613G);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f26549q.iterator();
        while (it.hasNext()) {
            v0 v0Var = (v0) it.next();
            if (!z10 || v0Var.f26674a == 2) {
                if (status != null) {
                    v0Var.a(status);
                } else {
                    v0Var.b(exc);
                }
                it.remove();
            }
        }
    }

    private final void g() {
        ArrayList arrayList = new ArrayList(this.f26549q);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            v0 v0Var = (v0) arrayList.get(i10);
            if (!this.f26550u.g()) {
                return;
            }
            if (m(v0Var)) {
                this.f26549q.remove(v0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        B();
        d(com.google.android.gms.common.a.f26475x);
        l();
        Iterator it = this.f26554y.values().iterator();
        while (it.hasNext()) {
            C2020e0 c2020e0 = (C2020e0) it.next();
            if (c(c2020e0.f26599a.c()) != null) {
                it.remove();
            } else {
                try {
                    c2020e0.f26599a.d(this.f26550u, new C3023m<>());
                } catch (DeadObjectException unused) {
                    Z(3);
                    this.f26550u.j("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                    it.remove();
                }
            }
        }
        g();
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(int i10) {
        B();
        this.f26544B = true;
        this.f26552w.e(i10, this.f26550u.r());
        C2013b c2013b = this.f26551v;
        C2023g c2023g = this.f26548F;
        c2023g.f26613G.sendMessageDelayed(Message.obtain(c2023g.f26613G, 9, c2013b), 5000L);
        C2013b c2013b2 = this.f26551v;
        C2023g c2023g2 = this.f26548F;
        c2023g2.f26613G.sendMessageDelayed(Message.obtain(c2023g2.f26613G, 11, c2013b2), 120000L);
        this.f26548F.f26621z.c();
        Iterator it = this.f26554y.values().iterator();
        while (it.hasNext()) {
            ((C2020e0) it.next()).f26601c.run();
        }
    }

    private final void j() {
        this.f26548F.f26613G.removeMessages(12, this.f26551v);
        C2013b c2013b = this.f26551v;
        C2023g c2023g = this.f26548F;
        c2023g.f26613G.sendMessageDelayed(c2023g.f26613G.obtainMessage(12, c2013b), this.f26548F.f26615q);
    }

    private final void k(v0 v0Var) {
        v0Var.d(this.f26552w, a());
        try {
            v0Var.c(this);
        } catch (DeadObjectException unused) {
            Z(1);
            this.f26550u.j("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void l() {
        if (this.f26544B) {
            C2023g c2023g = this.f26548F;
            c2023g.f26613G.removeMessages(11, this.f26551v);
            C2023g c2023g2 = this.f26548F;
            c2023g2.f26613G.removeMessages(9, this.f26551v);
            this.f26544B = false;
        }
    }

    private final boolean m(v0 v0Var) {
        if (!(v0Var instanceof W)) {
            k(v0Var);
            return true;
        }
        W w10 = (W) v0Var;
        com.google.android.gms.common.c cVarC = c(w10.g(this));
        if (cVarC == null) {
            k(v0Var);
            return true;
        }
        Log.w("GoogleApiManager", this.f26550u.getClass().getName() + " could not execute call because it requires feature (" + cVarC.i() + ", " + cVarC.p() + ").");
        if (!this.f26548F.f26614H || !w10.f(this)) {
            w10.b(new L7.o(cVarC));
            return true;
        }
        P p10 = new P(this.f26551v, cVarC, null);
        int iIndexOf = this.f26545C.indexOf(p10);
        if (iIndexOf >= 0) {
            P p11 = (P) this.f26545C.get(iIndexOf);
            this.f26548F.f26613G.removeMessages(15, p11);
            C2023g c2023g = this.f26548F;
            c2023g.f26613G.sendMessageDelayed(Message.obtain(c2023g.f26613G, 15, p11), 5000L);
            return false;
        }
        this.f26545C.add(p10);
        C2023g c2023g2 = this.f26548F;
        c2023g2.f26613G.sendMessageDelayed(Message.obtain(c2023g2.f26613G, 15, p10), 5000L);
        C2023g c2023g3 = this.f26548F;
        c2023g3.f26613G.sendMessageDelayed(Message.obtain(c2023g3.f26613G, 16, p10), 120000L);
        com.google.android.gms.common.a aVar = new com.google.android.gms.common.a(2, null);
        if (n(aVar)) {
            return false;
        }
        this.f26548F.f(aVar, this.f26555z);
        return false;
    }

    private final boolean n(com.google.android.gms.common.a aVar) {
        synchronized (C2023g.f26605K) {
            try {
                C2023g c2023g = this.f26548F;
                if (c2023g.f26610D == null || !c2023g.f26611E.contains(this.f26551v)) {
                    return false;
                }
                this.f26548F.f26610D.s(aVar, this.f26555z);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o(boolean z10) {
        C0860j.d(this.f26548F.f26613G);
        if (!this.f26550u.g() || !this.f26554y.isEmpty()) {
            return false;
        }
        if (!this.f26552w.g()) {
            this.f26550u.j("Timing out service connection.");
            return true;
        }
        if (!z10) {
            return false;
        }
        j();
        return false;
    }

    static /* bridge */ /* synthetic */ void z(N n10, P p10) {
        if (n10.f26545C.contains(p10) && !n10.f26544B) {
            if (n10.f26550u.g()) {
                n10.g();
            } else {
                n10.C();
            }
        }
    }

    public final void B() {
        C0860j.d(this.f26548F.f26613G);
        this.f26546D = null;
    }

    public final void C() {
        C0860j.d(this.f26548F.f26613G);
        if (this.f26550u.g() || this.f26550u.k()) {
            return;
        }
        try {
            C2023g c2023g = this.f26548F;
            int iB = c2023g.f26621z.b(c2023g.f26619x, this.f26550u);
            if (iB == 0) {
                C2023g c2023g2 = this.f26548F;
                L7.a.f fVar = this.f26550u;
                S s10 = new S(c2023g2, fVar, this.f26551v);
                if (fVar.s()) {
                    ((zact) C0860j.l(this.f26543A)).H4(s10);
                }
                try {
                    this.f26550u.m(s10);
                    return;
                } catch (SecurityException e10) {
                    F(new com.google.android.gms.common.a(10), e10);
                    return;
                }
            }
            com.google.android.gms.common.a aVar = new com.google.android.gms.common.a(iB, null);
            Log.w("GoogleApiManager", "The service for " + this.f26550u.getClass().getName() + " is not available: " + aVar.toString());
            F(aVar, null);
        } catch (IllegalStateException e11) {
            F(new com.google.android.gms.common.a(10), e11);
        }
    }

    public final void D(v0 v0Var) {
        C0860j.d(this.f26548F.f26613G);
        if (this.f26550u.g()) {
            if (m(v0Var)) {
                j();
                return;
            } else {
                this.f26549q.add(v0Var);
                return;
            }
        }
        this.f26549q.add(v0Var);
        com.google.android.gms.common.a aVar = this.f26546D;
        if (aVar == null || !aVar.s()) {
            C();
        } else {
            F(this.f26546D, null);
        }
    }

    final void E() {
        this.f26547E++;
    }

    public final void F(com.google.android.gms.common.a aVar, Exception exc) {
        C0860j.d(this.f26548F.f26613G);
        zact zactVar = this.f26543A;
        if (zactVar != null) {
            zactVar.I4();
        }
        B();
        this.f26548F.f26621z.c();
        d(aVar);
        if ((this.f26550u instanceof com.google.android.gms.common.internal.service.f) && aVar.i() != 24) {
            this.f26548F.f26616u = true;
            C2023g c2023g = this.f26548F;
            c2023g.f26613G.sendMessageDelayed(c2023g.f26613G.obtainMessage(19), 300000L);
        }
        if (aVar.i() == 4) {
            e(C2023g.f26604J);
            return;
        }
        if (this.f26549q.isEmpty()) {
            this.f26546D = aVar;
            return;
        }
        if (exc != null) {
            C0860j.d(this.f26548F.f26613G);
            f(null, exc, false);
            return;
        }
        if (!this.f26548F.f26614H) {
            e(C2023g.g(this.f26551v, aVar));
            return;
        }
        f(C2023g.g(this.f26551v, aVar), null, true);
        if (this.f26549q.isEmpty() || n(aVar) || this.f26548F.f(aVar, this.f26555z)) {
            return;
        }
        if (aVar.i() == 18) {
            this.f26544B = true;
        }
        if (!this.f26544B) {
            e(C2023g.g(this.f26551v, aVar));
            return;
        }
        C2023g c2023g2 = this.f26548F;
        c2023g2.f26613G.sendMessageDelayed(Message.obtain(c2023g2.f26613G, 9, this.f26551v), 5000L);
    }

    public final void G(com.google.android.gms.common.a aVar) {
        C0860j.d(this.f26548F.f26613G);
        L7.a.f fVar = this.f26550u;
        fVar.j("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(aVar));
        F(aVar, null);
    }

    public final void H(w0 w0Var) {
        C0860j.d(this.f26548F.f26613G);
        this.f26553x.add(w0Var);
    }

    public final void I() {
        C0860j.d(this.f26548F.f26613G);
        if (this.f26544B) {
            C();
        }
    }

    public final void J() {
        C0860j.d(this.f26548F.f26613G);
        e(C2023g.f26603I);
        this.f26552w.f();
        for (C2028j.a aVar : (C2028j.a[]) this.f26554y.keySet().toArray(new C2028j.a[0])) {
            D(new u0(aVar, new C3023m()));
        }
        d(new com.google.android.gms.common.a(4));
        if (this.f26550u.g()) {
            this.f26550u.n(new M(this));
        }
    }

    public final void K() {
        C0860j.d(this.f26548F.f26613G);
        if (this.f26544B) {
            l();
            C2023g c2023g = this.f26548F;
            e(c2023g.f26620y.g(c2023g.f26619x) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f26550u.j("Timing out connection while resuming.");
        }
    }

    final boolean N() {
        return this.f26550u.g();
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2021f
    public final void Z(int i10) {
        if (Looper.myLooper() == this.f26548F.f26613G.getLooper()) {
            i(i10);
        } else {
            this.f26548F.f26613G.post(new K(this, i10));
        }
    }

    public final boolean a() {
        return this.f26550u.s();
    }

    @ResultIgnorabilityUnspecified
    public final boolean b() {
        return o(true);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2031m
    public final void h0(com.google.android.gms.common.a aVar) {
        F(aVar, null);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2021f
    public final void o0(Bundle bundle) {
        if (Looper.myLooper() == this.f26548F.f26613G.getLooper()) {
            h();
        } else {
            this.f26548F.f26613G.post(new J(this));
        }
    }

    public final int p() {
        return this.f26555z;
    }

    final int q() {
        return this.f26547E;
    }

    public final com.google.android.gms.common.a r() {
        C0860j.d(this.f26548F.f26613G);
        return this.f26546D;
    }

    public final L7.a.f t() {
        return this.f26550u;
    }

    public final Map v() {
        return this.f26554y;
    }
}
