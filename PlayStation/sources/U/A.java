package U;

import A.InterfaceC0628m0;
import android.annotation.SuppressLint;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p354x.C3236g0;

/* JADX INFO: compiled from: QualitySelector.java */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<C1129x> f8972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1122p f8973b;

    A(List<C1129x> list, C1122p c1122p) {
        p340w0.f.b((list.isEmpty() && c1122p == C1122p.f9278a) ? false : true, "No preferred quality and fallback strategy.");
        this.f8972a = Collections.unmodifiableList(new ArrayList(list));
        this.f8973b = c1122p;
    }

    private void a(List<C1129x> list, Set<C1129x> set) {
        if (list.isEmpty() || set.containsAll(list)) {
            return;
        }
        C3236g0.a("QualitySelector", "Select quality by fallbackStrategy = " + this.f8973b);
        C1122p c1122p = this.f8973b;
        if (c1122p == C1122p.f9278a) {
            return;
        }
        p340w0.f.j(c1122p instanceof C1122p.b, "Currently only support type RuleStrategy");
        C1122p.b bVar = (C1122p.b) this.f8973b;
        List<C1129x> listB = C1129x.b();
        C1129x c1129xB = bVar.b() == C1129x.f9310f ? listB.get(0) : bVar.b() == C1129x.f9309e ? listB.get(listB.size() - 1) : bVar.b();
        p340w0.f.i(listB.indexOf(c1129xB) != -1);
        ArrayList arrayList = new ArrayList();
        for (int i10 = r4 - 1; i10 >= 0; i10--) {
            C1129x c1129x = listB.get(i10);
            if (list.contains(c1129x)) {
                arrayList.add(c1129x);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = r4 + 1; i11 < listB.size(); i11++) {
            C1129x c1129x2 = listB.get(i11);
            if (list.contains(c1129x2)) {
                arrayList2.add(c1129x2);
            }
        }
        C3236g0.a("QualitySelector", "sizeSortedQualities = " + listB + ", fallback quality = " + c1129xB + ", largerQualities = " + arrayList + ", smallerQualities = " + arrayList2);
        int iC = bVar.c();
        if (iC != 0) {
            if (iC == 1) {
                set.addAll(arrayList);
                set.addAll(arrayList2);
                return;
            }
            if (iC == 2) {
                set.addAll(arrayList);
                return;
            }
            if (iC != 3) {
                if (iC == 4) {
                    set.addAll(arrayList2);
                    return;
                }
                throw new AssertionError("Unhandled fallback strategy: " + this.f8973b);
            }
            set.addAll(arrayList2);
            set.addAll(arrayList);
        }
    }

    private static void b(C1129x c1129x) {
        p340w0.f.b(C1129x.a(c1129x), "Invalid quality: " + c1129x);
    }

    private static void c(List<C1129x> list) {
        for (C1129x c1129x : list) {
            p340w0.f.b(C1129x.a(c1129x), "qualities contain invalid quality: " + c1129x);
        }
    }

    public static A d(C1129x c1129x, C1122p c1122p) {
        p340w0.f.h(c1129x, "quality cannot be null");
        p340w0.f.h(c1122p, "fallbackStrategy cannot be null");
        b(c1129x);
        return new A(Collections.singletonList(c1129x), c1122p);
    }

    public static A e(List<C1129x> list, C1122p c1122p) {
        p340w0.f.h(list, "qualities cannot be null");
        p340w0.f.h(c1122p, "fallbackStrategy cannot be null");
        p340w0.f.b(!list.isEmpty(), "qualities cannot be empty");
        c(list);
        return new A(list, c1122p);
    }

    private static Size g(W.i iVar) {
        InterfaceC0628m0.c cVarK = iVar.k();
        return new Size(cVarK.k(), cVarK.h());
    }

    public static Map<C1129x, Size> h(InterfaceC1117k0 interfaceC1117k0, p354x.C c10) {
        HashMap map = new HashMap();
        for (C1129x c1129x : interfaceC1117k0.d(c10)) {
            W.i iVarE = interfaceC1117k0.e(c1129x, c10);
            Objects.requireNonNull(iVarE);
            map.put(c1129x, g(iVarE));
        }
        return map;
    }

    @SuppressLint({"UsesNonDefaultVisibleForTesting"})
    public List<C1129x> f(List<C1129x> list) {
        if (list.isEmpty()) {
            C3236g0.l("QualitySelector", "No supported quality on the device.");
            return new ArrayList();
        }
        C3236g0.a("QualitySelector", "supportedQualities = " + list);
        Set<C1129x> linkedHashSet = new LinkedHashSet<>();
        for (C1129x c1129x : this.f8972a) {
            if (c1129x == C1129x.f9310f) {
                linkedHashSet.addAll(list);
                break;
            }
            if (c1129x == C1129x.f9309e) {
                ArrayList arrayList = new ArrayList(list);
                Collections.reverse(arrayList);
                linkedHashSet.addAll(arrayList);
                break;
            }
            if (list.contains(c1129x)) {
                linkedHashSet.add(c1129x);
            } else {
                C3236g0.l("QualitySelector", "quality is not supported and will be ignored: " + c1129x);
            }
        }
        a(list, linkedHashSet);
        return new ArrayList(linkedHashSet);
    }

    public String toString() {
        return "QualitySelector{preferredQualities=" + this.f8972a + ", fallbackStrategy=" + this.f8973b + "}";
    }
}
