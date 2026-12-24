package Md;

import Nd.C0964d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class D0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f6046f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f6047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A0 f6048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Ld.f f6049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f6050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Ld.g<b, U> f6051e;

    /* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
        /* JADX WARN: Code duplicated, block: B:57:0x0136  */
        /* JADX WARN: Code duplicated, block: B:88:0x01cf  */
        public final U a(U u10, J0 substitutor, Set<? extends Vc.n0> set, boolean z10) {
            P0 p0F;
            U type;
            U type2;
            U type3;
            kotlin.jvm.internal.l.g(u10, "<this>");
            kotlin.jvm.internal.l.g(substitutor, "substitutor");
            P0 p0Q0 = u10.Q0();
            if (p0Q0 instanceof K) {
                K k10 = (K) p0Q0;
                AbstractC0880f0 abstractC0880f0V0 = k10.V0();
                if (!abstractC0880f0V0.N0().getParameters().isEmpty() && abstractC0880f0V0.N0().t() != null) {
                    List<Vc.n0> parameters = abstractC0880f0V0.N0().getParameters();
                    kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
                    ArrayList arrayList = new ArrayList(C3181o.w(parameters, 10));
                    for (Vc.n0 n0Var : parameters) {
                        E0 c0894m0 = (E0) C3181o.j0(u10.L0(), n0Var.getIndex());
                        if (!z10 || c0894m0 == null || (type3 = c0894m0.getType()) == null || Rd.d.i(type3)) {
                            boolean z11 = set != null && set.contains(n0Var);
                            if (c0894m0 == null || z11) {
                                c0894m0 = new C0894m0(n0Var);
                            } else {
                                H0 h0J = substitutor.j();
                                U type4 = c0894m0.getType();
                                kotlin.jvm.internal.l.f(type4, "getType(...)");
                                if (h0J.e(type4) == null) {
                                    c0894m0 = new C0894m0(n0Var);
                                }
                            }
                        }
                        arrayList.add(c0894m0);
                    }
                    abstractC0880f0V0 = I0.f(abstractC0880f0V0, arrayList, null, 2, null);
                }
                AbstractC0880f0 abstractC0880f0W0 = k10.W0();
                if (!abstractC0880f0W0.N0().getParameters().isEmpty() && abstractC0880f0W0.N0().t() != null) {
                    List<Vc.n0> parameters2 = abstractC0880f0W0.N0().getParameters();
                    kotlin.jvm.internal.l.f(parameters2, "getParameters(...)");
                    ArrayList arrayList2 = new ArrayList(C3181o.w(parameters2, 10));
                    for (Vc.n0 n0Var2 : parameters2) {
                        E0 c0894m1 = (E0) C3181o.j0(u10.L0(), n0Var2.getIndex());
                        if (!z10 || c0894m1 == null || (type2 = c0894m1.getType()) == null || Rd.d.i(type2)) {
                            boolean z12 = set != null && set.contains(n0Var2);
                            if (c0894m1 == null || z12) {
                                c0894m1 = new C0894m0(n0Var2);
                            } else {
                                H0 h0J2 = substitutor.j();
                                U type5 = c0894m1.getType();
                                kotlin.jvm.internal.l.f(type5, "getType(...)");
                                if (h0J2.e(type5) == null) {
                                    c0894m1 = new C0894m0(n0Var2);
                                }
                            }
                        }
                        arrayList2.add(c0894m1);
                    }
                    abstractC0880f0W0 = I0.f(abstractC0880f0W0, arrayList2, null, 2, null);
                }
                p0F = X.e(abstractC0880f0V0, abstractC0880f0W0);
            } else {
                if (!(p0Q0 instanceof AbstractC0880f0)) {
                    throw new p262qc.l();
                }
                AbstractC0880f0 abstractC0880f0 = (AbstractC0880f0) p0Q0;
                if (abstractC0880f0.N0().getParameters().isEmpty() || abstractC0880f0.N0().t() == null) {
                    p0F = abstractC0880f0;
                } else {
                    List<Vc.n0> parameters3 = abstractC0880f0.N0().getParameters();
                    kotlin.jvm.internal.l.f(parameters3, "getParameters(...)");
                    ArrayList arrayList3 = new ArrayList(C3181o.w(parameters3, 10));
                    for (Vc.n0 n0Var3 : parameters3) {
                        E0 c0894m2 = (E0) C3181o.j0(u10.L0(), n0Var3.getIndex());
                        if (!z10 || c0894m2 == null || (type = c0894m2.getType()) == null || Rd.d.i(type)) {
                            boolean z13 = set != null && set.contains(n0Var3);
                            if (c0894m2 == null || z13) {
                                c0894m2 = new C0894m0(n0Var3);
                            } else {
                                H0 h0J3 = substitutor.j();
                                U type6 = c0894m2.getType();
                                kotlin.jvm.internal.l.f(type6, "getType(...)");
                                if (h0J3.e(type6) == null) {
                                    c0894m2 = new C0894m0(n0Var3);
                                }
                            }
                        }
                        arrayList3.add(c0894m2);
                    }
                    p0F = I0.f(abstractC0880f0, arrayList3, null, 2, null);
                }
            }
            U uN = substitutor.n(O0.b(p0F, p0Q0), Q0.OUT_VARIANCE);
            kotlin.jvm.internal.l.f(uN, "safeSubstitute(...)");
            return uN;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Vc.n0 f6052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final I f6053b;

        public b(Vc.n0 typeParameter, I typeAttr) {
            kotlin.jvm.internal.l.g(typeParameter, "typeParameter");
            kotlin.jvm.internal.l.g(typeAttr, "typeAttr");
            this.f6052a = typeParameter;
            this.f6053b = typeAttr;
        }

        public final I a() {
            return this.f6053b;
        }

        public final Vc.n0 b() {
            return this.f6052a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.l.c(bVar.f6052a, this.f6052a) && kotlin.jvm.internal.l.c(bVar.f6053b, this.f6053b);
        }

        public int hashCode() {
            int iHashCode = this.f6052a.hashCode();
            return iHashCode + (iHashCode * 31) + this.f6053b.hashCode();
        }

        public String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.f6052a + ", typeAttr=" + this.f6053b + ')';
        }
    }

    public D0(H projectionComputer, A0 options) {
        kotlin.jvm.internal.l.g(projectionComputer, "projectionComputer");
        kotlin.jvm.internal.l.g(options, "options");
        this.f6047a = projectionComputer;
        this.f6048b = options;
        Ld.f fVar = new Ld.f("Type parameter upper bound erasure results");
        this.f6049c = fVar;
        this.f6050d = p262qc.h.a(new B0(this));
        Ld.g<b, U> gVarH = fVar.h(new C0(this));
        kotlin.jvm.internal.l.f(gVarH, "createMemoizedFunction(...)");
        this.f6051e = gVarH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Od.i c(D0 d10) {
        return Od.l.d(Od.k.f6767P0, d10.toString());
    }

    private final U d(I i10) {
        U uD;
        AbstractC0880f0 abstractC0880f0A = i10.a();
        return (abstractC0880f0A == null || (uD = Rd.d.D(abstractC0880f0A)) == null) ? h() : uD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U f(D0 d10, b bVar) {
        return d10.g(bVar.b(), bVar.a());
    }

    private final U g(Vc.n0 n0Var, I i10) {
        E0 e0A;
        Set<Vc.n0> setC = i10.c();
        if (setC != null && setC.contains(n0Var.a())) {
            return d(i10);
        }
        AbstractC0880f0 abstractC0880f0T = n0Var.t();
        kotlin.jvm.internal.l.f(abstractC0880f0T, "getDefaultType(...)");
        Set<Vc.n0> setL = Rd.d.l(abstractC0880f0T, setC);
        LinkedHashMap linkedHashMap = new LinkedHashMap(Lc.g.d(p277rc.I.d(C3181o.w(setL, 10)), 16));
        for (Vc.n0 n0Var2 : setL) {
            if (setC == null || !setC.contains(n0Var2)) {
                e0A = this.f6047a.a(n0Var2, i10, this, e(n0Var2, i10.d(n0Var)));
            } else {
                e0A = M0.t(n0Var2, i10);
                kotlin.jvm.internal.l.f(e0A, "makeStarProjection(...)");
            }
            p262qc.n nVarA = p262qc.t.a(n0Var2.l(), e0A);
            linkedHashMap.put(nVarA.c(), nVarA.d());
        }
        J0 j0G = J0.g(z0.a.e(z0.f6221c, linkedHashMap, false, 2, null));
        kotlin.jvm.internal.l.f(j0G, "create(...)");
        List<U> upperBounds = n0Var.getUpperBounds();
        kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
        Set<U> setI = i(j0G, upperBounds, i10);
        if (setI.isEmpty()) {
            return d(i10);
        }
        if (!this.f6048b.a()) {
            if (setI.size() == 1) {
                return (U) C3181o.C0(setI);
            }
            throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
        }
        List listP0 = C3181o.P0(setI);
        ArrayList arrayList = new ArrayList(C3181o.w(listP0, 10));
        Iterator it = listP0.iterator();
        while (it.hasNext()) {
            arrayList.add(((U) it.next()).Q0());
        }
        return C0964d.a(arrayList);
    }

    private final Od.i h() {
        return (Od.i) this.f6050d.getValue();
    }

    private final Set<U> i(J0 j10, List<? extends U> list, I i10) {
        Set setB = p277rc.Q.b();
        for (U u10 : list) {
            InterfaceC1169h interfaceC1169hT = u10.N0().t();
            if (interfaceC1169hT instanceof InterfaceC1166e) {
                setB.add(f6046f.a(u10, j10, i10.c(), this.f6048b.b()));
            } else if (interfaceC1169hT instanceof Vc.n0) {
                Set<Vc.n0> setC = i10.c();
                if (setC == null || !setC.contains(interfaceC1169hT)) {
                    List<U> upperBounds = ((Vc.n0) interfaceC1169hT).getUpperBounds();
                    kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
                    setB.addAll(i(j10, upperBounds, i10));
                } else {
                    setB.add(d(i10));
                }
            }
            if (!this.f6048b.a()) {
                break;
            }
        }
        return p277rc.Q.a(setB);
    }

    public final U e(Vc.n0 typeParameter, I typeAttr) {
        kotlin.jvm.internal.l.g(typeParameter, "typeParameter");
        kotlin.jvm.internal.l.g(typeAttr, "typeAttr");
        U uInvoke = this.f6051e.invoke(new b(typeParameter, typeAttr));
        kotlin.jvm.internal.l.f(uInvoke, "invoke(...)");
        return uInvoke;
    }

    public /* synthetic */ D0(H h10, A0 a10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(h10, (i10 & 2) != 0 ? new A0(false, false) : a10);
    }
}
