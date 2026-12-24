package A;

import android.graphics.Rect;
import java.util.Collections;
import java.util.List;
import p354x.InterfaceC3241j;
import p384z.InterfaceC3334l;

/* JADX INFO: compiled from: CameraControlInternal.java */
/* JADX INFO: loaded from: classes.dex */
public interface F extends InterfaceC3241j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F f25a = new b();

    /* JADX INFO: compiled from: CameraControlInternal.java */
    class a implements InterfaceC3334l {
        a() {
        }

        @Override // p384z.InterfaceC3334l
        public com.google.common.util.concurrent.q<Void> a() {
            return F.n.p(null);
        }

        @Override // p384z.InterfaceC3334l
        public com.google.common.util.concurrent.q<Void> b() {
            return F.n.p(null);
        }
    }

    /* JADX INFO: compiled from: CameraControlInternal.java */
    public static final class c extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private r f27q;

        public c(r rVar) {
            this.f27q = rVar;
        }
    }

    /* JADX INFO: compiled from: CameraControlInternal.java */
    public interface d {
        void a();

        void b(List<X> list);
    }

    void a(Z0.b bVar);

    com.google.common.util.concurrent.q<List<Void>> c(List<X> list, int i10, int i11);

    Rect e();

    void g(int i10);

    void h(Z z10);

    default com.google.common.util.concurrent.q<InterfaceC3334l> k(int i10, int i11) {
        return F.n.p(new a());
    }

    Z l();

    void n();

    /* JADX INFO: compiled from: CameraControlInternal.java */
    class b implements F {
        b() {
        }

        @Override // A.F
        public com.google.common.util.concurrent.q<List<Void>> c(List<X> list, int i10, int i11) {
            return F.n.p(Collections.emptyList());
        }

        @Override // p354x.InterfaceC3241j
        public com.google.common.util.concurrent.q<Void> d(float f10) {
            return F.n.p(null);
        }

        @Override // A.F
        public Rect e() {
            return new Rect();
        }

        @Override // p354x.InterfaceC3241j
        public com.google.common.util.concurrent.q<Void> i(boolean z10) {
            return F.n.p(null);
        }

        @Override // p354x.InterfaceC3241j
        public com.google.common.util.concurrent.q<p354x.G> j(p354x.F f10) {
            return F.n.p(p354x.G.b());
        }

        @Override // A.F
        public Z l() {
            return null;
        }

        @Override // p354x.InterfaceC3241j
        public com.google.common.util.concurrent.q<Integer> m(int i10) {
            return F.n.p(0);
        }

        @Override // A.F
        public void n() {
        }

        @Override // A.F
        public void a(Z0.b bVar) {
        }

        @Override // A.F
        public void g(int i10) {
        }

        @Override // A.F
        public void h(Z z10) {
        }
    }

    default void b() {
    }

    default void o() {
    }

    default void f(x.X.i iVar) {
    }
}
