package p146j1;

import Z0.Y;
import android.util.Pair;
import p037c1.C1774a;
import p356x1.d0;

/* JADX INFO: compiled from: AbstractConcatenatedTimeline.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends Y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f37474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d0 f37475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f37476g;

    public a(boolean z10, d0 d0Var) {
        this.f37476g = z10;
        this.f37475f = d0Var;
        this.f37474e = d0Var.getLength();
    }

    public static Object A(Object obj) {
        return ((Pair) obj).second;
    }

    public static Object B(Object obj) {
        return ((Pair) obj).first;
    }

    public static Object D(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    private int G(int i10, boolean z10) {
        if (z10) {
            return this.f37475f.d(i10);
        }
        if (i10 < this.f37474e - 1) {
            return i10 + 1;
        }
        return -1;
    }

    private int H(int i10, boolean z10) {
        if (z10) {
            return this.f37475f.c(i10);
        }
        if (i10 > 0) {
            return i10 - 1;
        }
        return -1;
    }

    protected abstract Object C(int i10);

    protected abstract int E(int i10);

    protected abstract int F(int i10);

    protected abstract Y I(int i10);

    @Override // Z0.Y
    public int e(boolean z10) {
        if (this.f37474e == 0) {
            return -1;
        }
        if (this.f37476g) {
            z10 = false;
        }
        int iB = z10 ? this.f37475f.b() : 0;
        while (I(iB).u()) {
            iB = G(iB, z10);
            if (iB == -1) {
                return -1;
            }
        }
        return F(iB) + I(iB).e(z10);
    }

    @Override // Z0.Y
    public final int f(Object obj) {
        int iF;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objB = B(obj);
        Object objA = A(obj);
        int iX = x(objB);
        if (iX == -1 || (iF = I(iX).f(objA)) == -1) {
            return -1;
        }
        return E(iX) + iF;
    }

    @Override // Z0.Y
    public int g(boolean z10) {
        int i10 = this.f37474e;
        if (i10 == 0) {
            return -1;
        }
        if (this.f37476g) {
            z10 = false;
        }
        int iF = z10 ? this.f37475f.f() : i10 - 1;
        while (I(iF).u()) {
            iF = H(iF, z10);
            if (iF == -1) {
                return -1;
            }
        }
        return F(iF) + I(iF).g(z10);
    }

    @Override // Z0.Y
    public int i(int i10, int i11, boolean z10) {
        if (this.f37476g) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        int iZ = z(i10);
        int iF = F(iZ);
        int i12 = I(iZ).i(i10 - iF, i11 != 2 ? i11 : 0, z10);
        if (i12 != -1) {
            return iF + i12;
        }
        int iG = G(iZ, z10);
        while (iG != -1 && I(iG).u()) {
            iG = G(iG, z10);
        }
        if (iG != -1) {
            return F(iG) + I(iG).e(z10);
        }
        if (i11 == 2) {
            return e(z10);
        }
        return -1;
    }

    @Override // Z0.Y
    public final Y.b k(int i10, Y.b bVar, boolean z10) {
        int iY = y(i10);
        int iF = F(iY);
        I(iY).k(i10 - E(iY), bVar, z10);
        bVar.f12002c += iF;
        if (z10) {
            bVar.f12001b = D(C(iY), C1774a.f(bVar.f12001b));
        }
        return bVar;
    }

    @Override // Z0.Y
    public final Y.b l(Object obj, Y.b bVar) {
        Object objB = B(obj);
        Object objA = A(obj);
        int iX = x(objB);
        int iF = F(iX);
        I(iX).l(objA, bVar);
        bVar.f12002c += iF;
        bVar.f12001b = obj;
        return bVar;
    }

    @Override // Z0.Y
    public int p(int i10, int i11, boolean z10) {
        if (this.f37476g) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        int iZ = z(i10);
        int iF = F(iZ);
        int iP = I(iZ).p(i10 - iF, i11 != 2 ? i11 : 0, z10);
        if (iP != -1) {
            return iF + iP;
        }
        int iH = H(iZ, z10);
        while (iH != -1 && I(iH).u()) {
            iH = H(iH, z10);
        }
        if (iH != -1) {
            return F(iH) + I(iH).g(z10);
        }
        if (i11 == 2) {
            return g(z10);
        }
        return -1;
    }

    @Override // Z0.Y
    public final Object q(int i10) {
        int iY = y(i10);
        return D(C(iY), I(iY).q(i10 - E(iY)));
    }

    @Override // Z0.Y
    public final Y.d s(int i10, Y.d dVar, long j10) {
        int iZ = z(i10);
        int iF = F(iZ);
        int iE = E(iZ);
        I(iZ).s(i10 - iF, dVar, j10);
        Object objC = C(iZ);
        if (!Y.d.f12017q.equals(dVar.f12027a)) {
            objC = D(objC, dVar.f12027a);
        }
        dVar.f12027a = objC;
        dVar.f12040n += iE;
        dVar.f12041o += iE;
        return dVar;
    }

    protected abstract int x(Object obj);

    protected abstract int y(int i10);

    protected abstract int z(int i10);
}
