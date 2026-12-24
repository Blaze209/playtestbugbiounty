package p249q;

import p354x.M0;

/* JADX INFO: compiled from: ZoomStateImpl.java */
/* JADX INFO: loaded from: classes.dex */
class s2 implements M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f44502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f44503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f44504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f44505d;

    s2(float f10, float f11) {
        this.f44503b = f10;
        this.f44504c = f11;
    }

    private float e(float f10) {
        float f11 = this.f44503b;
        float f12 = this.f44504c;
        if (f11 == f12) {
            return 0.0f;
        }
        if (f10 == f11) {
            return 1.0f;
        }
        if (f10 == f12) {
            return 0.0f;
        }
        float f13 = 1.0f / f12;
        return ((1.0f / f10) - f13) / ((1.0f / f11) - f13);
    }

    @Override // p354x.M0
    public float a() {
        return this.f44503b;
    }

    @Override // p354x.M0
    public float b() {
        return this.f44504c;
    }

    @Override // p354x.M0
    public float c() {
        return this.f44502a;
    }

    @Override // p354x.M0
    public float d() {
        return this.f44505d;
    }

    void f(float f10) {
        if (f10 <= this.f44503b && f10 >= this.f44504c) {
            this.f44502a = f10;
            this.f44505d = e(f10);
            return;
        }
        throw new IllegalArgumentException("Requested zoomRatio " + f10 + " is not within valid range [" + this.f44504c + " , " + this.f44503b + "]");
    }
}
