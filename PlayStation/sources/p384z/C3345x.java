package p384z;

import A.AbstractC0616g0;
import A.AbstractC0633p;
import A.C0635q;
import A.C0647w0;
import A.InterfaceC0645v0;
import D.s;
import L.C0839u;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.e;
import androidx.camera.core.n;
import androidx.camera.core.o;
import androidx.camera.core.p;
import androidx.camera.core.q;
import java.util.List;
import java.util.Objects;
import p340w0.f;
import p354x.C3236g0;
import p354x.InterfaceC3230d0;
import p354x.Y;

/* JADX INFO: renamed from: z.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureNode.java */
/* JADX INFO: loaded from: classes.dex */
class C3345x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    q f50359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    q f50360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    q f50361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private U.a f50362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f50363f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    V f50358a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private J f50364g = null;

    /* JADX INFO: renamed from: z.x$a */
    /* JADX INFO: compiled from: CaptureNode.java */
    class a extends AbstractC0633p {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(int i10) {
            V v10 = C3345x.this.f50358a;
            if (v10 != null) {
                v10.o(i10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i() {
            V v10 = C3345x.this.f50358a;
            if (v10 != null) {
                v10.p();
            }
        }

        @Override // A.AbstractC0633p
        public void d(int i10, final int i11) {
            E.c.e().execute(new Runnable() { // from class: z.v
                @Override // java.lang.Runnable
                public final void run() {
                    this.f50355q.h(i11);
                }
            });
        }

        @Override // A.AbstractC0633p
        public void e(int i10) {
            E.c.e().execute(new Runnable() { // from class: z.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.f50357q.i();
                }
            });
        }
    }

    /* JADX INFO: renamed from: z.x$c */
    /* JADX INFO: compiled from: CaptureNode.java */
    static abstract class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AbstractC0633p f50369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AbstractC0616g0 f50370c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private AbstractC0616g0 f50371d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AbstractC0633p f50368a = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private AbstractC0616g0 f50372e = null;

        /* JADX INFO: renamed from: z.x$c$a */
        /* JADX INFO: compiled from: CaptureNode.java */
        class a extends AbstractC0633p {
            a() {
            }
        }

        c() {
        }

        static c o(Size size, int i10, List<Integer> list, boolean z10, InterfaceC3230d0 interfaceC3230d0, Size size2, int i11) {
            return new C3324b(size, i10, list, z10, interfaceC3230d0, size2, i11, new C0839u(), new C0839u());
        }

        AbstractC0633p a() {
            return this.f50368a;
        }

        abstract C0839u<b0.a> b();

        abstract InterfaceC3230d0 c();

        abstract int d();

        abstract List<Integer> e();

        abstract int f();

        abstract Size g();

        AbstractC0616g0 h() {
            return this.f50372e;
        }

        abstract C0839u<V> i();

        AbstractC0633p j() {
            return this.f50369b;
        }

        AbstractC0616g0 k() {
            return this.f50371d;
        }

        abstract Size l();

        AbstractC0616g0 m() {
            AbstractC0616g0 abstractC0616g0 = this.f50370c;
            Objects.requireNonNull(abstractC0616g0);
            return abstractC0616g0;
        }

        abstract boolean n();

        void p(AbstractC0633p abstractC0633p) {
            this.f50368a = abstractC0633p;
        }

        void q(Surface surface, Size size, int i10) {
            this.f50372e = new C0647w0(surface, size, i10);
        }

        void r(AbstractC0633p abstractC0633p) {
            this.f50369b = abstractC0633p;
        }

        void s(Surface surface) {
            f.j(this.f50371d == null, "The secondary surface is already set.");
            this.f50371d = new C0647w0(surface, l(), d());
        }

        void t(Surface surface) {
            f.j(this.f50370c == null, "The surface is already set.");
            this.f50370c = new C0647w0(surface, l(), d());
        }
    }

    C3345x() {
    }

    private static InterfaceC0645v0 h(InterfaceC3230d0 interfaceC3230d0, int i10, int i11, int i12) {
        return interfaceC3230d0 != null ? interfaceC3230d0.a(i10, i11, i12, 4, 0L) : o.a(i10, i11, i12, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(q qVar) {
        if (qVar != null) {
            qVar.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(q qVar) {
        if (qVar != null) {
            qVar.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(InterfaceC0645v0 interfaceC0645v0) {
        try {
            n nVarB = interfaceC0645v0.b();
            if (nVarB != null) {
                q(nVarB);
            } else {
                V v10 = this.f50358a;
                if (v10 != null) {
                    v(b0.a.c(v10.e(), new Y(2, "Failed to acquire latest image", null)));
                }
            }
        } catch (IllegalStateException e10) {
            V v11 = this.f50358a;
            if (v11 != null) {
                v(b0.a.c(v11.e(), new Y(2, "Failed to acquire latest image", e10)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(V v10) {
        r(v10);
        this.f50364g.i(v10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(InterfaceC0645v0 interfaceC0645v0) {
        try {
            n nVarB = interfaceC0645v0.b();
            if (nVarB != null) {
                s(nVarB);
            }
        } catch (IllegalStateException e10) {
            C3236g0.d("CaptureNode", "Failed to acquire latest image of postview", e10);
        }
    }

    private void p(n nVar) {
        V v10;
        V v11;
        s.b();
        U.a aVar = this.f50362e;
        Objects.requireNonNull(aVar);
        aVar.a().accept(U.b.c(this.f50358a, nVar));
        V v12 = this.f50358a;
        c cVar = this.f50363f;
        boolean z10 = cVar != null && cVar.e().size() > 1;
        if (z10 && (v11 = this.f50358a) != null) {
            v11.k().z(nVar.f(), true);
        }
        if (!z10 || ((v10 = this.f50358a) != null && v10.k().s())) {
            this.f50358a = null;
        }
        v12.s();
    }

    private void s(n nVar) {
        if (this.f50358a == null) {
            C3236g0.l("CaptureNode", "Postview image is closed due to request completed or aborted");
            nVar.close();
        } else {
            U.a aVar = this.f50362e;
            Objects.requireNonNull(aVar);
            aVar.d().accept(U.b.c(this.f50358a, nVar));
        }
    }

    private void u(c cVar, final q qVar, final q qVar2, final q qVar3) {
        cVar.m().d();
        cVar.m().k().d(new Runnable() { // from class: z.r
            @Override // java.lang.Runnable
            public final void run() {
                qVar.m();
            }
        }, E.c.e());
        if (cVar.h() != null) {
            cVar.h().d();
            cVar.h().k().d(new Runnable() { // from class: z.s
                @Override // java.lang.Runnable
                public final void run() {
                    C3345x.k(qVar3);
                }
            }, E.c.e());
        }
        if (cVar.e().size() <= 1 || cVar.k() == null) {
            return;
        }
        cVar.k().d();
        cVar.k().k().d(new Runnable() { // from class: z.t
            @Override // java.lang.Runnable
            public final void run() {
                C3345x.l(qVar2);
            }
        }, E.c.e());
    }

    private void w(InterfaceC0645v0 interfaceC0645v0) {
        interfaceC0645v0.f(new InterfaceC0645v0.a() { // from class: z.u
            @Override // A.InterfaceC0645v0.a
            public final void a(InterfaceC0645v0 interfaceC0645v1) {
                this.f50354a.m(interfaceC0645v1);
            }
        }, E.c.e());
    }

    public int i() {
        s.b();
        f.j(this.f50359b != null, "The ImageReader is not initialized.");
        return this.f50359b.j();
    }

    void q(n nVar) {
        s.b();
        if (this.f50358a == null) {
            C3236g0.l("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + nVar);
            nVar.close();
            return;
        }
        if (((Integer) nVar.l().c().d(this.f50358a.j())) != null) {
            p(nVar);
        } else {
            C3236g0.l("CaptureNode", "Discarding ImageProxy which was acquired for aborted request");
            nVar.close();
        }
    }

    void r(V v10) {
        s.b();
        f.j(v10.i().size() == 1, "only one capture stage is supported.");
        f.j(i() > 0, "Too many acquire images. Close image to be able to process next.");
        this.f50358a = v10;
        F.n.j(v10.a(), new b(v10), E.c.b());
    }

    public void t() {
        s.b();
        c cVar = this.f50363f;
        Objects.requireNonNull(cVar);
        q qVar = this.f50359b;
        Objects.requireNonNull(qVar);
        u(cVar, qVar, this.f50360c, this.f50361d);
    }

    void v(b0.a aVar) {
        s.b();
        V v10 = this.f50358a;
        if (v10 == null || v10.e() != aVar.b()) {
            return;
        }
        this.f50358a.n(aVar.a());
    }

    public void x(e.a aVar) {
        s.b();
        f.j(this.f50359b != null, "The ImageReader is not initialized.");
        this.f50359b.n(aVar);
    }

    public U.a y(c cVar) {
        InterfaceC0645v0 interfaceC0645v0;
        p340w0.a<V> aVar;
        p pVar;
        InterfaceC0645v0 interfaceC0645v1;
        f.j(this.f50363f == null && this.f50359b == null, "CaptureNode does not support recreation yet.");
        this.f50363f = cVar;
        Size sizeL = cVar.l();
        int iD = cVar.d();
        boolean zN = cVar.n();
        AbstractC0633p aVar2 = new a();
        boolean z10 = cVar.e().size() > 1;
        AbstractC0633p abstractC0633pB = null;
        if (zN || cVar.c() != null) {
            J j10 = new J(h(cVar.c(), sizeL.getWidth(), sizeL.getHeight(), iD));
            this.f50364g = j10;
            interfaceC0645v0 = j10;
            aVar = new p340w0.a() { // from class: z.o
                @Override // p340w0.a
                public final void accept(Object obj) {
                    this.f50348a.n((V) obj);
                }
            };
            pVar = null;
        } else {
            if (z10) {
                p pVar2 = new p(sizeL.getWidth(), sizeL.getHeight(), 256, 4);
                AbstractC0633p abstractC0633pB2 = C0635q.b(aVar2, pVar2.n());
                pVar = new p(sizeL.getWidth(), sizeL.getHeight(), 32, 4);
                AbstractC0633p[] abstractC0633pArr = {aVar2, pVar.n()};
                aVar2 = abstractC0633pB2;
                abstractC0633pB = C0635q.b(abstractC0633pArr);
                interfaceC0645v1 = pVar2;
            } else {
                p pVar3 = new p(sizeL.getWidth(), sizeL.getHeight(), iD, 4);
                aVar2 = C0635q.b(aVar2, pVar3.n());
                interfaceC0645v1 = pVar3;
                pVar = null;
            }
            aVar = new p340w0.a() { // from class: z.n
                @Override // p340w0.a
                public final void accept(Object obj) {
                    this.f50347a.r((V) obj);
                }
            };
            interfaceC0645v0 = interfaceC0645v1;
        }
        cVar.p(aVar2);
        if (z10 && abstractC0633pB != null) {
            cVar.r(abstractC0633pB);
        }
        Surface surfaceA = interfaceC0645v0.a();
        Objects.requireNonNull(surfaceA);
        cVar.t(surfaceA);
        this.f50359b = new q(interfaceC0645v0);
        w(interfaceC0645v0);
        if (cVar.g() != null) {
            InterfaceC0645v0 interfaceC0645v0H = h(cVar.c(), cVar.g().getWidth(), cVar.g().getHeight(), cVar.f());
            interfaceC0645v0H.f(new InterfaceC0645v0.a() { // from class: z.p
                @Override // A.InterfaceC0645v0.a
                public final void a(InterfaceC0645v0 interfaceC0645v2) {
                    this.f50349a.o(interfaceC0645v2);
                }
            }, E.c.e());
            this.f50361d = new q(interfaceC0645v0H);
            cVar.q(interfaceC0645v0H.a(), cVar.g(), cVar.f());
        }
        if (z10 && pVar != null) {
            cVar.s(pVar.a());
            this.f50360c = new q(pVar);
            w(pVar);
        }
        cVar.i().a(aVar);
        cVar.b().a(new p340w0.a() { // from class: z.q
            @Override // p340w0.a
            public final void accept(Object obj) {
                this.f50350a.v((b0.a) obj);
            }
        });
        U.a aVarE = U.a.e(cVar.d(), cVar.e());
        this.f50362e = aVarE;
        return aVarE;
    }

    /* JADX INFO: renamed from: z.x$b */
    /* JADX INFO: compiled from: CaptureNode.java */
    class b implements F.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ V f50366a;

        b(V v10) {
            this.f50366a = v10;
        }

        @Override // F.c
        public void a(Throwable th) {
            s.b();
            if (this.f50366a == C3345x.this.f50358a) {
                C3236g0.l("CaptureNode", "request aborted, id=" + C3345x.this.f50358a.e());
                if (C3345x.this.f50364g != null) {
                    C3345x.this.f50364g.j();
                }
                C3345x.this.f50358a = null;
            }
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }
}
