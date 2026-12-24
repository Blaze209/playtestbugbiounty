package p108g8;

/* JADX INFO: renamed from: g8.z6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2634z6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private A6 f35302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f35303b;

    public final C2634z6 a(A6 a10) {
        this.f35302a = a10;
        return this;
    }

    public final C2634z6 b(Integer num) {
        this.f35303b = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final C6 d() {
        return new C6(this, null);
    }
}
