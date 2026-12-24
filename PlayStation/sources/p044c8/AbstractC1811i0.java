package p044c8;

import java.io.IOException;

/* JADX INFO: renamed from: c8.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1811i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC1811i0 f22716a = new C1807g0("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC1811i0 f22717b = new C1807g0("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AbstractC1811i0 f22718c = new C1809h0("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AbstractC1811i0 f22719d = new C1809h0("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AbstractC1811i0 f22720e = new C1805f0("base16()", "0123456789ABCDEF");

    AbstractC1811i0() {
    }

    public static AbstractC1811i0 d() {
        return f22720e;
    }

    abstract void a(Appendable appendable, byte[] bArr, int i10, int i11);

    abstract int b(int i10);

    public abstract AbstractC1811i0 c();

    public final String e(byte[] bArr, int i10, int i11) {
        C1826q.e(0, i11, bArr.length);
        StringBuilder sb2 = new StringBuilder(b(i11));
        try {
            a(sb2, bArr, 0, i11);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
