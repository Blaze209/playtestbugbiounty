package p053d1;

import Z0.C1266j;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p037c1.C1774a;
import p037c1.r;

/* JADX INFO: compiled from: NalUnitUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f30728a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f30729b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f30730c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int[] f30731d = new int[10];

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f30732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f30733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f30734c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f30735d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f30736e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f30737f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f30738g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int[] f30739h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f30740i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f30741j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f30742k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f30743l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final float f30744m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f30745n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f30746o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final int f30747p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f30748q;

        public a(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int[] iArr, int i16, int i17, int i18, int i19, float f10, int i20, int i21, int i22, int i23) {
            this.f30732a = i10;
            this.f30733b = z10;
            this.f30734c = i11;
            this.f30735d = i12;
            this.f30736e = i13;
            this.f30737f = i14;
            this.f30738g = i15;
            this.f30739h = iArr;
            this.f30740i = i16;
            this.f30741j = i17;
            this.f30742k = i18;
            this.f30743l = i19;
            this.f30744m = f10;
            this.f30745n = i20;
            this.f30746o = i21;
            this.f30747p = i22;
            this.f30748q = i23;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f30749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f30750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f30751c;

        public b(int i10, int i11, boolean z10) {
            this.f30749a = i10;
            this.f30750b = i11;
            this.f30751c = z10;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f30752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f30753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f30754c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f30755d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f30756e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f30757f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f30758g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f30759h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f30760i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f30761j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f30762k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f30763l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f30764m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f30765n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f30766o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final boolean f30767p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f30768q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final int f30769r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final int f30770s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final int f30771t;

        public c(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10, int i17, int i18, boolean z10, boolean z11, int i19, int i20, int i21, boolean z12, int i22, int i23, int i24, int i25) {
            this.f30752a = i10;
            this.f30753b = i11;
            this.f30754c = i12;
            this.f30755d = i13;
            this.f30756e = i14;
            this.f30757f = i15;
            this.f30758g = i16;
            this.f30759h = f10;
            this.f30760i = i17;
            this.f30761j = i18;
            this.f30762k = z10;
            this.f30763l = z11;
            this.f30764m = i19;
            this.f30765n = i20;
            this.f30766o = i21;
            this.f30767p = z12;
            this.f30768q = i22;
            this.f30769r = i23;
            this.f30770s = i24;
            this.f30771t = i25;
        }
    }

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static void b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = i10 + 1;
            if (i12 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i13 = byteBuffer.get(i10) & 255;
            if (i11 == 3) {
                if (i13 == 1 && (byteBuffer.get(i12) & 31) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i10 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i13 == 0) {
                i11++;
            }
            if (i13 != 0) {
                i11 = 0;
            }
            i10 = i12;
        }
    }

    public static int c(byte[] bArr, int i10, int i11, boolean[] zArr) {
        int i12 = i11 - i10;
        C1774a.h(i12 >= 0);
        if (i12 == 0) {
            return i11;
        }
        if (zArr[0]) {
            a(zArr);
            return i10 - 3;
        }
        if (i12 > 1 && zArr[1] && bArr[i10] == 1) {
            a(zArr);
            return i10 - 2;
        }
        if (i12 > 2 && zArr[2] && bArr[i10] == 0 && bArr[i10 + 1] == 1) {
            a(zArr);
            return i10 - 1;
        }
        int i13 = i11 - 1;
        int i14 = i10 + 2;
        while (i14 < i13) {
            byte b10 = bArr[i14];
            if ((b10 & 254) == 0) {
                int i15 = i14 - 2;
                if (bArr[i15] == 0 && bArr[i14 - 1] == 0 && b10 == 1) {
                    a(zArr);
                    return i15;
                }
                i14 -= 2;
            }
            i14 += 3;
        }
        zArr[0] = i12 <= 2 ? !(i12 != 2 ? !(zArr[1] && bArr[i13] == 1) : !(zArr[2] && bArr[i11 + (-2)] == 0 && bArr[i13] == 1)) : bArr[i11 + (-3)] == 0 && bArr[i11 + (-2)] == 0 && bArr[i13] == 1;
        zArr[1] = i12 <= 1 ? zArr[2] && bArr[i13] == 0 : bArr[i11 + (-2)] == 0 && bArr[i13] == 0;
        zArr[2] = bArr[i13] == 0;
        return i11;
    }

    private static int d(byte[] bArr, int i10, int i11) {
        while (i10 < i11 - 2) {
            if (bArr[i10] == 0 && bArr[i10 + 1] == 0 && bArr[i10 + 2] == 3) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static int e(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 126) >> 1;
    }

    public static int f(byte[] bArr, int i10) {
        return bArr[i10 + 3] & 31;
    }

    public static boolean g(String str, byte b10) {
        if ("video/avc".equals(str) && (b10 & 31) == 6) {
            return true;
        }
        return "video/hevc".equals(str) && ((b10 & 126) >> 1) == 39;
    }

    public static a h(byte[] bArr, int i10, int i11) {
        return i(bArr, i10 + 2, i11);
    }

    public static a i(byte[] bArr, int i10, int i11) {
        float f10;
        int i12;
        int i13;
        int i14;
        int iL;
        int i15;
        e eVar = new e(bArr, i10, i11);
        eVar.l(4);
        int iE = eVar.e(3);
        eVar.k();
        int iE2 = eVar.e(2);
        boolean zD = eVar.d();
        int iE3 = eVar.e(5);
        int i16 = 0;
        for (int i17 = 0; i17 < 32; i17++) {
            if (eVar.d()) {
                i16 |= 1 << i17;
            }
        }
        int[] iArr = new int[6];
        for (int i18 = 0; i18 < 6; i18++) {
            iArr[i18] = eVar.e(8);
        }
        int iE4 = eVar.e(8);
        int i19 = 0;
        for (int i20 = 0; i20 < iE; i20++) {
            if (eVar.d()) {
                i19 += 89;
            }
            if (eVar.d()) {
                i19 += 8;
            }
        }
        eVar.l(i19);
        if (iE > 0) {
            eVar.l((8 - iE) * 2);
        }
        int iH = eVar.h();
        int iH2 = eVar.h();
        if (iH2 == 3) {
            eVar.k();
        }
        int iH3 = eVar.h();
        int iH4 = eVar.h();
        if (eVar.d()) {
            int iH5 = eVar.h();
            int iH6 = eVar.h();
            int iH7 = eVar.h();
            int iH8 = eVar.h();
            iH3 -= ((iH2 == 1 || iH2 == 2) ? 2 : 1) * (iH5 + iH6);
            iH4 -= (iH2 == 1 ? 2 : 1) * (iH7 + iH8);
        }
        int i21 = iH4;
        int i22 = iH3;
        int i23 = i21;
        int iH9 = eVar.h();
        int iH10 = eVar.h();
        int iH11 = eVar.h();
        int iK = -1;
        int iMax = -1;
        for (int i24 = eVar.d() ? 0 : iE; i24 <= iE; i24++) {
            eVar.h();
            iMax = Math.max(eVar.h(), iMax);
            eVar.h();
        }
        eVar.h();
        eVar.h();
        eVar.h();
        eVar.h();
        eVar.h();
        eVar.h();
        if (eVar.d() && eVar.d()) {
            n(eVar);
        }
        eVar.l(2);
        if (eVar.d()) {
            eVar.l(8);
            eVar.h();
            eVar.h();
            eVar.k();
        }
        q(eVar);
        if (eVar.d()) {
            int iH12 = eVar.h();
            for (int i25 = 0; i25 < iH12; i25++) {
                eVar.l(iH11 + 5);
            }
        }
        eVar.l(2);
        float f11 = 1.0f;
        if (eVar.d()) {
            if (eVar.d()) {
                int iE5 = eVar.e(8);
                if (iE5 == 255) {
                    int iE6 = eVar.e(16);
                    int iE7 = eVar.e(16);
                    if (iE6 != 0 && iE7 != 0) {
                        f11 = iE6 / iE7;
                    }
                } else {
                    float[] fArr = f30729b;
                    if (iE5 < fArr.length) {
                        f11 = fArr[iE5];
                    } else {
                        r.i("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iE5);
                    }
                }
            }
            if (eVar.d()) {
                eVar.k();
            }
            if (eVar.d()) {
                eVar.l(3);
                i15 = eVar.d() ? 1 : 2;
                if (eVar.d()) {
                    int iE8 = eVar.e(8);
                    int iE9 = eVar.e(8);
                    eVar.l(8);
                    iK = C1266j.k(iE8);
                    iL = C1266j.l(iE9);
                } else {
                    iL = -1;
                }
            } else {
                iL = -1;
                i15 = -1;
            }
            if (eVar.d()) {
                eVar.h();
                eVar.h();
            }
            eVar.k();
            if (eVar.d()) {
                i23 *= 2;
            }
            i14 = iL;
            i13 = i15;
            f10 = f11;
            i12 = i23;
        } else {
            f10 = 1.0f;
            i12 = i23;
            i13 = -1;
            i14 = -1;
        }
        return new a(iE2, zD, iE3, i16, iH2, iH9, iH10, iArr, iE4, iH, i22, i12, f10, iMax, iK, i13, i14);
    }

    public static b j(byte[] bArr, int i10, int i11) {
        return k(bArr, i10 + 1, i11);
    }

    public static b k(byte[] bArr, int i10, int i11) {
        e eVar = new e(bArr, i10, i11);
        int iH = eVar.h();
        int iH2 = eVar.h();
        eVar.k();
        return new b(iH, iH2, eVar.d());
    }

    public static c l(byte[] bArr, int i10, int i11) {
        return m(bArr, i10 + 1, i11);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:106:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:122:0x0200  */
    /* JADX WARN: Code duplicated, block: B:125:0x020c  */
    /* JADX WARN: Code duplicated, block: B:127:0x022b  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:56:0x010d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0114  */
    /* JADX WARN: Code duplicated, block: B:59:0x0117  */
    /* JADX WARN: Code duplicated, block: B:61:0x011b  */
    /* JADX WARN: Code duplicated, block: B:62:0x011d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0158  */
    /* JADX WARN: Code duplicated, block: B:84:0x015e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0168  */
    /* JADX WARN: Code duplicated, block: B:90:0x0179  */
    /* JADX WARN: Code duplicated, block: B:92:0x017e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0181  */
    /* JADX WARN: Code duplicated, block: B:96:0x019d  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a6  */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x0181, please report this as an issue */
    public static c m(byte[] bArr, int i10, int i11) {
        int iH;
        boolean zD;
        int iH2;
        int iH3;
        int iH4;
        boolean z10;
        boolean zD2;
        int i12;
        int i13;
        int iH5;
        int iK;
        float f10;
        int i14;
        int i15;
        float f11;
        int i16;
        int iL;
        int i17;
        boolean zD3;
        boolean zD4;
        int iE;
        float[] fArr;
        int iE2;
        int iE3;
        int i18;
        int i19;
        int i20;
        e eVar = new e(bArr, i10, i11);
        int iE4 = eVar.e(8);
        int iE5 = eVar.e(8);
        int iE6 = eVar.e(8);
        int iH6 = eVar.h();
        if (iE4 == 100 || iE4 == 110 || iE4 == 122 || iE4 == 244 || iE4 == 44 || iE4 == 83 || iE4 == 86 || iE4 == 118 || iE4 == 128 || iE4 == 138) {
            iH = eVar.h();
            zD = iH == 3 ? eVar.d() : false;
            iH2 = eVar.h();
            iH3 = eVar.h();
            eVar.k();
            if (eVar.d()) {
                int i21 = iH == 3 ? 12 : 8;
                int i22 = 0;
                while (i22 < i21) {
                    if (eVar.d()) {
                        p(eVar, i22 < 6 ? 16 : 64);
                    }
                    i22++;
                }
            }
        } else {
            iH = 1;
            zD = false;
            iH2 = 0;
            iH3 = 0;
        }
        int iH7 = eVar.h() + 4;
        int iH8 = eVar.h();
        if (iH8 != 0) {
            if (iH8 == 1) {
                boolean zD5 = eVar.d();
                eVar.g();
                eVar.g();
                iE4 = iE4;
                long jH = eVar.h();
                for (int i23 = 0; i23 < jH; i23++) {
                    eVar.h();
                }
                z10 = zD5;
                iH4 = 0;
            } else {
                iH4 = 0;
            }
            int iH9 = eVar.h();
            eVar.k();
            int iH10 = eVar.h() + 1;
            int iH11 = eVar.h() + 1;
            zD2 = eVar.d();
            int i24 = (2 - (zD2 ? 1 : 0)) * iH11;
            if (!zD2) {
                eVar.k();
            }
            eVar.k();
            i12 = iH10 * 16;
            i13 = i24 * 16;
            if (eVar.d()) {
                int iH12 = eVar.h();
                int iH13 = eVar.h();
                int iH14 = eVar.h();
                int iH15 = eVar.h();
                if (iH == 0) {
                    i20 = 2 - (zD2 ? 1 : 0);
                    i18 = 1;
                } else {
                    if (iH == 3) {
                        i18 = 1;
                    } else {
                        i18 = 2;
                    }
                    if (iH == 1) {
                        i19 = 2;
                    } else {
                        i19 = 1;
                    }
                    i20 = i19 * (2 - (zD2 ? 1 : 0));
                }
                i12 -= (iH12 + iH13) * i18;
                i13 -= (iH14 + iH15) * i20;
            }
            int i25 = i13;
            int i26 = iE4;
            int i27 = i12;
            iH5 = ((i26 != 44 || i26 == 86 || i26 == 100 || i26 == 110 || i26 == 122 || i26 == 244) && (iE5 & 16) != 0) ? 0 : 16;
            iK = -1;
            f10 = 1.0f;
            if (eVar.d()) {
                if (eVar.d()) {
                    iE = eVar.e(8);
                    if (iE == 255) {
                        iE2 = eVar.e(16);
                        iE3 = eVar.e(16);
                        if (iE2 != 0 && iE3 != 0) {
                            f10 = iE2 / iE3;
                        }
                    } else {
                        fArr = f30729b;
                        if (iE < fArr.length) {
                            f10 = fArr[iE];
                        } else {
                            r.i("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iE);
                        }
                    }
                }
                if (eVar.d()) {
                    eVar.k();
                }
                if (eVar.d()) {
                    eVar.l(3);
                    i17 = eVar.d() ? 1 : 2;
                    if (eVar.d()) {
                        int iE7 = eVar.e(8);
                        int iE8 = eVar.e(8);
                        eVar.l(8);
                        iK = C1266j.k(iE7);
                        iL = C1266j.l(iE8);
                    } else {
                        iL = -1;
                    }
                } else {
                    iL = -1;
                    i17 = -1;
                }
                if (eVar.d()) {
                    eVar.h();
                    eVar.h();
                }
                if (eVar.d()) {
                    eVar.l(65);
                }
                zD3 = eVar.d();
                if (zD3) {
                    o(eVar);
                }
                zD4 = eVar.d();
                if (zD4) {
                    o(eVar);
                }
                if (zD3 || zD4) {
                    eVar.k();
                }
                eVar.k();
                if (eVar.d()) {
                    eVar.k();
                    eVar.h();
                    eVar.h();
                    eVar.h();
                    eVar.h();
                    iH5 = eVar.h();
                    eVar.h();
                }
                i14 = iH5;
                i15 = iL;
                f11 = f10;
                i16 = i17;
            } else {
                i14 = iH5;
                i15 = -1;
                f11 = 1.0f;
                i16 = -1;
            }
            return new c(i26, iE5, iE6, iH6, iH9, i27, i25, f11, iH2, iH3, zD, zD2, iH7, iH8, iH4, z10, iK, i16, i15, i14);
        }
        iH4 = eVar.h() + 4;
        z10 = false;
        int iH16 = eVar.h();
        eVar.k();
        int iH17 = eVar.h() + 1;
        int iH18 = eVar.h() + 1;
        zD2 = eVar.d();
        int i28 = (2 - (zD2 ? 1 : 0)) * iH18;
        if (!zD2) {
            eVar.k();
        }
        eVar.k();
        i12 = iH17 * 16;
        i13 = i28 * 16;
        if (eVar.d()) {
            int iH19 = eVar.h();
            int iH110 = eVar.h();
            int iH111 = eVar.h();
            int iH112 = eVar.h();
            if (iH == 0) {
                i20 = 2 - (zD2 ? 1 : 0);
                i18 = 1;
            } else {
                if (iH == 3) {
                    i18 = 1;
                } else {
                    i18 = 2;
                }
                if (iH == 1) {
                    i19 = 2;
                } else {
                    i19 = 1;
                }
                i20 = i19 * (2 - (zD2 ? 1 : 0));
            }
            i12 -= (iH19 + iH110) * i18;
            i13 -= (iH111 + iH112) * i20;
        }
        int i29 = i13;
        int i210 = iE4;
        int i211 = i12;
        if (i210 != 44) {
        }
        iK = -1;
        f10 = 1.0f;
        if (eVar.d()) {
            if (eVar.d()) {
                iE = eVar.e(8);
                if (iE == 255) {
                    iE2 = eVar.e(16);
                    iE3 = eVar.e(16);
                    if (iE2 != 0) {
                        f10 = iE2 / iE3;
                    }
                } else {
                    fArr = f30729b;
                    if (iE < fArr.length) {
                        f10 = fArr[iE];
                    } else {
                        r.i("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iE);
                    }
                }
            }
            if (eVar.d()) {
                eVar.k();
            }
            if (eVar.d()) {
                eVar.l(3);
                if (eVar.d()) {
                }
                if (eVar.d()) {
                    int iE9 = eVar.e(8);
                    int iE10 = eVar.e(8);
                    eVar.l(8);
                    iK = C1266j.k(iE9);
                    iL = C1266j.l(iE10);
                } else {
                    iL = -1;
                }
            } else {
                iL = -1;
                i17 = -1;
            }
            if (eVar.d()) {
                eVar.h();
                eVar.h();
            }
            if (eVar.d()) {
                eVar.l(65);
            }
            zD3 = eVar.d();
            if (zD3) {
                o(eVar);
            }
            zD4 = eVar.d();
            if (zD4) {
                o(eVar);
            }
            if (zD3) {
                eVar.k();
            } else {
                eVar.k();
            }
            eVar.k();
            if (eVar.d()) {
                eVar.k();
                eVar.h();
                eVar.h();
                eVar.h();
                eVar.h();
                iH5 = eVar.h();
                eVar.h();
            }
            i14 = iH5;
            i15 = iL;
            f11 = f10;
            i16 = i17;
        } else {
            i14 = iH5;
            i15 = -1;
            f11 = 1.0f;
            i16 = -1;
        }
        return new c(i210, iE5, iE6, iH6, iH16, i211, i29, f11, iH2, iH3, zD, zD2, iH7, iH8, iH4, z10, iK, i16, i15, i14);
    }

    private static void n(e eVar) {
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = 0;
            while (i11 < 6) {
                int i12 = 1;
                if (eVar.d()) {
                    int iMin = Math.min(64, 1 << ((i10 << 1) + 4));
                    if (i10 > 1) {
                        eVar.g();
                    }
                    for (int i13 = 0; i13 < iMin; i13++) {
                        eVar.g();
                    }
                } else {
                    eVar.h();
                }
                if (i10 == 3) {
                    i12 = 3;
                }
                i11 += i12;
            }
        }
    }

    private static void o(e eVar) {
        int iH = eVar.h() + 1;
        eVar.l(8);
        for (int i10 = 0; i10 < iH; i10++) {
            eVar.h();
            eVar.h();
            eVar.k();
        }
        eVar.l(20);
    }

    private static void p(e eVar, int i10) {
        int iG = 8;
        int i11 = 8;
        for (int i12 = 0; i12 < i10; i12++) {
            if (iG != 0) {
                iG = ((eVar.g() + i11) + 256) % 256;
            }
            if (iG != 0) {
                i11 = iG;
            }
        }
    }

    private static void q(e eVar) {
        int iH = eVar.h();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i10 = -1;
        int i11 = -1;
        for (int i12 = 0; i12 < iH; i12++) {
            if (i12 == 0 || !eVar.d()) {
                int iH2 = eVar.h();
                int iH3 = eVar.h();
                int[] iArr2 = new int[iH2];
                int i13 = 0;
                while (i13 < iH2) {
                    iArr2[i13] = (i13 > 0 ? iArr2[i13 - 1] : 0) - (eVar.h() + 1);
                    eVar.k();
                    i13++;
                }
                int[] iArr3 = new int[iH3];
                int i14 = 0;
                while (i14 < iH3) {
                    iArr3[i14] = (i14 > 0 ? iArr3[i14 - 1] : 0) + eVar.h() + 1;
                    eVar.k();
                    i14++;
                }
                i10 = iH2;
                iArr = iArr2;
                i11 = iH3;
                iArrCopyOf = iArr3;
            } else {
                int i15 = i10 + i11;
                int iH4 = (1 - ((eVar.d() ? 1 : 0) * 2)) * (eVar.h() + 1);
                int i16 = i15 + 1;
                boolean[] zArr = new boolean[i16];
                for (int i17 = 0; i17 <= i15; i17++) {
                    if (eVar.d()) {
                        zArr[i17] = true;
                    } else {
                        zArr[i17] = eVar.d();
                    }
                }
                int[] iArr4 = new int[i16];
                int[] iArr5 = new int[i16];
                int i18 = 0;
                for (int i19 = i11 - 1; i19 >= 0; i19--) {
                    int i20 = iArrCopyOf[i19] + iH4;
                    if (i20 < 0 && zArr[i10 + i19]) {
                        iArr4[i18] = i20;
                        i18++;
                    }
                }
                if (iH4 < 0 && zArr[i15]) {
                    iArr4[i18] = iH4;
                    i18++;
                }
                for (int i21 = 0; i21 < i10; i21++) {
                    int i22 = iArr[i21] + iH4;
                    if (i22 < 0 && zArr[i21]) {
                        iArr4[i18] = i22;
                        i18++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i18);
                int i23 = 0;
                for (int i24 = i10 - 1; i24 >= 0; i24--) {
                    int i25 = iArr[i24] + iH4;
                    if (i25 > 0 && zArr[i24]) {
                        iArr5[i23] = i25;
                        i23++;
                    }
                }
                if (iH4 > 0 && zArr[i15]) {
                    iArr5[i23] = iH4;
                    i23++;
                }
                for (int i26 = 0; i26 < i11; i26++) {
                    int i27 = iArrCopyOf[i26] + iH4;
                    if (i27 > 0 && zArr[i10 + i26]) {
                        iArr5[i23] = i27;
                        i23++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i23);
                iArr = iArrCopyOf2;
                i10 = i18;
                i11 = i23;
            }
        }
    }

    public static int r(byte[] bArr, int i10) {
        int i11;
        synchronized (f30730c) {
            int iD = 0;
            int i12 = 0;
            while (iD < i10) {
                try {
                    iD = d(bArr, iD, i10);
                    if (iD < i10) {
                        int[] iArr = f30731d;
                        if (iArr.length <= i12) {
                            f30731d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f30731d[i12] = iD;
                        iD += 3;
                        i12++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i11 = i10 - i12;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < i12; i15++) {
                int i16 = f30731d[i15] - i14;
                System.arraycopy(bArr, i14, bArr, i13, i16);
                int i17 = i13 + i16;
                int i18 = i17 + 1;
                bArr[i17] = 0;
                i13 = i17 + 2;
                bArr[i18] = 0;
                i14 += i16 + 3;
            }
            System.arraycopy(bArr, i14, bArr, i13, i11 - i13);
        }
        return i11;
    }
}
