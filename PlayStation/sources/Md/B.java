package Md;

import java.util.List;

/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class B extends AbstractC0880f0 {
    @Override // Md.U
    public List<E0> L0() {
        return W0().L0();
    }

    @Override // Md.U
    public u0 M0() {
        return W0().M0();
    }

    @Override // Md.U
    public y0 N0() {
        return W0().N0();
    }

    @Override // Md.U
    public boolean O0() {
        return W0().O0();
    }

    protected abstract AbstractC0880f0 W0();

    @Override // Md.P0
    public AbstractC0880f0 X0(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        U uA = kotlinTypeRefiner.a(W0());
        kotlin.jvm.internal.l.e(uA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return Y0((AbstractC0880f0) uA);
    }

    public abstract B Y0(AbstractC0880f0 abstractC0880f0);

    @Override // Md.U
    public Fd.k r() {
        return W0().r();
    }
}
