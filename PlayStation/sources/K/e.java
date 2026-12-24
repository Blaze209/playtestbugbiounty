package K;

import A.InterfaceC0643u0;
import A.q1;
import android.util.Size;

/* JADX INFO: compiled from: UseCaseConfigUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static void a(q1.b<?, ?, ?> bVar, int i10) {
        Size sizeA;
        InterfaceC0643u0 interfaceC0643u0 = (InterfaceC0643u0) bVar.c();
        int iY = interfaceC0643u0.Y(-1);
        if (iY == -1 || iY != i10) {
            ((InterfaceC0643u0.a) bVar).d(i10);
        }
        if (iY == -1 || i10 == -1 || iY == i10) {
            return;
        }
        if (Math.abs(D.c.b(i10) - D.c.b(iY)) % 180 != 90 || (sizeA = interfaceC0643u0.A(null)) == null) {
            return;
        }
        ((InterfaceC0643u0.a) bVar).a(new Size(sizeA.getHeight(), sizeA.getWidth()));
    }
}
