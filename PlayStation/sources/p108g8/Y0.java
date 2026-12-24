package p108g8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class Y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C2360b1 f34882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f34883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C2590v6 f34884c;

    public final Y0 a(Integer num) {
        this.f34883b = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final Y0 b(C2590v6 c2590v6) {
        this.f34884c = c2590v6;
        return this;
    }

    public final Y0 c(C2360b1 c2360b1) {
        this.f34882a = c2360b1;
        return this;
    }

    public final C2384d1 e() {
        return new C2384d1(this, null);
    }
}
