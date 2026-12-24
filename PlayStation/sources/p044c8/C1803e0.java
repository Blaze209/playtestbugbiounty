package p044c8;

import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: renamed from: c8.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C1803e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[] f22703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f22704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f22705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f22706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f22707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f22708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f22709h;

    /* JADX WARN: Illegal instructions before constructor call */
    C1803e0(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i10 = 0; i10 < cArr.length; i10++) {
            char c10 = cArr[i10];
            boolean z10 = true;
            C1826q.d(c10 < 128, "Non-ASCII character: %s", c10);
            if (bArr[c10] != -1) {
                z10 = false;
            }
            C1826q.d(z10, "Duplicate character: %s", c10);
            bArr[c10] = (byte) i10;
        }
        this(str, cArr, bArr, false);
    }

    final char a(int i10) {
        return this.f22703b[i10];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13 */
    final C1803e0 b() {
        int i10;
        boolean z10;
        int i11 = 0;
        for (char c10 : this.f22703b) {
            if (C1802e.a(c10)) {
                char[] cArr = this.f22703b;
                int length = cArr.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        z10 = false;
                        break;
                    }
                    char c11 = cArr[i12];
                    if (c11 >= 'A' && c11 <= 'Z') {
                        z10 = true;
                        break;
                    }
                    i12++;
                }
                if (z10) {
                    throw new IllegalStateException("Cannot call upperCase() on a mixed-case alphabet");
                }
                char[] cArr2 = new char[this.f22703b.length];
                while (true) {
                    char[] cArr3 = this.f22703b;
                    if (i11 >= cArr3.length) {
                        break;
                    }
                    char c12 = cArr3[i11];
                    if (C1802e.a(c12)) {
                        c12 ^= 32;
                    }
                    cArr2[i11] = (char) c12;
                    i11++;
                }
                C1803e0 c1803e0 = new C1803e0(this.f22702a.concat(".upperCase()"), cArr2);
                if (!this.f22709h || c1803e0.f22709h) {
                    return c1803e0;
                }
                byte[] bArr = c1803e0.f22708g;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                for (i10 = 65; i10 <= 90; i10++) {
                    int i13 = i10 | 32;
                    byte[] bArr2 = c1803e0.f22708g;
                    byte b10 = bArr2[i10];
                    byte b11 = bArr2[i13];
                    if (b10 == -1) {
                        bArrCopyOf[i10] = b11;
                    } else {
                        char c13 = (char) i10;
                        char c14 = (char) i13;
                        if (b11 != -1) {
                            throw new IllegalStateException(r.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c13), Character.valueOf(c14)));
                        }
                        bArrCopyOf[i13] = b10;
                    }
                }
                return new C1803e0(c1803e0.f22702a.concat(".ignoreCase()"), c1803e0.f22703b, bArrCopyOf, true);
            }
        }
        return this;
    }

    public final boolean c(char c10) {
        byte[] bArr = this.f22708g;
        return bArr.length > 61 && bArr[61] != -1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1803e0) {
            C1803e0 c1803e0 = (C1803e0) obj;
            if (this.f22709h == c1803e0.f22709h && Arrays.equals(this.f22703b, c1803e0.f22703b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f22703b) + (true != this.f22709h ? 1237 : 1231);
    }

    public final String toString() {
        return this.f22702a;
    }

    private C1803e0(String str, char[] cArr, byte[] bArr, boolean z10) {
        this.f22702a = str;
        cArr.getClass();
        this.f22703b = cArr;
        try {
            int length = cArr.length;
            int iB = C1815k0.b(length, RoundingMode.UNNECESSARY);
            this.f22705d = iB;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iB);
            int i10 = 1 << (3 - iNumberOfTrailingZeros);
            this.f22706e = i10;
            this.f22707f = iB >> iNumberOfTrailingZeros;
            this.f22704c = length - 1;
            this.f22708g = bArr;
            boolean[] zArr = new boolean[i10];
            for (int i11 = 0; i11 < this.f22707f; i11++) {
                zArr[C1815k0.a(i11 * 8, this.f22705d, RoundingMode.CEILING)] = true;
            }
            this.f22709h = z10;
        } catch (ArithmeticException e10) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e10);
        }
    }
}
