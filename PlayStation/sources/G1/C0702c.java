package G1;

import Z0.C1271o;
import Z0.C1276u;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: G1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ac4Util.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0702c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f2789a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* JADX INFO: renamed from: G1.c$b */
    /* JADX INFO: compiled from: Ac4Util.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2792c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f2793d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f2794e;

        private b(int i10, int i11, int i12, int i13, int i14) {
            this.f2790a = i10;
            this.f2792c = i11;
            this.f2791b = i12;
            this.f2793d = i13;
            this.f2794e = i14;
        }
    }

    public static void a(int i10, p037c1.C c10) {
        c10.Q(7);
        byte[] bArrE = c10.e();
        bArrE[0] = -84;
        bArrE[1] = 64;
        bArrE[2] = -1;
        bArrE[3] = -1;
        bArrE[4] = (byte) ((i10 >> 16) & 255);
        bArrE[5] = (byte) ((i10 >> 8) & 255);
        bArrE[6] = (byte) (i10 & 255);
    }

    public static C1276u b(p037c1.C c10, String str, String str2, C1271o c1271o) {
        c10.V(1);
        return new C1276u.b().a0(str).o0("audio/ac4").N(2).p0(((c10.H() & 32) >> 5) == 1 ? 48000 : 44100).U(c1271o).e0(str2).K();
    }

    public static int c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return d(new p037c1.B(bArr)).f2794e;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    public static b d(p037c1.B b10) {
        int i10;
        int i11;
        int iH = b10.h(16);
        int iH2 = b10.h(16);
        if (iH2 == 65535) {
            iH2 = b10.h(24);
            i10 = 7;
        } else {
            i10 = 4;
        }
        int i12 = iH2 + i10;
        if (iH == 44097) {
            i12 += 2;
        }
        int i13 = i12;
        int iH3 = b10.h(2);
        if (iH3 == 3) {
            iH3 += f(b10, 2);
        }
        int i14 = iH3;
        int iH4 = b10.h(10);
        if (b10.g() && b10.h(3) > 0) {
            b10.r(2);
        }
        int i15 = b10.g() ? 48000 : 44100;
        int iH5 = b10.h(4);
        if (i15 == 44100 && iH5 == 13) {
            i11 = f2789a[iH5];
        } else if (i15 == 48000) {
            int[] iArr = f2789a;
            if (iH5 < iArr.length) {
                int i16 = iArr[iH5];
                int i17 = iH4 % 5;
                if (i17 == 1) {
                    if (iH5 != 3 || iH5 == 8) {
                        i16++;
                    }
                } else if (i17 != 2) {
                    if (i17 != 3) {
                        if (i17 == 4 && (iH5 == 3 || iH5 == 8 || iH5 == 11)) {
                            i16++;
                        }
                    } else if (iH5 != 3) {
                        i16++;
                    } else {
                        i16++;
                    }
                } else if (iH5 == 8 || iH5 == 11) {
                    i16++;
                }
                i11 = i16;
            } else {
                i11 = 0;
            }
        } else {
            i11 = 0;
        }
        return new b(i14, 2, i15, i13, i11);
    }

    public static int e(byte[] bArr, int i10) {
        int i11 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i12 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i12 == 65535) {
            i12 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i11 = 4;
        }
        if (i10 == 44097) {
            i11 += 2;
        }
        return i12 + i11;
    }

    private static int f(p037c1.B b10, int i10) {
        int i11 = 0;
        while (true) {
            int iH = i11 + b10.h(i10);
            if (!b10.g()) {
                return iH;
            }
            i11 = (iH + 1) << i10;
        }
    }
}
