package com.google.android.material.carousel;

/* JADX INFO: compiled from: Arrangement.java */
/* JADX INFO: loaded from: classes2.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f27357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f27358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f27359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f27360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f27361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f27362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f27363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final float f27364h;

    a(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
        this.f27357a = i10;
        this.f27358b = p295t0.a.a(f10, f11, f12);
        this.f27359c = i11;
        this.f27361e = f13;
        this.f27360d = i12;
        this.f27362f = f14;
        this.f27363g = i13;
        d(f15, f11, f12, f14);
        this.f27364h = b(f14);
    }

    private float a(float f10, int i10, float f11, int i11, int i12) {
        if (i10 <= 0) {
            f11 = 0.0f;
        }
        float f12 = i11 / 2.0f;
        return (f10 - ((i10 + f12) * f11)) / (i12 + f12);
    }

    private float b(float f10) {
        if (g()) {
            return Math.abs(f10 - this.f27362f) * this.f27357a;
        }
        return Float.MAX_VALUE;
    }

    static a c(float f10, float f11, float f12, float f13, int[] iArr, float f14, int[] iArr2, float f15, int[] iArr3) {
        a aVar = null;
        int i10 = 1;
        for (int i11 : iArr3) {
            int length = iArr2.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = iArr2[i12];
                int length2 = iArr.length;
                int i14 = 0;
                while (i14 < length2) {
                    int i15 = i14;
                    int i16 = length2;
                    int i17 = i12;
                    int i18 = length;
                    a aVar2 = new a(i10, f11, f12, f13, iArr[i14], f14, i13, f15, i11, f10);
                    if (aVar == null || aVar2.f27364h < aVar.f27364h) {
                        if (aVar2.f27364h == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
                    }
                    i10++;
                    i14 = i15 + 1;
                    length2 = i16;
                    i12 = i17;
                    length = i18;
                }
                i12++;
            }
        }
        return aVar;
    }

    private void d(float f10, float f11, float f12, float f13) {
        float f14 = f10 - f();
        int i10 = this.f27359c;
        if (i10 > 0 && f14 > 0.0f) {
            float f15 = this.f27358b;
            this.f27358b = f15 + Math.min(f14 / i10, f12 - f15);
        } else if (i10 > 0 && f14 < 0.0f) {
            float f16 = this.f27358b;
            this.f27358b = f16 + Math.max(f14 / i10, f11 - f16);
        }
        int i11 = this.f27359c;
        float f17 = i11 > 0 ? this.f27358b : 0.0f;
        this.f27358b = f17;
        float fA = a(f10, i11, f17, this.f27360d, this.f27363g);
        this.f27362f = fA;
        float f18 = (this.f27358b + fA) / 2.0f;
        this.f27361e = f18;
        int i12 = this.f27360d;
        if (i12 <= 0 || fA == f13) {
            return;
        }
        float f19 = (f13 - fA) * this.f27363g;
        float fMin = Math.min(Math.abs(f19), f18 * 0.1f * i12);
        if (f19 > 0.0f) {
            this.f27361e -= fMin / this.f27360d;
            this.f27362f += fMin / this.f27363g;
        } else {
            this.f27361e += fMin / this.f27360d;
            this.f27362f -= fMin / this.f27363g;
        }
    }

    private float f() {
        return (this.f27362f * this.f27363g) + (this.f27361e * this.f27360d) + (this.f27358b * this.f27359c);
    }

    private boolean g() {
        int i10 = this.f27363g;
        if (i10 <= 0 || this.f27359c <= 0 || this.f27360d <= 0) {
            return i10 <= 0 || this.f27359c <= 0 || this.f27362f > this.f27358b;
        }
        float f10 = this.f27362f;
        float f11 = this.f27361e;
        return f10 > f11 && f11 > this.f27358b;
    }

    int e() {
        return this.f27359c + this.f27360d + this.f27363g;
    }

    public String toString() {
        return "Arrangement [priority=" + this.f27357a + ", smallCount=" + this.f27359c + ", smallSize=" + this.f27358b + ", mediumCount=" + this.f27360d + ", mediumSize=" + this.f27361e + ", largeCount=" + this.f27363g + ", largeSize=" + this.f27362f + ", cost=" + this.f27364h + "]";
    }
}
