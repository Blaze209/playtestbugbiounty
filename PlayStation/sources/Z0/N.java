package Z0;

import android.os.Bundle;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Player.java */
/* JADX INFO: loaded from: classes.dex */
public interface N {

    /* JADX INFO: compiled from: Player.java */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f11946b = new a().f();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f11947c = p037c1.S.L0(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f11948a;

        /* JADX INFO: compiled from: Player.java */
        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final int[] f11949b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final r.b f11950a;

            public a a(int i10) {
                this.f11950a.a(i10);
                return this;
            }

            public a b(b bVar) {
                this.f11950a.b(bVar.f11948a);
                return this;
            }

            public a c(int... iArr) {
                this.f11950a.c(iArr);
                return this;
            }

            public a d() {
                this.f11950a.c(f11949b);
                return this;
            }

            public a e(int i10, boolean z10) {
                this.f11950a.d(i10, z10);
                return this;
            }

            public b f() {
                return new b(this.f11950a.e());
            }

            public a() {
                this.f11950a = new r.b();
            }

            private a(b bVar) {
                r.b bVar2 = new r.b();
                this.f11950a = bVar2;
                bVar2.b(bVar.f11948a);
            }
        }

        public static b e(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(f11947c);
            if (integerArrayList == null) {
                return f11946b;
            }
            a aVar = new a();
            for (int i10 = 0; i10 < integerArrayList.size(); i10++) {
                aVar.a(integerArrayList.get(i10).intValue());
            }
            return aVar.f();
        }

        public a b() {
            return new a();
        }

        public boolean c(int i10) {
            return this.f11948a.a(i10);
        }

        public boolean d(int... iArr) {
            return this.f11948a.b(iArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f11948a.equals(((b) obj).f11948a);
            }
            return false;
        }

        public int f(int i10) {
            return this.f11948a.c(i10);
        }

        public int g() {
            return this.f11948a.d();
        }

