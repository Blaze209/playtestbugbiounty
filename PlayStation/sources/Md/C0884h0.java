package Md;

/* JADX INFO: renamed from: Md.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
final class C0884h0 extends C {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final u0 f6153v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0884h0(AbstractC0880f0 delegate, u0 attributes) {
        super(delegate);
        kotlin.jvm.internal.l.g(delegate, "delegate");
        kotlin.jvm.internal.l.g(attributes, "attributes");
        this.f6153v = attributes;
    }

    @Override // Md.B, Md.U
    public u0 M0() {
        return this.f6153v;
    }

    @Override // Md.B
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public C0884h0 Y0(AbstractC0880f0 delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        return new C0884h0(delegate, M0());
    }
}
