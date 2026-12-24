package I3;

import java.util.ArrayList;
import java.util.List;
import p358x3.C3296k;

/* JADX INFO: compiled from: KeyframesParser.java */
/* JADX INFO: loaded from: classes.dex */
class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static J3.c.a f3694a = J3.c.a.a("k");

    static <T> List<L3.a<T>> a(J3.c cVar, C3296k c3296k, float f10, N<T> n10, boolean z10) {
        ArrayList arrayList = new ArrayList();
        if (cVar.j0() == J3.c.b.STRING) {
            c3296k.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        cVar.p();
        while (cVar.D()) {
            if (cVar.v0(f3694a) != 0) {
                cVar.L0();
            } else if (cVar.j0() == J3.c.b.BEGIN_ARRAY) {
                cVar.c();
                if (cVar.j0() == J3.c.b.NUMBER) {
                    arrayList.add(t.c(cVar, c3296k, f10, n10, false, z10));
                } else {
                    while (cVar.D()) {
                        arrayList.add(t.c(cVar, c3296k, f10, n10, true, z10));
                    }
                }
                cVar.t();
            } else {
                arrayList.add(t.c(cVar, c3296k, f10, n10, false, z10));
            }
        }
        cVar.A();
        b(arrayList);
        return arrayList;
    }

    public static <T> void b(List<? extends L3.a<T>> list) {
        int i10;
        T t10;
        int size = list.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            L3.a<T> aVar = list.get(i11);
            i11++;
            L3.a<T> aVar2 = list.get(i11);
            aVar.f5568h = Float.valueOf(aVar2.f5567g);
            if (aVar.f5563c == null && (t10 = aVar2.f5562b) != null) {
                aVar.f5563c = t10;
                if (aVar instanceof A3.i) {
                    ((A3.i) aVar).j();
                }
            }
        }
        L3.a<T> aVar3 = list.get(i10);
        if ((aVar3.f5562b == null || aVar3.f5563c == null) && list.size() > 1) {
            list.remove(aVar3);
        }
    }
}
