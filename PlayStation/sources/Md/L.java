package Md;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: flexibleTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class L extends K implements InterfaceC0909x {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f6075x = new a(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static boolean f6076y;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f6077w;

    /* JADX INFO: compiled from: flexibleTypes.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(AbstractC0880f0 lowerBound, AbstractC0880f0 upperBound) {
        super(lowerBound, upperBound);
        kotlin.jvm.internal.l.g(lowerBound, "lowerBound");
        kotlin.jvm.internal.l.g(upperBound, "upperBound");
    }

    private final void Z0() {
        if (!f6076y || this.f6077w) {
            return;
        }
        this.f6077w = true;
        N.b(V0());
        N.b(W0());
        kotlin.jvm.internal.l.c(V0(), W0());
        Nd.e.f6346a.b(V0(), W0());
    }

    @Override // Md.InterfaceC0909x
    public boolean A0() {
        return (V0().N0().t() instanceof Vc.n0) && kotlin.jvm.internal.l.c(V0().N0(), W0().N0());
    }

    @Override // Md.P0
    public P0 R0(boolean z10) {
        return X.e(V0().R0(z10), W0().R0(z10));
    }

    @Override // Md.P0
    public P0 T0(u0 newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        return X.e(V0().T0(newAttributes), W0().T0(newAttributes));
    }

    @Override // Md.K
    public AbstractC0880f0 U0() {
        Z0();
        return V0();
    }

    @Override // Md.K
    public String X0(p368xd.n renderer, p368xd.w options) {
        kotlin.jvm.internal.l.g(renderer, "renderer");
        kotlin.jvm.internal.l.g(options, "options");
        if (!options.p()) {
            return renderer.R(renderer.U(V0()), renderer.U(W0()), Rd.d.n(this));
        }
        return '(' + renderer.U(V0()) + ".." + renderer.U(W0()) + ')';
    }

    @Override // Md.InterfaceC0909x
    public U Y(U replacement) {
        P0 p0E;
        kotlin.jvm.internal.l.g(replacement, "replacement");
        P0 p0Q0 = replacement.Q0();
        if (p0Q0 instanceof K) {
            p0E = p0Q0;
        } else {
            if (!(p0Q0 instanceof AbstractC0880f0)) {
                throw new p262qc.l();
            }
            AbstractC0880f0 abstractC0880f0 = (AbstractC0880f0) p0Q0;
            p0E = X.e(abstractC0880f0, abstractC0880f0.R0(true));
        }
        return O0.b(p0E, p0Q0);
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public K X0(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        U uA = kotlinTypeRefiner.a(V0());
        kotlin.jvm.internal.l.e(uA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        U uA2 = kotlinTypeRefiner.a(W0());
        kotlin.jvm.internal.l.e(uA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new L((AbstractC0880f0) uA, (AbstractC0880f0) uA2);
    }

    @Override // Md.K
    public String toString() {
        return '(' + V0() + ".." + W0() + ')';
    }
}
