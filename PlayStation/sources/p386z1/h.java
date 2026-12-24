package p386z1;

import C1.k;
import C1.l;
import Z0.C1276u;
import androidx.media3.exoplayer.X;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p037c1.C1774a;
import p037c1.S;
import p037c1.r;
import p131i1.f;
import p146j1.w;
import p221o1.t;
import p221o1.u;
import p356x1.B;
import p356x1.C3284y;
import p356x1.K;
import p356x1.a0;
import p356x1.b0;
import p356x1.c0;
import p386z1.i;

/* JADX INFO: compiled from: ChunkSampleStream.java */
/* JADX INFO: loaded from: classes.dex */
public class h<T extends i> implements b0, c0, l.b<e>, l.f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final k f50415A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final l f50416B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final g f50417C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ArrayList<p386z1.a> f50418D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final List<p386z1.a> f50419E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final a0 f50420F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final a0[] f50421G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final c f50422H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private e f50423I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private C1276u f50424J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private b<T> f50425K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private long f50426L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private long f50427M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f50428N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private p386z1.a f50429O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    boolean f50430P;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f50431q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int[] f50432u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final C1276u[] f50433v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean[] f50434w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final T f50435x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final c0.a<h<T>> f50436y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final K.a f50437z;

    /* JADX INFO: compiled from: ChunkSampleStream.java */
    public interface b<T extends i> {
        void a(h<T> hVar);
    }

    public h(int i10, int[] iArr, C1276u[] c1276uArr, T t10, c0.a<h<T>> aVar, C1.b bVar, long j10, u uVar, t.a aVar2, k kVar, K.a aVar3) {
        this.f50431q = i10;
        int i11 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f50432u = iArr;
        this.f50433v = c1276uArr == null ? new C1276u[0] : c1276uArr;
        this.f50435x = t10;
        this.f50436y = aVar;
        this.f50437z = aVar3;
        this.f50415A = kVar;
        this.f50416B = new l("ChunkSampleStream");
        this.f50417C = new g();
        ArrayList<p386z1.a> arrayList = new ArrayList<>();
        this.f50418D = arrayList;
        this.f50419E = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f50421G = new a0[length];
        this.f50434w = new boolean[length];
        int i12 = length + 1;
        int[] iArr2 = new int[i12];
        a0[] a0VarArr = new a0[i12];
        a0 a0VarK = a0.k(bVar, uVar, aVar2);
        this.f50420F = a0VarK;
        iArr2[0] = i10;
        a0VarArr[0] = a0VarK;
        while (i11 < length) {
            a0 a0VarL = a0.l(bVar);
            this.f50421G[i11] = a0VarL;
            int i13 = i11 + 1;
            a0VarArr[i13] = a0VarL;
            iArr2[i13] = this.f50432u[i11];
            i11 = i13;
        }
        this.f50422H = new c(iArr2, a0VarArr);
        this.f50426L = j10;
        this.f50427M = j10;
    }

    private void B(int i10) {
        int iMin = Math.min(O(i10, 0), this.f50428N);
        if (iMin > 0) {
            S.p1(this.f50418D, 0, iMin);
            this.f50428N -= iMin;
        }
    }

    private void C(int i10) {
        C1774a.h(!this.f50416B.j());
        int size = this.f50418D.size();
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (!G(i10)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1) {
            return;
        }
        long j10 = F().f50411h;
        p386z1.a aVarD = D(i10);
        if (this.f50418D.isEmpty()) {
            this.f50426L = this.f50427M;
        }
        this.f50430P = false;
        this.f50437z.C(this.f50431q, aVarD.f50410g, j10);
    }

    private p386z1.a D(int i10) {
        p386z1.a aVar = this.f50418D.get(i10);
        ArrayList<p386z1.a> arrayList = this.f50418D;
        S.p1(arrayList, i10, arrayList.size());
        this.f50428N = Math.max(this.f50428N, this.f50418D.size());
        int i11 = 0;
        this.f50420F.u(aVar.i(0));
        while (true) {
            a0[] a0VarArr = this.f50421G;
            if (i11 >= a0VarArr.length) {
                return aVar;
            }
            a0 a0Var = a0VarArr[i11];
            i11++;
            a0Var.u(aVar.i(i11));
        }
    }

    private p386z1.a F() {
        ArrayList<p386z1.a> arrayList = this.f50418D;
        return arrayList.get(arrayList.size() - 1);
    }

    private boolean G(int i10) {
        int iD;
        p386z1.a aVar = this.f50418D.get(i10);
        if (this.f50420F.D() > aVar.i(0)) {
            return true;
        }
        int i11 = 0;
        do {
            a0[] a0VarArr = this.f50421G;
            if (i11 >= a0VarArr.length) {
                return false;
            }
            iD = a0VarArr[i11].D();
            i11++;
        } while (iD <= aVar.i(i11));
        return true;
    }

    private boolean H(e eVar) {
        return eVar instanceof p386z1.a;
    }

    private void J() {
        int iO = O(this.f50420F.D(), this.f50428N - 1);
        while (true) {
            int i10 = this.f50428N;
            if (i10 > iO) {
                return;
            }
            this.f50428N = i10 + 1;
            K(i10);
        }
    }

    private void K(int i10) {
        p386z1.a aVar = this.f50418D.get(i10);
        C1276u c1276u = aVar.f50407d;
        if (!c1276u.equals(this.f50424J)) {
            this.f50437z.h(this.f50431q, c1276u, aVar.f50408e, aVar.f50409f, aVar.f50410g);
        }
        this.f50424J = c1276u;
    }

    private int O(int i10, int i11) {
        do {
            i11++;
            if (i11 >= this.f50418D.size()) {
                return this.f50418D.size() - 1;
            }
        } while (this.f50418D.get(i11).i(0) <= i10);
        return i11 - 1;
    }

    private void R() {
        this.f50420F.W();
        for (a0 a0Var : this.f50421G) {
            a0Var.W();
        }
    }

    public T E() {
        return this.f50435x;
    }

    boolean I() {
        return this.f50426L != -9223372036854775807L;
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void j(e eVar, long j10, long j11, boolean z10) {
        this.f50423I = null;
        this.f50429O = null;
        C3284y c3284y = new C3284y(eVar.f50404a, eVar.f50405b, eVar.f(), eVar.e(), j10, j11, eVar.a());
        this.f50415A.c(eVar.f50404a);
        this.f50437z.q(c3284y, eVar.f50406c, this.f50431q, eVar.f50407d, eVar.f50408e, eVar.f50409f, eVar.f50410g, eVar.f50411h);
        if (z10) {
            return;
        }
        if (I()) {
            R();
        } else if (H(eVar)) {
            D(this.f50418D.size() - 1);
            if (this.f50418D.isEmpty()) {
                this.f50426L = this.f50427M;
            }
        }
        this.f50436y.g(this);
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void q(e eVar, long j10, long j11) {
        this.f50423I = null;
        this.f50435x.g(eVar);
        C3284y c3284y = new C3284y(eVar.f50404a, eVar.f50405b, eVar.f(), eVar.e(), j10, j11, eVar.a());
        this.f50415A.c(eVar.f50404a);
        this.f50437z.t(c3284y, eVar.f50406c, this.f50431q, eVar.f50407d, eVar.f50408e, eVar.f50409f, eVar.f50410g, eVar.f50411h);
        this.f50436y.g(this);
    }

    @Override // C1.l.b
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public l.c p(e eVar, long j10, long j11, IOException iOException, int i10) {
        l.c cVarH;
        long jA = eVar.a();
        boolean zH = H(eVar);
        int size = this.f50418D.size() - 1;
        boolean z10 = (jA != 0 && zH && G(size)) ? false : true;
        C3284y c3284y = new C3284y(eVar.f50404a, eVar.f50405b, eVar.f(), eVar.e(), j10, j11, jA);
        k.c cVar = new k.c(c3284y, new B(eVar.f50406c, this.f50431q, eVar.f50407d, eVar.f50408e, eVar.f50409f, S.M1(eVar.f50410g), S.M1(eVar.f50411h)), iOException, i10);
        if (!this.f50435x.d(eVar, z10, cVar, this.f50415A)) {
            cVarH = null;
        } else if (z10) {
            cVarH = l.f1226f;
            if (zH) {
                C1774a.h(D(size) == eVar);
                if (this.f50418D.isEmpty()) {
                    this.f50426L = this.f50427M;
                }
            }
        } else {
            r.i("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            cVarH = null;
        }
        if (cVarH == null) {
            long jA2 = this.f50415A.a(cVar);
            cVarH = jA2 != -9223372036854775807L ? l.h(false, jA2) : l.f1227g;
        }
        boolean zC = cVarH.c();
        this.f50437z.v(c3284y, eVar.f50406c, this.f50431q, eVar.f50407d, eVar.f50408e, eVar.f50409f, eVar.f50410g, eVar.f50411h, iOException, !zC);
        if (!zC) {
            this.f50423I = null;
            this.f50415A.c(eVar.f50404a);
            this.f50436y.g(this);
        }
        return cVarH;
    }

    public void P() {
        Q(null);
    }

    public void Q(b<T> bVar) {
        this.f50425K = bVar;
        this.f50420F.S();
        for (a0 a0Var : this.f50421G) {
            a0Var.S();
        }
        this.f50416B.m(this);
    }

    public void S(long j10) {
        p386z1.a aVar;
        boolean zA0;
        this.f50427M = j10;
        if (I()) {
            this.f50426L = j10;
            return;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 < this.f50418D.size()) {
                aVar = this.f50418D.get(i11);
                long j11 = aVar.f50410g;
                if (j11 == j10 && aVar.f50375k == -9223372036854775807L) {
                    break;
                } else if (j11 <= j10) {
                    i11++;
                }
            }
            aVar = null;
            break;
        }
        if (aVar != null) {
            zA0 = this.f50420F.Z(aVar.i(0));
        } else {
            zA0 = this.f50420F.a0(j10, j10 < d());
        }
        if (zA0) {
            this.f50428N = O(this.f50420F.D(), 0);
            a0[] a0VarArr = this.f50421G;
            int length = a0VarArr.length;
            while (i10 < length) {
                a0VarArr[i10].a0(j10, true);
                i10++;
            }
            return;
        }
        this.f50426L = j10;
        this.f50430P = false;
        this.f50418D.clear();
        this.f50428N = 0;
        if (!this.f50416B.j()) {
            this.f50416B.g();
            R();
            return;
        }
        this.f50420F.r();
        a0[] a0VarArr2 = this.f50421G;
        int length2 = a0VarArr2.length;
        while (i10 < length2) {
            a0VarArr2[i10].r();
            i10++;
        }
        this.f50416B.f();
    }

    public h<T>.a T(long j10, int i10) {
        for (int i11 = 0; i11 < this.f50421G.length; i11++) {
            if (this.f50432u[i11] == i10) {
                C1774a.h(!this.f50434w[i11]);
                this.f50434w[i11] = true;
                this.f50421G[i11].a0(j10, true);
                return new a(this, this.f50421G[i11], i11);
            }
        }
        throw new IllegalStateException();
    }

    @Override // p356x1.b0
    public void a() throws IOException {
        this.f50416B.a();
        this.f50420F.O();
        if (this.f50416B.j()) {
            return;
        }
        this.f50435x.a();
    }

    public long b(long j10, w wVar) {
        return this.f50435x.b(j10, wVar);
    }

    @Override // p356x1.c0
    public boolean c(X x10) {
        List<p386z1.a> listEmptyList;
        long j10;
        if (this.f50430P || this.f50416B.j() || this.f50416B.i()) {
            return false;
        }
        boolean zI = I();
        if (zI) {
            listEmptyList = Collections.emptyList();
            j10 = this.f50426L;
        } else {
            listEmptyList = this.f50419E;
            j10 = F().f50411h;
        }
        this.f50435x.f(x10, j10, listEmptyList, this.f50417C);
        g gVar = this.f50417C;
        boolean z10 = gVar.f50414b;
        e eVar = gVar.f50413a;
        gVar.a();
        if (z10) {
            this.f50426L = -9223372036854775807L;
            this.f50430P = true;
            return true;
        }
        if (eVar == null) {
            return false;
        }
        this.f50423I = eVar;
        if (H(eVar)) {
            p386z1.a aVar = (p386z1.a) eVar;
            if (zI) {
                long j11 = aVar.f50410g;
                long j12 = this.f50426L;
                if (j11 != j12) {
                    this.f50420F.c0(j12);
                    for (a0 a0Var : this.f50421G) {
                        a0Var.c0(this.f50426L);
                    }
                }
                this.f50426L = -9223372036854775807L;
            }
            aVar.k(this.f50422H);
            this.f50418D.add(aVar);
        } else if (eVar instanceof l) {
            ((l) eVar).g(this.f50422H);
        }
        this.f50437z.z(new C3284y(eVar.f50404a, eVar.f50405b, this.f50416B.n(eVar, this, this.f50415A.d(eVar.f50406c))), eVar.f50406c, this.f50431q, eVar.f50407d, eVar.f50408e, eVar.f50409f, eVar.f50410g, eVar.f50411h);
        return true;
    }

    @Override // p356x1.c0
    public long d() {
        if (I()) {
            return this.f50426L;
        }
        if (this.f50430P) {
            return Long.MIN_VALUE;
        }
        return F().f50411h;
    }

    @Override // p356x1.b0
    public int e(p146j1.r rVar, f fVar, int i10) {
        if (I()) {
            return -3;
        }
        p386z1.a aVar = this.f50429O;
        if (aVar != null && aVar.i(0) <= this.f50420F.D()) {
            return -3;
        }
        J();
        return this.f50420F.T(rVar, fVar, i10, this.f50430P);
    }

    @Override // p356x1.c0
    public long f() {
        if (this.f50430P) {
            return Long.MIN_VALUE;
        }
        if (I()) {
            return this.f50426L;
        }
        long jMax = this.f50427M;
        p386z1.a aVarF = F();
        if (!aVarF.h()) {
            if (this.f50418D.size() > 1) {
                ArrayList<p386z1.a> arrayList = this.f50418D;
                aVarF = arrayList.get(arrayList.size() - 2);
            } else {
                aVarF = null;
            }
        }
        if (aVarF != null) {
            jMax = Math.max(jMax, aVarF.f50411h);
        }
        return Math.max(jMax, this.f50420F.A());
    }

    @Override // p356x1.b0
    public boolean g() {
        return !I() && this.f50420F.L(this.f50430P);
    }

    @Override // p356x1.c0
    public void h(long j10) {
        if (this.f50416B.i() || I()) {
            return;
        }
        if (!this.f50416B.j()) {
            int iJ = this.f50435x.j(j10, this.f50419E);
            if (iJ < this.f50418D.size()) {
                C(iJ);
                return;
            }
            return;
        }
        e eVar = (e) C1774a.f(this.f50423I);
        if (!(H(eVar) && G(this.f50418D.size() - 1)) && this.f50435x.i(j10, eVar, this.f50419E)) {
            this.f50416B.f();
            if (H(eVar)) {
                this.f50429O = (p386z1.a) eVar;
            }
        }
    }

    @Override // C1.l.f
    public void i() {
        this.f50420F.U();
        for (a0 a0Var : this.f50421G) {
            a0Var.U();
        }
        this.f50435x.release();
        b<T> bVar = this.f50425K;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    @Override // p356x1.c0
    public boolean l() {
        return this.f50416B.j();
    }

    @Override // p356x1.b0
    public int o(long j10) {
        if (I()) {
            return 0;
        }
        int iF = this.f50420F.F(j10, this.f50430P);
        p386z1.a aVar = this.f50429O;
        if (aVar != null) {
            iF = Math.min(iF, aVar.i(0) - this.f50420F.D());
        }
        this.f50420F.f0(iF);
        J();
        return iF;
    }

    public void u(long j10, boolean z10) {
        if (I()) {
            return;
        }
        int iY = this.f50420F.y();
        this.f50420F.q(j10, z10, true);
        int iY2 = this.f50420F.y();
        if (iY2 > iY) {
            long jZ = this.f50420F.z();
            int i10 = 0;
            while (true) {
                a0[] a0VarArr = this.f50421G;
                if (i10 >= a0VarArr.length) {
                    break;
                }
                a0VarArr[i10].q(jZ, z10, this.f50434w[i10]);
                i10++;
            }
        }
        B(iY2);
    }

    /* JADX INFO: compiled from: ChunkSampleStream.java */
    public final class a implements b0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final h<T> f50438q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final a0 f50439u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final int f50440v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private boolean f50441w;

        public a(h<T> hVar, a0 a0Var, int i10) {
            this.f50438q = hVar;
            this.f50439u = a0Var;
            this.f50440v = i10;
        }

        private void b() {
            if (this.f50441w) {
                return;
            }
            h.this.f50437z.h(h.this.f50432u[this.f50440v], h.this.f50433v[this.f50440v], 0, null, h.this.f50427M);
            this.f50441w = true;
        }

        public void c() {
            C1774a.h(h.this.f50434w[this.f50440v]);
            h.this.f50434w[this.f50440v] = false;
        }

        @Override // p356x1.b0
        public int e(p146j1.r rVar, f fVar, int i10) {
            if (h.this.I()) {
                return -3;
            }
            if (h.this.f50429O != null && h.this.f50429O.i(this.f50440v + 1) <= this.f50439u.D()) {
                return -3;
            }
            b();
            return this.f50439u.T(rVar, fVar, i10, h.this.f50430P);
        }

        @Override // p356x1.b0
        public boolean g() {
            return !h.this.I() && this.f50439u.L(h.this.f50430P);
        }

        @Override // p356x1.b0
        public int o(long j10) {
            if (h.this.I()) {
                return 0;
            }
            int iF = this.f50439u.F(j10, h.this.f50430P);
            if (h.this.f50429O != null) {
                iF = Math.min(iF, h.this.f50429O.i(this.f50440v + 1) - this.f50439u.D());
            }
            this.f50439u.f0(iF);
            if (iF > 0) {
                b();
            }
            return iF;
        }

        @Override // p356x1.b0
        public void a() {
        }
    }
}
