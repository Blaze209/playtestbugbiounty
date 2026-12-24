package Md;

import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final X f6118a = new X();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function1<Nd.g, AbstractC0880f0> f6119b = a.f6120q;

    /* JADX INFO: compiled from: KotlinTypeFactory.kt */
    static final class a implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f6120q = new a();

        a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(Nd.g gVar) {
            kotlin.jvm.internal.l.g(gVar, "<unused var>");
            return null;
        }
    }

    /* JADX INFO: compiled from: KotlinTypeFactory.kt */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC0880f0 f6121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y0 f6122b;

        public b(AbstractC0880f0 abstractC0880f0, y0 y0Var) {
            this.f6121a = abstractC0880f0;
            this.f6122b = y0Var;
        }

        public final AbstractC0880f0 a() {
            return this.f6121a;
        }

        public final y0 b() {
            return this.f6122b;
        }
    }

    private X() {
    }

    public static final AbstractC0880f0 c(Vc.m0 m0Var, List<? extends E0> arguments) {
        kotlin.jvm.internal.l.g(m0Var, "<this>");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        return new C0900p0(InterfaceC0903r0.a.f6188a, false).i(C0902q0.f6183e.a(null, m0Var, arguments), u0.f6192u.j());
    }

    private final Fd.k d(y0 y0Var, List<? extends E0> list, Nd.g gVar) {
        InterfaceC1169h interfaceC1169hT = y0Var.t();
        if (interfaceC1169hT instanceof Vc.n0) {
            return ((Vc.n0) interfaceC1169hT).t().r();
        }
        if (interfaceC1169hT instanceof InterfaceC1166e) {
            if (gVar == null) {
                gVar = Cd.e.r(Cd.e.s(interfaceC1169hT));
            }
            return list.isEmpty() ? Yc.A.b((InterfaceC1166e) interfaceC1169hT, gVar) : Yc.A.a((InterfaceC1166e) interfaceC1169hT, z0.f6221c.b(y0Var, list), gVar);
        }
        if (interfaceC1169hT instanceof Vc.m0) {
            return Od.l.a(Od.h.SCOPE_FOR_ABBREVIATION_TYPE, true, ((Vc.m0) interfaceC1169hT).getName().toString());
        }
        if (y0Var instanceof T) {
            return ((T) y0Var).f();
        }
        throw new IllegalStateException("Unsupported classifier: " + interfaceC1169hT + " for constructor: " + y0Var);
    }

    public static final P0 e(AbstractC0880f0 lowerBound, AbstractC0880f0 upperBound) {
        kotlin.jvm.internal.l.g(lowerBound, "lowerBound");
        kotlin.jvm.internal.l.g(upperBound, "upperBound");
        return kotlin.jvm.internal.l.c(lowerBound, upperBound) ? lowerBound : new L(lowerBound, upperBound);
    }

    public static final AbstractC0880f0 f(u0 attributes, Ad.q constructor, boolean z10) {
        kotlin.jvm.internal.l.g(attributes, "attributes");
        kotlin.jvm.internal.l.g(constructor, "constructor");
        return m(attributes, constructor, C3181o.l(), z10, Od.l.a(Od.h.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"));
    }

    private final b g(y0 y0Var, Nd.g gVar, List<? extends E0> list) {
        InterfaceC1169h interfaceC1169hF;
        InterfaceC1169h interfaceC1169hT = y0Var.t();
        if (interfaceC1169hT == null || (interfaceC1169hF = gVar.f(interfaceC1169hT)) == null) {
            return null;
        }
        if (interfaceC1169hF instanceof Vc.m0) {
            return new b(c((Vc.m0) interfaceC1169hF, list), null);
        }
        y0 y0VarS = interfaceC1169hF.l().s(gVar);
        kotlin.jvm.internal.l.f(y0VarS, "refine(...)");
        return new b(null, y0VarS);
    }

    public static final AbstractC0880f0 h(u0 attributes, InterfaceC1166e descriptor, List<? extends E0> arguments) {
        kotlin.jvm.internal.l.g(attributes, "attributes");
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        y0 y0VarL = descriptor.l();
        kotlin.jvm.internal.l.f(y0VarL, "getTypeConstructor(...)");
        return k(attributes, y0VarL, arguments, false, null, 16, null);
    }

    public static final AbstractC0880f0 i(u0 attributes, y0 constructor, List<? extends E0> arguments, boolean z10) {
        kotlin.jvm.internal.l.g(attributes, "attributes");
        kotlin.jvm.internal.l.g(constructor, "constructor");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        return k(attributes, constructor, arguments, z10, null, 16, null);
    }

    public static final AbstractC0880f0 j(u0 attributes, y0 constructor, List<? extends E0> arguments, boolean z10, Nd.g gVar) {
        kotlin.jvm.internal.l.g(attributes, "attributes");
        kotlin.jvm.internal.l.g(constructor, "constructor");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        if (!attributes.isEmpty() || !arguments.isEmpty() || z10 || constructor.t() == null) {
            return n(attributes, constructor, arguments, z10, f6118a.d(constructor, arguments, gVar), new V(constructor, arguments, attributes, z10));
        }
        InterfaceC1169h interfaceC1169hT = constructor.t();
        kotlin.jvm.internal.l.d(interfaceC1169hT);
        AbstractC0880f0 abstractC0880f0T = interfaceC1169hT.t();
        kotlin.jvm.internal.l.f(abstractC0880f0T, "getDefaultType(...)");
        return abstractC0880f0T;
    }

    public static /* synthetic */ AbstractC0880f0 k(u0 u0Var, y0 y0Var, List list, boolean z10, Nd.g gVar, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            gVar = null;
        }
        return j(u0Var, y0Var, list, z10, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC0880f0 l(y0 y0Var, List list, u0 u0Var, boolean z10, Nd.g refiner) {
        kotlin.jvm.internal.l.g(refiner, "refiner");
        b bVarG = f6118a.g(y0Var, refiner, list);
        if (bVarG == null) {
            return null;
        }
        AbstractC0880f0 abstractC0880f0A = bVarG.a();
        if (abstractC0880f0A != null) {
            return abstractC0880f0A;
        }
        y0 y0VarB = bVarG.b();
        kotlin.jvm.internal.l.d(y0VarB);
        return j(u0Var, y0VarB, list, z10, refiner);
    }

    public static final AbstractC0880f0 m(u0 attributes, y0 constructor, List<? extends E0> arguments, boolean z10, Fd.k memberScope) {
        kotlin.jvm.internal.l.g(attributes, "attributes");
        kotlin.jvm.internal.l.g(constructor, "constructor");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        kotlin.jvm.internal.l.g(memberScope, "memberScope");
        C0882g0 c0882g0 = new C0882g0(constructor, arguments, z10, memberScope, new W(constructor, arguments, attributes, z10, memberScope));
        return attributes.isEmpty() ? c0882g0 : new C0884h0(c0882g0, attributes);
    }

    public static final AbstractC0880f0 n(u0 attributes, y0 constructor, List<? extends E0> arguments, boolean z10, Fd.k memberScope, Function1<? super Nd.g, ? extends AbstractC0880f0> refinedTypeFactory) {
        kotlin.jvm.internal.l.g(attributes, "attributes");
        kotlin.jvm.internal.l.g(constructor, "constructor");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        kotlin.jvm.internal.l.g(memberScope, "memberScope");
        kotlin.jvm.internal.l.g(refinedTypeFactory, "refinedTypeFactory");
        C0882g0 c0882g0 = new C0882g0(constructor, arguments, z10, memberScope, refinedTypeFactory);
        return attributes.isEmpty() ? c0882g0 : new C0884h0(c0882g0, attributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC0880f0 o(y0 y0Var, List list, u0 u0Var, boolean z10, Fd.k kVar, Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        b bVarG = f6118a.g(y0Var, kotlinTypeRefiner, list);
        if (bVarG == null) {
            return null;
        }
        AbstractC0880f0 abstractC0880f0A = bVarG.a();
        if (abstractC0880f0A != null) {
            return abstractC0880f0A;
        }
        y0 y0VarB = bVarG.b();
        kotlin.jvm.internal.l.d(y0VarB);
        return m(u0Var, y0VarB, list, z10, kVar);
    }
}
