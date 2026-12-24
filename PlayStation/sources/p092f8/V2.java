package p092f8;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class V2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f32796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EnumC2219g3 f32797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f32798c;

    public final V2 a(Long l10) {
        this.f32796a = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final V2 b(EnumC2219g3 enumC2219g3) {
        this.f32797b = enumC2219g3;
        return this;
    }

    public final V2 c(Boolean bool) {
        this.f32798c = bool;
        return this;
    }

    public final X2 d() {
        return new X2(this, null);
    }
}
