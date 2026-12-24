package F1;

import p037c1.C1774a;

/* JADX INFO: compiled from: Projection.java */
/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f2176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f2177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2179d;

    /* JADX INFO: compiled from: Projection.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b[] f2180a;

        public a(b... bVarArr) {
            this.f2180a = bVarArr;
        }

        public b a(int i10) {
            return this.f2180a[i10];
        }

        public int b() {
            return this.f2180a.length;
        }
    }

    /* JADX INFO: compiled from: Projection.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f2183c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float[] f2184d;

        public b(int i10, float[] fArr, float[] fArr2, int i11) {
            this.f2181a = i10;
            C1774a.a(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f2183c = fArr;
            this.f2184d = fArr2;
            this.f2182b = i11;
        }

        public int a() {
            return this.f2183c.length / 3;
        }
    }

    public e(a aVar, int i10) {
        this(aVar, aVar, i10);
    }

    public static e a(float f10, int i10, int i11, float f11, float f12, int i12) {
        int i13;
        int i14;
        int i15;
        float[] fArr;
        int i16;
        int i17 = i10;
        int i18 = i11;
        C1774a.a(f10 > 0.0f);
        C1774a.a(i17 >= 1);
        C1774a.a(i18 >= 1);
        C1774a.a(f11 > 0.0f && f11 <= 180.0f);
        C1774a.a(f12 > 0.0f && f12 <= 360.0f);
        float radians = (float) Math.toRadians(f11);
        float radians2 = (float) Math.toRadians(f12);
        float f13 = radians / i17;
        float f14 = radians2 / i18;
        int i19 = i18 + 1;
        int i20 = ((i19 * 2) + 2) * i17;
        float[] fArr2 = new float[i20 * 3];
        float[] fArr3 = new float[i20 * 2];
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (i21 < i17) {
            float f15 = radians / 2.0f;
            float f16 = (i21 * f13) - f15;
            int i24 = i21 + 1;
            float f17 = (i24 * f13) - f15;
            int i25 = 0;
            while (i25 < i19) {
                float f18 = f16;
                int i26 = i24;
                int i27 = 2;
                int i28 = 0;
                while (i28 < i27) {
                    float f19 = i25 * f14;
                    float f20 = f14;
                    int i29 = i25;
                    double d10 = f10;
                    float f21 = f13;
                    double d11 = (f19 + 3.1415927f) - (radians2 / 2.0f);
                    int i30 = i28;
                    double d12 = i28 == 0 ? f18 : f17;
                    float[] fArr4 = fArr3;
                    float f22 = f17;
                    fArr2[i22] = -((float) (Math.sin(d11) * d10 * Math.cos(d12)));
                    float f23 = radians;
                    float f24 = radians2;
                    fArr2[i22 + 1] = (float) (d10 * Math.sin(d12));
                    int i31 = i22 + 3;
                    fArr2[i22 + 2] = (float) (d10 * Math.cos(d11) * Math.cos(d12));
                    fArr4[i23] = f19 / f24;
                    int i32 = i23 + 2;
                    fArr4[i23 + 1] = ((i21 + i30) * f21) / f23;
                    if (i29 == 0 && i30 == 0) {
                        i13 = i11;
                        i14 = i29;
                        i15 = i30;
                    } else {
                        i13 = i11;
                        i14 = i29;
                        i15 = i30;
                        if (i14 != i13 || i15 != 1) {
                            fArr = fArr4;
                            i16 = 2;
                            i23 = i32;
                            i22 = i31;
                        }
                        i28 = i15 + 1;
                        i18 = i13;
                        i25 = i14;
                        fArr3 = fArr;
                        radians = f23;
                        i19 = i19;
                        f14 = f20;
                        radians2 = f24;
                        f17 = f22;
                        i27 = i16;
                        f13 = f21;
                    }
                    System.arraycopy(fArr2, i22, fArr2, i31, 3);
                    i22 += 6;
                    fArr = fArr4;
                    i16 = 2;
                    System.arraycopy(fArr, i23, fArr, i32, 2);
                    i23 += 4;
                    i28 = i15 + 1;
                    i18 = i13;
                    i25 = i14;
                    fArr3 = fArr;
                    radians = f23;
                    i19 = i19;
                    f14 = f20;
                    radians2 = f24;
                    f17 = f22;
                    i27 = i16;
                    f13 = f21;
                }
                float f25 = radians2;
                int i33 = i25;
                int i34 = i18;
                int i35 = i33 + 1;
                i24 = i26;
                f13 = f13;
                radians2 = f25;
                f17 = f17;
                f16 = f18;
                i18 = i34;
                i25 = i35;
            }
            i17 = i10;
            i21 = i24;
        }
        return new e(new a(new b(0, fArr2, fArr3, 1)), i12);
    }

    public static e b(int i10) {
        return a(50.0f, 36, 72, 180.0f, 360.0f, i10);
    }

    public e(a aVar, a aVar2, int i10) {
        this.f2176a = aVar;
        this.f2177b = aVar2;
        this.f2178c = i10;
        this.f2179d = aVar == aVar2;
    }
}
