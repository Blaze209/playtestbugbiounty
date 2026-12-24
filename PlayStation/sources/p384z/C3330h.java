package p384z;

import p354x.Y;

/* JADX INFO: renamed from: z.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_TakePictureManager_CaptureError.java */
/* JADX INFO: loaded from: classes.dex */
final class C3330h extends b0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f50320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Y f50321b;

    C3330h(int i10, Y y10) {
        this.f50320a = i10;
        if (y10 == null) {
            throw new NullPointerException("Null imageCaptureException");
        }
        this.f50321b = y10;
    }

    @Override // z.b0.a
    Y a() {
        return this.f50321b;
    }

    @Override // z.b0.a
    int b() {
        return this.f50320a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.a)) {
            return false;
        }
        b0.a aVar = (b0.a) obj;
        return this.f50320a == aVar.b() && this.f50321b.equals(aVar.a());
    }

    public int hashCode() {
        return ((this.f50320a ^ 1000003) * 1000003) ^ this.f50321b.hashCode();
    }

    public String toString() {
        return "CaptureError{requestId=" + this.f50320a + ", imageCaptureException=" + this.f50321b + "}";
    }
}
