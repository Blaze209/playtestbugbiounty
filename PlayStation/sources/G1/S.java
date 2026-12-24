package G1;

import T8.AbstractC1093y;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: VorbisUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: compiled from: VorbisUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String[] f2755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2756c;

        public a(String str, String[] strArr, int i10) {
            this.f2754a = str;
            this.f2755b = strArr;
            this.f2756c = i10;
        }
    }

    /* JADX INFO: compiled from: VorbisUtil.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f2757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2759c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f2760d;

        public b(boolean z10, int i10, int i11, int i12) {
            this.f2757a = z10;
            this.f2758b = i10;
            this.f2759c = i11;
            this.f2760d = i12;
        }
    }

    /* JADX INFO: compiled from: VorbisUtil.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2763c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f2764d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f2765e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f2766f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f2767g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f2768h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f2769i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final byte[] f2770j;

        public c(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10, byte[] bArr) {
            this.f2761a = i10;
            this.f2762b = i11;
            this.f2763c = i12;
            this.f2764d = i13;
            this.f2765e = i14;
            this.f2766f = i15;
            this.f2767g = i16;
            this.f2768h = i17;
            this.f2769i = z10;
            this.f2770j = bArr;
        }
    }

    public static int[] a(int i10) {
        if (i10 == 3) {
            return new int[]{0, 2, 1};
        }
        if (i10 == 5) {
            return new int[]{0, 2, 1, 3, 4};
        }
        if (i10 == 6) {
            return new int[]{0, 2, 1, 5, 3, 4};
        }
        if (i10 == 7) {
            return new int[]{0, 2, 1, 6, 5, 3, 4};
        }
        if (i10 != 8) {
            return null;
        }
        return new int[]{0, 2, 1, 7, 5, 6, 3, 4};
    }

    public static int b(int i10) {
        int i11 = 0;
        while (i10 > 0) {
            i11++;
            i10 >>>= 1;
        }
        return i11;
    }

    private static long c(long j10, long j11) {
        return (long) Math.floor(Math.pow(j10, 1.0d / j11));
    }

    public static Z0.H d(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10);
            String[] strArrD1 = p037c1.S.D1(str, "=");
            if (strArrD1.length != 2) {
                p037c1.r.i("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (strArrD1[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(S1.a.a(new p037c1.C(Base64.decode(strArrD1[1], 0))));
                } catch (RuntimeException e10) {
                    p037c1.r.j("VorbisUtil", "Failed to parse vorbis picture", e10);
                }
            } else {
                arrayList.add(new X1.a(strArrD1[0], strArrD1[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Z0.H(arrayList);
    }

    public static AbstractC1093y<byte[]> e(byte[] bArr) {
        p037c1.C c10 = new p037c1.C(bArr);
        c10.V(1);
        int i10 = 0;
        while (c10.a() > 0 && c10.j() == 255) {
            i10 += 255;
            c10.V(1);
        }
        int iH = i10 + c10.H();
        int i11 = 0;
        while (c10.a() > 0 && c10.j() == 255) {
            i11 += 255;
            c10.V(1);
        }
        int iH2 = i11 + c10.H();
        byte[] bArr2 = new byte[iH];
        int iF = c10.f();
        System.arraycopy(bArr, iF, bArr2, 0, iH);
        int i12 = iF + iH + iH2;
        int length = bArr.length - i12;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, i12, bArr3, 0, length);
        return AbstractC1093y.B(bArr2, bArr3);
    }

    private static void f(Q q10) throws Z0.J {
        int iD = q10.d(6) + 1;
        for (int i10 = 0; i10 < iD; i10++) {
            int iD2 = q10.d(16);
            if (iD2 == 0) {
                q10.e(8);
                q10.e(16);
                q10.e(16);
                q10.e(6);
                q10.e(8);
                int iD3 = q10.d(4) + 1;
                for (int i11 = 0; i11 < iD3; i11++) {
                    q10.e(8);
                }
            } else {
                if (iD2 != 1) {
                    throw Z0.J.a("floor type greater than 1 not decodable: " + iD2, null);
                }
                int iD4 = q10.d(5);
                int[] iArr = new int[iD4];
                int i12 = -1;
                for (int i13 = 0; i13 < iD4; i13++) {
                    int iD5 = q10.d(4);
                    iArr[i13] = iD5;
                    if (iD5 > i12) {
                        i12 = iD5;
                    }
                }
                int i14 = i12 + 1;
                int[] iArr2 = new int[i14];
                for (int i15 = 0; i15 < i14; i15++) {
                    iArr2[i15] = q10.d(3) + 1;
                    int iD6 = q10.d(2);
                    if (iD6 > 0) {
                        q10.e(8);
                    }
                    for (int i16 = 0; i16 < (1 << iD6); i16++) {
                        q10.e(8);
                    }
                }
                q10.e(2);
                int iD7 = q10.d(4);
                int i17 = 0;
                int i18 = 0;
                for (int i19 = 0; i19 < iD4; i19++) {
                    i17 += iArr2[iArr[i19]];
                    while (i18 < i17) {
                        q10.e(iD7);
                        i18++;
                    }
                }
            }
        }
    }

    private static void g(int i10, Q q10) throws Z0.J {
        int iD = q10.d(6) + 1;
        for (int i11 = 0; i11 < iD; i11++) {
            int iD2 = q10.d(16);
            if (iD2 != 0) {
                p037c1.r.d("VorbisUtil", "mapping type other than 0 not supported: " + iD2);
            } else {
                int iD3 = q10.c() ? q10.d(4) + 1 : 1;
                if (q10.c()) {
                    int iD4 = q10.d(8) + 1;
                    for (int i12 = 0; i12 < iD4; i12++) {
                        int i13 = i10 - 1;
                        q10.e(b(i13));
                        q10.e(b(i13));
                    }
                }
                if (q10.d(2) != 0) {
                    throw Z0.J.a("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iD3 > 1) {
                    for (int i14 = 0; i14 < i10; i14++) {
                        q10.e(4);
                    }
                }
                for (int i15 = 0; i15 < iD3; i15++) {
                    q10.e(8);
                    q10.e(8);
                    q10.e(8);
                }
            }
        }
    }

    private static b[] h(Q q10) {
        int iD = q10.d(6) + 1;
        b[] bVarArr = new b[iD];
        for (int i10 = 0; i10 < iD; i10++) {
            bVarArr[i10] = new b(q10.c(), q10.d(16), q10.d(16), q10.d(8));
        }
        return bVarArr;
    }

    private static void i(Q q10) throws Z0.J {
        int iD = q10.d(6) + 1;
        for (int i10 = 0; i10 < iD; i10++) {
            if (q10.d(16) > 2) {
                throw Z0.J.a("residueType greater than 2 is not decodable", null);
            }
            q10.e(24);
            q10.e(24);
            q10.e(24);
            int iD2 = q10.d(6) + 1;
            q10.e(8);
            int[] iArr = new int[iD2];
            for (int i11 = 0; i11 < iD2; i11++) {
                iArr[i11] = ((q10.c() ? q10.d(5) : 0) * 8) + q10.d(3);
            }
            for (int i12 = 0; i12 < iD2; i12++) {
                for (int i13 = 0; i13 < 8; i13++) {
                    if ((iArr[i12] & (1 << i13)) != 0) {
                        q10.e(8);
                    }
                }
            }
        }
    }

    public static a j(p037c1.C c10) {
        return k(c10, true, true);
    }

    public static a k(p037c1.C c10, boolean z10, boolean z11) throws Z0.J {
        if (z10) {
            o(3, c10, false);
        }
        String strE = c10.E((int) c10.x());
        int length = strE.length();
        long jX = c10.x();
        String[] strArr = new String[(int) jX];
        int length2 = length + 15;
        for (int i10 = 0; i10 < jX; i10++) {
            String strE2 = c10.E((int) c10.x());
            strArr[i10] = strE2;
            length2 = length2 + 4 + strE2.length();
        }
        if (z11 && (c10.H() & 1) == 0) {
            throw Z0.J.a("framing bit expected to be set", null);
        }
        return new a(strE, strArr, length2 + 1);
    }

    public static c l(p037c1.C c10) throws Z0.J {
        o(1, c10, false);
        int iY = c10.y();
        int iH = c10.H();
        int iY2 = c10.y();
        int iU = c10.u();
        if (iU <= 0) {
            iU = -1;
        }
        int iU2 = c10.u();
        if (iU2 <= 0) {
            iU2 = -1;
        }
        int iU3 = c10.u();
        if (iU3 <= 0) {
            iU3 = -1;
        }
        int iH2 = c10.H();
        return new c(iY, iH, iY2, iU, iU2, iU3, (int) Math.pow(2.0d, iH2 & 15), (int) Math.pow(2.0d, (iH2 & 240) >> 4), (c10.H() & 1) > 0, Arrays.copyOf(c10.e(), c10.g()));
    }

    public static b[] m(p037c1.C c10, int i10) throws Z0.J {
        o(5, c10, false);
        int iH = c10.H() + 1;
        Q q10 = new Q(c10.e());
        q10.e(c10.f() * 8);
        for (int i11 = 0; i11 < iH; i11++) {
            n(q10);
        }
        int iD = q10.d(6) + 1;
        for (int i12 = 0; i12 < iD; i12++) {
            if (q10.d(16) != 0) {
                throw Z0.J.a("placeholder of time domain transforms not zeroed out", null);
            }
        }
        f(q10);
        i(q10);
        g(i10, q10);
        b[] bVarArrH = h(q10);
        if (q10.c()) {
            return bVarArrH;
        }
        throw Z0.J.a("framing bit after modes not set as expected", null);
    }

    private static void n(Q q10) throws Z0.J {
        long jC;
        if (q10.d(24) != 5653314) {
            throw Z0.J.a("expected code book to start with [0x56, 0x43, 0x42] at " + q10.b(), null);
        }
        int iD = q10.d(16);
        int iD2 = q10.d(24);
        int iD3 = 0;
        if (q10.c()) {
            q10.e(5);
            while (iD3 < iD2) {
                iD3 += q10.d(b(iD2 - iD3));
            }
        } else {
            boolean zC = q10.c();
            while (iD3 < iD2) {
                if (!zC) {
                    q10.e(5);
                } else if (q10.c()) {
                    q10.e(5);
                }
                iD3++;
            }
        }
        int iD4 = q10.d(4);
        if (iD4 > 2) {
            throw Z0.J.a("lookup type greater than 2 not decodable: " + iD4, null);
        }
        if (iD4 == 1 || iD4 == 2) {
            q10.e(32);
            q10.e(32);
            int iD5 = q10.d(4) + 1;
            q10.e(1);
            if (iD4 == 1) {
                jC = iD != 0 ? c(iD2, iD) : 0L;
            } else {
                jC = ((long) iD) * ((long) iD2);
            }
            q10.e((int) (jC * ((long) iD5)));
        }
    }

    public static boolean o(int i10, p037c1.C c10, boolean z10) throws Z0.J {
        if (c10.a() < 7) {
            if (z10) {
                return false;
            }
            throw Z0.J.a("too short header: " + c10.a(), null);
        }
        if (c10.H() != i10) {
            if (z10) {
                return false;
            }
            throw Z0.J.a("expected header type " + Integer.toHexString(i10), null);
        }
        if (c10.H() == 118 && c10.H() == 111 && c10.H() == 114 && c10.H() == 98 && c10.H() == 105 && c10.H() == 115) {
            return true;
        }
        if (z10) {
            return false;
        }
        throw Z0.J.a("expected characters 'vorbis'", null);
    }
}
