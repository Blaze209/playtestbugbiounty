package p161k1;

import S8.j;
import Z0.A;
import Z0.C1259c;
import Z0.C1270n;
import Z0.C1276u;
import Z0.G;
import Z0.H;
import Z0.L;
import Z0.M;
import Z0.N;
import Z0.Y;
import Z0.d0;
import Z0.h0;
import Z0.l0;
import Z0.r;
import android.util.SparseArray;
import java.io.IOException;
import java.util.List;
import p021b1.d;
import p037c1.C1774a;
import p146j1.b;
import p146j1.c;
import p176l1.InterfaceC2950y;
import p356x1.B;
import p356x1.C3284y;
import p356x1.D;

/* JADX INFO: renamed from: k1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnalyticsListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2858b {

    /* JADX INFO: renamed from: k1.b$a */
    /* JADX INFO: compiled from: AnalyticsListener.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f37847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Y f37848b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f37849c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final D.b f37850d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f37851e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Y f37852f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f37853g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final D.b f37854h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f37855i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f37856j;

        public a(long j10, Y y10, int i10, D.b bVar, long j11, Y y11, int i11, D.b bVar2, long j12, long j13) {
            this.f37847a = j10;
            this.f37848b = y10;
            this.f37849c = i10;
            this.f37850d = bVar;
            this.f37851e = j11;
            this.f37852f = y11;
            this.f37853g = i11;
            this.f37854h = bVar2;
            this.f37855i = j12;
            this.f37856j = j13;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f37847a == aVar.f37847a && this.f37849c == aVar.f37849c && this.f37851e == aVar.f37851e && this.f37853g == aVar.f37853g && this.f37855i == aVar.f37855i && this.f37856j == aVar.f37856j && j.a(this.f37848b, aVar.f37848b) && j.a(this.f37850d, aVar.f37850d) && j.a(this.f37852f, aVar.f37852f) && j.a(this.f37854h, aVar.f37854h);
        }

        public int hashCode() {
            return j.b(Long.valueOf(this.f37847a), this.f37848b, Integer.valueOf(this.f37849c), this.f37850d, Long.valueOf(this.f37851e), this.f37852f, Integer.valueOf(this.f37853g), this.f37854h, Long.valueOf(this.f37855i), Long.valueOf(this.f37856j));
        }
    }

    /* JADX INFO: renamed from: k1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnalyticsListener.java */
    public static final class C0426b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f37857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<a> f37858b;

        public C0426b(r rVar, SparseArray<a> sparseArray) {
            this.f37857a = rVar;
            SparseArray<a> sparseArray2 = new SparseArray<>(rVar.d());
            for (int i10 = 0; i10 < rVar.d(); i10++) {
                int iC = rVar.c(i10);
                sparseArray2.append(iC, (a) C1774a.f(sparseArray.get(iC)));
            }
            this.f37858b = sparseArray2;
        }

        public boolean a(int i10) {
            return this.f37857a.a(i10);
        }

        public int b(int i10) {
            return this.f37857a.c(i10);
        }

        public a c(int i10) {
            return (a) C1774a.f(this.f37858b.get(i10));
        }

        public int d() {
            return this.f37857a.d();
        }
    }

    default void Q(a aVar) {
    }

    @Deprecated
    default void X(a aVar) {
    }

    default void h(a aVar) {
    }

    @Deprecated
    default void h0(a aVar) {
    }

    default void m(a aVar) {
    }

    default void n(a aVar) {
    }

    default void u0(a aVar) {
    }

    default void B(a aVar, InterfaceC2950y.a aVar2) {
    }

    default void D(a aVar, Exception exc) {
    }

    default void E(a aVar, N.b bVar) {
    }

    default void F(a aVar, d0 d0Var) {
    }

    default void I(a aVar, B b10) {
    }

    default void K(a aVar, B b10) {
    }

    default void L(a aVar, Exception exc) {
    }

    default void N(a aVar, b bVar) {
    }

    default void P(a aVar, G g10) {
    }

    default void R(a aVar, b bVar) {
    }

    default void S(a aVar, String str) {
    }

    default void V(a aVar, b bVar) {
    }

    default void W(a aVar, InterfaceC2950y.a aVar2) {
    }

    default void Y(a aVar, boolean z10) {
    }

    default void Z(a aVar, int i10) {
    }

    default void a0(a aVar, H h10) {
    }

    default void b0(a aVar, G g10) {
    }

    default void c(a aVar, L l10) {
    }

    default void d0(a aVar, L l10) {
    }

    default void e(a aVar, long j10) {
    }

    default void e0(a aVar, String str) {
    }

    default void f(a aVar, M m10) {
    }

    default void g(a aVar, int i10) {
    }

    default void i(a aVar, long j10) {
    }

    default void i0(N n10, C0426b c0426b) {
    }

    default void j(a aVar, Exception exc) {
    }

    default void k(a aVar, C1270n c1270n) {
    }

    default void l(a aVar, int i10) {
    }

    default void l0(a aVar, float f10) {
    }

    default void n0(a aVar, int i10) {
    }

    default void o0(a aVar, Exception exc) {
    }

    @Deprecated
    default void p(a aVar, int i10) {
    }

    default void p0(a aVar, long j10) {
    }

    default void q0(a aVar, C1259c c1259c) {
    }

    default void r(a aVar, long j10) {
    }

    default void r0(a aVar, l0 l0Var) {
    }

    @Deprecated
    default void s(a aVar, boolean z10) {
    }

    default void t(a aVar, boolean z10) {
    }

    default void t0(a aVar, b bVar) {
    }

    default void v(a aVar, d dVar) {
    }

    @Deprecated
    default void w(a aVar, List<p021b1.a> list) {
    }

    default void w0(a aVar, int i10) {
    }

    default void x0(a aVar, boolean z10) {
    }

    default void y(a aVar, boolean z10) {
    }

    default void z(a aVar, h0 h0Var) {
    }

    default void C(a aVar, Object obj, long j10) {
    }

    default void H(a aVar, C3284y c3284y, B b10) {
    }

    @Deprecated
    default void M(a aVar, String str, long j10) {
    }

    default void T(a aVar, C3284y c3284y, B b10) {
    }

    default void U(a aVar, int i10, int i11) {
    }

    default void b(a aVar, long j10, int i10) {
    }

    default void c0(a aVar, A a10, int i10) {
    }

    default void d(a aVar, C1276u c1276u, c cVar) {
    }

    @Deprecated
    default void m0(a aVar, String str, long j10) {
    }

    default void q(a aVar, int i10, boolean z10) {
    }

    @Deprecated
    default void s0(a aVar, boolean z10, int i10) {
    }

    default void u(a aVar, C1276u c1276u, c cVar) {
    }

    default void v0(a aVar, boolean z10, int i10) {
    }

    default void x(a aVar, C3284y c3284y, B b10) {
    }

    default void z0(a aVar, int i10, long j10) {
    }

    default void A(a aVar, String str, long j10, long j11) {
    }

    default void G(a aVar, String str, long j10, long j11) {
    }

    default void O(a aVar, N.e eVar, N.e eVar2, int i10) {
    }

    default void a(a aVar, int i10, long j10, long j11) {
    }

    default void j0(a aVar, int i10, long j10, long j11) {
    }

    @Deprecated
    default void k0(a aVar, int i10, int i11, int i12, float f10) {
    }

    default void o(a aVar, C3284y c3284y, B b10, IOException iOException, boolean z10) {
    }
}
