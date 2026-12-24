package Md;

import java.util.List;

/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class K extends P0 implements Qd.g {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AbstractC0880f0 f6073u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final AbstractC0880f0 f6074v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(AbstractC0880f0 lowerBound, AbstractC0880f0 upperBound) {
        super(null);
        kotlin.jvm.internal.l.g(lowerBound, "lowerBound");
        kotlin.jvm.internal.l.g(upperBound, "upperBound");
        this.f6073u = lowerBound;
        this.f6074v = upperBound;
    }

    @Override // Md.U
    public List<E0> L0() {
        return U0().L0();
    }

    @Override // Md.U
    public u0 M0() {
        return U0().M0();
    }

    @Override // Md.U
    public y0 N0() {
        return U0().N0();
    }

    @Override // Md.U
    public boolean O0() {
        return U0().O0();
    }

    public abstract AbstractC0880f0 U0();

    public final AbstractC0880f0 V0() {
        return this.f6073u;
    }

    public final AbstractC0880f0 W0() {
        return this.f6074v;
    }

    public abstract String X0(p368xd.n nVar, p368xd.w wVar);

    @Override // Md.U
    public Fd.k r() {
        return U0().r();
    }

    public String toString() {
        return p368xd.n.f49720k.U(this);
    }
}
