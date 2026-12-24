package Md;

/* JADX INFO: compiled from: ErasureProjectionComputer.kt */
/* JADX INFO: loaded from: classes3.dex */
public class H {
    public static /* synthetic */ E0 b(H h10, Vc.n0 n0Var, I i10, D0 d10, U u10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeProjection");
        }
        if ((i11 & 8) != 0) {
            u10 = d10.e(n0Var, i10);
        }
        return h10.a(n0Var, i10, d10, u10);
    }

    public E0 a(Vc.n0 parameter, I typeAttr, D0 typeParameterUpperBoundEraser, U erasedUpperBound) {
        kotlin.jvm.internal.l.g(parameter, "parameter");
        kotlin.jvm.internal.l.g(typeAttr, "typeAttr");
        kotlin.jvm.internal.l.g(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        kotlin.jvm.internal.l.g(erasedUpperBound, "erasedUpperBound");
        return new G0(Q0.OUT_VARIANCE, erasedUpperBound);
    }
}
