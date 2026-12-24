package W;

import A.InterfaceC0626l0;
import A.InterfaceC0628m0;
import android.util.Rational;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p003a0.k;
import p020b0.p0;
import p020b0.r0;
import p354x.C3236g0;

/* JADX INFO: compiled from: BackupHdrProfileEncoderProfilesProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements InterfaceC0626l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0626l0 f10172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p189m.a<p0, r0> f10173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Integer, InterfaceC0628m0> f10174e = new HashMap();

    public b(InterfaceC0626l0 interfaceC0626l0, p189m.a<p0, r0> aVar) {
        this.f10172c = interfaceC0626l0;
        this.f10173d = aVar;
    }

    private InterfaceC0628m0 c(InterfaceC0628m0 interfaceC0628m0, int i10, int i11) {
        InterfaceC0628m0.c next;
        if (interfaceC0628m0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(interfaceC0628m0.d());
        Iterator<InterfaceC0628m0.c> it = interfaceC0628m0.d().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.g() != 0);
        InterfaceC0628m0.c cVarK = k(g(next, i10, i11), this.f10173d);
        if (cVarK != null) {
            arrayList.add(cVarK);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return InterfaceC0628m0.b.h(interfaceC0628m0.a(), interfaceC0628m0.b(), interfaceC0628m0.c(), arrayList);
    }

    private static int d(int i10) {
        if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            return 5;
        }
        throw new IllegalArgumentException("Unexpected HDR format: " + i10);
    }

    private static String e(int i10) {
        return InterfaceC0628m0.g(i10);
    }

    private static int f(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2) {
            return 4096;
        }
        if (i10 == 3) {
            return 8192;
        }
        if (i10 == 4) {
            return -1;
        }
        throw new IllegalArgumentException("Unexpected HDR format: " + i10);
    }

    private static InterfaceC0628m0.c g(InterfaceC0628m0.c cVar, int i10, int i11) {
        if (cVar == null) {
            return null;
        }
        int iE = cVar.e();
        String strI = cVar.i();
        int iJ = cVar.j();
        if (i10 != cVar.g()) {
            iE = d(i10);
            strI = e(iE);
            iJ = f(i10);
        }
        return InterfaceC0628m0.c.a(iE, strI, j(cVar.c(), i11, cVar.b()), cVar.f(), cVar.k(), cVar.h(), iJ, i11, cVar.d(), i10);
    }

    private InterfaceC0628m0 h(int i10) {
        if (this.f10174e.containsKey(Integer.valueOf(i10))) {
            return this.f10174e.get(Integer.valueOf(i10));
        }
        if (!this.f10172c.a(i10)) {
            return null;
        }
        InterfaceC0628m0 interfaceC0628m0C = c(this.f10172c.b(i10), 1, 10);
        this.f10174e.put(Integer.valueOf(i10), interfaceC0628m0C);
        return interfaceC0628m0C;
    }

    private static InterfaceC0628m0.c i(InterfaceC0628m0.c cVar, int i10) {
        return InterfaceC0628m0.c.a(cVar.e(), cVar.i(), i10, cVar.f(), cVar.k(), cVar.h(), cVar.j(), cVar.b(), cVar.d(), cVar.g());
    }

    private static int j(int i10, int i11, int i12) {
        if (i11 == i12) {
            return i10;
        }
        int iDoubleValue = (int) (((double) i10) * new Rational(i11, i12).doubleValue());
        if (C3236g0.f("BackupHdrProfileEncoderProfilesProvider")) {
            C3236g0.a("BackupHdrProfileEncoderProfilesProvider", String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) = %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(iDoubleValue)));
        }
        return iDoubleValue;
    }

    static InterfaceC0628m0.c k(InterfaceC0628m0.c cVar, p189m.a<p0, r0> aVar) {
        p0 p0VarF;
        r0 r0VarApply;
        if (cVar == null || (r0VarApply = aVar.apply((p0VarF = k.f(cVar)))) == null || !r0VarApply.a(cVar.k(), cVar.h())) {
            return null;
        }
        int iE = p0VarF.e();
        int iIntValue = ((Integer) r0VarApply.c().clamp(Integer.valueOf(iE))).intValue();
        return iIntValue == iE ? cVar : i(cVar, iIntValue);
    }

    @Override // A.InterfaceC0626l0
    public boolean a(int i10) {
        return this.f10172c.a(i10) && h(i10) != null;
    }

    @Override // A.InterfaceC0626l0
    public InterfaceC0628m0 b(int i10) {
        return h(i10);
    }
}
