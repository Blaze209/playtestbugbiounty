package p108g8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class X9 extends Z9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f34875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f34876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f34877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f34878d;

    X9(float f10, float f11, float f12, float f13, float f14) {
        this.f34875a = f10;
        this.f34876b = f11;
        this.f34877c = f12;
        this.f34878d = f13;
    }

    @Override // p108g8.Z9
    final float a() {
        return 0.0f;
    }

    @Override // p108g8.Z9
    final float b() {
        return this.f34877c;
    }

    @Override // p108g8.Z9
    final float c() {
        return this.f34875a;
    }

    @Override // p108g8.Z9
    final float d() {
        return this.f34878d;
    }

    @Override // p108g8.Z9
    final float e() {
        return this.f34876b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Z9) {
            Z9 z10 = (Z9) obj;
            if (Float.floatToIntBits(this.f34875a) == Float.floatToIntBits(z10.c()) && Float.floatToIntBits(this.f34876b) == Float.floatToIntBits(z10.e()) && Float.floatToIntBits(this.f34877c) == Float.floatToIntBits(z10.b()) && Float.floatToIntBits(this.f34878d) == Float.floatToIntBits(z10.d())) {
                int iFloatToIntBits = Float.floatToIntBits(0.0f);
                z10.a();
                if (iFloatToIntBits == Float.floatToIntBits(0.0f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((Float.floatToIntBits(this.f34875a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f34876b)) * 1000003) ^ Float.floatToIntBits(this.f34877c)) * 1000003) ^ Float.floatToIntBits(this.f34878d)) * 1000003) ^ Float.floatToIntBits(0.0f);
    }

    public final String toString() {
        return "PredictedArea{xMin=" + this.f34875a + ", yMin=" + this.f34876b + ", xMax=" + this.f34877c + ", yMax=" + this.f34878d + ", confidenceScore=0.0}";
    }
}
