package Md;

/* JADX INFO: compiled from: TypeWithEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class M extends K implements N0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final K f6082w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final U f6083x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(K origin, U enhancement) {
        super(origin.V0(), origin.W0());
        kotlin.jvm.internal.l.g(origin, "origin");
        kotlin.jvm.internal.l.g(enhancement, "enhancement");
        this.f6082w = origin;
        this.f6083x = enhancement;
    }

    @Override // Md.N0
    public U G() {
        return this.f6083x;
    }

    @Override // Md.P0
    public P0 R0(boolean z10) {
        return O0.d(F0().R0(z10), G().Q0().R0(z10));
    }

    @Override // Md.P0
    public P0 T0(u0 newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        return O0.d(F0().T0(newAttributes), G());
    }

    @Override // Md.K
    public AbstractC0880f0 U0() {
        return F0().U0();
    }

    @Override // Md.K
    public String X0(p368xd.n renderer, p368xd.w options) {
        kotlin.jvm.internal.l.g(renderer, "renderer");
        kotlin.jvm.internal.l.g(options, "options");
        return options.g() ? renderer.U(G()) : F0().X0(renderer, options);
    }

    @Override // Md.N0
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public K F0() {
        return this.f6082w;
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public M X0(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        U uA = kotlinTypeRefiner.a(F0());
        kotlin.jvm.internal.l.e(uA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return new M((K) uA, kotlinTypeRefiner.a(G()));
    }

    @Override // Md.K
    public String toString() {
        return "[@EnhancedForWarnings(" + G() + ")] " + F0();
    }
}
