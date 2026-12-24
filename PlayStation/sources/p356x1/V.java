package p356x1;

import B1.z;
import C1.k;
import C1.l;
import G1.A;
import G1.C0712m;
import G1.I;
import G1.J;
import G1.O;
import G1.r;
import Z0.C1276u;
import Z0.H;
import Z0.InterfaceC1267k;
import Z0.a0;
import android.net.Uri;
import android.os.Handler;
import androidx.media3.exoplayer.X;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p037c1.C;
import p037c1.C1774a;
import p037c1.C1781h;
import p037c1.S;
import p085f1.F;
import p085f1.InterfaceC2176g;
import p085f1.n;
import p085f1.o;
import p146j1.w;
import p221o1.t;
import p221o1.u;

/* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
final class V implements C, r, l.b<b>, l.f, a0.d {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final Map<String, String> f48863h0 = M();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final C1276u f48864i0 = new C1276u.b().a0("icy").o0("application/x-icy").K();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final C1.b f48865A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final String f48866B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final long f48867C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final long f48868D;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final P f48870F;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private C.a f48875K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private T1.b f48876L;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f48879O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f48880P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f48881Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f48882R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private f f48883S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private J f48884T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private long f48885U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f48886V;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f48888X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f48889Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private int f48890Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f48891a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private long f48892b0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f48894d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f48895e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f48896f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f48897g0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Uri f48898q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final InterfaceC2176g f48899u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final u f48900v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final k f48901w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final K.a f48902x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final t.a f48903y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final c f48904z;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final l f48869E = new l("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final C1781h f48871G = new C1781h();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Runnable f48872H = new Runnable() { // from class: x1.S
        @Override // java.lang.Runnable
        public final void run() {
            this.f48859q.V();
        }
    };

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Runnable f48873I = new Runnable() { // from class: x1.T
        @Override // java.lang.Runnable
        public final void run() {
            this.f48860q.S();
        }
    };

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Handler f48874J = S.D();

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private e[] f48878N = new e[0];

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private a0[] f48877M = new a0[0];

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private long f48893c0 = -9223372036854775807L;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f48887W = 1;

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    class a extends A {
        a(J j10) {
            super(j10);
        }

        @Override // G1.A, G1.J
        public long l() {
            return V.this.f48885U;
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    final class b implements l.e, C3283x.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f48907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final F f48908c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final P f48909d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final r f48910e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final C1781h f48911f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private volatile boolean f48913h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f48915j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private O f48917l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f48918m;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final I f48912g = new I();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f48914i = true;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f48906a = C3284y.a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private o f48916k = i(0);

        public b(Uri uri, InterfaceC2176g interfaceC2176g, P p10, r rVar, C1781h c1781h) {
            this.f48907b = uri;
            this.f48908c = new F(interfaceC2176g);
            this.f48909d = p10;
            this.f48910e = rVar;
            this.f48911f = c1781h;
        }

        private o i(long j10) {
            return new o.b().i(this.f48907b).h(j10).f(V.this.f48866B).b(6).e(V.f48863h0).a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(long j10, long j11) {
            this.f48912g.f2722a = j10;
            this.f48915j = j11;
            this.f48914i = true;
            this.f48918m = false;
        }

        @Override // p356x1.C3283x.a
        public void a(C c10) {
            long jMax = !this.f48918m ? this.f48915j : Math.max(V.this.O(true), this.f48915j);
            int iA = c10.a();
            O o10 = (O) C1774a.f(this.f48917l);
            o10.b(c10, iA);
            o10.a(jMax, 1, iA, 0, null);
            this.f48918m = true;
        }

        @Override // C1.l.e
        public void b() {
            int iE = 0;
            while (iE == 0 && !this.f48913h) {
                try {
                    long j10 = this.f48912g.f2722a;
                    o oVarI = i(j10);
                    this.f48916k = oVarI;
                    long jA = this.f48908c.a(oVarI);
                    if (this.f48913h) {
                        if (iE != 1 && this.f48909d.b() != -1) {
                            this.f48912g.f2722a = this.f48909d.b();
                        }
                        n.a(this.f48908c);
                        return;
                    }
                    if (jA != -1) {
                        jA += j10;
                        V.this.a0();
                    }
                    long j11 = jA;
                    V.this.f48876L = T1.b.a(this.f48908c.h());
                    InterfaceC1267k c3283x = this.f48908c;
                    if (V.this.f48876L != null && V.this.f48876L.f8489y != -1) {
                        c3283x = new C3283x(this.f48908c, V.this.f48876L.f8489y, this);
                        O oP = V.this.P();
                        this.f48917l = oP;
                        oP.f(V.f48864i0);
                    }
                    long jB = j10;
                    this.f48909d.a(c3283x, this.f48907b, this.f48908c.h(), j10, j11, this.f48910e);
                    if (V.this.f48876L != null) {
                        this.f48909d.d();
                    }
                    if (this.f48914i) {
                        this.f48909d.c(jB, this.f48915j);
                        this.f48914i = false;
                    }
                    while (true) {
                        long j12 = jB;
                        while (true) {
                            if (iE != 0 || this.f48913h) {
                                break;
                            }
                            try {
                                this.f48911f.a();
                                iE = this.f48909d.e(this.f48912g);
                                jB = this.f48909d.b();
                                if (jB > V.this.f48867C + j12) {
                                    this.f48911f.c();
                                    V.this.f48874J.post(V.this.f48873I);
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                    }
                    if (iE == 1) {
                        iE = 0;
                    } else if (this.f48909d.b() != -1) {
                        this.f48912g.f2722a = this.f48909d.b();
                    }
                    n.a(this.f48908c);
                } catch (Throwable th) {
                    if (iE != 1 && this.f48909d.b() != -1) {
                        this.f48912g.f2722a = this.f48909d.b();
                    }
                    n.a(this.f48908c);
                    throw th;
                }
            }
        }

        @Override // C1.l.e
        public void c() {
            this.f48913h = true;
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    interface c {
        void k(long j10, boolean z10, boolean z11);
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    private final class d implements b0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f48920q;

        public d(int i10) {
            this.f48920q = i10;
        }

        @Override // p356x1.b0
        public void a() throws IOException {
            V.this.Z(this.f48920q);
        }

        @Override // p356x1.b0
        public int e(p146j1.r rVar, p131i1.f fVar, int i10) {
            return V.this.f0(this.f48920q, rVar, fVar, i10);
        }

        @Override // p356x1.b0
        public boolean g() {
            return V.this.R(this.f48920q);
        }

        @Override // p356x1.b0
        public int o(long j10) {
            return V.this.j0(this.f48920q, j10);
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f48922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f48923b;

        public e(int i10, boolean z10) {
            this.f48922a = i10;
            this.f48923b = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return this.f48922a == eVar.f48922a && this.f48923b == eVar.f48923b;
        }

        public int hashCode() {
            return (this.f48922a * 31) + (this.f48923b ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m0 f48924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f48925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean[] f48926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean[] f48927d;

        public f(m0 m0Var, boolean[] zArr) {
            this.f48924a = m0Var;
            this.f48925b = zArr;
            int i10 = m0Var.f49115a;
            this.f48926c = new boolean[i10];
            this.f48927d = new boolean[i10];
        }
    }

    public V(Uri uri, InterfaceC2176g interfaceC2176g, P p10, u uVar, t.a aVar, k kVar, K.a aVar2, c cVar, C1.b bVar, String str, int i10, long j10) {
        this.f48898q = uri;
        this.f48899u = interfaceC2176g;
        this.f48900v = uVar;
        this.f48903y = aVar;
        this.f48901w = kVar;
        this.f48902x = aVar2;
        this.f48904z = cVar;
        this.f48865A = bVar;
        this.f48866B = str;
        this.f48867C = i10;
        this.f48870F = p10;
        this.f48868D = j10;
    }

    private void K() {
        C1774a.h(this.f48880P);
        C1774a.f(this.f48883S);
        C1774a.f(this.f48884T);
    }

    private boolean L(b bVar, int i10) {
        J j10;
        if (this.f48891a0 || !((j10 = this.f48884T) == null || j10.l() == -9223372036854775807L)) {
            this.f48895e0 = i10;
            return true;
        }
        if (this.f48880P && !l0()) {
            this.f48894d0 = true;
            return false;
        }
        this.f48889Y = this.f48880P;
        this.f48892b0 = 0L;
        this.f48895e0 = 0;
        for (a0 a0Var : this.f48877M) {
            a0Var.W();
        }
        bVar.j(0L, 0L);
        return true;
    }

    private static Map<String, String> M() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    private int N() {
        int iH = 0;
        for (a0 a0Var : this.f48877M) {
            iH += a0Var.H();
        }
        return iH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long O(boolean z10) {
        long jMax = Long.MIN_VALUE;
        for (int i10 = 0; i10 < this.f48877M.length; i10++) {
            if (z10 || ((f) C1774a.f(this.f48883S)).f48926c[i10]) {
                jMax = Math.max(jMax, this.f48877M[i10].A());
            }
        }
        return jMax;
    }

    private boolean Q() {
        return this.f48893c0 != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() {
        if (this.f48897g0) {
            return;
        }
        ((C.a) C1774a.f(this.f48875K)).g(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T() {
        this.f48891a0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        if (this.f48897g0 || this.f48880P || !this.f48879O || this.f48884T == null) {
            return;
        }
        for (a0 a0Var : this.f48877M) {
            if (a0Var.G() == null) {
                return;
            }
        }
        this.f48871G.c();
        int length = this.f48877M.length;
        a0[] a0VarArr = new a0[length];
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            C1276u c1276uK = (C1276u) C1774a.f(this.f48877M[i10].G());
            String str = c1276uK.f12337n;
            boolean zO = Z0.I.o(str);
            boolean z10 = zO || Z0.I.s(str);
            zArr[i10] = z10;
            this.f48881Q = z10 | this.f48881Q;
            this.f48882R = this.f48868D != -9223372036854775807L && length == 1 && Z0.I.p(str);
            T1.b bVar = this.f48876L;
            if (bVar != null) {
                if (zO || this.f48878N[i10].f48923b) {
                    H h10 = c1276uK.f12334k;
                    c1276uK = c1276uK.a().h0(h10 == null ? new H(bVar) : h10.a(bVar)).K();
                }
                if (zO && c1276uK.f12330g == -1 && c1276uK.f12331h == -1 && bVar.f8484q != -1) {
                    c1276uK = c1276uK.a().M(bVar.f8484q).K();
                }
            }
            a0VarArr[i10] = new a0(Integer.toString(i10), c1276uK.b(this.f48900v.d(c1276uK)));
        }
        this.f48883S = new f(new m0(a0VarArr), zArr);
        if (this.f48882R && this.f48885U == -9223372036854775807L) {
            this.f48885U = this.f48868D;
            this.f48884T = new a(this.f48884T);
        }
        this.f48904z.k(this.f48885U, this.f48884T.f(), this.f48886V);
        this.f48880P = true;
        ((C.a) C1774a.f(this.f48875K)).i(this);
    }

    private void W(int i10) {
        K();
        f fVar = this.f48883S;
        boolean[] zArr = fVar.f48927d;
        if (zArr[i10]) {
            return;
        }
        C1276u c1276uC = fVar.f48924a.b(i10).c(0);
        this.f48902x.h(Z0.I.k(c1276uC.f12337n), c1276uC, 0, null, this.f48892b0);
        zArr[i10] = true;
    }

    private void X(int i10) {
        K();
        boolean[] zArr = this.f48883S.f48925b;
        if (this.f48894d0 && zArr[i10]) {
            if (this.f48877M[i10].L(false)) {
                return;
            }
            this.f48893c0 = 0L;
            this.f48894d0 = false;
            this.f48889Y = true;
            this.f48892b0 = 0L;
            this.f48895e0 = 0;
            for (a0 a0Var : this.f48877M) {
                a0Var.W();
            }
            ((C.a) C1774a.f(this.f48875K)).g(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        this.f48874J.post(new Runnable() { // from class: x1.Q
            @Override // java.lang.Runnable
            public final void run() {
                this.f48858q.T();
            }
        });
    }

    private O e0(e eVar) {
        int length = this.f48877M.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (eVar.equals(this.f48878N[i10])) {
                return this.f48877M[i10];
            }
        }
        if (this.f48879O) {
            p037c1.r.i("ProgressiveMediaPeriod", "Extractor added new track (id=" + eVar.f48922a + ") after finishing tracks.");
            return new C0712m();
        }
        a0 a0VarK = a0.k(this.f48865A, this.f48900v, this.f48903y);
        a0VarK.e0(this);
        int i11 = length + 1;
        e[] eVarArr = (e[]) Arrays.copyOf(this.f48878N, i11);
        eVarArr[length] = eVar;
        this.f48878N = (e[]) S.m(eVarArr);
        a0[] a0VarArr = (a0[]) Arrays.copyOf(this.f48877M, i11);
        a0VarArr[length] = a0VarK;
        this.f48877M = (a0[]) S.m(a0VarArr);
        return a0VarK;
    }

    private boolean h0(boolean[] zArr, long j10) {
        int length = this.f48877M.length;
        for (int i10 = 0; i10 < length; i10++) {
            a0 a0Var = this.f48877M[i10];
            if (!(this.f48882R ? a0Var.Z(a0Var.y()) : a0Var.a0(j10, false)) && (zArr[i10] || !this.f48881Q)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public void U(J j10) {
        this.f48884T = this.f48876L == null ? j10 : new J.b(-9223372036854775807L);
        this.f48885U = j10.l();
        boolean z10 = !this.f48891a0 && j10.l() == -9223372036854775807L;
        this.f48886V = z10;
        this.f48887W = z10 ? 7 : 1;
        if (this.f48880P) {
            this.f48904z.k(this.f48885U, j10.f(), this.f48886V);
        } else {
            V();
        }
    }

    private void k0() {
        b bVar = new b(this.f48898q, this.f48899u, this.f48870F, this, this.f48871G);
        if (this.f48880P) {
            C1774a.h(Q());
            long j10 = this.f48885U;
            if (j10 != -9223372036854775807L && this.f48893c0 > j10) {
                this.f48896f0 = true;
                this.f48893c0 = -9223372036854775807L;
                return;
            }
            bVar.j(((J) C1774a.f(this.f48884T)).j(this.f48893c0).f2723a.f2729b, this.f48893c0);
            for (a0 a0Var : this.f48877M) {
                a0Var.c0(this.f48893c0);
            }
            this.f48893c0 = -9223372036854775807L;
        }
        this.f48895e0 = N();
        this.f48902x.z(new C3284y(bVar.f48906a, bVar.f48916k, this.f48869E.n(bVar, this, this.f48901w.d(this.f48887W))), 1, -1, null, 0, null, bVar.f48915j, this.f48885U);
    }

    private boolean l0() {
        return this.f48889Y || Q();
    }

    O P() {
        return e0(new e(0, true));
    }

    boolean R(int i10) {
        return !l0() && this.f48877M[i10].L(this.f48896f0);
    }

    void Y() throws IOException {
        this.f48869E.k(this.f48901w.d(this.f48887W));
    }

    void Z(int i10) throws IOException {
        this.f48877M[i10].O();
        Y();
    }

    @Override // x1.a0.d
    public void a(C1276u c1276u) {
        this.f48874J.post(this.f48872H);
    }

    @Override // p356x1.C
    public long b(long j10, w wVar) {
        K();
        if (!this.f48884T.f()) {
            return 0L;
        }
        J.a aVarJ = this.f48884T.j(j10);
        return wVar.a(j10, aVarJ.f2723a.f2728a, aVarJ.f2724b.f2728a);
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public void j(b bVar, long j10, long j11, boolean z10) {
        F f10 = bVar.f48908c;
        C3284y c3284y = new C3284y(bVar.f48906a, bVar.f48916k, f10.p(), f10.q(), j10, j11, f10.o());
        this.f48901w.c(bVar.f48906a);
        this.f48902x.q(c3284y, 1, -1, null, 0, null, bVar.f48915j, this.f48885U);
        if (z10) {
            return;
        }
        for (a0 a0Var : this.f48877M) {
            a0Var.W();
        }
        if (this.f48890Z > 0) {
            ((C.a) C1774a.f(this.f48875K)).g(this);
        }
    }

    @Override // p356x1.C, p356x1.c0
    public boolean c(X x10) {
        if (this.f48896f0 || this.f48869E.i() || this.f48894d0) {
            return false;
        }
        if (this.f48880P && this.f48890Z == 0) {
            return false;
        }
        boolean zE = this.f48871G.e();
        if (this.f48869E.j()) {
            return zE;
        }
        k0();
        return true;
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public void q(b bVar, long j10, long j11) {
        J j12;
        if (this.f48885U == -9223372036854775807L && (j12 = this.f48884T) != null) {
            boolean zF = j12.f();
            long jO = O(true);
            long j13 = jO == Long.MIN_VALUE ? 0L : jO + 10000;
            this.f48885U = j13;
            this.f48904z.k(j13, zF, this.f48886V);
        }
        F f10 = bVar.f48908c;
        C3284y c3284y = new C3284y(bVar.f48906a, bVar.f48916k, f10.p(), f10.q(), j10, j11, f10.o());
        this.f48901w.c(bVar.f48906a);
        this.f48902x.t(c3284y, 1, -1, null, 0, null, bVar.f48915j, this.f48885U);
        this.f48896f0 = true;
        ((C.a) C1774a.f(this.f48875K)).g(this);
    }

    @Override // p356x1.C, p356x1.c0
    public long d() {
        return f();
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public l.c p(b bVar, long j10, long j11, IOException iOException, int i10) {
        l.c cVarH;
        F f10 = bVar.f48908c;
        C3284y c3284y = new C3284y(bVar.f48906a, bVar.f48916k, f10.p(), f10.q(), j10, j11, f10.o());
        long jA = this.f48901w.a(new k.c(c3284y, new B(1, -1, null, 0, null, S.M1(bVar.f48915j), S.M1(this.f48885U)), iOException, i10));
        if (jA == -9223372036854775807L) {
            cVarH = l.f1227g;
        } else {
            int iN = N();
            cVarH = L(bVar, iN) ? l.h(iN > this.f48895e0, jA) : l.f1226f;
        }
        boolean zC = cVarH.c();
        this.f48902x.v(c3284y, 1, -1, null, 0, null, bVar.f48915j, this.f48885U, iOException, !zC);
        if (!zC) {
            this.f48901w.c(bVar.f48906a);
        }
        return cVarH;
    }

    @Override // G1.r
    public O e(int i10, int i11) {
        return e0(new e(i10, false));
    }

    @Override // p356x1.C, p356x1.c0
    public long f() {
        long jO;
        K();
        if (this.f48896f0 || this.f48890Z == 0) {
            return Long.MIN_VALUE;
        }
        if (Q()) {
            return this.f48893c0;
        }
        if (this.f48881Q) {
            int length = this.f48877M.length;
            jO = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                f fVar = this.f48883S;
                if (fVar.f48925b[i10] && fVar.f48926c[i10] && !this.f48877M[i10].K()) {
                    jO = Math.min(jO, this.f48877M[i10].A());
                }
            }
        } else {
            jO = Long.MAX_VALUE;
        }
        if (jO == Long.MAX_VALUE) {
            jO = O(false);
        }
        return jO == Long.MIN_VALUE ? this.f48892b0 : jO;
    }

    int f0(int i10, p146j1.r rVar, p131i1.f fVar, int i11) {
        if (l0()) {
            return -3;
        }
        W(i10);
        int iT = this.f48877M[i10].T(rVar, fVar, i11, this.f48896f0);
        if (iT == -3) {
            X(i10);
        }
        return iT;
    }

    @Override // G1.r
    public void g() {
        this.f48879O = true;
        this.f48874J.post(this.f48872H);
    }

    public void g0() {
        if (this.f48880P) {
            for (a0 a0Var : this.f48877M) {
                a0Var.S();
            }
        }
        this.f48869E.m(this);
        this.f48874J.removeCallbacksAndMessages(null);
        this.f48875K = null;
        this.f48897g0 = true;
    }

    @Override // C1.l.f
    public void i() {
        for (a0 a0Var : this.f48877M) {
            a0Var.U();
        }
        this.f48870F.release();
    }

    int j0(int i10, long j10) {
        if (l0()) {
            return 0;
        }
        W(i10);
        a0 a0Var = this.f48877M[i10];
        int iF = a0Var.F(j10, this.f48896f0);
        a0Var.f0(iF);
        if (iF == 0) {
            X(i10);
        }
        return iF;
    }

    @Override // p356x1.C
    public void k() throws IOException {
        Y();
        if (this.f48896f0 && !this.f48880P) {
            throw Z0.J.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // p356x1.C, p356x1.c0
    public boolean l() {
        return this.f48869E.j() && this.f48871G.d();
    }

    @Override // p356x1.C
    public void m(C.a aVar, long j10) {
        this.f48875K = aVar;
        this.f48871G.e();
        k0();
    }

    @Override // p356x1.C
    public long n(long j10) {
        K();
        boolean[] zArr = this.f48883S.f48925b;
        if (!this.f48884T.f()) {
            j10 = 0;
        }
        int i10 = 0;
        this.f48889Y = false;
        this.f48892b0 = j10;
        if (Q()) {
            this.f48893c0 = j10;
            return j10;
        }
        if (this.f48887W != 7 && ((this.f48896f0 || this.f48869E.j()) && h0(zArr, j10))) {
            return j10;
        }
        this.f48894d0 = false;
        this.f48893c0 = j10;
        this.f48896f0 = false;
        if (this.f48869E.j()) {
            a0[] a0VarArr = this.f48877M;
            int length = a0VarArr.length;
            while (i10 < length) {
                a0VarArr[i10].r();
                i10++;
            }
            this.f48869E.f();
        } else {
            this.f48869E.g();
            a0[] a0VarArr2 = this.f48877M;
            int length2 = a0VarArr2.length;
            while (i10 < length2) {
                a0VarArr2[i10].W();
                i10++;
            }
        }
        return j10;
    }

    @Override // G1.r
    public void o(final J j10) {
        this.f48874J.post(new Runnable() { // from class: x1.U
            @Override // java.lang.Runnable
            public final void run() {
                this.f48861q.U(j10);
            }
        });
    }

    @Override // p356x1.C
    public long r() {
        if (!this.f48889Y) {
            return -9223372036854775807L;
        }
        if (!this.f48896f0 && N() <= this.f48895e0) {
            return -9223372036854775807L;
        }
        this.f48889Y = false;
        return this.f48892b0;
    }

    @Override // p356x1.C
    public long s(z[] zVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        z zVar;
        K();
        f fVar = this.f48883S;
        m0 m0Var = fVar.f48924a;
        boolean[] zArr3 = fVar.f48926c;
        int i10 = this.f48890Z;
        int i11 = 0;
        for (int i12 = 0; i12 < zVarArr.length; i12++) {
            b0 b0Var = b0VarArr[i12];
            if (b0Var != null && (zVarArr[i12] == null || !zArr[i12])) {
                int i13 = ((d) b0Var).f48920q;
                C1774a.h(zArr3[i13]);
                this.f48890Z--;
                zArr3[i13] = false;
                b0VarArr[i12] = null;
            }
        }
        boolean z10 = !this.f48888X ? j10 == 0 || this.f48882R : i10 != 0;
        for (int i14 = 0; i14 < zVarArr.length; i14++) {
            if (b0VarArr[i14] == null && (zVar = zVarArr[i14]) != null) {
                C1774a.h(zVar.length() == 1);
                C1774a.h(zVar.i(0) == 0);
                int iD = m0Var.d(zVar.e());
                C1774a.h(!zArr3[iD]);
                this.f48890Z++;
                zArr3[iD] = true;
                b0VarArr[i14] = new d(iD);
                zArr2[i14] = true;
                if (!z10) {
                    a0 a0Var = this.f48877M[iD];
                    z10 = (a0Var.D() == 0 || a0Var.a0(j10, true)) ? false : true;
                }
            }
        }
        if (this.f48890Z == 0) {
            this.f48894d0 = false;
            this.f48889Y = false;
            if (this.f48869E.j()) {
                a0[] a0VarArr = this.f48877M;
                int length = a0VarArr.length;
                while (i11 < length) {
                    a0VarArr[i11].r();
                    i11++;
                }
                this.f48869E.f();
            } else {
                this.f48896f0 = false;
                a0[] a0VarArr2 = this.f48877M;
                int length2 = a0VarArr2.length;
                while (i11 < length2) {
                    a0VarArr2[i11].W();
                    i11++;
                }
            }
        } else if (z10) {
            j10 = n(j10);
            while (i11 < b0VarArr.length) {
                if (b0VarArr[i11] != null) {
                    zArr2[i11] = true;
                }
                i11++;
            }
        }
        this.f48888X = true;
        return j10;
    }

    @Override // p356x1.C
    public m0 t() {
        K();
        return this.f48883S.f48924a;
    }

    @Override // p356x1.C
    public void u(long j10, boolean z10) {
        if (this.f48882R) {
            return;
        }
        K();
        if (Q()) {
            return;
        }
        boolean[] zArr = this.f48883S.f48926c;
        int length = this.f48877M.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f48877M[i10].q(j10, z10, zArr[i10]);
        }
    }

    @Override // p356x1.C, p356x1.c0
    public void h(long j10) {
    }
}
