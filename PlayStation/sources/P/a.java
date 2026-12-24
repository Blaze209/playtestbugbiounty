package P;

import A.q1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p354x.C;

/* JADX INFO: compiled from: DynamicRangeUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static C a(List<C> list) {
        if (list.isEmpty()) {
            return null;
        }
        C c10 = list.get(0);
        Integer numValueOf = Integer.valueOf(c10.b());
        Integer numValueOf2 = Integer.valueOf(c10.a());
        for (int i10 = 1; i10 < list.size(); i10++) {
            C c11 = list.get(i10);
            numValueOf = c(numValueOf, Integer.valueOf(c11.b()));
            numValueOf2 = b(numValueOf2, Integer.valueOf(c11.a()));
            if (numValueOf == null || numValueOf2 == null) {
                return null;
            }
        }
        return new C(numValueOf.intValue(), numValueOf2.intValue());
    }

    private static Integer b(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (num2.equals(0) || num.equals(num2)) {
            return num;
        }
        return null;
    }

    private static Integer c(Integer num, Integer num2) {
        if (num.equals(0)) {
            return num2;
        }
        if (num2.equals(0)) {
            return num;
        }
        if (num.equals(2) && !num2.equals(1)) {
            return num2;
        }
        if ((!num2.equals(2) || num.equals(1)) && !num.equals(num2)) {
            return null;
        }
        return num;
    }

    public static C d(Set<q1<?>> set) {
        ArrayList arrayList = new ArrayList();
        Iterator<q1<?>> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().k());
        }
        return a(arrayList);
    }
}
