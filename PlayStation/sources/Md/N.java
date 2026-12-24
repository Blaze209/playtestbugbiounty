package Md;

/* JADX INFO: compiled from: flexibleTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class N {
    public static final K a(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        P0 p0Q0 = u10.Q0();
        kotlin.jvm.internal.l.e(p0Q0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return (K) p0Q0;
    }

    public static final boolean b(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        return u10.Q0() instanceof K;
    }

    public static final AbstractC0880f0 c(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        P0 p0Q0 = u10.Q0();
        if (p0Q0 instanceof K) {
            return ((K) p0Q0).V0();
        }
        if (p0Q0 instanceof AbstractC0880f0) {
            return (AbstractC0880f0) p0Q0;
        }
        throw new p262qc.l();
    }

    public static final AbstractC0880f0 d(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        P0 p0Q0 = u10.Q0();
        if (p0Q0 instanceof K) {
            return ((K) p0Q0).W0();
        }
        if (p0Q0 instanceof AbstractC0880f0) {
            return (AbstractC0880f0) p0Q0;
        }
        throw new p262qc.l();
    }
}
