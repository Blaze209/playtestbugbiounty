package B1;

import T8.AbstractC1093y;
import Z0.a0;
import Z0.h0;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;
import p356x1.m0;

/* JADX INFO: compiled from: TrackSelectionUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class E {
    public static h0 a(B.a aVar, C[] cArr) {
        List[] listArr = new List[cArr.length];
        for (int i10 = 0; i10 < cArr.length; i10++) {
            C c10 = cArr[i10];
            listArr[i10] = c10 != null ? AbstractC1093y.A(c10) : AbstractC1093y.z();
        }
        return b(aVar, listArr);
    }

    public static h0 b(B.a aVar, List<? extends C>[] listArr) {
        boolean z10;
        AbstractC1093y.a aVar2 = new AbstractC1093y.a();
        for (int i10 = 0; i10 < aVar.d(); i10++) {
            m0 m0VarF = aVar.f(i10);
            List<? extends C> list = listArr[i10];
            for (int i11 = 0; i11 < m0VarF.f49115a; i11++) {
                a0 a0VarB = m0VarF.b(i11);
                boolean z11 = aVar.a(i10, i11, false) != 0;
                int i12 = a0VarB.f12075a;
                int[] iArr = new int[i12];
                boolean[] zArr = new boolean[i12];
                for (int i13 = 0; i13 < a0VarB.f12075a; i13++) {
                    iArr[i13] = aVar.g(i10, i11, i13);
                    int i14 = 0;
                    while (true) {
                        if (i14 >= list.size()) {
                            z10 = false;
                            break;
                        }
                        C c10 = list.get(i14);
                        if (c10.e().equals(a0VarB) && c10.t(i13) != -1) {
                            z10 = true;
                            break;
                        }
                        i14++;
                    }
                    zArr[i13] = z10;
                }
                aVar2.a(new h0.a(a0VarB, z11, iArr, zArr));
            }
        }
        m0 m0VarH = aVar.h();
        for (int i15 = 0; i15 < m0VarH.f49115a; i15++) {
            a0 a0VarB2 = m0VarH.b(i15);
            int[] iArr2 = new int[a0VarB2.f12075a];
            Arrays.fill(iArr2, 0);
            aVar2.a(new h0.a(a0VarB2, false, iArr2, new boolean[a0VarB2.f12075a]));
        }
        return new h0(aVar2.k());
    }

    public static C1.k.a c(z zVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = zVar.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (zVar.b(i11, jElapsedRealtime)) {
                i10++;
            }
        }
        return new C1.k.a(1, 0, length, i10);
    }
}
