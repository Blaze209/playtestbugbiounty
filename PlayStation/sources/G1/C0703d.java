package G1;

import java.util.ArrayList;
import java.util.List;
import p037c1.C1779f;

/* JADX INFO: renamed from: G1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AvcConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0703d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f2795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2802h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2803i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2804j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f2805k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2806l;

    private C0703d(List<byte[]> list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f10, String str) {
        this.f2795a = list;
        this.f2796b = i10;
        this.f2797c = i11;
        this.f2798d = i12;
        this.f2799e = i13;
        this.f2800f = i14;
        this.f2801g = i15;
        this.f2802h = i16;
        this.f2803i = i17;
        this.f2804j = i18;
        this.f2805k = f10;
        this.f2806l = str;
    }

    private static byte[] a(p037c1.C c10) {
        int iN = c10.N();
        int iF = c10.f();
        c10.V(iN);
        return C1779f.d(c10.e(), iF, iN);
    }

    public static C0703d b(p037c1.C c10) throws Z0.J {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        float f10;
        String strA;
        int i17;
        try {
            c10.V(4);
            int iH = (c10.H() & 3) + 1;
            if (iH == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iH2 = c10.H() & 31;
            for (int i18 = 0; i18 < iH2; i18++) {
                arrayList.add(a(c10));
            }
            int iH3 = c10.H();
            for (int i19 = 0; i19 < iH3; i19++) {
                arrayList.add(a(c10));
            }
            if (iH2 > 0) {
                d1.d.c cVarL = p053d1.d.l((byte[]) arrayList.get(0), iH, ((byte[]) arrayList.get(0)).length);
                int i20 = cVarL.f30757f;
                int i21 = cVarL.f30758g;
                int i22 = cVarL.f30760i + 8;
                int i23 = cVarL.f30761j + 8;
                int i24 = cVarL.f30768q;
                int i25 = cVarL.f30769r;
                int i26 = cVarL.f30770s;
                int i27 = cVarL.f30771t;
                float f11 = cVarL.f30759h;
                strA = C1779f.a(cVarL.f30752a, cVarL.f30753b, cVarL.f30754c);
                i16 = i26;
                i17 = i27;
                f10 = f11;
                i13 = i23;
                i14 = i24;
                i15 = i25;
                i10 = i20;
                i11 = i21;
                i12 = i22;
            } else {
                i10 = -1;
                i11 = -1;
                i12 = -1;
                i13 = -1;
                i14 = -1;
                i15 = -1;
                i16 = -1;
                f10 = 1.0f;
                strA = null;
                i17 = 16;
            }
            return new C0703d(arrayList, iH, i10, i11, i12, i13, i14, i15, i16, i17, f10, strA);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw Z0.J.a("Error parsing AVC config", e10);
        }
    }
}
