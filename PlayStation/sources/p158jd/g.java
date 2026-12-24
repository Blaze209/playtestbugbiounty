package p158jd;

import Cd.e;
import Md.D0;
import Md.E0;
import Md.G0;
import Md.H;
import Md.I;
import Md.M0;
import Md.Q0;
import Md.U;
import Vc.n0;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: RawProjectionComputer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends H {

    /* JADX INFO: compiled from: RawProjectionComputer.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37731a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.FLEXIBLE_LOWER_BOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.FLEXIBLE_UPPER_BOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.INFLEXIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37731a = iArr;
        }
    }

    @Override // Md.H
    public E0 a(n0 parameter, I typeAttr, D0 typeParameterUpperBoundEraser, U erasedUpperBound) {
        l.g(parameter, "parameter");
        l.g(typeAttr, "typeAttr");
        l.g(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        l.g(erasedUpperBound, "erasedUpperBound");
        if (!(typeAttr instanceof p158jd.a)) {
            return super.a(parameter, typeAttr, typeParameterUpperBoundEraser, erasedUpperBound);
        }
        p158jd.a aVarL = (p158jd.a) typeAttr;
        if (!aVarL.i()) {
            aVarL = aVarL.l(c.INFLEXIBLE);
        }
        int i10 = a.f37731a[aVarL.g().ordinal()];
        if (i10 == 1) {
            return new G0(Q0.INVARIANT, erasedUpperBound);
        }
        if (i10 != 2 && i10 != 3) {
            throw new p262qc.l();
        }
        if (!parameter.p().d()) {
            return new G0(Q0.INVARIANT, e.m(parameter).H());
        }
        List<n0> parameters = erasedUpperBound.N0().getParameters();
        l.f(parameters, "getParameters(...)");
        if (!parameters.isEmpty()) {
            return new G0(Q0.OUT_VARIANCE, erasedUpperBound);
        }
        E0 e0T = M0.t(parameter, aVarL);
        l.d(e0T);
        return e0T;
    }
}
