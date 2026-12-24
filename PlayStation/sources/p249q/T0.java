package p249q;

import A.I;
import android.hardware.camera2.CameraCharacteristics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p264r.C3151g;
import p264r.O;
import p354x.C3234f0;
import p354x.C3252q;
import p354x.C3253s;
import p354x.InterfaceC3250o;

/* JADX INFO: compiled from: CameraSelectionOptimizer.java */
/* JADX INFO: loaded from: classes.dex */
class T0 {
    private static String a(O o10, Integer num, List<String> list) {
        if (num == null || !list.contains("0") || !list.contains("1")) {
            return null;
        }
        if (num.intValue() == 1) {
            if (((Integer) o10.c("0").a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                return "1";
            }
            return null;
        }
        if (num.intValue() == 0 && ((Integer) o10.c("1").a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            return "0";
        }
        return null;
    }

    static List<String> b(C3129x c3129x, C3252q c3252q) throws C3234f0 {
        String strA;
        try {
            ArrayList arrayList = new ArrayList();
            List<String> listAsList = Arrays.asList(c3129x.c().d());
            if (c3252q == null) {
                Iterator it = listAsList.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
                return arrayList;
            }
            try {
                strA = a(c3129x.c(), c3252q.d(), listAsList);
            } catch (IllegalStateException unused) {
                strA = null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str : listAsList) {
                if (!str.equals(strA)) {
                    arrayList2.add(c3129x.f(str));
                }
            }
            Iterator<InterfaceC3250o> it2 = c3252q.b(arrayList2).iterator();
            while (it2.hasNext()) {
                arrayList.add(((I) it2.next()).e());
            }
            return arrayList;
        } catch (C3151g e10) {
            throw new C3234f0(V0.a(e10));
        } catch (C3253s e11) {
            throw new C3234f0(e11);
        }
    }
}
