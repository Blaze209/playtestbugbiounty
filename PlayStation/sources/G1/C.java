package G1;

import java.util.Collections;
import java.util.List;
import p037c1.C1779f;

/* JADX INFO: compiled from: HevcConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f2691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2699i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f2700j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2701k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2702l;

    private C(List<byte[]> list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, float f10, int i18, String str) {
        this.f2691a = list;
        this.f2692b = i10;
        this.f2693c = i11;
        this.f2694d = i12;
        this.f2695e = i13;
        this.f2696f = i14;
        this.f2697g = i15;
        this.f2698h = i16;
        this.f2699i = i17;
        this.f2700j = f10;
        this.f2701k = i18;
        this.f2702l = str;
    }

    public static C a(p037c1.C c10) throws Z0.J {
        try {
            c10.V(21);
            int iH = c10.H() & 3;
            int iH2 = c10.H();
            int iF = c10.f();
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < iH2; i12++) {
                c10.V(1);
                int iN = c10.N();
                for (int i13 = 0; i13 < iN; i13++) {
                    int iN2 = c10.N();
                    i11 += iN2 + 4;
                    c10.V(iN2);
                }
            }
            c10.U(iF);
            byte[] bArr = new byte[i11];
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            int i20 = -1;
            int i21 = -1;
            float f10 = 1.0f;
            String strC = null;
            int i22 = 0;
            int i23 = 0;
            while (i22 < iH2) {
                int iH3 = c10.H() & 63;
                int iN3 = c10.N();
                int i24 = i10;
                while (i24 < iN3) {
                    int iN4 = c10.N();
                    byte[] bArr2 = p053d1.d.f30728a;
                    int i25 = iH2;
                    System.arraycopy(bArr2, i10, bArr, i23, bArr2.length);
                    int length = i23 + bArr2.length;
                    System.arraycopy(c10.e(), c10.f(), bArr, length, iN4);
                    if (iH3 == 33 && i24 == 0) {
                        d1.d.a aVarH = p053d1.d.h(bArr, length, length + iN4);
                        int i26 = aVarH.f30742k;
                        i15 = aVarH.f30743l;
                        i16 = aVarH.f30737f + 8;
                        i17 = aVarH.f30738g + 8;
                        int i27 = aVarH.f30746o;
                        int i28 = aVarH.f30747p;
                        int i29 = aVarH.f30748q;
                        float f11 = aVarH.f30744m;
                        int i30 = aVarH.f30745n;
                        i14 = i26;
                        strC = C1779f.c(aVarH.f30732a, aVarH.f30733b, aVarH.f30734c, aVarH.f30735d, aVarH.f30739h, aVarH.f30740i);
                        i19 = i28;
                        i18 = i27;
                        i21 = i30;
                        f10 = f11;
                        i20 = i29;
                    }
                    i23 = length + iN4;
                    c10.V(iN4);
                    i24++;
                    iH2 = i25;
                    iH3 = iH3;
                    iN3 = iN3;
                    i10 = 0;
                }
                i22++;
                i10 = 0;
            }
            return new C(i11 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), iH + 1, i14, i15, i16, i17, i18, i19, i20, f10, i21, strC);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw Z0.J.a("Error parsing HEVC config", e10);
        }
    }
}
