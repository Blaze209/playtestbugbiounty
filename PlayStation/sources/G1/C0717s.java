package G1;

import java.io.EOFException;

/* JADX INFO: renamed from: G1.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtractorUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0717s {
    public static void a(boolean z10, String str) throws Z0.J {
        if (!z10) {
            throw Z0.J.a(str, null);
        }
    }

    public static boolean b(InterfaceC0716q interfaceC0716q, byte[] bArr, int i10, int i11, boolean z10) throws EOFException {
        try {
            return interfaceC0716q.d(bArr, i10, i11, z10);
        } catch (EOFException e10) {
            if (z10) {
                return false;
            }
            throw e10;
        }
    }

    public static int c(InterfaceC0716q interfaceC0716q, byte[] bArr, int i10, int i11) {
        int i12 = 0;
        while (i12 < i11) {
            int iG = interfaceC0716q.g(bArr, i10 + i12, i11 - i12);
            if (iG == -1) {
                break;
            }
            i12 += iG;
        }
        return i12;
    }

    public static boolean d(InterfaceC0716q interfaceC0716q, byte[] bArr, int i10, int i11) {
        try {
            interfaceC0716q.readFully(bArr, i10, i11);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean e(InterfaceC0716q interfaceC0716q, int i10) {
        try {
            interfaceC0716q.j(i10);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
