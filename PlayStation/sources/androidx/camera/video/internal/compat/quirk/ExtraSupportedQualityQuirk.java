package androidx.camera.video.internal.compat.quirk;

import A.I;
import A.InterfaceC0626l0;
import A.InterfaceC0628m0;
import A.P0;
import K.d;
import U.K0;
import android.os.Build;
import android.util.Range;
import android.util.Size;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p003a0.k;
import p020b0.p0;
import p020b0.r0;
import p036c0.c;

/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedQualityQuirk implements P0 {
    private Map<Integer, InterfaceC0628m0> h(I i10, InterfaceC0626l0 interfaceC0626l0, p189m.a<p0, r0> aVar) {
        InterfaceC0628m0 interfaceC0628m0B;
        InterfaceC0628m0.c cVarB;
        if (!"1".equals(i10.e()) || interfaceC0626l0.a(4) || (cVarB = c.b((interfaceC0628m0B = interfaceC0626l0.b(1)))) == null) {
            return null;
        }
        Range<Integer> rangeI = i(cVarB, aVar);
        Size size = d.f4507d;
        InterfaceC0628m0.b bVarH = InterfaceC0628m0.b.h(interfaceC0628m0B.a(), interfaceC0628m0B.b(), interfaceC0628m0B.c(), Collections.singletonList(c.a(cVarB, size, rangeI)));
        HashMap map = new HashMap();
        map.put(4, bVarH);
        if (d.c(size) > d.c(new Size(cVarB.k(), cVarB.h()))) {
            map.put(1, bVarH);
        }
        return map;
    }

    private static Range<Integer> i(InterfaceC0628m0.c cVar, p189m.a<p0, r0> aVar) {
        r0 r0VarApply = aVar.apply(k.f(cVar));
        return r0VarApply != null ? r0VarApply.c() : K0.f9032b;
    }

    private static boolean j() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    static boolean k() {
        return j();
    }

    public Map<Integer, InterfaceC0628m0> g(I i10, InterfaceC0626l0 interfaceC0626l0, p189m.a<p0, r0> aVar) {
        return j() ? h(i10, interfaceC0626l0, aVar) : Collections.emptyMap();
    }
}
