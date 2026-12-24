package Md;

import java.util.List;

/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class I0 {
    public static final AbstractC0880f0 a(U u10) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        P0 p0Q0 = u10.Q0();
        AbstractC0880f0 abstractC0880f0 = p0Q0 instanceof AbstractC0880f0 ? (AbstractC0880f0) p0Q0 : null;
        if (abstractC0880f0 != null) {
            return abstractC0880f0;
        }
        throw new IllegalStateException(("This is should be simple type: " + u10).toString());
    }

    public static final U b(U u10, List<? extends E0> newArguments, Wc.h newAnnotations) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        kotlin.jvm.internal.l.g(newArguments, "newArguments");
        kotlin.jvm.internal.l.g(newAnnotations, "newAnnotations");
        return e(u10, newArguments, newAnnotations, null, 4, null);
    }

    public static final U c(U u10, List<? extends E0> newArguments, Wc.h newAnnotations, List<? extends E0> newArgumentsForUpperBound) {
        kotlin.jvm.internal.l.g(u10, "<this>");
        kotlin.jvm.internal.l.g(newArguments, "newArguments");
        kotlin.jvm.internal.l.g(newAnnotations, "newAnnotations");
        kotlin.jvm.internal.l.g(newArgumentsForUpperBound, "newArgumentsForUpperBound");
        if ((newArguments.isEmpty() || newArguments == u10.L0()) && newAnnotations == u10.getAnnotations()) {
            return u10;
        }
        u0 u0VarM0 = u10.M0();
        if ((newAnnotations instanceof Wc.p) && ((Wc.p) newAnnotations).isEmpty()) {
            newAnnotations = Wc.h.f10353d.b();
        }
        u0 u0VarA = v0.a(u0VarM0, newAnnotations);
        P0 p0Q0 = u10.Q0();
        if (p0Q0 instanceof K) {
            K k10 = (K) p0Q0;
            return X.e(d(k10.V0(), newArguments, u0VarA), d(k10.W0(), newArgumentsForUpperBound, u0VarA));
        }
        if (p0Q0 instanceof AbstractC0880f0) {
            return d((AbstractC0880f0) p0Q0, newArguments, u0VarA);
        }
        throw new p262qc.l();
    }

    public static final AbstractC0880f0 d(AbstractC0880f0 abstractC0880f0, List<? extends E0> newArguments, u0 newAttributes) {
        kotlin.jvm.internal.l.g(abstractC0880f0, "<this>");
        kotlin.jvm.internal.l.g(newArguments, "newArguments");
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        if (newArguments.isEmpty() && newAttributes == abstractC0880f0.M0()) {
            return abstractC0880f0;
        }
        if (newArguments.isEmpty()) {
            return abstractC0880f0.T0(newAttributes);
        }
        return abstractC0880f0 instanceof Od.i ? ((Od.i) abstractC0880f0).Z0(newArguments) : X.k(newAttributes, abstractC0880f0.N0(), newArguments, abstractC0880f0.O0(), null, 16, null);
    }

    public static /* synthetic */ U e(U u10, List list, Wc.h hVar, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = u10.L0();
        }
        if ((i10 & 2) != 0) {
            hVar = u10.getAnnotations();
        }
        if ((i10 & 4) != 0) {
            list2 = list;
        }
        return c(u10, list, hVar, list2);
    }

    public static /* synthetic */ AbstractC0880f0 f(AbstractC0880f0 abstractC0880f0, List list, u0 u0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = abstractC0880f0.L0();
        }
        if ((i10 & 2) != 0) {
            u0Var = abstractC0880f0.M0();
        }
        return d(abstractC0880f0, list, u0Var);
    }
}
