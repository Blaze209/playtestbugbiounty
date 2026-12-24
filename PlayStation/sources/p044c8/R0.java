package p044c8;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class R0 implements Comparable {
    private final R0 e(Class cls) throws Q0 {
        if (cls.isInstance(this)) {
            return (R0) cls.cast(this);
        }
        throw new Q0("Expected a " + cls.getName() + " value, but got " + getClass().getName());
    }

    static int f(byte b10) {
        return (b10 >> 5) & 7;
    }

    public static M0 k(long j10) {
        return new M0(j10);
    }

    public static P0 m(String str) {
        return new P0(str);
    }

    public static R0 n(byte... bArr) {
        bArr.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length));
        return S0.a(byteArrayInputStream, new U0(byteArrayInputStream));
    }

    public static R0 o(InputStream inputStream) {
        return S0.a(inputStream, new U0(inputStream));
    }

    protected abstract int b();

    protected int d() {
        return 0;
    }

    public final K0 h() {
        return (K0) e(K0.class);
    }

    public final M0 j() {
        return (M0) e(M0.class);
    }

    public final O0 l() {
        return (O0) e(O0.class);
    }
}
