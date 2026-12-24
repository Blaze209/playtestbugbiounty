package p158jd;

import Cd.e;
import Md.AbstractC0880f0;
import Md.D0;
import Md.E0;
import Md.G0;
import Md.H;
import Md.H0;
import Md.L0;
import Md.N;
import Md.Q0;
import Md.U;
import Md.X;
import Md.Y;
import Md.u0;
import Md.y0;
import Nd.g;
import Od.k;
import Sc.j;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.n0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p262qc.n;
import p262qc.t;
import p277rc.C3181o;
import p323ud.b;

/* JADX INFO: compiled from: RawSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends H0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f37736e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final p158jd.a f37737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final p158jd.a f37738g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f37739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final D0 f37740d;

    /* JADX INFO: compiled from: RawSubstitution.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        L0 l10 = L0.COMMON;
        f37737f = b.b(l10, false, true, null, 5, null).l(c.FLEXIBLE_LOWER_BOUND);
        f37738g = b.b(l10, false, true, null, 5, null).l(c.FLEXIBLE_UPPER_BOUND);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(D0 d10) {
        g gVar = new g();
        this.f37739c = gVar;
        if (d10 == null) {
            d10 = new D0(gVar, null, 2, 0 == true ? 1 : 0);
        }
        this.f37740d = d10;
    }

    private final n<AbstractC0880f0, Boolean> j(AbstractC0880f0 abstractC0880f0, InterfaceC1166e interfaceC1166e, p158jd.a aVar) {
        if (abstractC0880f0.N0().getParameters().isEmpty()) {
            return t.a(abstractC0880f0, Boolean.FALSE);
        }
        if (j.c0(abstractC0880f0)) {
            E0 e10 = abstractC0880f0.L0().get(0);
            Q0 q0A = e10.a();
            U type = e10.getType();
            l.f(type, "getType(...)");
            return t.a(X.k(abstractC0880f0.M0(), abstractC0880f0.N0(), C3181o.e(new G0(q0A, l(type, aVar))), abstractC0880f0.O0(), null, 16, null), Boolean.FALSE);
        }
        if (Y.a(abstractC0880f0)) {
            return t.a(Od.l.d(k.f6794d0, abstractC0880f0.N0().toString()), Boolean.FALSE);
        }
        Fd.k kVarH0 = interfaceC1166e.h0(this);
        l.f(kVarH0, "getMemberScope(...)");
        u0 u0VarM0 = abstractC0880f0.M0();
        y0 y0VarL = interfaceC1166e.l();
        l.f(y0VarL, "getTypeConstructor(...)");
        List<n0> parameters = interfaceC1166e.l().getParameters();
        l.f(parameters, "getParameters(...)");
        ArrayList arrayList = new ArrayList(C3181o.w(parameters, 10));
        for (n0 n0Var : parameters) {
            g gVar = this.f37739c;
            l.d(n0Var);
            arrayList.add(H.b(gVar, n0Var, aVar, this.f37740d, null, 8, null));
        }
        return t.a(X.n(u0VarM0, y0VarL, arrayList, abstractC0880f0.O0(), kVarH0, new h(interfaceC1166e, this, abstractC0880f0, aVar)), Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC0880f0 k(InterfaceC1166e interfaceC1166e, i iVar, AbstractC0880f0 abstractC0880f0, p158jd.a aVar, g kotlinTypeRefiner) {
        InterfaceC1166e interfaceC1166eB;
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        b bVarN = e.n(interfaceC1166e);
        if (bVarN == null || (interfaceC1166eB = kotlinTypeRefiner.b(bVarN)) == null || l.c(interfaceC1166eB, interfaceC1166e)) {
            return null;
        }
        return iVar.j(abstractC0880f0, interfaceC1166eB, aVar).c();
    }

    private final U l(U u10, p158jd.a aVar) {
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        if (interfaceC1169hT instanceof n0) {
            return l(this.f37740d.e((n0) interfaceC1169hT, aVar.j(true)), aVar);
        }
        if (!(interfaceC1169hT instanceof InterfaceC1166e)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + interfaceC1169hT).toString());
        }
        InterfaceC1169h interfaceC1169hT2 = N.d(u10).N0().t();
        if (interfaceC1169hT2 instanceof InterfaceC1166e) {
            n<AbstractC0880f0, Boolean> nVarJ = j(N.c(u10), (InterfaceC1166e) interfaceC1169hT, f37737f);
            AbstractC0880f0 abstractC0880f0A = nVarJ.a();
            boolean zBooleanValue = nVarJ.b().booleanValue();
            n<AbstractC0880f0, Boolean> nVarJ2 = j(N.d(u10), (InterfaceC1166e) interfaceC1169hT2, f37738g);
            AbstractC0880f0 abstractC0880f0A2 = nVarJ2.a();
            return (zBooleanValue || nVarJ2.b().booleanValue()) ? new k(abstractC0880f0A, abstractC0880f0A2) : X.e(abstractC0880f0A, abstractC0880f0A2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + interfaceC1169hT2 + "\" while for lower it's \"" + interfaceC1169hT + '\"').toString());
    }

    static /* synthetic */ U m(i iVar, U u10, p158jd.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = new p158jd.a(L0.COMMON, null, false, false, null, null, 62, null);
        }
        return iVar.l(u10, aVar);
    }

    @Override // Md.H0
    public boolean f() {
        return false;
    }

    @Override // Md.H0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public G0 e(U key) {
        l.g(key, "key");
        return new G0(m(this, key, null, 2, null));
    }

    public /* synthetic */ i(D0 d10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : d10);
    }
}
