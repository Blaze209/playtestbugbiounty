package Od;

import Md.H0;
import Md.J0;
import Vc.C1180t;
import Vc.EnumC1167f;
import Vc.F;
import Vc.I;
import Vc.InterfaceC1166e;
import Vc.i0;
import Yc.C1241i;
import Yc.C1243k;
import java.util.List;
import p277rc.C3181o;
import p277rc.Q;

/* JADX INFO: compiled from: ErrorClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends C1243k {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(p323ud.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        l lVar = l.f6824a;
        I i10 = lVar.i();
        F f10 = F.OPEN;
        EnumC1167f enumC1167f = EnumC1167f.CLASS;
        List listL = C3181o.l();
        i0 i0Var = i0.f10124a;
        super(i10, name, f10, enumC1167f, listL, i0Var, false, Ld.f.f5673e);
        C1241i c1241iN1 = C1241i.n1(this, Wc.h.f10353d.b(), true, i0Var);
        c1241iN1.q1(C3181o.l(), C1180t.f10135d);
        kotlin.jvm.internal.l.f(c1241iN1, "apply(...)");
        Fd.k kVarB = l.b(h.SCOPE_FOR_ERROR_CLASS, c1241iN1.getName().toString(), "");
        k kVar = k.f6761M0;
        c1241iN1.g1(new i(lVar.e(kVar, new String[0]), kVarB, kVar, null, false, new String[0], 24, null));
        K0(kVarB, Q.c(c1241iN1), c1241iN1);
    }

    @Override // Yc.AbstractC1233a, Vc.k0
    /* JADX INFO: renamed from: F0 */
    public InterfaceC1166e c(J0 substitutor) {
        kotlin.jvm.internal.l.g(substitutor, "substitutor");
        return this;
    }

    @Override // Yc.AbstractC1233a, Yc.z
    public Fd.k G(H0 typeSubstitution, Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(typeSubstitution, "typeSubstitution");
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return l.b(h.SCOPE_FOR_ERROR_CLASS, getName().toString(), typeSubstitution.toString());
    }

    @Override // Yc.C1243k
    public String toString() {
        String strD = getName().d();
        kotlin.jvm.internal.l.f(strD, "asString(...)");
        return strD;
    }
}
