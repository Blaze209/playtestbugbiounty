package I3;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ShapeDataParser.java */
/* JADX INFO: loaded from: classes.dex */
public class H implements N<F3.o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f3644a = new H();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final J3.c.a f3645b = J3.c.a.a("c", "v", "i", "o");

    private H() {
    }

    @Override // I3.N
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public F3.o a(J3.c cVar, float f10) {
        if (cVar.j0() == J3.c.b.BEGIN_ARRAY) {
            cVar.c();
        }
        cVar.p();
        List<PointF> listF = null;
        List<PointF> listF2 = null;
        List<PointF> listF3 = null;
        boolean zI = false;
        while (cVar.D()) {
            int iV0 = cVar.v0(f3645b);
            if (iV0 == 0) {
                zI = cVar.I();
            } else if (iV0 == 1) {
                listF = s.f(cVar, f10);
            } else if (iV0 == 2) {
                listF2 = s.f(cVar, f10);
            } else if (iV0 != 3) {
                cVar.B0();
                cVar.L0();
            } else {
                listF3 = s.f(cVar, f10);
            }
        }
        cVar.A();
        if (cVar.j0() == J3.c.b.END_ARRAY) {
            cVar.t();
        }
        if (listF == null || listF2 == null || listF3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listF.isEmpty()) {
            return new F3.o(new PointF(), false, Collections.emptyList());
        }
        int size = listF.size();
        PointF pointF = listF.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 1; i10 < size; i10++) {
            PointF pointF2 = listF.get(i10);
            int i11 = i10 - 1;
            arrayList.add(new D3.a(K3.i.a(listF.get(i11), listF3.get(i11)), K3.i.a(pointF2, listF2.get(i10)), pointF2));
        }
        if (zI) {
            PointF pointF3 = listF.get(0);
            int i12 = size - 1;
            arrayList.add(new D3.a(K3.i.a(listF.get(i12), listF3.get(i12)), K3.i.a(pointF3, listF2.get(0)), pointF3));
        }
        return new F3.o(pointF, zI, arrayList);
    }
}
