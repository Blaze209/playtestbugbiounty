package p356x1;

import Z0.Y;
import android.os.Handler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import p037c1.C1774a;
import p037c1.S;
import p085f1.H;
import p221o1.t;

/* JADX INFO: renamed from: x1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompositeMediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3268h<T> extends AbstractC3261a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final HashMap<T, b<T>> f49086A = new HashMap<>();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Handler f49087B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private H f49088C;

    /* JADX INFO: renamed from: x1.h$a */
    /* JADX INFO: compiled from: CompositeMediaSource.java */
    private final class a implements K, t {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final T f49089q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private K.a f49090u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private t.a f49091v;

        public a(T t10) {
            this.f49090u = AbstractC3268h.this.y(null);
            this.f49091v = AbstractC3268h.this.w(null);
            this.f49089q = t10;
        }

        private boolean a(int i10, D.b bVar) {
            D.b bVarH;
            if (bVar != null) {
                bVarH = AbstractC3268h.this.H(this.f49089q, bVar);
                if (bVarH == null) {
                    return false;
                }
            } else {
                bVarH = null;
            }
            int iJ = AbstractC3268h.this.J(this.f49089q, i10);
            K.a aVar = this.f49090u;
            if (aVar.f48826a != iJ || !S.f(aVar.f48827b, bVarH)) {
                this.f49090u = AbstractC3268h.this.x(iJ, bVarH);
            }
            t.a aVar2 = this.f49091v;
            if (aVar2.f41633a == iJ && S.f(aVar2.f41634b, bVarH)) {
                return true;
            }
            this.f49091v = AbstractC3268h.this.v(iJ, bVarH);
            return true;
        }

        private B g(B b10, D.b bVar) {
            long jI = AbstractC3268h.this.I(this.f49089q, b10.f48793f, bVar);
            long jI2 = AbstractC3268h.this.I(this.f49089q, b10.f48794g, bVar);
            return (jI == b10.f48793f && jI2 == b10.f48794g) ? b10 : new B(b10.f48788a, b10.f48789b, b10.f48790c, b10.f48791d, b10.f48792e, jI, jI2);
        }

        @Override // p356x1.K
        public void I(int i10, D.b bVar, B b10) {
            if (a(i10, bVar)) {
                this.f49090u.D(g(b10, bVar));
            }
        }

        @Override // p356x1.K
        public void R(int i10, D.b bVar, C3284y c3284y, B b10, IOException iOException, boolean z10) {
            if (a(i10, bVar)) {
                this.f49090u.x(c3284y, g(b10, bVar), iOException, z10);
            }
        }

        @Override // p356x1.K
        public void W(int i10, D.b bVar, C3284y c3284y, B b10) {
            if (a(i10, bVar)) {
                this.f49090u.A(c3284y, g(b10, bVar));
            }
        }

        @Override // p356x1.K
        public void X(int i10, D.b bVar, C3284y c3284y, B b10) {
            if (a(i10, bVar)) {
                this.f49090u.u(c3284y, g(b10, bVar));
            }
        }

        @Override // p221o1.t
        public void a0(int i10, D.b bVar) {
            if (a(i10, bVar)) {
                this.f49091v.i();
            }
        }

        @Override // p221o1.t
        public void d0(int i10, D.b bVar, int i11) {
            if (a(i10, bVar)) {
                this.f49091v.k(i11);
            }
        }

        @Override // p221o1.t
        public void i0(int i10, D.b bVar) {
            if (a(i10, bVar)) {
                this.f49091v.h();
            }
        }

        @Override // p221o1.t
        public void k0(int i10, D.b bVar, Exception exc) {
            if (a(i10, bVar)) {
                this.f49091v.l(exc);
            }
        }

        @Override // p221o1.t
        public void o0(int i10, D.b bVar) {
            if (a(i10, bVar)) {
                this.f49091v.j();
            }
        }

        @Override // p356x1.K
        public void r0(int i10, D.b bVar, C3284y c3284y, B b10) {
            if (a(i10, bVar)) {
                this.f49090u.r(c3284y, g(b10, bVar));
            }
        }

        @Override // p356x1.K
        public void s(int i10, D.b bVar, B b10) {
            if (a(i10, bVar)) {
                this.f49090u.i(g(b10, bVar));
            }
        }

        @Override // p221o1.t
        public void s0(int i10, D.b bVar) {
            if (a(i10, bVar)) {
                this.f49091v.m();
            }
        }
    }

    /* JADX INFO: renamed from: x1.h$b */
    /* JADX INFO: compiled from: CompositeMediaSource.java */
    private static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D f49093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final D.c f49094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AbstractC3268h<T>.a f49095c;

        public b(D d10, D.c cVar, AbstractC3268h<T>.a aVar) {
            this.f49093a = d10;
            this.f49094b = cVar;
            this.f49095c = aVar;
        }
    }

    protected AbstractC3268h() {
    }

    @Override // p356x1.AbstractC3261a
    protected void A() {
        for (b<T> bVar : this.f49086A.values()) {
            bVar.f49093a.s(bVar.f49094b);
        }
    }

    @Override // p356x1.AbstractC3261a
    protected void D(H h10) {
        this.f49088C = h10;
        this.f49087B = S.D();
    }

    @Override // p356x1.AbstractC3261a
    protected void F() {
        for (b<T> bVar : this.f49086A.values()) {
            bVar.f49093a.g(bVar.f49094b);
            bVar.f49093a.t(bVar.f49095c);
            bVar.f49093a.h(bVar.f49095c);
        }
        this.f49086A.clear();
    }

    protected abstract D.b H(T t10, D.b bVar);

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public abstract void K(T t10, D d10, Y y10);

    protected final void M(final T t10, D d10) {
        C1774a.a(!this.f49086A.containsKey(t10));
        D.c cVar = new D.c() { // from class: x1.g
            @Override // x1.D.c
            public final void a(D d11, Y y10) {
                this.f49070a.K(t10, d11, y10);
            }
        };
        a aVar = new a(t10);
        this.f49086A.put(t10, new b<>(d10, cVar, aVar));
        d10.d((Handler) C1774a.f(this.f49087B), aVar);
        d10.i((Handler) C1774a.f(this.f49087B), aVar);
        d10.r(cVar, this.f49088C, B());
        if (C()) {
            return;
        }
        d10.a(cVar);
    }

    @Override // p356x1.D
    public void m() {
        Iterator<b<T>> it = this.f49086A.values().iterator();
        while (it.hasNext()) {
            it.next().f49093a.m();
        }
    }

    @Override // p356x1.AbstractC3261a
    protected void z() {
        for (b<T> bVar : this.f49086A.values()) {
            bVar.f49093a.a(bVar.f49094b);
        }
    }

    protected int J(T t10, int i10) {
        return i10;
    }

    protected long I(T t10, long j10, D.b bVar) {
        return j10;
    }
}
