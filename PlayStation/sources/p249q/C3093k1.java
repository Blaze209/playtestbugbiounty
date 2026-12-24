package p249q;

import A.AbstractC0603a;
import A.q1;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p264r.B;
import p279s.d;
import p279s.g;
import p340w0.f;
import p354x.C;
import p354x.C3236g0;

/* JADX INFO: renamed from: q.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DynamicRangeResolver.java */
/* JADX INFO: loaded from: classes.dex */
final class C3093k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f44427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f44428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f44429c;

    /* JADX INFO: renamed from: q.k1$a */
    /* JADX INFO: compiled from: DynamicRangeResolver.java */
    static final class a {
        static C a(B b10) {
            Long l10 = (Long) b10.a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
            if (l10 != null) {
                return d.b(l10.longValue());
            }
            return null;
        }
    }

    C3093k1(B b10) {
        this.f44427a = b10;
        this.f44428b = g.a(b10);
        int[] iArr = (int[]) b10.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z10 = false;
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == 18) {
                    z10 = true;
                    break;
                }
            }
        }
        this.f44429c = z10;
    }

    private static boolean a(C c10, C c11) {
        f.j(c11.e(), "Fully specified range is not actually fully specified.");
        if (c10.b() == 2 && c11.b() == 1) {
            return false;
        }
        if (c10.b() == 2 || c10.b() == 0 || c10.b() == c11.b()) {
            return c10.a() == 0 || c10.a() == c11.a();
        }
        return false;
    }

    private static boolean b(C c10, C c11, Set<C> set) {
        if (set.contains(c11)) {
            return a(c10, c11);
        }
        C3236g0.a("DynamicRangeResolver", String.format("Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  %s\nCandidate dynamic range:\n  %s", c10, c11));
        return false;
    }

    private static C c(C c10, Collection<C> collection, Set<C> set) {
        if (c10.b() == 1) {
            return null;
        }
        for (C c11 : collection) {
            f.h(c11, "Fully specified DynamicRange cannot be null.");
            int iB = c11.b();
            f.j(c11.e(), "Fully specified DynamicRange must have fully defined encoding.");
            if (iB != 1 && b(c10, c11, set)) {
                return c11;
            }
        }
        return null;
    }

    private static boolean e(C c10) {
        return Objects.equals(c10, C.f48429c);
    }

    private static boolean f(C c10) {
        return c10.b() == 2 || (c10.b() != 0 && c10.a() == 0) || (c10.b() == 0 && c10.a() != 0);
    }

    private C h(C c10, Set<C> set, Set<C> set2, Set<C> set3, String str) {
        C cA;
        if (c10.e()) {
            if (set.contains(c10)) {
                return c10;
            }
            return null;
        }
        int iB = c10.b();
        int iA = c10.a();
        if (iB == 1 && iA == 0) {
            C c11 = C.f48430d;
            if (set.contains(c11)) {
                return c11;
            }
            return null;
        }
        C c12 = c(c10, set2, set);
        if (c12 != null) {
            C3236g0.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from existing attached surface.\n%s\n->\n%s", str, c10, c12));
            return c12;
        }
        C c13 = c(c10, set3, set);
        if (c13 != null) {
            C3236g0.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from concurrently bound use case.\n%s\n->\n%s", str, c10, c13));
            return c13;
        }
        C c14 = C.f48430d;
        if (b(c10, c14, set)) {
            C3236g0.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s to no compatible HDR dynamic ranges.\n%s\n->\n%s", str, c10, c14));
            return c14;
        }
        if (iB == 2 && (iA == 10 || iA == 0)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (Build.VERSION.SDK_INT >= 33) {
                cA = a.a(this.f44427a);
                if (cA != null) {
                    linkedHashSet.add(cA);
                }
            } else {
                cA = null;
            }
            linkedHashSet.add(C.f48432f);
            C c15 = c(c10, linkedHashSet, set);
            if (c15 != null) {
                C3236g0.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from %s 10-bit supported dynamic range.\n%s\n->\n%s", str, c15.equals(cA) ? "recommended" : "required", c10, c15));
                return c15;
            }
        }
        for (C c16 : set) {
            f.j(c16.e(), "Candidate dynamic range must be fully specified.");
            if (!c16.equals(C.f48430d) && a(c10, c16)) {
                C3236g0.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from validated dynamic range constraints or supported HDR dynamic ranges.\n%s\n->\n%s", str, c10, c16));
                return c16;
            }
        }
        return null;
    }

    private C i(Set<C> set, Set<C> set2, Set<C> set3, q1<?> q1Var, Set<C> set4) {
        C cK = q1Var.k();
        C cH = h(cK, set4, set2, set3, q1Var.J());
        if (cH == null) {
            throw new IllegalArgumentException(String.format("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  %s\nRequested dynamic range:\n  %s\nSupported dynamic ranges:\n  %s\nConstrained set of concurrent dynamic ranges:\n  %s", q1Var.J(), cK, TextUtils.join("\n  ", set), TextUtils.join("\n  ", set4)));
        }
        j(set4, cH, this.f44428b);
        return cH;
    }

    private static void j(Set<C> set, C c10, g gVar) {
        f.j(!set.isEmpty(), "Cannot update already-empty constraints.");
        Set<C> setB = gVar.b(c10);
        if (setB.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet(set);
        set.retainAll(setB);
        if (set.isEmpty()) {
            throw new IllegalArgumentException(String.format("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  %s\nConstraints:\n  %s\nExisting constraints:\n  %s", c10, TextUtils.join("\n  ", setB), TextUtils.join("\n  ", hashSet)));
        }
    }

    boolean d() {
        return this.f44429c;
    }

    Map<q1<?>, C> g(List<AbstractC0603a> list, List<q1<?>> list2, List<Integer> list3) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<AbstractC0603a> it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next().c());
        }
        Set<C> setC = this.f44428b.c();
        HashSet hashSet = new HashSet(setC);
        Iterator<C> it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            j(hashSet, it2.next(), this.f44428b);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<Integer> it3 = list3.iterator();
        while (it3.hasNext()) {
            q1<?> q1Var = list2.get(it3.next().intValue());
            C cK = q1Var.k();
            if (e(cK)) {
                arrayList3.add(q1Var);
            } else if (f(cK)) {
                arrayList2.add(q1Var);
            } else {
                arrayList.add(q1Var);
            }
        }
        HashMap map = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList<q1<?>> arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        for (q1<?> q1Var2 : arrayList4) {
            C cI = i(setC, linkedHashSet, linkedHashSet2, q1Var2, hashSet);
            map.put(q1Var2, cI);
            if (!linkedHashSet.contains(cI)) {
                linkedHashSet2.add(cI);
            }
        }
        return map;
    }
}
