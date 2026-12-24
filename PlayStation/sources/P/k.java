package P;

import A.F;
import A.I;
import A.J;
import A.J0;
import D.s;
import java.util.Collection;
import p354x.K0;

/* JADX INFO: compiled from: VirtualCamera.java */
/* JADX INFO: loaded from: classes.dex */
class k implements J {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final J f6865q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final q f6866u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final r f6867v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final K0.b f6868w;

    k(J j10, K0.b bVar, h.a aVar) {
        this.f6865q = j10;
        this.f6868w = bVar;
        this.f6866u = new q(j10.h(), aVar);
        this.f6867v = new r(j10.q());
    }

    @Override // x.K0.b
    public void b(K0 k10) {
        s.b();
        this.f6868w.b(k10);
    }

    @Override // A.J
    public J0<J.a> c() {
        return this.f6865q.c();
    }

    @Override // x.K0.b
    public void f(K0 k10) {
        s.b();
        this.f6868w.f(k10);
    }

    @Override // x.K0.b
    public void g(K0 k10) {
        s.b();
        this.f6868w.g(k10);
    }

    @Override // A.J
    public F h() {
        return this.f6866u;
    }

    @Override // A.J
    public void k(Collection<K0> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // A.J
    public void l(Collection<K0> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // A.J
    public boolean m() {
        return false;
    }

    @Override // x.K0.b
    public void n(K0 k10) {
        s.b();
        this.f6868w.n(k10);
    }

    void p(int i10) {
        this.f6867v.y(i10);
    }

    @Override // A.J
    public I q() {
        return this.f6867v;
    }

    @Override // A.J
    public com.google.common.util.concurrent.q<Void> release() {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }
}
