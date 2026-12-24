package E3;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: AnimatableGradientColorValue.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends p<F3.d, F3.d> {
    public c(List<L3.a<F3.d>> list) {
        super(b(list));
    }

    private static L3.a<F3.d> a(L3.a<F3.d> aVar) {
        F3.d dVar = aVar.f5562b;
        F3.d dVar2 = aVar.f5563c;
        if (dVar == null || dVar2 == null || dVar.e().length == dVar2.e().length) {
            return aVar;
        }
        float[] fArrC = c(dVar.e(), dVar2.e());
        return aVar.b(dVar.b(fArrC), dVar2.b(fArrC));
    }

    private static List<L3.a<F3.d>> b(List<L3.a<F3.d>> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            list.set(i10, a(list.get(i10)));
        }
        return list;
    }

    static float[] c(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f10 = Float.NaN;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            float f11 = fArr3[i11];
            if (f11 != f10) {
                fArr3[i10] = f11;
                i10++;
                f10 = fArr3[i11];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i10);
    }

    @Override // E3.p, E3.o
    public /* bridge */ /* synthetic */ boolean i() {
        return super.i();
    }

    @Override // E3.o
    public A3.a<F3.d, F3.d> j() {
        return new A3.e(this.f2037a);
    }

    @Override // E3.p, E3.o
    public /* bridge */ /* synthetic */ List k() {
        return super.k();
    }

    @Override // E3.p
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
