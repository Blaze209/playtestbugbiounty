package p044c8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte f22655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f22656b;

    T0(int i10) {
        this.f22655a = (byte) (i10 & 224);
        this.f22656b = (byte) (i10 & 31);
    }

    public final byte a() {
        return this.f22656b;
    }

    public final byte b() {
        return this.f22655a;
    }

    public final int c() {
        return (this.f22655a >> 5) & 7;
    }
}
