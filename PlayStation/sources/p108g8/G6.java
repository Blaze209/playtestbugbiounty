package p108g8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class G6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f34146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private U6 f34147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f34148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f34149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f34150e;

    public final G6 a(Boolean bool) {
        this.f34149d = bool;
        return this;
    }

    public final G6 b(Boolean bool) {
        this.f34150e = bool;
        return this;
    }

    public final G6 c(Long l10) {
        this.f34146a = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final G6 d(U6 u10) {
        this.f34147b = u10;
        return this;
    }

    public final G6 e(Boolean bool) {
        this.f34148c = bool;
        return this;
    }

    public final I6 f() {
        return new I6(this, null);
    }
}
