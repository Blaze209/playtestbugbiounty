package p203md;

import Md.K0;
import Qd.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.l;
import p081ed.I;
import p277rc.C3181o;
import p277rc.Q;
import p323ud.c;

/* JADX INFO: compiled from: typeEnhancementUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l0 {
    public static final C2993h a(C2993h c2993h, Collection<C2993h> superQualifiers, boolean z10, boolean z11, boolean z12) {
        EnumC2996k enumC2996kE;
        boolean z13;
        l.g(c2993h, "<this>");
        l.g(superQualifiers, "superQualifiers");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = superQualifiers.iterator();
        while (it.hasNext()) {
            EnumC2996k enumC2996kB = b((C2993h) it.next());
            if (enumC2996kB != null) {
                arrayList.add(enumC2996kB);
            }
        }
        EnumC2996k enumC2996kE2 = e(C3181o.T0(arrayList), b(c2993h), z10);
        if (enumC2996kE2 == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = superQualifiers.iterator();
            while (it2.hasNext()) {
                EnumC2996k enumC2996kF = ((C2993h) it2.next()).f();
                if (enumC2996kF != null) {
                    arrayList2.add(enumC2996kF);
                }
            }
            enumC2996kE = e(C3181o.T0(arrayList2), c2993h.f(), z10);
        } else {
            enumC2996kE = enumC2996kE2;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = superQualifiers.iterator();
        while (it3.hasNext()) {
            EnumC2994i enumC2994iE = ((C2993h) it3.next()).e();
            if (enumC2994iE != null) {
                arrayList3.add(enumC2994iE);
            }
        }
        EnumC2994i enumC2994i = (EnumC2994i) d(C3181o.T0(arrayList3), EnumC2994i.MUTABLE, EnumC2994i.READ_ONLY, c2993h.e(), z10);
        EnumC2996k enumC2996k = null;
        if (enumC2996kE != null && !z12 && (!z11 || enumC2996kE != EnumC2996k.NULLABLE)) {
            enumC2996k = enumC2996kE;
        }
        boolean z14 = false;
        if (enumC2996k != EnumC2996k.NOT_NULL) {
            z13 = false;
        } else {
            if (!c2993h.d()) {
                if (!superQualifiers.isEmpty()) {
                    Iterator<T> it4 = superQualifiers.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (((C2993h) it4.next()).d()) {
                            }
                        }
                    }
                }
                z13 = false;
            }
            z13 = true;
        }
        if (enumC2996k != null && enumC2996kE2 != enumC2996kE) {
            z14 = true;
        }
        return new C2993h(enumC2996k, enumC2994i, z13, z14);
    }

    private static final EnumC2996k b(C2993h c2993h) {
        if (c2993h.g()) {
            return null;
        }
        return c2993h.f();
    }

    public static final boolean c(K0 k10, i type) {
        l.g(k10, "<this>");
        l.g(type, "type");
        c ENHANCED_NULLABILITY_ANNOTATION = I.f32148v;
        l.f(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return k10.k0(type, ENHANCED_NULLABILITY_ANNOTATION);
    }

    private static final <T> T d(Set<? extends T> set, T t10, T t11, T t12, boolean z10) {
        Set<? extends T> setT0;
        T t13;
        if (!z10) {
            if (t12 != null && (setT0 = C3181o.T0(Q.l(set, t12))) != null) {
                set = setT0;
            }
            return (T) C3181o.E0(set);
        }
        if (set.contains(t10)) {
            t13 = t10;
        } else {
            t13 = set.contains(t11) ? t11 : null;
        }
        if (l.c(t13, t10) && l.c(t12, t11)) {
            return null;
        }
        return t12 == null ? t13 : t12;
    }

    private static final EnumC2996k e(Set<? extends EnumC2996k> set, EnumC2996k enumC2996k, boolean z10) {
        EnumC2996k enumC2996k2 = EnumC2996k.FORCE_FLEXIBILITY;
        return enumC2996k == enumC2996k2 ? enumC2996k2 : (EnumC2996k) d(set, EnumC2996k.NOT_NULL, EnumC2996k.NULLABLE, enumC2996k, z10);
    }
}
