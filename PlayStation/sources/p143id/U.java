package p143id;

import Fd.d;
import Fd.l;
import Ld.g;
import Ld.h;
import Ld.i;
import Ld.m;
import Md.L0;
import Md.M0;
import Sc.j;
import Vc.F;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.a0;
import Vc.d0;
import Vc.h0;
import Vc.n0;
import Vc.u0;
import Vc.v0;
import Yc.K;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.x;
import p081ed.V;
import p113gd.e;
import p128hd.c;
import p128hd.k;
import p188ld.B;
import p188ld.n;
import p188ld.r;
import p188ld.y;
import p262qc.t;
import p277rc.C3181o;
import p277rc.I;
import p277rc.IndexedValue;
import p323ud.f;

/* JADX INFO: compiled from: LazyJavaScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class U extends l {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f37153m = {D.h(new x(D.b(U.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), D.h(new x(D.b(U.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), D.h(new x(D.b(U.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f37154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final U f37155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i<Collection<InterfaceC1174m>> f37156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i<InterfaceC2819c> f37157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g<f, Collection<h0>> f37158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h<f, a0> f37159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g<f, Collection<h0>> f37160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final i f37161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final i f37162j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final i f37163k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final g<f, List<a0>> f37164l;

    /* JADX INFO: compiled from: LazyJavaScope.kt */
    protected static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Md.U f37165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Md.U f37166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<u0> f37167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<n0> f37168d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f37169e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List<String> f37170f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Md.U returnType, Md.U u10, List<? extends u0> valueParameters, List<? extends n0> typeParameters, boolean z10, List<String> errors) {
            kotlin.jvm.internal.l.g(returnType, "returnType");
            kotlin.jvm.internal.l.g(valueParameters, "valueParameters");
            kotlin.jvm.internal.l.g(typeParameters, "typeParameters");
            kotlin.jvm.internal.l.g(errors, "errors");
            this.f37165a = returnType;
            this.f37166b = u10;
            this.f37167c = valueParameters;
            this.f37168d = typeParameters;
            this.f37169e = z10;
            this.f37170f = errors;
        }

        public final List<String> a() {
            return this.f37170f;
        }

        public final boolean b() {
            return this.f37169e;
        }

        public final Md.U c() {
            return this.f37166b;
        }

        public final Md.U d() {
            return this.f37165a;
        }

        public final List<n0> e() {
            return this.f37168d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f37165a, aVar.f37165a) && kotlin.jvm.internal.l.c(this.f37166b, aVar.f37166b) && kotlin.jvm.internal.l.c(this.f37167c, aVar.f37167c) && kotlin.jvm.internal.l.c(this.f37168d, aVar.f37168d) && this.f37169e == aVar.f37169e && kotlin.jvm.internal.l.c(this.f37170f, aVar.f37170f);
        }

        public final List<u0> f() {
            return this.f37167c;
        }

        public int hashCode() {
            int iHashCode = this.f37165a.hashCode() * 31;
            Md.U u10 = this.f37166b;
            return ((((((((iHashCode + (u10 == null ? 0 : u10.hashCode())) * 31) + this.f37167c.hashCode()) * 31) + this.f37168d.hashCode()) * 31) + Boolean.hashCode(this.f37169e)) * 31) + this.f37170f.hashCode();
        }

        public String toString() {
            return "MethodSignatureData(returnType=" + this.f37165a + ", receiverType=" + this.f37166b + ", valueParameters=" + this.f37167c + ", typeParameters=" + this.f37168d + ", hasStableParameterNames=" + this.f37169e + ", errors=" + this.f37170f + ')';
        }
    }

    /* JADX INFO: compiled from: LazyJavaScope.kt */
    protected static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<u0> f37171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f37172b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends u0> descriptors, boolean z10) {
            kotlin.jvm.internal.l.g(descriptors, "descriptors");
            this.f37171a = descriptors;
            this.f37172b = z10;
        }

        public final List<u0> a() {
            return this.f37171a;
        }

        public final boolean b() {
            return this.f37172b;
        }
    }

    public /* synthetic */ U(k kVar, U u10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, (i10 & 2) != 0 ? null : u10);
    }

    private final K E(n nVar) {
        p113gd.f fVarF1 = p113gd.f.f1(R(), p128hd.h.a(this.f37154b, nVar), F.FINAL, V.d(nVar.getVisibility()), !nVar.isFinal(), nVar.getName(), this.f37154b.a().t().a(nVar), U(nVar));
        kotlin.jvm.internal.l.f(fVarF1, "create(...)");
        return fVarF1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a0 F(U u10, f name) {
        kotlin.jvm.internal.l.g(name, "name");
        U u11 = u10.f37155c;
        if (u11 != null) {
            return u11.f37159g.invoke(name);
        }
        n nVarB = u10.f37157e.invoke().b(name);
        if (nVarB == null || nVarB.H()) {
            return null;
        }
        return u10.a0(nVarB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection G(U u10, f name) {
        kotlin.jvm.internal.l.g(name, "name");
        U u11 = u10.f37155c;
        if (u11 != null) {
            return u11.f37158f.invoke(name);
        }
        ArrayList arrayList = new ArrayList();
        for (r rVar : u10.f37157e.invoke().c(name)) {
            e eVarZ = u10.Z(rVar);
            if (u10.V(eVarZ)) {
                u10.f37154b.a().h().e(rVar, eVarZ);
                arrayList.add(eVarZ);
            }
        }
        u10.y(arrayList, name);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2819c H(U u10) {
        return u10.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set I(U u10) {
        return u10.x(d.f2578v, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection J(U u10, f name) {
        kotlin.jvm.internal.l.g(name, "name");
        LinkedHashSet linkedHashSet = new LinkedHashSet(u10.f37158f.invoke(name));
        u10.e0(linkedHashSet);
        u10.B(linkedHashSet, name);
        return C3181o.P0(u10.f37154b.a().r().p(u10.f37154b, linkedHashSet));
    }

    private final Set<f> M() {
        return (Set) m.a(this.f37163k, this, f37153m[2]);
    }

    private final Set<f> P() {
        return (Set) m.a(this.f37161i, this, f37153m[0]);
    }

    private final Set<f> S() {
        return (Set) m.a(this.f37162j, this, f37153m[1]);
    }

    private final Md.U T(n nVar) {
        Md.U uP = this.f37154b.g().p(nVar.getType(), p158jd.b.b(L0.COMMON, false, false, null, 7, null));
        if ((!j.s0(uP) && !j.v0(uP)) || !U(nVar) || !nVar.P()) {
            return uP;
        }
        Md.U uN = M0.n(uP);
        kotlin.jvm.internal.l.f(uN, "makeNotNullable(...)");
        return uN;
    }

    private final boolean U(n nVar) {
        return nVar.isFinal() && nVar.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List W(U u10, f name) {
        kotlin.jvm.internal.l.g(name, "name");
        ArrayList arrayList = new ArrayList();
        Wd.a.a(arrayList, u10.f37159g.invoke(name));
        u10.C(name, arrayList);
        return p383yd.i.t(u10.R()) ? C3181o.P0(arrayList) : C3181o.P0(u10.f37154b.a().r().p(u10.f37154b, arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set X(U u10) {
        return u10.D(d.f2579w, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, Yc.K] */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, Yc.K] */
    private final a0 a0(n nVar) {
        C c10 = new C();
        ?? E10 = E(nVar);
        c10.f38641q = E10;
        E10.V0(null, null, null, null);
        ((K) c10.f38641q).b1(T(nVar), C3181o.l(), O(), null, C3181o.l());
        InterfaceC1174m interfaceC1174mR = R();
        InterfaceC1166e interfaceC1166e = interfaceC1174mR instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1174mR : null;
        if (interfaceC1166e != null) {
            c10.f38641q = this.f37154b.a().w().b(interfaceC1166e, (K) c10.f38641q, this.f37154b);
        }
        T t10 = c10.f38641q;
        if (p383yd.i.K((v0) t10, ((K) t10).getType())) {
            ((K) c10.f38641q).L0(new I(this, nVar, c10));
        }
        this.f37154b.a().h().c(nVar, (a0) c10.f38641q);
        return (a0) c10.f38641q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ld.j b0(U u10, n nVar, C c10) {
        return u10.f37154b.e().d(new J(u10, nVar, c10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ad.g c0(U u10, n nVar, C c10) {
        return u10.f37154b.a().g().a(nVar, (a0) c10.f38641q);
    }

    private final void e0(Set<h0> set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : set) {
            String strC = p218nd.C.c((h0) obj, false, false, 2, null);
            Object arrayList = linkedHashMap.get(strC);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strC, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (List list : linkedHashMap.values()) {
            if (list.size() != 1) {
                Collection<? extends h0> collectionB = p383yd.r.b(list, T.f37152q);
                set.removeAll(list);
                set.addAll(collectionB);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1162a f0(h0 selectMostSpecificInEachOverridableGroup) {
        kotlin.jvm.internal.l.g(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection t(U u10) {
        return u10.w(d.f2571o, Fd.k.f2597a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set u(U u10) {
        return u10.v(d.f2576t, null);
    }

    protected final Md.U A(r method, k c10) {
        kotlin.jvm.internal.l.g(method, "method");
        kotlin.jvm.internal.l.g(c10, "c");
        return c10.g().p(method.getReturnType(), p158jd.b.b(L0.COMMON, method.Q().q(), false, null, 6, null));
    }

    protected abstract void B(Collection<h0> collection, f fVar);

    protected abstract void C(f fVar, Collection<a0> collection);

    protected abstract Set<f> D(d dVar, Function1<? super f, Boolean> function1);

    protected final i<Collection<InterfaceC1174m>> K() {
        return this.f37156d;
    }

    protected final k L() {
        return this.f37154b;
    }

    protected final i<InterfaceC2819c> N() {
        return this.f37157e;
    }

    protected abstract d0 O();

    protected final U Q() {
        return this.f37155c;
    }

    protected abstract InterfaceC1174m R();

    protected boolean V(e eVar) {
        kotlin.jvm.internal.l.g(eVar, "<this>");
        return true;
    }

    protected abstract a Y(r rVar, List<? extends n0> list, Md.U u10, List<? extends u0> list2);

    protected final e Z(r method) {
        kotlin.jvm.internal.l.g(method, "method");
        e eVarP1 = e.p1(R(), p128hd.h.a(this.f37154b, method), method.getName(), this.f37154b.a().t().a(method), this.f37157e.invoke().e(method.getName()) != null && method.h().isEmpty());
        kotlin.jvm.internal.l.f(eVarP1, "createJavaMethod(...)");
        k kVarI = c.i(this.f37154b, eVarP1, method, 0, 4, null);
        List<y> typeParameters = method.getTypeParameters();
        List<? extends n0> arrayList = new ArrayList<>(C3181o.w(typeParameters, 10));
        Iterator<T> it = typeParameters.iterator();
        while (it.hasNext()) {
            n0 n0VarA = kVarI.f().a((y) it.next());
            kotlin.jvm.internal.l.d(n0VarA);
            arrayList.add(n0VarA);
        }
        b bVarD0 = d0(kVarI, eVarP1, method.h());
        a aVarY = Y(method, arrayList, A(method, kVarI), bVarD0.a());
        Md.U uC = aVarY.c();
        eVarP1.o1(uC != null ? p383yd.h.i(eVarP1, uC, Wc.h.f10353d.b()) : null, O(), C3181o.l(), aVarY.e(), aVarY.f(), aVarY.d(), F.f10071q.a(false, method.isAbstract(), true ^ method.isFinal()), V.d(method.getVisibility()), aVarY.c() != null ? I.e(t.a(e.f35338Z, C3181o.g0(bVarD0.a()))) : I.h());
        eVarP1.s1(aVarY.b(), bVarD0.b());
        if (!aVarY.a().isEmpty()) {
            kVarI.a().s().a(eVarP1, aVarY.a());
        }
        return eVarP1;
    }

    @Override // Fd.l, Fd.k
    public Collection<h0> a(f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return !b().contains(name) ? C3181o.l() : this.f37160h.invoke(name);
    }

    @Override // Fd.l, Fd.k
    public Set<f> b() {
        return P();
    }

    @Override // Fd.l, Fd.k
    public Collection<a0> c(f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return !d().contains(name) ? C3181o.l() : this.f37164l.invoke(name);
    }

    @Override // Fd.l, Fd.k
    public Set<f> d() {
        return S();
    }

    protected final b d0(k kVar, InterfaceC1186z function, List<? extends B> jValueParameters) {
        p262qc.n nVarA;
        f name;
        k c10 = kVar;
        kotlin.jvm.internal.l.g(c10, "c");
        kotlin.jvm.internal.l.g(function, "function");
        kotlin.jvm.internal.l.g(jValueParameters, "jValueParameters");
        Iterable<IndexedValue> iterableV0 = C3181o.V0(jValueParameters);
        ArrayList arrayList = new ArrayList(C3181o.w(iterableV0, 10));
        boolean z10 = false;
        for (IndexedValue indexedValue : iterableV0) {
            int index = indexedValue.getIndex();
            B b10 = (B) indexedValue.b();
            Wc.h hVarA = p128hd.h.a(c10, b10);
            p158jd.a aVarB = p158jd.b.b(L0.COMMON, false, false, null, 7, null);
            if (b10.a()) {
                p188ld.x type = b10.getType();
                p188ld.f fVar = type instanceof p188ld.f ? (p188ld.f) type : null;
                if (fVar == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + b10);
                }
                Md.U uL = kVar.g().l(fVar, aVarB, true);
                nVarA = t.a(uL, kVar.d().q().k(uL));
            } else {
                nVarA = t.a(kVar.g().p(b10.getType(), aVarB), null);
            }
            Md.U u10 = (Md.U) nVarA.a();
            Md.U u11 = (Md.U) nVarA.b();
            if (kotlin.jvm.internal.l.c(function.getName().d(), "equals") && jValueParameters.size() == 1 && kotlin.jvm.internal.l.c(kVar.d().q().I(), u10)) {
                name = f.j("other");
            } else {
                name = b10.getName();
                if (name == null) {
                    z10 = true;
                }
                if (name == null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append('p');
                    sb2.append(index);
                    name = f.j(sb2.toString());
                    kotlin.jvm.internal.l.f(name, "identifier(...)");
                }
            }
            boolean z11 = z10;
            f fVar2 = name;
            kotlin.jvm.internal.l.d(fVar2);
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new Yc.V(function, null, index, hVarA, fVar2, u10, false, false, false, u11, kVar.a().t().a(b10)));
            arrayList = arrayList2;
            z10 = z11;
            c10 = kVar;
        }
        return new b(C3181o.P0(arrayList), z10);
    }

    @Override // Fd.l, Fd.n
    public Collection<InterfaceC1174m> e(d kindFilter, Function1<? super f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        return this.f37156d.invoke();
    }

    @Override // Fd.l, Fd.k
    public Set<f> f() {
        return M();
    }

    public String toString() {
        return "Lazy scope for " + R();
    }

    protected abstract Set<f> v(d dVar, Function1<? super f, Boolean> function1);

    protected final List<InterfaceC1174m> w(d kindFilter, Function1<? super f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        p065dd.d dVar = p065dd.d.WHEN_GET_ALL_DESCRIPTORS;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (kindFilter.a(d.f2559c.c())) {
            for (f fVar : v(kindFilter, nameFilter)) {
                if (nameFilter.invoke(fVar).booleanValue()) {
                    Wd.a.a(linkedHashSet, g(fVar, dVar));
                }
            }
        }
        if (kindFilter.a(d.f2559c.d()) && !kindFilter.l().contains(Fd.c.a.f2556a)) {
            for (f fVar2 : x(kindFilter, nameFilter)) {
                if (nameFilter.invoke(fVar2).booleanValue()) {
                    linkedHashSet.addAll(a(fVar2, dVar));
                }
            }
        }
        if (kindFilter.a(d.f2559c.i()) && !kindFilter.l().contains(Fd.c.a.f2556a)) {
            for (f fVar3 : D(kindFilter, nameFilter)) {
                if (nameFilter.invoke(fVar3).booleanValue()) {
                    linkedHashSet.addAll(c(fVar3, dVar));
                }
            }
        }
        return C3181o.P0(linkedHashSet);
    }

    protected abstract Set<f> x(d dVar, Function1<? super f, Boolean> function1);

    protected void y(Collection<h0> result, f name) {
        kotlin.jvm.internal.l.g(result, "result");
        kotlin.jvm.internal.l.g(name, "name");
    }

    protected abstract InterfaceC2819c z();

    public U(k c10, U u10) {
        kotlin.jvm.internal.l.g(c10, "c");
        this.f37154b = c10;
        this.f37155c = u10;
        this.f37156d = c10.e().g(new H(this), C3181o.l());
        this.f37157e = c10.e().f(new K(this));
        this.f37158f = c10.e().h(new L(this));
        this.f37159g = c10.e().i(new M(this));
        this.f37160h = c10.e().h(new N(this));
        this.f37161i = c10.e().f(new O(this));
        this.f37162j = c10.e().f(new P(this));
        this.f37163k = c10.e().f(new Q(this));
        this.f37164l = c10.e().h(new S(this));
    }
}
