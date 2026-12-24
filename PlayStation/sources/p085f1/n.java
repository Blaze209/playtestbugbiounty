package p085f1;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: DataSourceUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {
    public static void a(InterfaceC2176g interfaceC2176g) {
        if (interfaceC2176g != null) {
            try {
                interfaceC2176g.close();
            } catch (IOException unused) {
            }
        }
    }

    public static byte[] b(InterfaceC2176g interfaceC2176g) {
        byte[] bArrCopyOf = new byte[1024];
        int i10 = 0;
        int i11 = 0;
        while (i10 != -1) {
            if (i11 == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
            }
            i10 = interfaceC2176g.read(bArrCopyOf, i11, bArrCopyOf.length - i11);
            if (i10 != -1) {
                i11 += i10;
            }
        }
        return Arrays.copyOf(bArrCopyOf, i11);
    }
}
