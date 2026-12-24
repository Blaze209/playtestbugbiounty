package G1;

import Z0.C1271o;
import Z0.C1276u;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: G1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ac3Util.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0701b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f2776a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f2777b = {48000, 44100, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f2778c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f2779d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f2780e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f2781f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: G1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Ac3Util.java */
    public static final class C0040b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2783b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2784c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f2785d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f2786e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f2787f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f2788g;

        private C0040b(String str, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f2782a = str;
            this.f2783b = i10;
            this.f2785d = i11;
            this.f2784c = i12;
            this.f2786e = i13;
            this.f2787f = i14;
            this.f2788g = i15;
        }
    }

    private static int a(int i10, int i11, int i12) {
        return (i10 * i11) / (i12 * 32);
    }

    public static int b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i10 = iPosition; i10 <= iLimit; i10++) {
            if ((p037c1.S.U(byteBuffer, i10 + 4) & (-2)) == -126718022) {
                return i10 - iPosition;
            }
        }
        return -1;
    }

    private static int c(int i10, int i11) {
        int i12 = i11 / 2;
        if (i10 < 0) {
            return -1;
        }
        int[] iArr = f2777b;
        if (i10 >= iArr.length || i11 < 0) {
            return -1;
        }
        int[] iArr2 = f2781f;
        if (i12 >= iArr2.length) {
            return -1;
        }
        int i13 = iArr[i10];
        if (i13 == 44100) {
            return (iArr2[i12] + (i11 % 2)) * 2;
        }
        int i14 = f2780e[i12];
        return i13 == 32000 ? i14 * 6 : i14 * 4;
    }

    public static C1276u d(p037c1.C c10, String str, String str2, C1271o c1271o) {
        p037c1.B b10 = new p037c1.B();
        b10.m(c10);
        int i10 = f2777b[b10.h(2)];
        b10.r(8);
        int i11 = f2779d[b10.h(3)];
        if (b10.h(1) != 0) {
            i11++;
        }
        int i12 = f2780e[b10.h(5)] * 1000;
        b10.c();
        c10.U(b10.d());
        return new C1276u.b().a0(str).o0("audio/ac3").N(i11).p0(i10).U(c1271o).e0(str2).M(i12).j0(i12).K();
    }

    public static int e(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f2776a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static C0040b f(p037c1.B b10) {
        int i10;
        int i11;
        String str;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int iE = b10.e();
        b10.r(40);
        boolean z10 = b10.h(5) > 10;
        b10.p(iE);
        int i22 = -1;
        if (z10) {
            b10.r(16);
            int iH = b10.h(2);
            if (iH == 0) {
                i22 = 0;
            } else if (iH == 1) {
                i22 = 1;
            } else if (iH == 2) {
                i22 = 2;
            }
            b10.r(3);
            int iH2 = (b10.h(11) + 1) * 2;
            int iH3 = b10.h(2);
            if (iH3 == 3) {
                i17 = f2778c[b10.h(2)];
                i16 = 3;
                i18 = 6;
            } else {
                int iH4 = b10.h(2);
                int i23 = f2776a[iH4];
                i16 = iH4;
                i17 = f2777b[iH3];
                i18 = i23;
            }
            int i24 = i18 * 256;
            int iA = a(iH2, i17, i18);
            int iH5 = b10.h(3);
            boolean zG = b10.g();
            i10 = f2779d[iH5] + (zG ? 1 : 0);
            b10.r(10);
            if (b10.g()) {
                b10.r(8);
            }
            if (iH5 == 0) {
                b10.r(5);
                if (b10.g()) {
                    b10.r(8);
                }
            }
            if (i22 == 1 && b10.g()) {
                b10.r(16);
            }
            if (b10.g()) {
                if (iH5 > 2) {
                    b10.r(2);
                }
                if ((iH5 & 1) == 0 || iH5 <= 2) {
                    i20 = 6;
                } else {
                    i20 = 6;
                    b10.r(6);
                }
                if ((iH5 & 4) != 0) {
                    b10.r(i20);
                }
                if (zG && b10.g()) {
                    b10.r(5);
                }
                if (i22 == 0) {
                    if (b10.g()) {
                        i21 = 6;
                        b10.r(6);
                    } else {
                        i21 = 6;
                    }
                    if (iH5 == 0 && b10.g()) {
                        b10.r(i21);
                    }
                    if (b10.g()) {
                        b10.r(i21);
                    }
                    int iH6 = b10.h(2);
                    if (iH6 == 1) {
                        b10.r(5);
                    } else if (iH6 == 2) {
                        b10.r(12);
                    } else if (iH6 == 3) {
                        int iH7 = b10.h(5);
                        if (b10.g()) {
                            b10.r(5);
                            if (b10.g()) {
                                b10.r(4);
                            }
                            if (b10.g()) {
                                b10.r(4);
                            }
                            if (b10.g()) {
                                b10.r(4);
                            }
                            if (b10.g()) {
                                b10.r(4);
                            }
                            if (b10.g()) {
                                b10.r(4);
                            }
                            if (b10.g()) {
                                b10.r(4);
                            }
                            if (b10.g()) {
                                b10.r(4);
                            }
                            if (b10.g()) {
                                if (b10.g()) {
                                    b10.r(4);
                                }
                                if (b10.g()) {
                                    b10.r(4);
                                }
                            }
                        }
                        if (b10.g()) {
                            b10.r(5);
                            if (b10.g()) {
                                b10.r(7);
                                if (b10.g()) {
                                    b10.r(8);
                                }
                            }
                        }
                        b10.r((iH7 + 2) * 8);
                        b10.c();
                    }
                    if (iH5 < 2) {
                        if (b10.g()) {
                            b10.r(14);
                        }
                        if (iH5 == 0 && b10.g()) {
                            b10.r(14);
                        }
                    }
                    if (b10.g()) {
                        if (i16 == 0) {
                            b10.r(5);
                        } else {
                            for (int i25 = 0; i25 < i18; i25++) {
                                if (b10.g()) {
                                    b10.r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (b10.g()) {
                b10.r(5);
                if (iH5 == 2) {
                    b10.r(4);
                }
                if (iH5 >= 6) {
                    b10.r(2);
                }
                if (b10.g()) {
                    b10.r(8);
                }
                if (iH5 == 0 && b10.g()) {
                    b10.r(8);
                }
                if (iH3 < 3) {
                    b10.q();
                }
            }
            if (i22 == 0 && i16 != 3) {
                b10.q();
            }
            if (i22 == 2 && (i16 == 3 || b10.g())) {
                i19 = 6;
                b10.r(6);
            } else {
                i19 = 6;
            }
            str = (b10.g() && b10.h(i19) == 1 && b10.h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i11 = i22;
            i12 = i24;
            i14 = iH2;
            i15 = i17;
            i13 = iA;
        } else {
            b10.r(32);
            int iH8 = b10.h(2);
            String str2 = iH8 == 3 ? null : "audio/ac3";
            int iH9 = b10.h(6);
            int i26 = f2780e[iH9 / 2] * 1000;
            int iC = c(iH8, iH9);
            b10.r(8);
            int iH10 = b10.h(3);
            if ((iH10 & 1) != 0 && iH10 != 1) {
                b10.r(2);
            }
            if ((iH10 & 4) != 0) {
                b10.r(2);
            }
            if (iH10 == 2) {
                b10.r(2);
            }
            int[] iArr = f2777b;
            int i27 = iH8 < iArr.length ? iArr[iH8] : -1;
            i10 = f2779d[iH10] + (b10.g() ? 1 : 0);
            i11 = -1;
            str = str2;
            i12 = 1536;
            i13 = i26;
            i14 = iC;
            i15 = i27;
        }
        return new C0040b(str, i11, i10, i15, i14, i12, i13);
    }

    public static int g(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b10 = bArr[4];
        return c((b10 & 192) >> 6, b10 & 63);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    public static C1276u h(p037c1.C c10, String str, String str2, C1271o c1271o) {
        String str3;
        p037c1.B b10 = new p037c1.B();
        b10.m(c10);
        int iH = b10.h(13) * 1000;
        b10.r(3);
        int i10 = f2777b[b10.h(2)];
        b10.r(10);
        int i11 = f2779d[b10.h(3)];
        if (b10.h(1) != 0) {
            i11++;
        }
        b10.r(3);
        int iH2 = b10.h(4);
        b10.r(1);
        if (iH2 > 0) {
            b10.r(6);
            if (b10.h(1) != 0) {
                i11 += 2;
            }
            b10.r(1);
        }
        if (b10.b() > 7) {
            b10.r(7);
            if (b10.h(1) != 0) {
                str3 = "audio/eac3-joc";
            } else {
                str3 = "audio/eac3";
            }
        } else {
            str3 = "audio/eac3";
        }
        b10.c();
        c10.U(b10.d());
        return new C1276u.b().a0(str).o0(str3).N(i11).p0(i10).U(c1271o).e0(str2).j0(iH).K();
    }

    public static int i(ByteBuffer byteBuffer, int i10) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i10) + ((byteBuffer.get((byteBuffer.position() + i10) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    public static int j(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b10 = bArr[7];
            if ((b10 & 254) == 186) {
                return 40 << ((bArr[(b10 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
