package I3;

import android.graphics.Color;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: JsonUtils.java */
/* JADX INFO: loaded from: classes.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final J3.c.a f3688a = J3.c.a.a("x", "y");

    /* JADX INFO: compiled from: JsonUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3689a;

        static {
            int[] iArr = new int[J3.c.b.values().length];
            f3689a = iArr;
            try {
                iArr[J3.c.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3689a[J3.c.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3689a[J3.c.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static PointF a(J3.c cVar, float f10) {
        cVar.c();
        float fS = (float) cVar.S();
        float fS2 = (float) cVar.S();
        while (cVar.j0() != J3.c.b.END_ARRAY) {
            cVar.L0();
        }
        cVar.t();
        return new PointF(fS * f10, fS2 * f10);
    }

    private static PointF b(J3.c cVar, float f10) {
        float fS = (float) cVar.S();
        float fS2 = (float) cVar.S();
        while (cVar.D()) {
            cVar.L0();
        }
        return new PointF(fS * f10, fS2 * f10);
    }

    private static PointF c(J3.c cVar, float f10) {
        cVar.p();
        float fG = 0.0f;
        float fG2 = 0.0f;
        while (cVar.D()) {
            int iV0 = cVar.v0(f3688a);
            if (iV0 == 0) {
                fG = g(cVar);
            } else if (iV0 != 1) {
                cVar.B0();
                cVar.L0();
            } else {
                fG2 = g(cVar);
            }
        }
        cVar.A();
        return new PointF(fG * f10, fG2 * f10);
    }

    static int d(J3.c cVar) {
        cVar.c();
        int iS = (int) (cVar.S() * 255.0d);
        int iS2 = (int) (cVar.S() * 255.0d);
        int iS3 = (int) (cVar.S() * 255.0d);
        while (cVar.D()) {
            cVar.L0();
        }
        cVar.t();
        return Color.argb(255, iS, iS2, iS3);
    }

    static PointF e(J3.c cVar, float f10) {
        int i10 = a.f3689a[cVar.j0().ordinal()];
        if (i10 == 1) {
            return b(cVar, f10);
        }
        if (i10 == 2) {
            return a(cVar, f10);
        }
        if (i10 == 3) {
            return c(cVar, f10);
        }
        throw new IllegalArgumentException("Unknown point starts with " + cVar.j0());
    }

    static List<PointF> f(J3.c cVar, float f10) {
        ArrayList arrayList = new ArrayList();
        cVar.c();
        while (cVar.j0() == J3.c.b.BEGIN_ARRAY) {
            cVar.c();
            arrayList.add(e(cVar, f10));
            cVar.t();
        }
        cVar.t();
        return arrayList;
    }

    static float g(J3.c cVar) {
        J3.c.b bVarJ0 = cVar.j0();
        int i10 = a.f3689a[bVarJ0.ordinal()];
        if (i10 == 1) {
            return (float) cVar.S();
        }
        if (i10 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + bVarJ0);
        }
        cVar.c();
        float fS = (float) cVar.S();
        while (cVar.D()) {
            cVar.L0();
        }
        cVar.t();
        return fS;
    }
}