        public Bundle h() {
            Bundle bundle = new Bundle();
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i10 = 0; i10 < this.f11948a.d(); i10++) {
                arrayList.add(Integer.valueOf(this.f11948a.c(i10)));
            }
            bundle.putIntegerArrayList(f11947c, arrayList);
            return bundle;
        }

        public int hashCode() {
            return this.f11948a.hashCode();
        }

        private b(r rVar) {
            this.f11948a = rVar;
        }
    }

    /* JADX INFO: compiled from: Player.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f11951a;

        public c(r rVar) {
            this.f11951a = rVar;
        }

        public boolean a(int i10) {
            return this.f11951a.a(i10);
        }

        public boolean b(int... iArr) {
            return this.f11951a.b(iArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f11951a.equals(((c) obj).f11951a);
            }
            return false;
        }

        public int hashCode() {
            return this.f11951a.hashCode();
        }
    }

    /* JADX INFO: compiled from: Player.java */
    public static final class e {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final String f11952k = p037c1.S.L0(0);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f11953l = p037c1.S.L0(1);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final String f11954m = p037c1.S.L0(2);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final String f11955n = p037c1.S.L0(3);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String f11956o = p037c1.S.L0(4);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f11957p = p037c1.S.L0(5);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f11958q = p037c1.S.L0(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f11959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public final int f11960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11961c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final A f11962d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f11963e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f11964f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f11965g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f11966h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f11967i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f11968j;

        public e(Object obj, int i10, A a10, Object obj2, int i11, long j10, long j11, int i12, int i13) {
            this.f11959a = obj;
            this.f11960b = i10;
            this.f11961c = i10;
            this.f11962d = a10;
            this.f11963e = obj2;
            this.f11964f = i11;
            this.f11965g = j10;
            this.f11966h = j11;
            this.f11967i = i12;
            this.f11968j = i13;
        }

        public static e c(Bundle bundle) {
            int i10 = bundle.getInt(f11952k, 0);
            Bundle bundle2 = bundle.getBundle(f11953l);
            return new e(null, i10, bundle2 == null ? null : A.b(bundle2), null, bundle.getInt(f11954m, 0), bundle.getLong(f11955n, 0L), bundle.getLong(f11956o, 0L), bundle.getInt(f11957p, -1), bundle.getInt(f11958q, -1));
        }

        public boolean a(e eVar) {
            return this.f11961c == eVar.f11961c && this.f11964f == eVar.f11964f && this.f11965g == eVar.f11965g && this.f11966h == eVar.f11966h && this.f11967i == eVar.f11967i && this.f11968j == eVar.f11968j && S8.j.a(this.f11962d, eVar.f11962d);
        }

        public e b(boolean z10, boolean z11) {
            if (z10 && z11) {
                return this;
            }
            return new e(this.f11959a, z11 ? this.f11961c : 0, z10 ? this.f11962d : null, this.f11963e, z11 ? this.f11964f : 0, z10 ? this.f11965g : 0L, z10 ? this.f11966h : 0L, z10 ? this.f11967i : -1, z10 ? this.f11968j : -1);
        }

        public Bundle d(int i10) {
            Bundle bundle = new Bundle();
            if (i10 < 3 || this.f11961c != 0) {
                bundle.putInt(f11952k, this.f11961c);
            }
            A a10 = this.f11962d;
            if (a10 != null) {
                bundle.putBundle(f11953l, a10.e());
            }
            if (i10 < 3 || this.f11964f != 0) {
                bundle.putInt(f11954m, this.f11964f);
            }
            if (i10 < 3 || this.f11965g != 0) {
                bundle.putLong(f11955n, this.f11965g);
            }
            if (i10 < 3 || this.f11966h != 0) {
                bundle.putLong(f11956o, this.f11966h);
            }
            int i11 = this.f11967i;
            if (i11 != -1) {
                bundle.putInt(f11957p, i11);
            }
            int i12 = this.f11968j;
            if (i12 != -1) {
                bundle.putInt(f11958q, i12);
            }
            return bundle;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return a(eVar) && S8.j.a(this.f11959a, eVar.f11959a) && S8.j.a(this.f11963e, eVar.f11963e);
        }

        public int hashCode() {
            return S8.j.b(this.f11959a, Integer.valueOf(this.f11961c), this.f11962d, this.f11963e, Integer.valueOf(this.f11964f), Long.valueOf(this.f11965g), Long.valueOf(this.f11966h), Integer.valueOf(this.f11967i), Integer.valueOf(this.f11968j));
        }
    }

    int A();

    d0 A0();

    long B();

    long B0();

    long C();

    @Deprecated
    void C0(int i10);

    int D();

    void D0();

    l0 E();

    void E0();

    void F(d dVar);

    void F0();

    void G(G g10);

    G G0();

    void H();

    void H0(int i10, A a10);

    float I();

    long I0();

    void J();

    long J0();

    C1259c K();

    A K0();

    void L(List<A> list, boolean z10);

    C1270n M();

    void M0(TextureView textureView);

    @Deprecated
    void N();

    void N0(SurfaceView surfaceView);

    void O(int i10, int i11);

    boolean P();

    boolean P0();

    void Q(int i10);

    boolean Q0();

    int R();

    void S(int i10, int i11, List<A> list);

    boolean S0(int i10);

    void T(int i10);

    void T0(SurfaceView surfaceView);

    void U(int i10, int i11);

    boolean U0();

    void V(A a10, long j10);

    Looper V0();

    void W();

    void X(List<A> list, int i10, long j10);

    void X0(TextureView textureView);

    void Y(boolean z10);

    void Z(int i10);

    void a();

    long a0();

    int b();

    void b0(A a10, boolean z10);

    boolean b1();

    void c();

    long c0();

    void d(float f10);

    void d0(int i10, List<A> list);

    void e();

    long e0();

    void f(int i10);

    void f0();

    void g0(int i10);

    int h();

    h0 h0();

    void i(M m10);

    boolean i0();

    void j(long j10);

    G j0();

    L k();

    boolean k0();

    boolean l();

    p021b1.d l0();

    M m();

    int m0();

    void n(float f10);

    int n0();

    int o();

    void o0(d0 d0Var);

    void p(Surface surface);

    @Deprecated
    void p0(boolean z10);

    boolean q();

    void q0(int i10, int i11);

    long r();

    void r0(int i10, int i11, int i12);

    long s();

    void s0(d dVar);

    void stop();

    void t(int i10, long j10);

    int t0();

    b u();

    void u0(List<A> list);

    void v(boolean z10, int i10);

    long v0();

    boolean w();

    Y w0();

    void x();

    boolean x0();

    void y(boolean z10);

    @Deprecated
    void y0();

    void z(C1259c c1259c, boolean z10);

    boolean z0();

    /* JADX INFO: compiled from: Player.java */
    public interface d {
        default void g0() {
        }

        default void A(H h10) {
        }

        default void C(int i10) {
        }

        default void D(d0 d0Var) {
        }

        @Deprecated
        default void E(boolean z10) {
        }

        @Deprecated
        default void F(int i10) {
        }

        default void J(C1259c c1259c) {
        }

        default void K(boolean z10) {
        }

        default void L(L l10) {
        }

        default void M(float f10) {
        }

        default void N(G g10) {
        }

        default void O(int i10) {
        }

        default void T(boolean z10) {
        }

        default void U(C1270n c1270n) {
        }

        default void Z(long j10) {
        }

        default void a(l0 l0Var) {
        }

        default void b0(long j10) {
        }

        default void g(p021b1.d dVar) {
        }

        default void h0(h0 h0Var) {
        }

        default void l0(b bVar) {
        }

        default void m0(long j10) {
        }

        default void p(int i10) {
        }

        default void q(boolean z10) {
        }

        default void q0(G g10) {
        }

        default void r(M m10) {
        }

        @Deprecated
        default void u(List<p021b1.a> list) {
        }

        default void u0(L l10) {
        }

        default void w0(boolean z10) {
        }

        default void P(A a10, int i10) {
        }

        default void V(int i10, boolean z10) {
        }

        @Deprecated
        default void Y(boolean z10, int i10) {
        }

        default void e0(N n10, c cVar) {
        }

        default void j0(Y y10, int i10) {
        }

        default void n0(boolean z10, int i10) {
        }

        default void t0(int i10, int i11) {
        }

        default void G(e eVar, e eVar2, int i10) {
        }
    }
}
