package p005a2;

import G1.B;
import G1.C0702c;
import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.J;
import G1.K;
import G1.N;
import G1.O;
import G1.P;
import G1.u;
import S8.f;
import T8.AbstractC1093y;
import Z0.C1276u;
import Z0.H;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;
import p053d1.d;
import p054d2.r;
import p054d2.t;

/* JADX INFO: compiled from: Mp4Extractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class m implements InterfaceC0715p, J {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    @Deprecated
    public static final u f13168B = new u() { // from class: a2.l
        @Override // G1.u
        public final InterfaceC0715p[] d() {
            return m.w();
        }
    };

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private V1.a f13169A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r.a f13170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f13172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C f13173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C f13174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C f13175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque<p005a2.a.C0180a> f13176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p f13177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<H.b> f13178i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private AbstractC1093y<N> f13179j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f13180k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f13181l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f13182m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f13183n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private C f13184o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f13185p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f13186q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f13187r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f13188s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f13189t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private G1.r f13190u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a[] f13191v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long[][] f13192w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f13193x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f13194y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f13195z;

    /* JADX INFO: compiled from: Mp4Extractor.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s f13196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v f13197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final O f13198c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final P f13199d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f13200e;

        public a(s sVar, v vVar, O o10) {
            this.f13196a = sVar;
            this.f13197b = vVar;
            this.f13198c = o10;
            this.f13199d = "audio/true-hd".equals(sVar.f13220f.f12337n) ? new P() : null;
        }
    }

    @Deprecated
    public m() {
        this(r.a.f30803a, 16);
    }

    private void A() {
        if (this.f13195z != 2 || (this.f13171b & 2) == 0) {
            return;
        }
        this.f13190u.e(0, 4).f(new C1276u.b().h0(this.f13169A == null ? null : new H(this.f13169A)).K());
        this.f13190u.g();
        this.f13190u.o(new J.b(-9223372036854775807L));
    }

    private static int B(C c10) {
        c10.U(8);
        int iO = o(c10.q());
        if (iO != 0) {
            return iO;
        }
        c10.V(4);
        while (c10.a() > 0) {
            int iO2 = o(c10.q());
            if (iO2 != 0) {
                return iO2;
            }
        }
        return 0;
    }

    private void C(p005a2.a.C0180a c0180a) {
        H h10;
        int i10;
        int i11;
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        boolean z10 = this.f13195z == 1;
        B b10 = new B();
        a2.a.b bVarG = c0180a.g(1969517665);
        if (bVarG != null) {
            H hC = b.C(bVarG);
            b10.c(hC);
            h10 = hC;
        } else {
            h10 = null;
        }
        p005a2.a.C0180a c0180aF = c0180a.f(1835365473);
        H hP = c0180aF != null ? b.p(c0180aF) : null;
        long j10 = -9223372036854775807L;
        H h11 = new H(b.r(((a2.a.b) C1774a.f(c0180a.g(1836476516))).f13067b));
        List<v> listB = b.B(c0180a, b10, -9223372036854775807L, null, (this.f13171b & 1) != 0, z10, new f() { // from class: a2.k
            @Override // S8.f
            public final Object apply(Object obj) {
                return m.v((s) obj);
            }
        });
        long jMax = -9223372036854775807L;
        int i13 = 0;
        int size = -1;
        while (i13 < listB.size()) {
            v vVar = listB.get(i13);
            if (vVar.f13250b == 0) {
                i10 = i12;
            } else {
                s sVar = vVar.f13249a;
                long j11 = sVar.f13219e;
                if (j11 == j10) {
                    j11 = vVar.f13256h;
                }
                jMax = Math.max(jMax, j11);
                i10 = i12 + 1;
                a aVar = new a(sVar, vVar, this.f13190u.e(i12, sVar.f13216b));
                int i14 = "audio/true-hd".equals(sVar.f13220f.f12337n) ? vVar.f13253e * 16 : vVar.f13253e + 30;
                C1276u.b bVarA = sVar.f13220f.a();
                bVarA.f0(i14);
                if (sVar.f13216b == 2) {
                    if ((this.f13171b & 8) != 0) {
                        bVarA.m0(sVar.f13220f.f12329f | (size == -1 ? 1 : 2));
                    }
                    if (j11 > 0 && (i11 = vVar.f13250b) > 0) {
                        bVarA.X(i11 / (j11 / 1000000.0f));
                    }
                }
                j.k(sVar.f13216b, b10, bVarA);
                j.l(sVar.f13216b, hP, bVarA, this.f13178i.isEmpty() ? null : new H(this.f13178i), r18, r19);
                aVar.f13198c.f(bVarA.K());
                if (sVar.f13216b == 2 && size == -1) {
                    size = arrayList.size();
                }
                arrayList.add(aVar);
            }
            i13++;
            h10 = h10;
            listB = listB;
            j10 = -9223372036854775807L;
            h11 = h11;
            i12 = i10;
        }
        this.f13193x = size;
        this.f13194y = jMax;
        a[] aVarArr = (a[]) arrayList.toArray(new a[0]);
        this.f13191v = aVarArr;
        this.f13192w = p(aVarArr);
        this.f13190u.g();
        this.f13190u.o(this);
    }

    private void D(long j10) {
        if (this.f13181l == 1836086884) {
            int i10 = this.f13183n;
            this.f13169A = new V1.a(0L, j10, -9223372036854775807L, j10 + ((long) i10), this.f13182m - ((long) i10));
        }
    }

    private boolean E(InterfaceC0716q interfaceC0716q) throws Z0.J {
        p005a2.a.C0180a c0180aPeek;
        if (this.f13183n == 0) {
            if (!interfaceC0716q.c(this.f13175f.e(), 0, 8, true)) {
                A();
                return false;
            }
            this.f13183n = 8;
            this.f13175f.U(0);
            this.f13182m = this.f13175f.J();
            this.f13181l = this.f13175f.q();
        }
        long j10 = this.f13182m;
        if (j10 == 1) {
            interfaceC0716q.readFully(this.f13175f.e(), 8, 8);
            this.f13183n += 8;
            this.f13182m = this.f13175f.M();
        } else if (j10 == 0) {
            long length = interfaceC0716q.getLength();
            if (length == -1 && (c0180aPeek = this.f13176g.peek()) != null) {
                length = c0180aPeek.f13064b;
            }
            if (length != -1) {
                this.f13182m = (length - interfaceC0716q.getPosition()) + ((long) this.f13183n);
            }
        }
        if (this.f13182m < this.f13183n) {
            throw Z0.J.d("Atom size less than header length (unsupported).");
        }
        if (I(this.f13181l)) {
            long position = interfaceC0716q.getPosition();
            long j11 = this.f13182m;
            int i10 = this.f13183n;
            long j12 = (position + j11) - ((long) i10);
            if (j11 != i10 && this.f13181l == 1835365473) {
                y(interfaceC0716q);
            }
            this.f13176g.push(new p005a2.a.C0180a(this.f13181l, j12));
            if (this.f13182m == this.f13183n) {
                z(j12);
            } else {
                q();
            }
        } else if (J(this.f13181l)) {
            C1774a.h(this.f13183n == 8);
            C1774a.h(this.f13182m <= 2147483647L);
            C c10 = new C((int) this.f13182m);
            System.arraycopy(this.f13175f.e(), 0, c10.e(), 0, 8);
            this.f13184o = c10;
            this.f13180k = 1;
        } else {
            D(interfaceC0716q.getPosition() - ((long) this.f13183n));
            this.f13184o = null;
            this.f13180k = 1;
        }
        return true;
    }

    private boolean F(InterfaceC0716q interfaceC0716q, I i10) {
        boolean z10;
        long j10 = this.f13182m - ((long) this.f13183n);
        long position = interfaceC0716q.getPosition() + j10;
        C c10 = this.f13184o;
        if (c10 == null) {
            if (!this.f13189t && this.f13181l == 1835295092) {
                this.f13195z = 1;
            }
            if (j10 < 262144) {
                interfaceC0716q.j((int) j10);
            } else {
                i10.f2722a = interfaceC0716q.getPosition() + j10;
                z10 = true;
            }
            z(position);
            return (z10 || this.f13180k == 2) ? false : true;
        }
        interfaceC0716q.readFully(c10.e(), this.f13183n, (int) j10);
        if (this.f13181l == 1718909296) {
            this.f13189t = true;
            this.f13195z = B(c10);
        } else if (!this.f13176g.isEmpty()) {
            this.f13176g.peek().e(new a2.a.b(this.f13181l, c10));
        }
        z10 = false;
        z(position);
        if (z10) {
        }
    }

    private int G(InterfaceC0716q interfaceC0716q, I i10) throws Z0.J {
        long position = interfaceC0716q.getPosition();
        if (this.f13185p == -1) {
            int iU = u(position);
            this.f13185p = iU;
            if (iU == -1) {
                return -1;
            }
        }
        a aVar = this.f13191v[this.f13185p];
        O o10 = aVar.f13198c;
        int i11 = aVar.f13200e;
        v vVar = aVar.f13197b;
        long j10 = vVar.f13251c[i11];
        int i12 = vVar.f13252d[i11];
        P p10 = aVar.f13199d;
        long j11 = (j10 - position) + ((long) this.f13186q);
        if (j11 < 0 || j11 >= 262144) {
            i10.f2722a = j10;
            return 1;
        }
        if (aVar.f13196a.f13221g == 1) {
            j11 += 8;
            i12 -= 8;
        }
        interfaceC0716q.j((int) j11);
        s sVar = aVar.f13196a;
        if (sVar.f13224j == 0) {
            if ("audio/ac4".equals(sVar.f13220f.f12337n)) {
                if (this.f13187r == 0) {
                    C0702c.a(i12, this.f13174e);
                    o10.b(this.f13174e, 7);
                    this.f13187r += 7;
                }
                i12 += 7;
            } else if (p10 != null) {
                p10.d(interfaceC0716q);
            }
            while (true) {
                int i13 = this.f13187r;
                if (i13 >= i12) {
                    break;
                }
                int iD = o10.d(interfaceC0716q, i12 - i13, false);
                this.f13186q += iD;
                this.f13187r += iD;
                this.f13188s -= iD;
            }
        } else {
            byte[] bArrE = this.f13173d.e();
            bArrE[0] = 0;
            bArrE[1] = 0;
            bArrE[2] = 0;
            int i14 = aVar.f13196a.f13224j;
            int i15 = 4 - i14;
            while (this.f13187r < i12) {
                int i16 = this.f13188s;
                if (i16 == 0) {
                    interfaceC0716q.readFully(bArrE, i15, i14);
                    this.f13186q += i14;
                    this.f13173d.U(0);
                    int iQ = this.f13173d.q();
                    if (iQ < 0) {
                        throw Z0.J.a("Invalid NAL length", null);
                    }
                    this.f13188s = iQ;
                    this.f13172c.U(0);
                    o10.b(this.f13172c, 4);
                    this.f13187r += 4;
                    i12 += i15;
                } else {
                    int iD2 = o10.d(interfaceC0716q, i16, false);
                    this.f13186q += iD2;
                    this.f13187r += iD2;
                    this.f13188s -= iD2;
                }
            }
        }
        int i17 = i12;
        v vVar2 = aVar.f13197b;
        long j12 = vVar2.f13254f[i11];
        int i18 = vVar2.f13255g[i11];
        if (p10 != null) {
            p10.c(o10, j12, i18, i17, 0, null);
            if (i11 + 1 == aVar.f13197b.f13250b) {
                p10.a(o10, null);
            }
        } else {
            o10.a(j12, i18, i17, 0, null);
        }
        aVar.f13200e++;
        this.f13185p = -1;
        this.f13186q = 0;
        this.f13187r = 0;
        this.f13188s = 0;
        return 0;
    }

    private int H(InterfaceC0716q interfaceC0716q, I i10) throws Z0.J {
        int iC = this.f13177h.c(interfaceC0716q, i10, this.f13178i);
        if (iC == 1 && i10.f2722a == 0) {
            q();
        }
        return iC;
    }

    private static boolean I(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1701082227 || i10 == 1835365473;
    }

    private static boolean J(int i10) {
        return i10 == 1835296868 || i10 == 1836476516 || i10 == 1751411826 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1937011571 || i10 == 1668576371 || i10 == 1701606260 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1953196132 || i10 == 1718909296 || i10 == 1969517665 || i10 == 1801812339 || i10 == 1768715124;
    }

    private void K(a aVar, long j10) {
        v vVar = aVar.f13197b;
        int iA = vVar.a(j10);
        if (iA == -1) {
            iA = vVar.b(j10);
        }
        aVar.f13200e = iA;
    }

    private static int o(int i10) {
        if (i10 != 1751476579) {
            return i10 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static long[][] p(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            jArr[i10] = new long[aVarArr[i10].f13197b.f13250b];
            jArr2[i10] = aVarArr[i10].f13197b.f13254f[0];
        }
        long j10 = 0;
        int i11 = 0;
        while (i11 < aVarArr.length) {
            long j11 = Long.MAX_VALUE;
            int i12 = -1;
            for (int i13 = 0; i13 < aVarArr.length; i13++) {
                if (!zArr[i13]) {
                    long j12 = jArr2[i13];
                    if (j12 <= j11) {
                        i12 = i13;
                        j11 = j12;
                    }
                }
            }
            int i14 = iArr[i12];
            long[] jArr3 = jArr[i12];
            jArr3[i14] = j10;
            v vVar = aVarArr[i12].f13197b;
            j10 += (long) vVar.f13252d[i14];
            int i15 = i14 + 1;
            iArr[i12] = i15;
            if (i15 < jArr3.length) {
                jArr2[i12] = vVar.f13254f[i15];
            } else {
                zArr[i12] = true;
                i11++;
            }
        }
        return jArr;
    }

    private void q() {
        this.f13180k = 0;
        this.f13183n = 0;
    }

    private static int t(v vVar, long j10) {
        int iA = vVar.a(j10);
        return iA == -1 ? vVar.b(j10) : iA;
    }

    private int u(long j10) {
        int i10 = -1;
        int i11 = -1;
        int i12 = 0;
        long j11 = Long.MAX_VALUE;
        boolean z10 = true;
        long j12 = Long.MAX_VALUE;
        boolean z11 = true;
        long j13 = Long.MAX_VALUE;
        while (true) {
            a[] aVarArr = this.f13191v;
            if (i12 >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i12];
            int i13 = aVar.f13200e;
            v vVar = aVar.f13197b;
            if (i13 != vVar.f13250b) {
                long j14 = vVar.f13251c[i13];
                long j15 = ((long[][]) S.l(this.f13192w))[i12][i13];
                long j16 = j14 - j10;
                boolean z12 = j16 < 0 || j16 >= 262144;
                if ((!z12 && z11) || (z12 == z11 && j16 < j13)) {
                    z11 = z12;
                    j13 = j16;
                    i11 = i12;
                    j12 = j15;
                }
                if (j15 < j11) {
                    z10 = z12;
                    i10 = i12;
                    j11 = j15;
                }
            }
            i12++;
        }
        return (j11 == Long.MAX_VALUE || !z10 || j12 < j11 + 10485760) ? i11 : i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC0715p[] w() {
        return new InterfaceC0715p[]{new m(r.a.f30803a, 16)};
    }

    private static long x(v vVar, long j10, long j11) {
        int iT = t(vVar, j10);
        return iT == -1 ? j11 : Math.min(vVar.f13251c[iT], j11);
    }

    private void y(InterfaceC0716q interfaceC0716q) {
        this.f13174e.Q(8);
        interfaceC0716q.n(this.f13174e.e(), 0, 8);
        b.f(this.f13174e);
        interfaceC0716q.j(this.f13174e.f());
        interfaceC0716q.i();
    }

    private void z(long j10) {
        while (!this.f13176g.isEmpty() && this.f13176g.peek().f13064b == j10) {
            p005a2.a.C0180a c0180aPop = this.f13176g.pop();
            if (c0180aPop.f13063a == 1836019574) {
                C(c0180aPop);
                this.f13176g.clear();
                this.f13180k = 2;
            } else if (!this.f13176g.isEmpty()) {
                this.f13176g.peek().d(c0180aPop);
            }
        }
        if (this.f13180k != 2) {
            q();
        }
    }

    @Override // G1.InterfaceC0715p
    public void b(G1.r rVar) {
        if ((this.f13171b & 16) == 0) {
            rVar = new t(rVar, this.f13170a);
        }
        this.f13190u = rVar;
    }

    @Override // G1.InterfaceC0715p
    public void c(long j10, long j11) {
        this.f13176g.clear();
        this.f13183n = 0;
        this.f13185p = -1;
        this.f13186q = 0;
        this.f13187r = 0;
        this.f13188s = 0;
        if (j10 == 0) {
            if (this.f13180k != 3) {
                q();
                return;
            } else {
                this.f13177h.g();
                this.f13178i.clear();
                return;
            }
        }
        for (a aVar : this.f13191v) {
            K(aVar, j11);
            P p10 = aVar.f13199d;
            if (p10 != null) {
                p10.b();
            }
        }
    }

    @Override // G1.J
    public boolean f() {
        return true;
    }

    @Override // G1.InterfaceC0715p
    public int g(InterfaceC0716q interfaceC0716q, I i10) {
        while (true) {
            int i11 = this.f13180k;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        return G(interfaceC0716q, i10);
                    }
                    if (i11 == 3) {
                        return H(interfaceC0716q, i10);
                    }
                    throw new IllegalStateException();
                }
                if (F(interfaceC0716q, i10)) {
                    return 1;
                }
            } else if (!E(interfaceC0716q)) {
                return -1;
            }
        }
    }

    @Override // G1.InterfaceC0715p
    public boolean h(InterfaceC0716q interfaceC0716q) {
        N nD = r.d(interfaceC0716q, (this.f13171b & 2) != 0);
        this.f13179j = nD != null ? AbstractC1093y.A(nD) : AbstractC1093y.z();
        return nD == null;
    }

    @Override // G1.J
    public J.a j(long j10) {
        return r(j10, -1);
    }

    @Override // G1.J
    public long l() {
        return this.f13194y;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080 A[EDGE_INSN: B:43:0x0080->B:37:0x0080 BREAK  A[LOOP:0: B:28:0x0063->B:36:0x007d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x007d A[SYNTHETIC] */
    public J.a r(long j10, int i10) {
        long j11;
        long j12;
        long jX;
        long j13;
        int i11;
        a[] aVarArr;
        v vVar;
        int iB;
        a[] aVarArr2 = this.f13191v;
        if (aVarArr2.length == 0) {
            return new J.a(K.f2727c);
        }
        int i12 = i10 != -1 ? i10 : this.f13193x;
        if (i12 != -1) {
            v vVar2 = aVarArr2[i12].f13197b;
            int iT = t(vVar2, j10);
            if (iT == -1) {
                return new J.a(K.f2727c);
            }
            j12 = vVar2.f13254f[iT];
            j11 = vVar2.f13251c[iT];
            if (j12 < j10 && iT < vVar2.f13250b - 1 && (iB = vVar2.b(j10)) != -1 && iB != iT) {
                j13 = vVar2.f13254f[iB];
                jX = vVar2.f13251c[iB];
            }
            if (i10 == -1) {
                i11 = 0;
                while (true) {
                    aVarArr = this.f13191v;
                    if (i11 < aVarArr.length) {
                        break;
                    }
                    if (i11 != this.f13193x) {
                        vVar = aVarArr[i11].f13197b;
                        long jX2 = x(vVar, j12, j11);
                        if (j13 != -9223372036854775807L) {
                            jX = x(vVar, j13, jX);
                        }
                        j11 = jX2;
                    }
                    i11++;
                }
            }
            K k10 = new K(j12, j11);
            return j13 == -9223372036854775807L ? new J.a(k10) : new J.a(k10, new K(j13, jX));
        }
        j11 = Long.MAX_VALUE;
        j12 = j10;
        jX = -1;
        j13 = -9223372036854775807L;
        if (i10 == -1) {
            i11 = 0;
            while (true) {
                aVarArr = this.f13191v;
                if (i11 < aVarArr.length) {
                    break;
                    break;
                }
                if (i11 != this.f13193x) {
                    vVar = aVarArr[i11].f13197b;
                    long jX3 = x(vVar, j12, j11);
                    if (j13 != -9223372036854775807L) {
                        jX = x(vVar, j13, jX);
                    }
                    j11 = jX3;
                }
                i11++;
            }
        }
        K k11 = new K(j12, j11);
        if (j13 == -9223372036854775807L) {
        }
    }

    @Override // G1.InterfaceC0715p
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public AbstractC1093y<N> i() {
        return this.f13179j;
    }

    public m(r.a aVar, int i10) {
        this.f13170a = aVar;
        this.f13171b = i10;
        this.f13179j = AbstractC1093y.z();
        this.f13180k = (i10 & 4) != 0 ? 3 : 0;
        this.f13177h = new p();
        this.f13178i = new ArrayList();
        this.f13175f = new C(16);
        this.f13176g = new ArrayDeque<>();
        this.f13172c = new C(d.f30728a);
        this.f13173d = new C(4);
        this.f13174e = new C();
        this.f13185p = -1;
        this.f13190u = G1.r.f2891a;
        this.f13191v = new a[0];
    }

    @Override // G1.InterfaceC0715p
    public void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ s v(s sVar) {
        return sVar;
    }
}
