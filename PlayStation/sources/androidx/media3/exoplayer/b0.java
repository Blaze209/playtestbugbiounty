package androidx.media3.exoplayer;

import T8.AbstractC1093y;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import p037c1.C1774a;
import p037c1.InterfaceC1787n;
import p161k1.InterfaceC2855a;

/* JADX INFO: compiled from: MediaPeriodQueue.java */
/* JADX INFO: loaded from: classes.dex */
final class b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2855a f17561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC1787n f17562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Y.a f17563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f17564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f17566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Y f17567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Y f17568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Y f17569k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f17570l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Object f17571m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f17572n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ExoPlayer.c f17573o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Z0.Y.b f17559a = new Z0.Y.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Z0.Y.d f17560b = new Z0.Y.d();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<Y> f17574p = new ArrayList();

    public b0(InterfaceC2855a interfaceC2855a, InterfaceC1787n interfaceC1787n, Y.a aVar, ExoPlayer.c cVar) {
        this.f17561c = interfaceC2855a;
        this.f17562d = interfaceC1787n;
        this.f17563e = aVar;
        this.f17573o = cVar;
    }

    private boolean A(Z0.Y y10, x1.D.b bVar) {
        if (y(bVar)) {
            return y10.r(y10.l(bVar.f48796a, this.f17559a).f12002c, this.f17560b).f12041o == y10.f(bVar.f48796a);
        }
        return false;
    }

    private static boolean C(Z0.Y.b bVar) {
        int iE = bVar.e();
        if (iE == 0) {
            return false;
        }
        if ((iE == 1 && bVar.t(0)) || !bVar.u(bVar.r())) {
            return false;
        }
        long jK = 0;
        if (bVar.g(0L) != -1) {
            return false;
        }
        if (bVar.f12003d == 0) {
            return true;
        }
        int i10 = iE - (bVar.t(iE + (-1)) ? 2 : 1);
        for (int i11 = 0; i11 <= i10; i11++) {
            jK += bVar.k(i11);
        }
        return bVar.f12003d <= jK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(AbstractC1093y.a aVar, x1.D.b bVar) {
        this.f17561c.H(aVar.k(), bVar);
    }

    private void E() {
        final AbstractC1093y.a aVarS = AbstractC1093y.s();
        for (Y yK = this.f17567i; yK != null; yK = yK.k()) {
            aVarS.a(yK.f17529f.f17539a);
        }
        Y y10 = this.f17568j;
        final x1.D.b bVar = y10 == null ? null : y10.f17529f.f17539a;
        this.f17562d.c(new Runnable() { // from class: androidx.media3.exoplayer.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f17554q.D(aVarS, bVar);
            }
        });
    }

    private void G(List<Y> list) {
        for (int i10 = 0; i10 < this.f17574p.size(); i10++) {
            this.f17574p.get(i10).v();
        }
        this.f17574p = list;
    }

    private Y J(Z z10) {
        for (int i10 = 0; i10 < this.f17574p.size(); i10++) {
            if (this.f17574p.get(i10).d(z10)) {
                return this.f17574p.remove(i10);
            }
        }
        return null;
    }

    private static x1.D.b K(Z0.Y y10, Object obj, long j10, long j11, Z0.Y.d dVar, Z0.Y.b bVar) {
        y10.l(obj, bVar);
        y10.r(bVar.f12002c, dVar);
        Object objF = obj;
        for (int iF = y10.f(obj); C(bVar) && iF <= dVar.f12041o; iF++) {
            y10.k(iF, bVar, true);
            objF = C1774a.f(bVar.f12001b);
        }
        y10.l(objF, bVar);
        int iG = bVar.g(j10);
        return iG == -1 ? new x1.D.b(objF, j11, bVar.f(j10)) : new x1.D.b(objF, iG, bVar.n(iG), j11);
    }

    private long M(Z0.Y y10, Object obj) {
        int iF;
        int i10 = y10.l(obj, this.f17559a).f12002c;
        Object obj2 = this.f17571m;
        if (obj2 != null && (iF = y10.f(obj2)) != -1 && y10.j(iF, this.f17559a).f12002c == i10) {
            return this.f17572n;
        }
        for (Y yK = this.f17567i; yK != null; yK = yK.k()) {
            if (yK.f17525b.equals(obj)) {
                return yK.f17529f.f17539a.f48799d;
            }
        }
        for (Y yK2 = this.f17567i; yK2 != null; yK2 = yK2.k()) {
            int iF2 = y10.f(yK2.f17525b);
            if (iF2 != -1 && y10.j(iF2, this.f17559a).f12002c == i10) {
                return yK2.f17529f.f17539a.f48799d;
            }
        }
        long jN = N(obj);
        if (jN != -1) {
            return jN;
        }
        long j10 = this.f17564f;
        this.f17564f = 1 + j10;
        if (this.f17567i == null) {
            this.f17571m = obj;
            this.f17572n = j10;
        }
        return j10;
    }

    private long N(Object obj) {
        for (int i10 = 0; i10 < this.f17574p.size(); i10++) {
            Y y10 = this.f17574p.get(i10);
            if (y10.f17525b.equals(obj)) {
                return y10.f17529f.f17539a.f48799d;
            }
        }
        return -1L;
    }

    private boolean P(Z0.Y y10) {
        Y yK = this.f17567i;
        if (yK == null) {
            return true;
        }
        int iF = y10.f(yK.f17525b);
        while (true) {
            iF = y10.h(iF, this.f17559a, this.f17560b, this.f17565g, this.f17566h);
            while (((Y) C1774a.f(yK)).k() != null && !yK.f17529f.f17545g) {
                yK = yK.k();
            }
            Y yK2 = yK.k();
            if (iF == -1 || yK2 == null || y10.f(yK2.f17525b) != iF) {
                break;
            }
            yK = yK2;
        }
        boolean zI = I(yK);
        yK.f17529f = v(y10, yK.f17529f);
        return !zI;
    }

    static boolean d(long j10, long j11) {
        return j10 == -9223372036854775807L || j10 == j11;
    }

    private boolean e(Z z10, Z z11) {
        return z10.f17540b == z11.f17540b && z10.f17539a.equals(z11.f17539a);
    }

    private Pair<Object, Long> h(Z0.Y y10, Object obj, long j10) {
        int i10 = y10.i(y10.l(obj, this.f17559a).f12002c, this.f17565g, this.f17566h);
        if (i10 != -1) {
            return y10.o(this.f17560b, this.f17559a, i10, -9223372036854775807L, j10);
        }
        return null;
    }

    private Z i(r0 r0Var) {
        return n(r0Var.f18082a, r0Var.f18083b, r0Var.f18084c, r0Var.f18100s);
    }

    private Z j(Z0.Y y10, Y y11, long j10) {
        long j11;
        long j12;
        Object obj;
        long j13;
        long j14;
        long jN;
        Z z10 = y11.f17529f;
        int iH = y10.h(y10.f(z10.f17539a.f48796a), this.f17559a, this.f17560b, this.f17565g, this.f17566h);
        if (iH == -1) {
            return null;
        }
        int i10 = y10.k(iH, this.f17559a, true).f12002c;
        Object objF = C1774a.f(this.f17559a.f12001b);
        long j15 = z10.f17539a.f48799d;
        if (y10.r(i10, this.f17560b).f12040n == iH) {
            Pair<Object, Long> pairO = y10.o(this.f17560b, this.f17559a, i10, -9223372036854775807L, Math.max(0L, j10));
            if (pairO == null) {
                return null;
            }
            Object obj2 = pairO.first;
            long jLongValue = ((Long) pairO.second).longValue();
            Y yK = y11.k();
            if (yK == null || !yK.f17525b.equals(obj2)) {
                jN = N(obj2);
                if (jN == -1) {
                    jN = this.f17564f;
                    this.f17564f = 1 + jN;
                }
            } else {
                jN = yK.f17529f.f17539a.f48799d;
            }
            j11 = jN;
            j12 = -9223372036854775807L;
            obj = obj2;
            j13 = jLongValue;
        } else {
            j11 = j15;
            j12 = 0;
            obj = objF;
            j13 = 0;
        }
        x1.D.b bVarK = K(y10, obj, j13, j11, this.f17560b, this.f17559a);
        if (j12 == -9223372036854775807L || z10.f17541c == -9223372036854775807L) {
            j14 = j13;
        } else {
            boolean zW = w(z10.f17539a.f48796a, y10);
            if (bVarK.b() && zW) {
                j12 = z10.f17541c;
            } else if (zW) {
                j14 = z10.f17541c;
            }
            j14 = j13;
        }
        return n(y10, bVarK, j12, j14);
    }

    private Z k(Z0.Y y10, Y y11, long j10) {
        Z z10 = y11.f17529f;
        long jM = (y11.m() + z10.f17543e) - j10;
        return z10.f17545g ? j(y10, y11, jM) : l(y10, y11, jM);
    }

    private Z l(Z0.Y y10, Y y11, long j10) {
        Z z10 = y11.f17529f;
        x1.D.b bVar = z10.f17539a;
        y10.l(bVar.f48796a, this.f17559a);
        if (!bVar.b()) {
            int i10 = bVar.f48800e;
            if (i10 != -1 && this.f17559a.t(i10)) {
                return j(y10, y11, j10);
            }
            int iN = this.f17559a.n(bVar.f48800e);
            boolean z11 = this.f17559a.u(bVar.f48800e) && this.f17559a.j(bVar.f48800e, iN) == 3;
            if (iN == this.f17559a.c(bVar.f48800e) || z11) {
                return p(y10, bVar.f48796a, r(y10, bVar.f48796a, bVar.f48800e), z10.f17543e, bVar.f48799d);
            }
            return o(y10, bVar.f48796a, bVar.f48800e, iN, z10.f17543e, bVar.f48799d);
        }
        int i11 = bVar.f48797b;
        int iC = this.f17559a.c(i11);
        if (iC == -1) {
            return null;
        }
        int iO = this.f17559a.o(i11, bVar.f48798c);
        if (iO < iC) {
            return o(y10, bVar.f48796a, i11, iO, z10.f17541c, bVar.f48799d);
        }
        long jLongValue = z10.f17541c;
        if (jLongValue == -9223372036854775807L) {
            Z0.Y.d dVar = this.f17560b;
            Z0.Y.b bVar2 = this.f17559a;
            Pair<Object, Long> pairO = y10.o(dVar, bVar2, bVar2.f12002c, -9223372036854775807L, Math.max(0L, j10));
            if (pairO == null) {
                return null;
            }
            jLongValue = ((Long) pairO.second).longValue();
        }
        return p(y10, bVar.f48796a, Math.max(r(y10, bVar.f48796a, bVar.f48797b), jLongValue), z10.f17541c, bVar.f48799d);
    }

    private Z n(Z0.Y y10, x1.D.b bVar, long j10, long j11) {
        y10.l(bVar.f48796a, this.f17559a);
        return bVar.b() ? o(y10, bVar.f48796a, bVar.f48797b, bVar.f48798c, j10, bVar.f48799d) : p(y10, bVar.f48796a, j11, j10, bVar.f48799d);
    }

    private Z o(Z0.Y y10, Object obj, int i10, int i11, long j10, long j11) {
        x1.D.b bVar = new x1.D.b(obj, i10, i11, j11);
        long jD = y10.l(bVar.f48796a, this.f17559a).d(bVar.f48797b, bVar.f48798c);
        long jI = i11 == this.f17559a.n(i10) ? this.f17559a.i() : 0L;
        return new Z(bVar, (jD == -9223372036854775807L || jI < jD) ? jI : Math.max(0L, jD - 1), j10, -9223372036854775807L, jD, this.f17559a.u(bVar.f48797b), false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ba  */
    private Z p(Z0.Y y10, Object obj, long j10, long j11, long j12) {
        boolean z10;
        long j13;
        long jH;
        long j14;
        long jMax = j10;
        y10.l(obj, this.f17559a);
        int iF = this.f17559a.f(jMax);
        boolean z11 = iF != -1 && this.f17559a.t(iF);
        if (iF == -1) {
            if (this.f17559a.e() > 0) {
                Z0.Y.b bVar = this.f17559a;
                if (bVar.u(bVar.r())) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
        } else if (this.f17559a.u(iF)) {
            long jH2 = this.f17559a.h(iF);
            Z0.Y.b bVar2 = this.f17559a;
            if (jH2 == bVar2.f12003d && bVar2.s(iF)) {
                z10 = true;
                iF = -1;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        x1.D.b bVar3 = new x1.D.b(obj, j12, iF);
        boolean zY = y(bVar3);
        boolean zA = A(y10, bVar3);
        boolean z12 = z(y10, bVar3, zY);
        boolean z13 = (iF == -1 || !this.f17559a.u(iF) || z11) ? false : true;
        if (iF == -1 || z11) {
            if (z10) {
                jH = this.f17559a.f12003d;
            } else {
                j13 = -9223372036854775807L;
            }
            if (j13 != -9223372036854775807L || j13 == Long.MIN_VALUE) {
                j14 = this.f17559a.f12003d;
            } else {
                j14 = j13;
            }
            if (j14 != -9223372036854775807L && jMax >= j14) {
                jMax = Math.max(0L, j14 - ((long) ((z12 && z10) ? 0 : 1)));
            }
            return new Z(bVar3, jMax, j11, j13, j14, z13, zY, zA, z12);
        }
        jH = this.f17559a.h(iF);
        j13 = jH;
        if (j13 != -9223372036854775807L) {
            j14 = this.f17559a.f12003d;
        } else {
            j14 = this.f17559a.f12003d;
        }
        if (j14 != -9223372036854775807L) {
            jMax = Math.max(0L, j14 - ((long) ((z12 && z10) ? 0 : 1)));
        }
        return new Z(bVar3, jMax, j11, j13, j14, z13, zY, zA, z12);
    }

    private Z q(Z0.Y y10, Object obj, long j10, long j11) {
        x1.D.b bVarK = K(y10, obj, j10, j11, this.f17560b, this.f17559a);
        return bVarK.b() ? o(y10, bVarK.f48796a, bVarK.f48797b, bVarK.f48798c, j10, bVarK.f48799d) : p(y10, bVarK.f48796a, j10, -9223372036854775807L, bVarK.f48799d);
    }

    private long r(Z0.Y y10, Object obj, int i10) {
        y10.l(obj, this.f17559a);
        long jH = this.f17559a.h(i10);
        return jH == Long.MIN_VALUE ? this.f17559a.f12003d : jH + this.f17559a.k(i10);
    }

    private boolean w(Object obj, Z0.Y y10) {
        int iE = y10.l(obj, this.f17559a).e();
        int iR = this.f17559a.r();
        return iE > 0 && this.f17559a.u(iR) && (iE > 1 || this.f17559a.h(iR) != Long.MIN_VALUE);
    }

    private boolean y(x1.D.b bVar) {
        return !bVar.b() && bVar.f48800e == -1;
    }

    private boolean z(Z0.Y y10, x1.D.b bVar, boolean z10) {
        int iF = y10.f(bVar.f48796a);
        return !y10.r(y10.j(iF, this.f17559a).f12002c, this.f17560b).f12035i && y10.v(iF, this.f17559a, this.f17560b, this.f17565g, this.f17566h) && z10;
    }

    public boolean B(p356x1.C c10) {
        Y y10 = this.f17569k;
        return y10 != null && y10.f17524a == c10;
    }

    public void F(long j10) {
        Y y10 = this.f17569k;
        if (y10 != null) {
            y10.u(j10);
        }
    }

    public void H() {
        if (this.f17574p.isEmpty()) {
            return;
        }
        G(new ArrayList());
    }

    public boolean I(Y y10) {
        C1774a.j(y10);
        boolean z10 = false;
        if (y10.equals(this.f17569k)) {
            return false;
        }
        this.f17569k = y10;
        while (y10.k() != null) {
            y10 = (Y) C1774a.f(y10.k());
            if (y10 == this.f17568j) {
                this.f17568j = this.f17567i;
                z10 = true;
            }
            y10.v();
            this.f17570l--;
        }
        ((Y) C1774a.f(this.f17569k)).y(null);
        E();
        return z10;
    }

    public x1.D.b L(Z0.Y y10, Object obj, long j10) {
        long jM = M(y10, obj);
        y10.l(obj, this.f17559a);
        y10.r(this.f17559a.f12002c, this.f17560b);
        boolean z10 = false;
        for (int iF = y10.f(obj); iF >= this.f17560b.f12040n; iF--) {
            y10.k(iF, this.f17559a, true);
            boolean z11 = this.f17559a.e() > 0;
            z10 |= z11;
            Z0.Y.b bVar = this.f17559a;
            if (bVar.g(bVar.f12003d) != -1) {
                obj = C1774a.f(this.f17559a.f12001b);
            }
            if (z10 && (!z11 || this.f17559a.f12003d != 0)) {
                break;
            }
        }
        return K(y10, obj, j10, jM, this.f17560b, this.f17559a);
    }

    public boolean O() {
        Y y10 = this.f17569k;
        return y10 == null || (!y10.f17529f.f17547i && y10.s() && this.f17569k.f17529f.f17543e != -9223372036854775807L && this.f17570l < 100);
    }

    public void Q(Z0.Y y10, ExoPlayer.c cVar) {
        this.f17573o = cVar;
        x(y10);
    }

    public boolean R(Z0.Y y10, long j10, long j11) {
        Z zV;
        Y yK = this.f17567i;
        Y y11 = null;
        while (yK != null) {
            Z z10 = yK.f17529f;
            if (y11 == null) {
                zV = v(y10, z10);
            } else {
                Z zK = k(y10, y11, j10);
                if (zK == null) {
                    return !I(y11);
                }
                if (!e(z10, zK)) {
                    return !I(y11);
                }
                zV = zK;
            }
            yK.f17529f = zV.a(z10.f17541c);
            if (!d(z10.f17543e, zV.f17543e)) {
                yK.C();
                long j12 = zV.f17543e;
                return (I(yK) || (yK == this.f17568j && !yK.f17529f.f17544f && ((j11 > Long.MIN_VALUE ? 1 : (j11 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j11 > ((j12 > (-9223372036854775807L) ? 1 : (j12 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : yK.B(j12)) ? 1 : (j11 == ((j12 > (-9223372036854775807L) ? 1 : (j12 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : yK.B(j12)) ? 0 : -1)) >= 0))) ? false : true;
            }
            y11 = yK;
            yK = yK.k();
        }
        return true;
    }

    public boolean S(Z0.Y y10, int i10) {
        this.f17565g = i10;
        return P(y10);
    }

    public boolean T(Z0.Y y10, boolean z10) {
        this.f17566h = z10;
        return P(y10);
    }

    public Y b() {
        Y y10 = this.f17567i;
        if (y10 == null) {
            return null;
        }
        if (y10 == this.f17568j) {
            this.f17568j = y10.k();
        }
        this.f17567i.v();
        int i10 = this.f17570l - 1;
        this.f17570l = i10;
        if (i10 == 0) {
            this.f17569k = null;
            Y y11 = this.f17567i;
            this.f17571m = y11.f17525b;
            this.f17572n = y11.f17529f.f17539a.f48799d;
        }
        this.f17567i = this.f17567i.k();
        E();
        return this.f17567i;
    }

    public Y c() {
        this.f17568j = ((Y) C1774a.j(this.f17568j)).k();
        E();
        return (Y) C1774a.j(this.f17568j);
    }

    public void f() {
        if (this.f17570l == 0) {
            return;
        }
        Y yK = (Y) C1774a.j(this.f17567i);
        this.f17571m = yK.f17525b;
        this.f17572n = yK.f17529f.f17539a.f48799d;
        while (yK != null) {
            yK.v();
            yK = yK.k();
        }
        this.f17567i = null;
        this.f17569k = null;
        this.f17568j = null;
        this.f17570l = 0;
        E();
    }

    public Y g(Z z10) {
        Y y10 = this.f17569k;
        long jM = y10 == null ? 1000000000000L : (y10.m() + this.f17569k.f17529f.f17543e) - z10.f17540b;
        Y yJ = J(z10);
        if (yJ == null) {
            yJ = this.f17563e.a(z10, jM);
        } else {
            yJ.f17529f = z10;
            yJ.z(jM);
        }
        Y y11 = this.f17569k;
        if (y11 != null) {
            y11.y(yJ);
        } else {
            this.f17567i = yJ;
            this.f17568j = yJ;
        }
        this.f17571m = null;
        this.f17569k = yJ;
        this.f17570l++;
        E();
        return yJ;
    }

    public Y m() {
        return this.f17569k;
    }

    public Z s(long j10, r0 r0Var) {
        Y y10 = this.f17569k;
        return y10 == null ? i(r0Var) : k(r0Var.f18082a, y10, j10);
    }

    public Y t() {
        return this.f17567i;
    }

    public Y u() {
        return this.f17568j;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    public Z v(Z0.Y y10, Z z10) {
        long jM;
        long j10;
        int i10;
        boolean zU;
        int i11;
        x1.D.b bVar = z10.f17539a;
        boolean zY = y(bVar);
        boolean zA = A(y10, bVar);
        boolean z11 = z(y10, bVar, zY);
        y10.l(z10.f17539a.f48796a, this.f17559a);
        long jH = (bVar.b() || (i11 = bVar.f48800e) == -1) ? -9223372036854775807L : this.f17559a.h(i11);
        if (!bVar.b()) {
            if (jH == -9223372036854775807L || jH == Long.MIN_VALUE) {
                jM = this.f17559a.m();
            } else {
                j10 = jH;
            }
            if (bVar.b()) {
                zU = this.f17559a.u(bVar.f48797b);
            } else {
                i10 = bVar.f48800e;
                if (i10 == -1 && this.f17559a.u(i10)) {
                    zU = true;
                } else {
                    zU = false;
                }
            }
            return new Z(bVar, z10.f17540b, z10.f17541c, jH, j10, zU, zY, zA, z11);
        }
        jM = this.f17559a.d(bVar.f48797b, bVar.f48798c);
        j10 = jM;
        if (bVar.b()) {
            zU = this.f17559a.u(bVar.f48797b);
        } else {
            i10 = bVar.f48800e;
            if (i10 == -1) {
                zU = false;
            } else {
                zU = false;
            }
        }
        return new Z(bVar, z10.f17540b, z10.f17541c, jH, j10, zU, zY, zA, z11);
    }

    public void x(Z0.Y y10) {
        Y y11;
        if (this.f17573o.f17328a == -9223372036854775807L || (y11 = this.f17569k) == null) {
            H();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Pair<Object, Long> pairH = h(y10, y11.f17529f.f17539a.f48796a, 0L);
        if (pairH != null && !y10.r(y10.l(pairH.first, this.f17559a).f12002c, this.f17560b).g()) {
            long jN = N(pairH.first);
            if (jN == -1) {
                jN = this.f17564f;
                this.f17564f = 1 + jN;
            }
            Z zQ = q(y10, pairH.first, ((Long) pairH.second).longValue(), jN);
            Y yJ = J(zQ);
            if (yJ == null) {
                yJ = this.f17563e.a(zQ, (y11.m() + y11.f17529f.f17543e) - zQ.f17540b);
            }
            arrayList.add(yJ);
        }
        G(arrayList);
    }
}
