package U;

import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: U.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: QualityRatioToResolutionsTable.java */
/* JADX INFO: loaded from: classes.dex */
class C1131z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<C1129x, Range<Integer>> f9349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<Integer, Rational> f9350c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a, List<Size>> f9351a = new HashMap();

    /* JADX INFO: renamed from: U.z$a */
    /* JADX INFO: compiled from: QualityRatioToResolutionsTable.java */
    static abstract class a {
        a() {
        }

        static a c(C1129x c1129x, int i10) {
            return new C1112i(c1129x, i10);
        }

        abstract int a();

        abstract C1129x b();
    }

    static {
        HashMap map = new HashMap();
        f9349b = map;
        map.put(C1129x.f9308d, Range.create(2160, 4319));
        map.put(C1129x.f9307c, Range.create(1080, 1439));
        map.put(C1129x.f9306b, Range.create(720, 1079));
        map.put(C1129x.f9305a, Range.create(241, 719));
        HashMap map2 = new HashMap();
        f9350c = map2;
        map2.put(0, D.a.f1442a);
        map2.put(1, D.a.f1444c);
    }

    C1131z(List<Size> list, Map<C1129x, Size> map) {
        for (C1129x c1129x : f9349b.keySet()) {
            this.f9351a.put(a.c(c1129x, -1), new ArrayList());
            Iterator<Integer> it = f9350c.keySet().iterator();
            while (it.hasNext()) {
                this.f9351a.put(a.c(c1129x, it.next().intValue()), new ArrayList());
            }
        }
        b(map);
        c(list);
        i(map);
    }

    private void b(Map<C1129x, Size> map) {
        for (Map.Entry<C1129x, Size> entry : map.entrySet()) {
            List<Size> listF = f(entry.getKey(), -1);
            Objects.requireNonNull(listF);
            listF.add(entry.getValue());
        }
    }

    private void c(List<Size> list) {
        Integer numD;
        for (Size size : list) {
            C1129x c1129xE = e(size);
            if (c1129xE != null && (numD = d(size)) != null) {
                List<Size> listF = f(c1129xE, numD.intValue());
                Objects.requireNonNull(listF);
                listF.add(size);
            }
        }
    }

    private static Integer d(Size size) {
        for (Map.Entry<Integer, Rational> entry : f9350c.entrySet()) {
            if (D.a.b(size, entry.getValue(), K.d.f4505b)) {
                return entry.getKey();
            }
        }
        return null;
    }

    private static C1129x e(Size size) {
        for (Map.Entry<C1129x, Range<Integer>> entry : f9349b.entrySet()) {
            if (entry.getValue().contains(Integer.valueOf(size.getHeight()))) {
                return entry.getKey();
            }
        }
        return null;
    }

    private List<Size> f(C1129x c1129x, int i10) {
        return this.f9351a.get(a.c(c1129x, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int h(int i10, Size size, Size size2) {
        return Math.abs(K.d.c(size) - i10) - Math.abs(K.d.c(size2) - i10);
    }

    private void i(Map<C1129x, Size> map) {
        for (Map.Entry<a, List<Size>> entry : this.f9351a.entrySet()) {
            Size size = map.get(entry.getKey().b());
            if (size != null) {
                final int iC = K.d.c(size);
                Collections.sort(entry.getValue(), new Comparator() { // from class: U.y
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return C1131z.h(iC, (Size) obj, (Size) obj2);
                    }
                });
            }
        }
    }

    List<Size> g(C1129x c1129x, int i10) {
        List<Size> listF = f(c1129x, i10);
        return listF != null ? new ArrayList(listF) : new ArrayList(0);
    }
}
