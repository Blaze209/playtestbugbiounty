package Md;

/* JADX INFO: renamed from: Md.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TypeWithEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0886i0 extends B implements N0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AbstractC0880f0 f6155u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final U f6156v;

    public C0886i0(AbstractC0880f0 delegate, U enhancement) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        kotlin.jvm.internal.l.g(enhancement, "enhancement");
        this.f6155u = delegate;
        this.f6156v = enhancement;
    }

    @Override // Md.N0
    public U G() {
        return this.f6156v;
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: U0 */
    public AbstractC0880f0 R0(boolean z10) {
        P0 p0D = O0.d(F0().R0(z10), G().Q0().R0(z10));
        kotlin.jvm.internal.l.e(p0D, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (AbstractC0880f0) p0D;
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: V0 */
    public AbstractC0880f0 T0(u0 newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        P0 p0D = O0.d(F0().T0(newAttributes), G());
        kotlin.jvm.internal.l.e(p0D, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (AbstractC0880f0) p0D;
    }

    @Override // Md.B
    protected AbstractC0880f0 W0() {
        return this.f6155u;
    }

    @Override // Md.N0
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public AbstractC0880f0 F0() {
        return W0();
    }

    @Override // Md.B
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public C0886i0 X0(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        U uA = kotlinTypeRefiner.a(W0());
        kotlin.jvm.internal.l.e(uA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new C0886i0((AbstractC0880f0) uA, kotlinTypeRefiner.a(G()));
    }

    @Override // Md.B
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public C0886i0 Y0(AbstractC0880f0 delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        return new C0886i0(delegate, G());
    }

    @Override // Md.AbstractC0880f0
    public String toString() {
        return "[@EnhancedForWarnings(" + G() + ")] " + F0();
    }
}
