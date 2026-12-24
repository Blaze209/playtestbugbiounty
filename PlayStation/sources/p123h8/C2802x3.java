package p123h8;

/* JADX INFO: renamed from: h8.x3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2802x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f36599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EnumC2809y3 f36600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EnumC2767s3 f36601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f36602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f36603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f36604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f36605g;

    public final C2802x3 b(Long l10) {
        this.f36599a = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final C2802x3 c(Integer num) {
        this.f36602d = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final C2802x3 d(EnumC2767s3 enumC2767s3) {
        this.f36601c = enumC2767s3;
        return this;
    }

    public final C2802x3 e(Integer num) {
        this.f36604f = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final C2802x3 f(EnumC2809y3 enumC2809y3) {
        this.f36600b = enumC2809y3;
        return this;
    }

    public final C2802x3 g(Integer num) {
        this.f36603e = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final C2802x3 h(Integer num) {
        this.f36605g = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final A3 j() {
        return new A3(this, null);
    }
}
