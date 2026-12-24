package Md;

/* JADX INFO: renamed from: Md.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0869a extends B {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AbstractC0880f0 f6125u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final AbstractC0880f0 f6126v;

    public C0869a(AbstractC0880f0 delegate, AbstractC0880f0 abbreviation) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        kotlin.jvm.internal.l.g(abbreviation, "abbreviation");
        this.f6125u = delegate;
        this.f6126v = abbreviation;
    }

    public final AbstractC0880f0 S() {
        return W0();
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: V0 */
    public AbstractC0880f0 T0(u0 newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        return new C0869a(W0().T0(newAttributes), this.f6126v);
    }

    @Override // Md.B
    protected AbstractC0880f0 W0() {
        return this.f6125u;
    }

    public final AbstractC0880f0 Z0() {
        return this.f6126v;
    }

    @Override // Md.AbstractC0880f0
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public C0869a R0(boolean z10) {
        return new C0869a(W0().R0(z10), this.f6126v.R0(z10));
    }

    @Override // Md.B
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C0869a X0(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        U uA = kotlinTypeRefiner.a(W0());
        kotlin.jvm.internal.l.e(uA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        U uA2 = kotlinTypeRefiner.a(this.f6126v);
        kotlin.jvm.internal.l.e(uA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new C0869a((AbstractC0880f0) uA, (AbstractC0880f0) uA2);
    }

    @Override // Md.B
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public C0869a Y0(AbstractC0880f0 delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        return new C0869a(delegate, this.f6126v);
    }
}
