package p205n0;

import java.util.Arrays;
import java.util.HashMap;
import p220o0.e;

/* JADX INFO: compiled from: LinearSystem.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static int f40436q = 1000;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f40437r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static long f40438s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static long f40439t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f40442c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    p205n0.b[] f40445f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final c f40452m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f40455p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f40440a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, i> f40441b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40443d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f40444e = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f40446g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f40447h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean[] f40448i = new boolean[32];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f40449j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f40450k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f40451l = 32;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private i[] f40453n = new i[f40436q];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f40454o = 0;

    /* JADX INFO: compiled from: LinearSystem.java */
    interface a {
        void a(i iVar);

        i b(d dVar, boolean[] zArr);

        void c(a aVar);

        void clear();

        i getKey();
    }

    /* JADX INFO: compiled from: LinearSystem.java */
    class b extends p205n0.b {
        public b(c cVar) {
            this.f40430e = new j(this, cVar);
        }
    }

    public d() {
        this.f40445f = null;
        this.f40445f = new p205n0.b[32];
        C();
        c cVar = new c();
        this.f40452m = cVar;
        this.f40442c = new h(cVar);
        if (f40437r) {
            this.f40455p = new b(cVar);
        } else {
            this.f40455p = new p205n0.b(cVar);
        }
    }

    private final int B(a aVar, boolean z10) {
        for (int i10 = 0; i10 < this.f40449j; i10++) {
            this.f40448i[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            i11++;
            if (i11 >= this.f40449j * 2) {
                return i11;
            }
            if (aVar.getKey() != null) {
                this.f40448i[aVar.getKey().f40472c] = true;
            }
            i iVarB = aVar.b(this, this.f40448i);
            if (iVarB != null) {
                boolean[] zArr = this.f40448i;
                int i12 = iVarB.f40472c;
                if (zArr[i12]) {
                    return i11;
                }
                zArr[i12] = true;
            }
            if (iVarB != null) {
                float f10 = Float.MAX_VALUE;
                int i13 = -1;
                for (int i14 = 0; i14 < this.f40450k; i14++) {
                    p205n0.b bVar = this.f40445f[i14];
                    if (bVar.f40426a.f40479j != i.a.UNRESTRICTED && !bVar.f40431f && bVar.t(iVarB)) {
                        float fI = bVar.f40430e.i(iVarB);
                        if (fI < 0.0f) {
                            float f11 = (-bVar.f40427b) / fI;
                            if (f11 < f10) {
                                i13 = i14;
                                f10 = f11;
                            }
                        }
                    }
                }
                if (i13 > -1) {
                    p205n0.b bVar2 = this.f40445f[i13];
                    bVar2.f40426a.f40473d = -1;
                    bVar2.y(iVarB);
                    i iVar = bVar2.f40426a;
                    iVar.f40473d = i13;
                    iVar.g(bVar2);
                }
            } else {
                z11 = true;
            }
        }
        return i11;
    }

    private void C() {
        int i10 = 0;
        if (f40437r) {
            while (true) {
                p205n0.b[] bVarArr = this.f40445f;
                if (i10 >= bVarArr.length) {
                    return;
                }
                p205n0.b bVar = bVarArr[i10];
                if (bVar != null) {
                    this.f40452m.f40432a.a(bVar);
                }
                this.f40445f[i10] = null;
                i10++;
            }
        } else {
            while (true) {
                p205n0.b[] bVarArr2 = this.f40445f;
                if (i10 >= bVarArr2.length) {
                    return;
                }
                p205n0.b bVar2 = bVarArr2[i10];
                if (bVar2 != null) {
                    this.f40452m.f40433b.a(bVar2);
                }
                this.f40445f[i10] = null;
                i10++;
            }
        }
    }

    private i a(i.a aVar, String str) {
        i iVarB = this.f40452m.f40434c.b();
        if (iVarB == null) {
            iVarB = new i(aVar, str);
            iVarB.f(aVar, str);
        } else {
            iVarB.d();
            iVarB.f(aVar, str);
        }
        int i10 = this.f40454o;
        int i11 = f40436q;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            f40436q = i12;
            this.f40453n = (i[]) Arrays.copyOf(this.f40453n, i12);
        }
        i[] iVarArr = this.f40453n;
        int i13 = this.f40454o;
        this.f40454o = i13 + 1;
        iVarArr[i13] = iVarB;
        return iVarB;
    }

    private final void l(p205n0.b bVar) {
        if (f40437r) {
            p205n0.b bVar2 = this.f40445f[this.f40450k];
            if (bVar2 != null) {
                this.f40452m.f40432a.a(bVar2);
            }
        } else {
            p205n0.b bVar3 = this.f40445f[this.f40450k];
            if (bVar3 != null) {
                this.f40452m.f40433b.a(bVar3);
            }
        }
        p205n0.b[] bVarArr = this.f40445f;
        int i10 = this.f40450k;
        bVarArr[i10] = bVar;
        i iVar = bVar.f40426a;
        iVar.f40473d = i10;
        this.f40450k = i10 + 1;
        iVar.g(bVar);
    }

    private void n() {
        for (int i10 = 0; i10 < this.f40450k; i10++) {
            p205n0.b bVar = this.f40445f[i10];
            bVar.f40426a.f40475f = bVar.f40427b;
        }
    }

    public static p205n0.b s(d dVar, i iVar, i iVar2, float f10) {
        return dVar.r().j(iVar, iVar2, f10);
    }

    private int u(a aVar) {
        for (int i10 = 0; i10 < this.f40450k; i10++) {
            p205n0.b bVar = this.f40445f[i10];
            if (bVar.f40426a.f40479j != i.a.UNRESTRICTED && bVar.f40427b < 0.0f) {
                boolean z10 = false;
                int i11 = 0;
                while (!z10) {
                    i11++;
                    float f10 = Float.MAX_VALUE;
                    int i12 = -1;
                    int i13 = -1;
                    int i14 = 0;
                    int i15 = 0;
                    while (true) {
                        if (i14 >= this.f40450k) {
                            break;
                        }
                        p205n0.b bVar2 = this.f40445f[i14];
                        if (bVar2.f40426a.f40479j != i.a.UNRESTRICTED && !bVar2.f40431f && bVar2.f40427b < 0.0f) {
                            for (int i16 = 1; i16 < this.f40449j; i16++) {
                                i iVar = this.f40452m.f40435d[i16];
                                float fI = bVar2.f40430e.i(iVar);
                                if (fI > 0.0f) {
                                    for (int i17 = 0; i17 < 9; i17++) {
                                        float f11 = iVar.f40477h[i17] / fI;
                                        if ((f11 < f10 && i17 == i15) || i17 > i15) {
                                            f10 = f11;
                                            i12 = i14;
                                            i13 = i16;
                                            i15 = i17;
                                        }
                                    }
                                }
                            }
                        }
                        i14++;
                    }
                    if (i12 != -1) {
                        p205n0.b bVar3 = this.f40445f[i12];
                        bVar3.f40426a.f40473d = -1;
                        bVar3.y(this.f40452m.f40435d[i13]);
                        i iVar2 = bVar3.f40426a;
                        iVar2.f40473d = i12;
                        iVar2.g(bVar3);
                    } else {
                        z10 = true;
                    }
                    if (i11 > this.f40449j / 2) {
                        z10 = true;
                    }
                }
                return i11;
            }
        }
        return 0;
    }

    public static e w() {
        return null;
    }

    private void y() {
        int i10 = this.f40443d * 2;
        this.f40443d = i10;
        this.f40445f = (p205n0.b[]) Arrays.copyOf(this.f40445f, i10);
        c cVar = this.f40452m;
        cVar.f40435d = (i[]) Arrays.copyOf(cVar.f40435d, this.f40443d);
        int i11 = this.f40443d;
        this.f40448i = new boolean[i11];
        this.f40444e = i11;
        this.f40451l = i11;
    }

    void A(a aVar) {
        u(aVar);
        B(aVar, false);
        n();
    }

    public void D() {
        c cVar;
        int i10 = 0;
        while (true) {
            cVar = this.f40452m;
            i[] iVarArr = cVar.f40435d;
            if (i10 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i10];
            if (iVar != null) {
                iVar.d();
            }
            i10++;
        }
        cVar.f40434c.c(this.f40453n, this.f40454o);
        this.f40454o = 0;
        Arrays.fill(this.f40452m.f40435d, (Object) null);
        HashMap<String, i> map = this.f40441b;
        if (map != null) {
            map.clear();
        }
        this.f40440a = 0;
        this.f40442c.clear();
        this.f40449j = 1;
        for (int i11 = 0; i11 < this.f40450k; i11++) {
            this.f40445f[i11].f40428c = false;
        }
        C();
        this.f40450k = 0;
        if (f40437r) {
            this.f40455p = new b(this.f40452m);
        } else {
            this.f40455p = new p205n0.b(this.f40452m);
        }
    }

    public void b(e eVar, e eVar2, float f10, int i10) {
        o0.d.b bVar = o0.d.b.LEFT;
        i iVarQ = q(eVar.m(bVar));
        o0.d.b bVar2 = o0.d.b.TOP;
        i iVarQ2 = q(eVar.m(bVar2));
        o0.d.b bVar3 = o0.d.b.RIGHT;
        i iVarQ3 = q(eVar.m(bVar3));
        o0.d.b bVar4 = o0.d.b.BOTTOM;
        i iVarQ4 = q(eVar.m(bVar4));
        i iVarQ5 = q(eVar2.m(bVar));
        i iVarQ6 = q(eVar2.m(bVar2));
        i iVarQ7 = q(eVar2.m(bVar3));
        i iVarQ8 = q(eVar2.m(bVar4));
        p205n0.b bVarR = r();
        double d10 = f10;
        double d11 = i10;
        bVarR.q(iVarQ2, iVarQ4, iVarQ6, iVarQ8, (float) (Math.sin(d10) * d11));
        d(bVarR);
        p205n0.b bVarR2 = r();
        bVarR2.q(iVarQ, iVarQ3, iVarQ5, iVarQ7, (float) (Math.cos(d10) * d11));
        d(bVarR2);
    }

    public void c(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11, int i12) {
        p205n0.b bVarR = r();
        bVarR.h(iVar, iVar2, i10, f10, iVar3, iVar4, i11);
        if (i12 != 8) {
            bVarR.d(this, i12);
        }
        d(bVarR);
    }

    public void d(p205n0.b bVar) {
        i iVarW;
        if (bVar == null) {
            return;
        }
        boolean z10 = true;
        if (this.f40450k + 1 >= this.f40451l || this.f40449j + 1 >= this.f40444e) {
            y();
        }
        boolean z11 = false;
        if (!bVar.f40431f) {
            bVar.D(this);
            if (bVar.u()) {
                return;
            }
            bVar.r();
            if (bVar.f(this)) {
                i iVarP = p();
                bVar.f40426a = iVarP;
                l(bVar);
                this.f40455p.c(bVar);
                B(this.f40455p, true);
                if (iVarP.f40473d == -1) {
                    if (bVar.f40426a == iVarP && (iVarW = bVar.w(iVarP)) != null) {
                        bVar.y(iVarW);
                    }
                    if (!bVar.f40431f) {
                        bVar.f40426a.g(bVar);
                    }
                    this.f40450k--;
                }
            } else {
                z10 = false;
            }
            if (!bVar.s()) {
                return;
            } else {
                z11 = z10;
            }
        }
        if (z11) {
            return;
        }
        l(bVar);
    }

    public p205n0.b e(i iVar, i iVar2, int i10, int i11) {
        if (i11 == 8 && iVar2.f40476g && iVar.f40473d == -1) {
            iVar.e(this, iVar2.f40475f + i10);
            return null;
        }
        p205n0.b bVarR = r();
        bVarR.n(iVar, iVar2, i10);
        if (i11 != 8) {
            bVarR.d(this, i11);
        }
        d(bVarR);
        return bVarR;
    }

    public void f(i iVar, int i10) {
        int i11 = iVar.f40473d;
        if (i11 == -1) {
            iVar.e(this, i10);
            return;
        }
        if (i11 == -1) {
            p205n0.b bVarR = r();
            bVarR.i(iVar, i10);
            d(bVarR);
            return;
        }
        p205n0.b bVar = this.f40445f[i11];
        if (bVar.f40431f) {
            bVar.f40427b = i10;
            return;
        }
        if (bVar.f40430e.c() == 0) {
            bVar.f40431f = true;
            bVar.f40427b = i10;
        } else {
            p205n0.b bVarR2 = r();
            bVarR2.m(iVar, i10);
            d(bVarR2);
        }
    }

    public void g(i iVar, i iVar2, int i10, boolean z10) {
        p205n0.b bVarR = r();
        i iVarT = t();
        iVarT.f40474e = 0;
        bVarR.o(iVar, iVar2, iVarT, i10);
        d(bVarR);
    }

    public void h(i iVar, i iVar2, int i10, int i11) {
        p205n0.b bVarR = r();
        i iVarT = t();
        iVarT.f40474e = 0;
        bVarR.o(iVar, iVar2, iVarT, i10);
        if (i11 != 8) {
            m(bVarR, (int) (bVarR.f40430e.i(iVarT) * (-1.0f)), i11);
        }
        d(bVarR);
    }

    public void i(i iVar, i iVar2, int i10, boolean z10) {
        p205n0.b bVarR = r();
        i iVarT = t();
        iVarT.f40474e = 0;
        bVarR.p(iVar, iVar2, iVarT, i10);
        d(bVarR);
    }

    public void j(i iVar, i iVar2, int i10, int i11) {
        p205n0.b bVarR = r();
        i iVarT = t();
        iVarT.f40474e = 0;
        bVarR.p(iVar, iVar2, iVarT, i10);
        if (i11 != 8) {
            m(bVarR, (int) (bVarR.f40430e.i(iVarT) * (-1.0f)), i11);
        }
        d(bVarR);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f10, int i10) {
        p205n0.b bVarR = r();
        bVarR.k(iVar, iVar2, iVar3, iVar4, f10);
        if (i10 != 8) {
            bVarR.d(this, i10);
        }
        d(bVarR);
    }

    void m(p205n0.b bVar, int i10, int i11) {
        bVar.e(o(i11, null), i10);
    }

    public i o(int i10, String str) {
        if (this.f40449j + 1 >= this.f40444e) {
            y();
        }
        i iVarA = a(i.a.ERROR, str);
        int i11 = this.f40440a + 1;
        this.f40440a = i11;
        this.f40449j++;
        iVarA.f40472c = i11;
        iVarA.f40474e = i10;
        this.f40452m.f40435d[i11] = iVarA;
        this.f40442c.a(iVarA);
        return iVarA;
    }

    public i p() {
        if (this.f40449j + 1 >= this.f40444e) {
            y();
        }
        i iVarA = a(i.a.SLACK, null);
        int i10 = this.f40440a + 1;
        this.f40440a = i10;
        this.f40449j++;
        iVarA.f40472c = i10;
        this.f40452m.f40435d[i10] = iVarA;
        return iVarA;
    }

    public i q(Object obj) {
        i iVarF = null;
        if (obj == null) {
            return null;
        }
        if (this.f40449j + 1 >= this.f40444e) {
            y();
        }
        if (obj instanceof p220o0.d) {
            p220o0.d dVar = (p220o0.d) obj;
            iVarF = dVar.f();
            if (iVarF == null) {
                dVar.m(this.f40452m);
                iVarF = dVar.f();
            }
            int i10 = iVarF.f40472c;
            if (i10 == -1 || i10 > this.f40440a || this.f40452m.f40435d[i10] == null) {
                if (i10 != -1) {
                    iVarF.d();
                }
                int i11 = this.f40440a + 1;
                this.f40440a = i11;
                this.f40449j++;
                iVarF.f40472c = i11;
                iVarF.f40479j = i.a.UNRESTRICTED;
                this.f40452m.f40435d[i11] = iVarF;
            }
        }
        return iVarF;
    }

    public p205n0.b r() {
        p205n0.b bVarB;
        if (f40437r) {
            bVarB = this.f40452m.f40432a.b();
            if (bVarB == null) {
                bVarB = new b(this.f40452m);
                f40439t++;
            } else {
                bVarB.z();
            }
        } else {
            bVarB = this.f40452m.f40433b.b();
            if (bVarB == null) {
                bVarB = new p205n0.b(this.f40452m);
                f40438s++;
            } else {
                bVarB.z();
            }
        }
        i.b();
        return bVarB;
    }

    public i t() {
        if (this.f40449j + 1 >= this.f40444e) {
            y();
        }
        i iVarA = a(i.a.SLACK, null);
        int i10 = this.f40440a + 1;
        this.f40440a = i10;
        this.f40449j++;
        iVarA.f40472c = i10;
        this.f40452m.f40435d[i10] = iVarA;
        return iVarA;
    }

    public c v() {
        return this.f40452m;
    }

    public int x(Object obj) {
        i iVarF = ((p220o0.d) obj).f();
        if (iVarF != null) {
            return (int) (iVarF.f40475f + 0.5f);
        }
        return 0;
    }

    public void z() {
        if (!this.f40446g && !this.f40447h) {
            A(this.f40442c);
            return;
        }
        for (int i10 = 0; i10 < this.f40450k; i10++) {
            if (!this.f40445f[i10].f40431f) {
                A(this.f40442c);
                return;
            }
        }
        n();
    }
}
