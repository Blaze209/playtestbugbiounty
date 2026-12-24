package G;

import A.I;
import A.InterfaceC0643u0;
import A.q1;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: SupportedOutputSizesSorterLegacy.java */
/* JADX INFO: loaded from: classes.dex */
class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rational f2668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f2669d;

    l(I i10, Rational rational) {
        this.f2666a = i10.a();
        this.f2667b = i10.k();
        this.f2668c = rational;
        boolean z10 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z10 = false;
        }
        this.f2669d = z10;
    }

    private static Size a(Size size, int i10, int i11, int i12) {
        return (size == null || !e(i10, i11, i12)) ? size : new Size(size.getHeight(), size.getWidth());
    }

    private static Rational b(Size size, List<Size> list) {
        if (size == null) {
            return null;
        }
        for (Rational rational : k.k(list)) {
            if (D.a.a(size, rational)) {
                return rational;
            }
        }
        return new Rational(size.getWidth(), size.getHeight());
    }

    private Rational c(InterfaceC0643u0 interfaceC0643u0, List<Size> list) {
        if (interfaceC0643u0.K()) {
            return k.n(interfaceC0643u0.M(), this.f2669d);
        }
        Size sizeD = d(interfaceC0643u0);
        if (sizeD != null) {
            return b(sizeD, list);
        }
        return null;
    }

    private Size d(InterfaceC0643u0 interfaceC0643u0) {
        return a(interfaceC0643u0.A(null), interfaceC0643u0.Y(0), this.f2667b, this.f2666a);
    }

    private static boolean e(int i10, int i11, int i12) {
        int iA = D.c.a(D.c.b(i10), i12, 1 == i11);
        return iA == 90 || iA == 270;
    }

    List<Size> f(List<Size> list, q1<?> q1Var) {
        if (list.isEmpty()) {
            return list;
        }
        ArrayList<Size> arrayList = new ArrayList(list);
        Collections.sort(arrayList, new D.e(true));
        ArrayList arrayList2 = new ArrayList();
        InterfaceC0643u0 interfaceC0643u0 = (InterfaceC0643u0) q1Var;
        Size sizeI = interfaceC0643u0.i(null);
        Size size = (Size) arrayList.get(0);
        if (sizeI == null || K.d.c(size) < K.d.c(sizeI)) {
            sizeI = size;
        }
        Size sizeD = d(interfaceC0643u0);
        Size size2 = K.d.f4506c;
        int iC = K.d.c(size2);
        if (K.d.c(sizeI) < iC) {
            size2 = K.d.f4504a;
        } else if (sizeD != null && K.d.c(sizeD) < iC) {
            size2 = sizeD;
        }
        for (Size size3 : arrayList) {
            if (K.d.c(size3) <= K.d.c(sizeI) && K.d.c(size3) >= K.d.c(size2) && !arrayList2.contains(size3)) {
                arrayList2.add(size3);
            }
        }
        if (arrayList2.isEmpty()) {
            throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size2 + "\nmaxSize = " + sizeI + "\ninitial size list: " + arrayList);
        }
        Rational rationalC = c(interfaceC0643u0, arrayList2);
        if (sizeD == null) {
            sizeD = interfaceC0643u0.v(null);
        }
        ArrayList arrayList3 = new ArrayList();
        new HashMap();
        if (rationalC == null) {
            arrayList3.addAll(arrayList2);
            if (sizeD != null) {
                k.q(arrayList3, sizeD, true);
            }
        } else {
            Map<Rational, List<Size>> mapO = k.o(arrayList2);
            if (sizeD != null) {
                Iterator<Rational> it = mapO.keySet().iterator();
                while (it.hasNext()) {
                    k.q(mapO.get(it.next()), sizeD, true);
                }
            }
            ArrayList arrayList4 = new ArrayList(mapO.keySet());
            Collections.sort(arrayList4, new D.a.C0023a(rationalC, this.f2668c));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                for (Size size4 : mapO.get((Rational) it2.next())) {
                    if (!arrayList3.contains(size4)) {
                        arrayList3.add(size4);
                    }
                }
            }
        }
        return arrayList3;
    }
}
