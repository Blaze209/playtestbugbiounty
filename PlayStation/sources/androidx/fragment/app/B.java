package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.C1445o;
import androidx.p018lifecycle.I;
import androidx.p018lifecycle.InterfaceC1438h;
import androidx.p018lifecycle.Q;
import androidx.p018lifecycle.S;
import androidx.p018lifecycle.T;

/* JADX INFO: compiled from: FragmentViewLifecycleOwner.java */
/* JADX INFO: loaded from: classes.dex */
class B implements InterfaceC1438h, p342w2.f, T {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i f16747q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final S f16748u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f16749v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private C1445o f16750w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p342w2.e f16751x = null;

    B(i iVar, S s10, Runnable runnable) {
        this.f16747q = iVar;
        this.f16748u = s10;
        this.f16749v = runnable;
    }

    @Override // p342w2.f
    public p342w2.d A() {
        b();
        return this.f16751x.getSavedStateRegistry();
    }

    void a(AbstractC1440j.a aVar) {
        this.f16750w.h(aVar);
    }

    void b() {
        if (this.f16750w == null) {
            this.f16750w = new C1445o(this);
            p342w2.e eVarA = p342w2.e.a(this);
            this.f16751x = eVarA;
            eVarA.c();
            this.f16749v.run();
        }
    }

    boolean c() {
        return this.f16750w != null;
    }

    void d(Bundle bundle) {
        this.f16751x.d(bundle);
    }

    void e(Bundle bundle) {
        this.f16751x.e(bundle);
    }

    void f(AbstractC1440j.b bVar) {
        this.f16750w.m(bVar);
    }

    @Override // androidx.p018lifecycle.InterfaceC1438h
    public U0.a k() {
        Application application;
        Context applicationContext = this.f16747q.P1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        U0.b bVar = new U0.b();
        if (application != null) {
            bVar.c(Q.a.f17177h, application);
        }
        bVar.c(I.f17148a, this.f16747q);
        bVar.c(I.f17149b, this);
        if (this.f16747q.D() != null) {
            bVar.c(I.f17150c, this.f16747q.D());
        }
        return bVar;
    }

    @Override // androidx.p018lifecycle.T
    public S o() {
        b();
        return this.f16748u;
    }

    @Override // androidx.p018lifecycle.InterfaceC1444n
    public AbstractC1440j p() {
        b();
        return this.f16750w;
    }
}
