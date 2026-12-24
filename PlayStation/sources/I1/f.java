package I1;

import T8.AbstractC1093y;
import T8.e0;
import p037c1.C;

/* JADX INFO: compiled from: ListChunk.java */
/* JADX INFO: loaded from: classes.dex */
final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1093y<a> f3625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3626b;

    private f(int i10, AbstractC1093y<a> abstractC1093y) {
        this.f3626b = i10;
        this.f3625a = abstractC1093y;
    }

    private static a a(int i10, int i11, C c10) {
        switch (i10) {
            case 1718776947:
                return g.d(i11, c10);
            case 1751742049:
                return c.b(c10);
            case 1752331379:
                return d.c(c10);
            case 1852994675:
                return h.a(c10);
            default:
                return null;
        }
    }

    public static f c(int i10, C c10) {
        AbstractC1093y.a aVar = new AbstractC1093y.a();
        int iG = c10.g();
        int iB = -2;
        while (c10.a() > 8) {
            int iU = c10.u();
            int iF = c10.f() + c10.u();
            c10.T(iF);
            a aVarC = iU == 1414744396 ? c(c10.u(), c10) : a(iU, iB, c10);
            if (aVarC != null) {
                if (aVarC.getType() == 1752331379) {
                    iB = ((d) aVarC).b();
                }
                aVar.a(aVarC);
            }
            c10.U(iF);
            c10.T(iG);
        }
        return new f(i10, aVar.k());
    }

    public <T extends a> T b(Class<T> cls) {
        e0<a> it = this.f3625a.iterator();
        while (it.hasNext()) {
            T t10 = (T) it.next();
            if (t10.getClass() == cls) {
                return t10;
            }
        }
        return null;
    }

    @Override // I1.a
    public int getType() {
        return this.f3626b;
    }
}
