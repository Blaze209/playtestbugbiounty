package D;

import A.b1;
import java.util.ArrayList;
import p354x.F;

/* JADX INFO: compiled from: SessionProcessorUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static F a(b1 b1Var, F f10) {
        boolean z10;
        if (b1Var == null) {
            return f10;
        }
        F.a aVar = new F.a(f10);
        boolean z11 = true;
        if (f10.c().isEmpty() || b(b1Var, 1, 2)) {
            z10 = false;
        } else {
            aVar.c(1);
            z10 = true;
        }
        if (!f10.b().isEmpty() && !b(b1Var, 3)) {
            aVar.c(2);
            z10 = true;
        }
        if (f10.d().isEmpty() || b(b1Var, 4)) {
            z11 = z10;
        } else {
            aVar.c(4);
        }
        if (!z11) {
            return f10;
        }
        F fB = aVar.b();
        if (fB.c().isEmpty() && fB.b().isEmpty() && fB.d().isEmpty()) {
            return null;
        }
        return aVar.b();
    }

    public static boolean b(b1 b1Var, int... iArr) {
        if (b1Var == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return b1Var.h().containsAll(arrayList);
    }
}
