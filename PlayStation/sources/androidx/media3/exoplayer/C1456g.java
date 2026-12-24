package androidx.media3.exoplayer;

import p037c1.C1774a;
import p037c1.InterfaceC1778e;

/* JADX INFO: renamed from: androidx.media3.exoplayer.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultMediaClock.java */
/* JADX INFO: loaded from: classes.dex */
final class C1456g implements p146j1.t {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p146j1.x f17797q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final a f17798u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private u0 f17799v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p146j1.t f17800w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f17801x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f17802y;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.g$a */
    /* JADX INFO: compiled from: DefaultMediaClock.java */
    public interface a {
        void r(Z0.M m10);
    }

    public C1456g(a aVar, InterfaceC1778e interfaceC1778e) {
        this.f17798u = aVar;
        this.f17797q = new p146j1.x(interfaceC1778e);
    }

    private boolean d(boolean z10) {
        u0 u0Var = this.f17799v;
        return u0Var == null || u0Var.f() || (z10 && this.f17799v.getState() != 2) || (!this.f17799v.g() && (z10 || this.f17799v.h()));
    }

    private void h(boolean z10) {
        if (d(z10)) {
            this.f17801x = true;
            if (this.f17802y) {
                this.f17797q.b();
                return;
            }
            return;
        }
        p146j1.t tVar = (p146j1.t) C1774a.f(this.f17800w);
        long jX = tVar.x();
        if (this.f17801x) {
            if (jX < this.f17797q.x()) {
                this.f17797q.c();
                return;
            } else {
                this.f17801x = false;
                if (this.f17802y) {
                    this.f17797q.b();
                }
            }
        }
        this.f17797q.a(jX);
        Z0.M m10 = tVar.m();
        if (m10.equals(this.f17797q.m())) {
            return;
        }
        this.f17797q.i(m10);
        this.f17798u.r(m10);
    }

    @Override // p146j1.t
    public boolean E() {
        return this.f17801x ? this.f17797q.E() : ((p146j1.t) C1774a.f(this.f17800w)).E();
    }

    public void a(u0 u0Var) {
        if (u0Var == this.f17799v) {
            this.f17800w = null;
            this.f17799v = null;
            this.f17801x = true;
        }
    }

    public void b(u0 u0Var) throws C1457h {
        p146j1.t tVar;
        p146j1.t tVarO = u0Var.O();
        if (tVarO == null || tVarO == (tVar = this.f17800w)) {
            return;
        }
        if (tVar != null) {
            throw C1457h.m(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f17800w = tVarO;
        this.f17799v = u0Var;
        tVarO.i(this.f17797q.m());
    }

    public void c(long j10) {
        this.f17797q.a(j10);
    }

    public void e() {
        this.f17802y = true;
        this.f17797q.b();
    }

    public void f() {
        this.f17802y = false;
        this.f17797q.c();
    }

    public long g(boolean z10) {
        h(z10);
        return x();
    }

    @Override // p146j1.t
    public void i(Z0.M m10) {
        p146j1.t tVar = this.f17800w;
        if (tVar != null) {
            tVar.i(m10);
            m10 = this.f17800w.m();
        }
        this.f17797q.i(m10);
    }

    @Override // p146j1.t
    public Z0.M m() {
        p146j1.t tVar = this.f17800w;
        return tVar != null ? tVar.m() : this.f17797q.m();
    }

    @Override // p146j1.t
    public long x() {
        return this.f17801x ? this.f17797q.x() : ((p146j1.t) C1774a.f(this.f17800w)).x();
    }
}
