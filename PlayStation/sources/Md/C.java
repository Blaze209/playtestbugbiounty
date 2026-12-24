package Md;

/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class C extends B {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AbstractC0880f0 f6044u;

    public C(AbstractC0880f0 delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        this.f6044u = delegate;
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: U0 */
    public AbstractC0880f0 R0(boolean z10) {
        return z10 == O0() ? this : W0().R0(z10).T0(M0());
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: V0 */
    public AbstractC0880f0 T0(u0 newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        return newAttributes != M0() ? new C0884h0(this, newAttributes) : this;
    }

    @Override // Md.B
    protected AbstractC0880f0 W0() {
        return this.f6044u;
    }
}
