package p356x1;

import G1.O;
import Z0.C1271o;
import Z0.C1276u;
import Z0.I;
import Z0.InterfaceC1267k;
import p037c1.C;
import p037c1.C1774a;
import p037c1.InterfaceC1782i;
import p037c1.S;
import p131i1.f;
import p146j1.r;
import p221o1.InterfaceC3052m;
import p221o1.t;
import p221o1.u;

/* JADX INFO: compiled from: SampleQueue.java */
/* JADX INFO: loaded from: classes.dex */
public class a0 implements O {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private C1276u f48964A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private C1276u f48965B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f48966C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f48968E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f48969F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f48970G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y f48971a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u f48974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t.a f48975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f48976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C1276u f48977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC3052m f48978h;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f48986p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f48987q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f48988r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f48989s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f48993w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f48996z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f48972b = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f48979i = 1000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long[] f48980j = new long[1000];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long[] f48981k = new long[1000];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long[] f48984n = new long[1000];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f48983m = new int[1000];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f48982l = new int[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private O.a[] f48985o = new O.a[1000];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h0<c> f48973c = new h0<>(new InterfaceC1782i() { // from class: x1.Z
        @Override // p037c1.InterfaceC1782i
        public final void accept(Object obj) {
            a0.M((a0.c) obj);
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f48990t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f48991u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f48992v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f48995y = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f48994x = true;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f48967D = true;

    /* JADX INFO: compiled from: SampleQueue.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f48998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public O.a f48999c;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SampleQueue.java */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1276u f49000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final u.b f49001b;

        private c(C1276u c1276u, u.b bVar) {
            this.f49000a = c1276u;
            this.f49001b = bVar;
        }
    }

    /* JADX INFO: compiled from: SampleQueue.java */
    public interface d {
        void a(C1276u c1276u);
    }

    protected a0(C1.b bVar, u uVar, t.a aVar) {
        this.f48974d = uVar;
        this.f48975e = aVar;
        this.f48971a = new Y(bVar);
    }

    private long C(int i10) {
        long jMax = Long.MIN_VALUE;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int iE = E(i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            jMax = Math.max(jMax, this.f48984n[iE]);
            if ((this.f48983m[iE] & 1) != 0) {
                break;
            }
            iE--;
            if (iE == -1) {
                iE = this.f48979i - 1;
            }
        }
        return jMax;
    }

    private int E(int i10) {
        int i11 = this.f48988r + i10;
        int i12 = this.f48979i;
        return i11 < i12 ? i11 : i11 - i12;
    }

    private boolean I() {
        return this.f48989s != this.f48986p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void M(c cVar) {
        cVar.f49001b.release();
    }

    private boolean N(int i10) {
        InterfaceC3052m interfaceC3052m = this.f48978h;
        return interfaceC3052m == null || interfaceC3052m.getState() == 4 || ((this.f48983m[i10] & 1073741824) == 0 && this.f48978h.d());
    }

    private void P(C1276u c1276u, r rVar) {
        C1276u c1276u2 = this.f48977g;
        boolean z10 = c1276u2 == null;
        C1271o c1271o = c1276u2 == null ? null : c1276u2.f12341r;
        this.f48977g = c1276u;
        C1271o c1271o2 = c1276u.f12341r;
        u uVar = this.f48974d;
        rVar.f37512b = uVar != null ? c1276u.b(uVar.d(c1276u)) : c1276u;
        rVar.f37511a = this.f48978h;
        if (this.f48974d == null) {
            return;
        }
        if (z10 || !S.f(c1271o, c1271o2)) {
            InterfaceC3052m interfaceC3052m = this.f48978h;
            InterfaceC3052m interfaceC3052mE = this.f48974d.e(this.f48975e, c1276u);
            this.f48978h = interfaceC3052mE;
            rVar.f37511a = interfaceC3052mE;
            if (interfaceC3052m != null) {
                interfaceC3052m.b(this.f48975e);
            }
        }
    }

    private synchronized int Q(r rVar, f fVar, boolean z10, boolean z11, b bVar) {
        try {
            fVar.f36816x = false;
            if (!I()) {
                if (!z11 && !this.f48993w) {
                    C1276u c1276u = this.f48965B;
                    if (c1276u == null || (!z10 && c1276u == this.f48977g)) {
                        return -3;
                    }
                    P((C1276u) C1774a.f(c1276u), rVar);
                    return -5;
                }
                fVar.q(4);
                fVar.f36817y = Long.MIN_VALUE;
                return -4;
            }
            C1276u c1276u2 = this.f48973c.e(D()).f49000a;
            if (!z10 && c1276u2 == this.f48977g) {
                int iE = E(this.f48989s);
                if (!N(iE)) {
                    fVar.f36816x = true;
                    return -3;
                }
                fVar.q(this.f48983m[iE]);
                if (this.f48989s == this.f48986p - 1 && (z11 || this.f48993w)) {
                    fVar.h(536870912);
                }
                fVar.f36817y = this.f48984n[iE];
                bVar.f48997a = this.f48982l[iE];
                bVar.f48998b = this.f48981k[iE];
                bVar.f48999c = this.f48985o[iE];
                return -4;
            }
            P(c1276u2, rVar);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void V() {
        InterfaceC3052m interfaceC3052m = this.f48978h;
        if (interfaceC3052m != null) {
            interfaceC3052m.b(this.f48975e);
            this.f48978h = null;
            this.f48977g = null;
        }
    }

    private synchronized void Y() {
        this.f48989s = 0;
        this.f48971a.o();
    }

    private synchronized boolean d0(C1276u c1276u) {
        try {
            this.f48995y = false;
            if (S.f(c1276u, this.f48965B)) {
                return false;
            }
            if (this.f48973c.g() || !this.f48973c.f().f49000a.equals(c1276u)) {
                this.f48965B = c1276u;
            } else {
                this.f48965B = this.f48973c.f().f49000a;
            }
            boolean z10 = this.f48967D;
            C1276u c1276u2 = this.f48965B;
            this.f48967D = z10 & I.a(c1276u2.f12337n, c1276u2.f12333j);
            this.f48968E = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized boolean h(long j10) {
        if (this.f48986p == 0) {
            return j10 > this.f48991u;
        }
        if (B() >= j10) {
            return false;
        }
        t(this.f48987q + j(j10));
        return true;
    }

    private synchronized void i(long j10, int i10, long j11, int i11, O.a aVar) {
        try {
            int i12 = this.f48986p;
            if (i12 > 0) {
                int iE = E(i12 - 1);
                C1774a.a(this.f48981k[iE] + ((long) this.f48982l[iE]) <= j11);
            }
            this.f48993w = (536870912 & i10) != 0;
            this.f48992v = Math.max(this.f48992v, j10);
            int iE2 = E(this.f48986p);
            this.f48984n[iE2] = j10;
            this.f48981k[iE2] = j11;
            this.f48982l[iE2] = i11;
            this.f48983m[iE2] = i10;
            this.f48985o[iE2] = aVar;
            this.f48980j[iE2] = this.f48966C;
            if (this.f48973c.g() || !this.f48973c.f().f49000a.equals(this.f48965B)) {
                C1276u c1276u = (C1276u) C1774a.f(this.f48965B);
                u uVar = this.f48974d;
                this.f48973c.a(H(), new c(c1276u, uVar != null ? uVar.b(this.f48975e, c1276u) : u.b.f41639a));
            }
            int i13 = this.f48986p + 1;
            this.f48986p = i13;
            int i14 = this.f48979i;
            if (i13 == i14) {
                int i15 = i14 + 1000;
                long[] jArr = new long[i15];
                long[] jArr2 = new long[i15];
                long[] jArr3 = new long[i15];
                int[] iArr = new int[i15];
                int[] iArr2 = new int[i15];
                O.a[] aVarArr = new O.a[i15];
                int i16 = this.f48988r;
                int i17 = i14 - i16;
                System.arraycopy(this.f48981k, i16, jArr2, 0, i17);
                System.arraycopy(this.f48984n, this.f48988r, jArr3, 0, i17);
                System.arraycopy(this.f48983m, this.f48988r, iArr, 0, i17);
                System.arraycopy(this.f48982l, this.f48988r, iArr2, 0, i17);
                System.arraycopy(this.f48985o, this.f48988r, aVarArr, 0, i17);
                System.arraycopy(this.f48980j, this.f48988r, jArr, 0, i17);
                int i18 = this.f48988r;
                System.arraycopy(this.f48981k, 0, jArr2, i17, i18);
                System.arraycopy(this.f48984n, 0, jArr3, i17, i18);
                System.arraycopy(this.f48983m, 0, iArr, i17, i18);
                System.arraycopy(this.f48982l, 0, iArr2, i17, i18);
                System.arraycopy(this.f48985o, 0, aVarArr, i17, i18);
                System.arraycopy(this.f48980j, 0, jArr, i17, i18);
                this.f48981k = jArr2;
                this.f48984n = jArr3;
                this.f48983m = iArr;
                this.f48982l = iArr2;
                this.f48985o = aVarArr;
                this.f48980j = jArr;
                this.f48988r = 0;
                this.f48979i = i15;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private int j(long j10) {
        int i10 = this.f48986p;
        int iE = E(i10 - 1);
        while (i10 > this.f48989s && this.f48984n[iE] >= j10) {
            i10--;
            iE--;
            if (iE == -1) {
                iE = this.f48979i - 1;
            }
        }
        return i10;
    }

    public static a0 k(C1.b bVar, u uVar, t.a aVar) {
        return new a0(bVar, (u) C1774a.f(uVar), (t.a) C1774a.f(aVar));
    }

    public static a0 l(C1.b bVar) {
        return new a0(bVar, null, null);
    }

    private synchronized long m(long j10, boolean z10, boolean z11) {
        int i10;
        try {
            int i11 = this.f48986p;
            if (i11 != 0) {
                long[] jArr = this.f48984n;
                int i12 = this.f48988r;
                if (j10 >= jArr[i12]) {
                    if (z11 && (i10 = this.f48989s) != i11) {
                        i11 = i10 + 1;
                    }
                    int iW = w(i12, i11, j10, z10);
                    if (iW == -1) {
                        return -1L;
                    }
                    return p(iW);
                }
            }
            return -1L;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized long n() {
        int i10 = this.f48986p;
        if (i10 == 0) {
            return -1L;
        }
        return p(i10);
    }

    private long p(int i10) {
        this.f48991u = Math.max(this.f48991u, C(i10));
        this.f48986p -= i10;
        int i11 = this.f48987q + i10;
        this.f48987q = i11;
        int i12 = this.f48988r + i10;
        this.f48988r = i12;
        int i13 = this.f48979i;
        if (i12 >= i13) {
            this.f48988r = i12 - i13;
        }
        int i14 = this.f48989s - i10;
        this.f48989s = i14;
        if (i14 < 0) {
            this.f48989s = 0;
        }
        this.f48973c.d(i11);
        if (this.f48986p != 0) {
            return this.f48981k[this.f48988r];
        }
        int i15 = this.f48988r;
        if (i15 == 0) {
            i15 = this.f48979i;
        }
        int i16 = i15 - 1;
        return this.f48981k[i16] + ((long) this.f48982l[i16]);
    }

    private long t(int i10) {
        int iH = H() - i10;
        boolean z10 = false;
        C1774a.a(iH >= 0 && iH <= this.f48986p - this.f48989s);
        int i11 = this.f48986p - iH;
        this.f48986p = i11;
        this.f48992v = Math.max(this.f48991u, C(i11));
        if (iH == 0 && this.f48993w) {
            z10 = true;
        }
        this.f48993w = z10;
        this.f48973c.c(i10);
        int i12 = this.f48986p;
        if (i12 == 0) {
            return 0L;
        }
        int iE = E(i12 - 1);
        return this.f48981k[iE] + ((long) this.f48982l[iE]);
    }

    private int v(int i10, int i11, long j10, boolean z10) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f48984n[i10] >= j10) {
                return i12;
            }
            i10++;
            if (i10 == this.f48979i) {
                i10 = 0;
            }
        }
        if (z10) {
            return i11;
        }
        return -1;
    }

    private int w(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.f48984n[i10];
            if (j11 > j10) {
                return i12;
            }
            if (!z10 || (this.f48983m[i10] & 1) != 0) {
                if (j11 == j10) {
                    return i13;
                }
                i12 = i13;
            }
            i10++;
            if (i10 == this.f48979i) {
                i10 = 0;
            }
        }
        return i12;
    }

    public final synchronized long A() {
        return this.f48992v;
    }

    public final synchronized long B() {
        return Math.max(this.f48991u, C(this.f48989s));
    }

    public final int D() {
        return this.f48987q + this.f48989s;
    }

    public final synchronized int F(long j10, boolean z10) {
        int iE = E(this.f48989s);
        if (I() && j10 >= this.f48984n[iE]) {
            if (j10 > this.f48992v && z10) {
                return this.f48986p - this.f48989s;
            }
            int iW = w(iE, this.f48986p - this.f48989s, j10, true);
            if (iW == -1) {
                return 0;
            }
            return iW;
        }
        return 0;
    }

    public final synchronized C1276u G() {
        return this.f48995y ? null : this.f48965B;
    }

    public final int H() {
        return this.f48987q + this.f48986p;
    }

    protected final void J() {
        this.f48996z = true;
    }

    public final synchronized boolean K() {
        return this.f48993w;
    }

    public synchronized boolean L(boolean z10) {
        C1276u c1276u;
        boolean z11 = true;
        if (I()) {
            if (this.f48973c.e(D()).f49000a != this.f48977g) {
                return true;
            }
            return N(E(this.f48989s));
        }
        if (!z10 && !this.f48993w && ((c1276u = this.f48965B) == null || c1276u == this.f48977g)) {
            z11 = false;
        }
        return z11;
    }

    public void O() throws InterfaceC3052m.a {
        InterfaceC3052m interfaceC3052m = this.f48978h;
        if (interfaceC3052m != null && interfaceC3052m.getState() == 1) {
            throw ((InterfaceC3052m.a) C1774a.f(this.f48978h.a()));
        }
    }

    public final synchronized long R() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return I() ? this.f48980j[E(this.f48989s)] : this.f48966C;
    }

    public void S() {
        r();
        V();
    }

    public int T(r rVar, f fVar, int i10, boolean z10) {
        int iQ = Q(rVar, fVar, (i10 & 2) != 0, z10, this.f48972b);
        if (iQ == -4 && !fVar.m()) {
            boolean z11 = (i10 & 1) != 0;
            if ((i10 & 4) == 0) {
                if (z11) {
                    this.f48971a.f(fVar, this.f48972b);
                } else {
                    this.f48971a.m(fVar, this.f48972b);
                }
            }
            if (!z11) {
                this.f48989s++;
            }
        }
        return iQ;
    }

    public void U() {
        X(true);
        V();
    }

    public final void W() {
        X(false);
    }

    public void X(boolean z10) {
        this.f48971a.n();
        this.f48986p = 0;
        this.f48987q = 0;
        this.f48988r = 0;
        this.f48989s = 0;
        this.f48994x = true;
        this.f48990t = Long.MIN_VALUE;
        this.f48991u = Long.MIN_VALUE;
        this.f48992v = Long.MIN_VALUE;
        this.f48993w = false;
        this.f48973c.b();
        if (z10) {
            this.f48964A = null;
            this.f48965B = null;
            this.f48995y = true;
            this.f48967D = true;
        }
    }

    public final synchronized boolean Z(int i10) {
        Y();
        int i11 = this.f48987q;
        if (i10 >= i11 && i10 <= this.f48986p + i11) {
            this.f48990t = Long.MIN_VALUE;
            this.f48989s = i10 - i11;
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    @Override // G1.O
    public void a(long j10, int i10, int i11, int i12, O.a aVar) {
        int i13;
        if (this.f48996z) {
            f((C1276u) C1774a.j(this.f48964A));
        }
        int i14 = i10 & 1;
        boolean z10 = i14 != 0;
        if (this.f48994x) {
            if (!z10) {
                return;
            } else {
                this.f48994x = false;
            }
        }
        long j11 = this.f48969F + j10;
        if (!this.f48967D) {
            i13 = i10;
        } else {
            if (j11 < this.f48990t) {
                return;
            }
            if (i14 == 0) {
                if (!this.f48968E) {
                    p037c1.r.i("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.f48965B);
                    this.f48968E = true;
                }
                i13 = i10 | 1;
            } else {
                i13 = i10;
            }
        }
        if (this.f48970G) {
            if (!z10 || !h(j11)) {
                return;
            } else {
                this.f48970G = false;
            }
        }
        i(j11, i13, (this.f48971a.e() - ((long) i11)) - ((long) i12), i11, aVar);
    }

    public final synchronized boolean a0(long j10, boolean z10) {
        try {
            Y();
            int iE = E(this.f48989s);
            if (I() && j10 >= this.f48984n[iE] && (j10 <= this.f48992v || z10)) {
                int iV = this.f48967D ? v(iE, this.f48986p - this.f48989s, j10, z10) : w(iE, this.f48986p - this.f48989s, j10, true);
                if (iV == -1) {
                    return false;
                }
                this.f48990t = j10;
                this.f48989s += iV;
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b0(long j10) {
        if (this.f48969F != j10) {
            this.f48969F = j10;
            J();
        }
    }

    @Override // G1.O
    public final void c(C c10, int i10, int i11) {
        this.f48971a.q(c10, i10);
    }

    public final void c0(long j10) {
        this.f48990t = j10;
    }

    @Override // G1.O
    public final int e(InterfaceC1267k interfaceC1267k, int i10, boolean z10, int i11) {
        return this.f48971a.p(interfaceC1267k, i10, z10);
    }

    public final void e0(d dVar) {
        this.f48976f = dVar;
    }

    @Override // G1.O
    public final void f(C1276u c1276u) {
        C1276u c1276uX = x(c1276u);
        this.f48996z = false;
        this.f48964A = c1276u;
        boolean zD0 = d0(c1276uX);
        d dVar = this.f48976f;
        if (dVar == null || !zD0) {
            return;
        }
        dVar.a(c1276uX);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    public final synchronized void f0(int i10) {
        boolean z10;
        if (i10 >= 0) {
            try {
                if (this.f48989s + i10 <= this.f48986p) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z10 = false;
        }
        C1774a.a(z10);
        this.f48989s += i10;
    }

    public final void g0(long j10) {
        this.f48966C = j10;
    }

    public final void h0() {
        this.f48970G = true;
    }

    public synchronized long o() {
        int i10 = this.f48989s;
        if (i10 == 0) {
            return -1L;
        }
        return p(i10);
    }

    public final void q(long j10, boolean z10, boolean z11) {
        this.f48971a.b(m(j10, z10, z11));
    }

    public final void r() {
        this.f48971a.b(n());
    }

    public final void s() {
        this.f48971a.b(o());
    }

    public final void u(int i10) {
        this.f48971a.c(t(i10));
    }

    protected C1276u x(C1276u c1276u) {
        return (this.f48969F == 0 || c1276u.f12342s == Long.MAX_VALUE) ? c1276u : c1276u.a().s0(c1276u.f12342s + this.f48969F).K();
    }

    public final int y() {
        return this.f48987q;
    }

    public final synchronized long z() {
        return this.f48986p == 0 ? Long.MIN_VALUE : this.f48984n[this.f48988r];
    }
}
