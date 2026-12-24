package Q1;

import P1.c;
import S8.d;
import Z0.H;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p037c1.B;

/* JADX INFO: compiled from: AppInfoTableDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends c {
    private static H c(B b10) {
        b10.r(12);
        int iD = (b10.d() + b10.h(12)) - 4;
        b10.r(44);
        b10.s(b10.h(12));
        b10.r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strL = null;
            if (b10.d() >= iD) {
                break;
            }
            b10.r(48);
            int iH = b10.h(8);
            b10.r(4);
            int iD2 = b10.d() + b10.h(12);
            String strL2 = null;
            while (b10.d() < iD2) {
                int iH2 = b10.h(8);
                int iH3 = b10.h(8);
                int iD3 = b10.d() + iH3;
                if (iH2 == 2) {
                    int iH4 = b10.h(16);
                    b10.r(8);
                    if (iH4 == 3) {
                        while (b10.d() < iD3) {
                            strL = b10.l(b10.h(8), d.f7949a);
                            int iH5 = b10.h(8);
                            for (int i10 = 0; i10 < iH5; i10++) {
                                b10.s(b10.h(8));
                            }
                        }
                    }
                } else if (iH2 == 21) {
                    strL2 = b10.l(iH3, d.f7949a);
                }
                b10.p(iD3 * 8);
            }
            b10.p(iD2 * 8);
            if (strL != null && strL2 != null) {
                arrayList.add(new a(iH, strL + strL2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new H(arrayList);
    }

    @Override // P1.c
    protected H b(P1.b bVar, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return c(new B(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
