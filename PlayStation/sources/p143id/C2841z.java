package p143id;

import Id.InterfaceC0770w;
import Ld.h;
import Ld.i;
import Md.L0;
import Md.M0;
import Md.U;
import Sc.j;
import Sc.p;
import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.F;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1173l;
import Vc.InterfaceC1186z;
import Vc.a0;
import Vc.b0;
import Vc.d0;
import Vc.h0;
import Vc.n0;
import Vc.u0;
import Yc.C1241i;
import Yc.C1249q;
import Yc.L;
import Yc.M;
import Yc.O;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C2925i;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p081ed.C2142f;
import p081ed.C2145i;
import p081ed.C2149m;
import p081ed.H;
import p081ed.I;
import p081ed.InterfaceC2156u;
import p081ed.N;
import p081ed.T;
import p081ed.V;
import p081ed.y;
import p081ed.z;
import p113gd.d;
import p113gd.e;
import p128hd.c;
import p128hd.k;
import p188ld.g;
import p188ld.n;
import p188ld.q;
import p188ld.r;
import p188ld.w;
import p188ld.x;
import p203md.e0;
import p218nd.C;
import p277rc.C3181o;
import p277rc.Q;
import p323ud.f;
import p383yd.o;

/* JADX INFO: renamed from: id.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2841z extends U {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final InterfaceC1166e f37249n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final g f37250o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f37251p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i<List<InterfaceC1165d>> f37252q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final i<Set<f>> f37253r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final i<Set<f>> f37254s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final i<Map<f, n>> f37255t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final h<f, InterfaceC1166e> f37256u;

    /* JADX INFO: renamed from: id.z$a */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    /* synthetic */ class a extends C2925i implements Function1<f, Collection<? extends h0>> {
        a(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "searchMethodsByNameWithoutBuiltinMagic";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final Mc.f getOwner() {
            return D.b(C2841z.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final Collection<h0> invoke(f p10) {
            l.g(p10, "p0");
            return ((C2841z) this.receiver).q1(p10);
        }
    }

    /* JADX INFO: renamed from: id.z$b */
    /* JADX INFO: compiled from: LazyJavaClassMemberScope.kt */
    /* synthetic */ class b extends C2925i implements Function1<f, Collection<? extends h0>> {
        b(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final Mc.f getOwner() {
            return D.b(C2841z.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final Collection<h0> invoke(f p10) {
            l.g(p10, "p0");
            return ((C2841z) this.receiver).r1(p10);
        }
    }

    public /* synthetic */ C2841z(k kVar, InterfaceC1166e interfaceC1166e, g gVar, boolean z10, C2841z c2841z, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, interfaceC1166e, gVar, z10, (i10 & 16) != 0 ? null : c2841z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection A0(C2841z c2841z, f it) {
        l.g(it, "it");
        return c2841z.q1(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection B0(C2841z c2841z, f it) {
        l.g(it, "it");
        return c2841z.r1(it);
    }

    private final Collection<U> C0() {
        if (!this.f37251p) {
            return L().a().k().c().g(R());
        }
        Collection<U> collectionR = R().l().r();
        l.f(collectionR, "getSupertypes(...)");
        return collectionR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List D0(C2841z c2841z, k kVar) {
        Collection<p188ld.k> collectionN = c2841z.f37250o.n();
        ArrayList arrayList = new ArrayList(collectionN.size());
        Iterator<p188ld.k> it = collectionN.iterator();
        while (it.hasNext()) {
            arrayList.add(c2841z.o1(it.next()));
        }
        if (c2841z.f37250o.t()) {
            InterfaceC1165d interfaceC1165dG0 = c2841z.G0();
            String strC = C.c(interfaceC1165dG0, false, false, 2, null);
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        arrayList.add(interfaceC1165dG0);
                        kVar.a().h().b(c2841z.f37250o, interfaceC1165dG0);
                        break;
                    }
                } while (!l.c(C.c((InterfaceC1165d) it2.next(), false, false, 2, null), strC));
            } else {
                arrayList.add(interfaceC1165dG0);
                kVar.a().h().b(c2841z.f37250o, interfaceC1165dG0);
                break;
            }
        }
        kVar.a().w().c(c2841z.R(), arrayList, kVar);
        e0 e0VarR = kVar.a().r();
        boolean zIsEmpty = arrayList.isEmpty();
        List listP = arrayList;
        if (zIsEmpty) {
            listP = C3181o.p(c2841z.F0());
        }
        return C3181o.P0(e0VarR.p(kVar, listP));
    }

    private final List<u0> E0(C1241i c1241i) {
        p262qc.n nVar;
        Collection<r> collectionN = this.f37250o.N();
        ArrayList arrayList = new ArrayList(collectionN.size());
        p158jd.a aVarB = p158jd.b.b(L0.COMMON, true, false, null, 6, null);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : collectionN) {
            if (l.c(((r) obj).getName(), I.f32129c)) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        p262qc.n nVar2 = new p262qc.n(arrayList2, arrayList3);
        List list = (List) nVar2.a();
        List<r> list2 = (List) nVar2.b();
        list.size();
        r rVar = (r) C3181o.i0(list);
        if (rVar != null) {
            x returnType = rVar.getReturnType();
            if (returnType instanceof p188ld.f) {
                p188ld.f fVar = (p188ld.f) returnType;
                nVar = new p262qc.n(L().g().l(fVar, aVarB, true), L().g().p(fVar.m(), aVarB));
            } else {
                nVar = new p262qc.n(L().g().p(returnType, aVarB), null);
            }
            s0(arrayList, c1241i, 0, rVar, (U) nVar.a(), (U) nVar.b());
        }
        int i10 = 0;
        int i11 = rVar == null ? 0 : 1;
        for (r rVar2 : list2) {
            s0(arrayList, c1241i, i10 + i11, rVar2, L().g().p(rVar2.getReturnType(), aVarB), null);
            i10++;
        }
        return arrayList;
    }

    private final InterfaceC1165d F0() {
        boolean zQ = this.f37250o.q();
        if ((this.f37250o.I() || !this.f37250o.u()) && !zQ) {
            return null;
        }
        InterfaceC1166e interfaceC1166eR = R();
        p113gd.b bVarT1 = p113gd.b.t1(interfaceC1166eR, Wc.h.f10353d.b(), true, L().a().t().a(this.f37250o));
        l.f(bVarT1, "createJavaConstructor(...)");
        List<u0> listE0 = zQ ? E0(bVarT1) : Collections.emptyList();
        bVarT1.Z0(false);
        bVarT1.q1(listE0, Z0(interfaceC1166eR));
        bVarT1.Y0(true);
        bVarT1.g1(interfaceC1166eR.t());
        L().a().h().b(this.f37250o, bVarT1);
        return bVarT1;
    }

    private final InterfaceC1165d G0() {
        InterfaceC1166e interfaceC1166eR = R();
        p113gd.b bVarT1 = p113gd.b.t1(interfaceC1166eR, Wc.h.f10353d.b(), true, L().a().t().a(this.f37250o));
        l.f(bVarT1, "createJavaConstructor(...)");
        List<u0> listM0 = M0(bVarT1);
        bVarT1.Z0(false);
        bVarT1.q1(listM0, Z0(interfaceC1166eR));
        bVarT1.Y0(false);
        bVarT1.g1(interfaceC1166eR.t());
        return bVarT1;
    }

    private final h0 H0(h0 h0Var, InterfaceC1162a interfaceC1162a, Collection<? extends h0> collection) {
        if (collection != null && collection.isEmpty()) {
            return h0Var;
        }
        for (h0 h0Var2 : collection) {
            if (!l.c(h0Var, h0Var2) && h0Var2.a0() == null && Q0(h0Var2, interfaceC1162a)) {
                InterfaceC1186z interfaceC1186zB = h0Var.u().s().b();
                l.d(interfaceC1186zB);
                return (h0) interfaceC1186zB;
            }
        }
        return h0Var;
    }

    private final h0 I0(InterfaceC1186z interfaceC1186z, Function1<? super f, ? extends Collection<? extends h0>> function1) {
        Object next;
        f name = interfaceC1186z.getName();
        l.f(name, "getName(...)");
        Iterator<T> it = function1.invoke(name).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!e1((h0) next, interfaceC1186z));
        h0 h0Var = (h0) next;
        if (h0Var == null) {
            return null;
        }
        InterfaceC1186z.a<? extends h0> aVarU = h0Var.u();
        List<u0> listH = interfaceC1186z.h();
        l.f(listH, "getValueParameters(...)");
        ArrayList arrayList = new ArrayList(C3181o.w(listH, 10));
        Iterator<T> it2 = listH.iterator();
        while (it2.hasNext()) {
            arrayList.add(((u0) it2.next()).getType());
        }
        List<u0> listH2 = h0Var.h();
        l.f(listH2, "getValueParameters(...)");
        aVarU.f(p113gd.h.a(arrayList, listH2, interfaceC1186z));
        aVarU.v();
        aVarU.h();
        aVarU.n(e.f35339a0, Boolean.TRUE);
        return (h0) aVarU.b();
    }

    private final p113gd.f J0(a0 a0Var, Function1<? super f, ? extends Collection<? extends h0>> function1) {
        h0 h0VarX0;
        M m10 = null;
        if (!P0(a0Var, function1)) {
            return null;
        }
        h0 h0VarW0 = W0(a0Var, function1);
        l.d(h0VarW0);
        if (a0Var.g0()) {
            h0VarX0 = X0(a0Var, function1);
            l.d(h0VarX0);
        } else {
            h0VarX0 = null;
        }
        if (h0VarX0 != null) {
            h0VarX0.m();
            h0VarW0.m();
        }
        d dVar = new d(R(), h0VarW0, h0VarX0, a0Var);
        U returnType = h0VarW0.getReturnType();
        l.d(returnType);
        dVar.b1(returnType, C3181o.l(), O(), null, C3181o.l());
        L lK = p383yd.h.k(dVar, h0VarW0.getAnnotations(), false, false, false, h0VarW0.j());
        lK.N0(h0VarW0);
        lK.Q0(dVar.getType());
        l.f(lK, "apply(...)");
        if (h0VarX0 != null) {
            List<u0> listH = h0VarX0.h();
            l.f(listH, "getValueParameters(...)");
            u0 u0Var = (u0) C3181o.i0(listH);
            if (u0Var == null) {
                throw new AssertionError("No parameter found for " + h0VarX0);
            }
            m10 = p383yd.h.m(dVar, h0VarX0.getAnnotations(), u0Var.getAnnotations(), false, false, false, h0VarX0.getVisibility(), h0VarX0.j());
            m10.N0(h0VarX0);
        }
        dVar.U0(lK, m10);
        return dVar;
    }

    private final p113gd.f K0(r rVar, U u10, F f10) {
        p113gd.f fVarF1 = p113gd.f.f1(R(), p128hd.h.a(L(), rVar), f10, V.d(rVar.getVisibility()), false, rVar.getName(), L().a().t().a(rVar), false);
        l.f(fVarF1, "create(...)");
        L lD = p383yd.h.d(fVarF1, Wc.h.f10353d.b());
        l.f(lD, "createDefaultGetter(...)");
        fVarF1.U0(lD, null);
        U uA = u10 == null ? A(rVar, c.i(L(), fVarF1, rVar, 0, 4, null)) : u10;
        fVarF1.b1(uA, C3181o.l(), O(), null, C3181o.l());
        lD.Q0(uA);
        return fVarF1;
    }

    static /* synthetic */ p113gd.f L0(C2841z c2841z, r rVar, U u10, F f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            u10 = null;
        }
        return c2841z.K0(rVar, u10, f10);
    }

    private final List<u0> M0(C1241i c1241i) {
        Collection<w> collectionK = this.f37250o.k();
        ArrayList arrayList = new ArrayList(collectionK.size());
        p158jd.a aVarB = p158jd.b.b(L0.COMMON, false, false, null, 6, null);
        Iterator<T> it = collectionK.iterator();
        int i10 = 0;
        while (true) {
            int i11 = i10;
            if (!it.hasNext()) {
                return arrayList;
            }
            i10 = i11 + 1;
            w wVar = (w) it.next();
            U uP = L().g().p(wVar.getType(), aVarB);
            arrayList.add(new Yc.V(c1241i, null, i11, Wc.h.f10353d.b(), wVar.getName(), uP, false, false, false, wVar.a() ? L().a().m().q().k(uP) : null, L().a().t().a(wVar)));
        }
    }

    private final h0 N0(h0 h0Var, f fVar) {
        InterfaceC1186z.a<? extends h0> aVarU = h0Var.u();
        aVarU.p(fVar);
        aVarU.v();
        aVarU.h();
        InterfaceC1186z interfaceC1186zB = aVarU.b();
        l.d(interfaceC1186zB);
        return (h0) interfaceC1186zB;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    private final h0 O0(h0 h0Var) {
        p323ud.c cVarL;
        p323ud.d dVarP;
        List<u0> listH = h0Var.h();
        l.f(listH, "getValueParameters(...)");
        u0 u0Var = (u0) C3181o.t0(listH);
        if (u0Var != null) {
            InterfaceC1169h interfaceC1169hT = u0Var.getType().N0().t();
            if (interfaceC1169hT == null || (dVarP = Cd.e.p(interfaceC1169hT)) == null) {
                cVarL = null;
            } else {
                if (!dVarP.f()) {
                    dVarP = null;
                }
                if (dVarP != null) {
                    cVarL = dVarP.l();
                } else {
                    cVarL = null;
                }
            }
            if (!l.c(cVarL, p.f8312v)) {
                u0Var = null;
            }
            if (u0Var != null) {
                InterfaceC1186z.a<? extends h0> aVarU = h0Var.u();
                List<u0> listH2 = h0Var.h();
                l.f(listH2, "getValueParameters(...)");
                h0 h0Var2 = (h0) aVarU.f(C3181o.b0(listH2, 1)).r(u0Var.getType().L0().get(0).getType()).b();
                O o10 = (O) h0Var2;
                if (o10 != null) {
                    o10.h1(true);
                }
                return h0Var2;
            }
        }
        return null;
    }

    private final boolean P0(a0 a0Var, Function1<? super f, ? extends Collection<? extends h0>> function1) {
        if (C2820d.a(a0Var)) {
            return false;
        }
        h0 h0VarW0 = W0(a0Var, function1);
        h0 h0VarX0 = X0(a0Var, function1);
        if (h0VarW0 == null) {
            return false;
        }
        if (a0Var.g0()) {
            return h0VarX0 != null && h0VarX0.m() == h0VarW0.m();
        }
        return true;
    }

    private final boolean Q0(InterfaceC1162a interfaceC1162a, InterfaceC1162a interfaceC1162a2) {
        o.i.a aVarC = o.f50089f.F(interfaceC1162a2, interfaceC1162a, true).c();
        l.f(aVarC, "getResult(...)");
        return aVarC == o.i.a.OVERRIDABLE && !z.f32274a.a(interfaceC1162a2, interfaceC1162a);
    }

    private final boolean R0(h0 h0Var) {
        ed.U.a aVar = p081ed.U.f32192a;
        f name = h0Var.getName();
        l.f(name, "getName(...)");
        f fVarB = aVar.b(name);
        if (fVarB == null) {
            return false;
        }
        Set<h0> setB1 = b1(fVarB);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setB1) {
            if (T.d((h0) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        h0 h0VarN0 = N0(h0Var, fVarB);
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (S0((h0) it.next(), h0VarN0)) {
                return true;
            }
        }
        return false;
    }

    private final boolean S0(h0 h0Var, InterfaceC1186z interfaceC1186z) {
        if (C2142f.f32240o.m(h0Var)) {
            interfaceC1186z = interfaceC1186z.K0();
        }
        l.d(interfaceC1186z);
        return Q0(interfaceC1186z, h0Var);
    }

    private final boolean T0(h0 h0Var) {
        h0 h0VarO0 = O0(h0Var);
        if (h0VarO0 == null) {
            return false;
        }
        f name = h0Var.getName();
        l.f(name, "getName(...)");
        Set<h0> setB1 = b1(name);
        if (setB1 != null && setB1.isEmpty()) {
            return false;
        }
        for (h0 h0Var2 : setB1) {
            if (h0Var2.isSuspend() && Q0(h0VarO0, h0Var2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map U0(C2841z c2841z) {
        Collection<n> collectionD = c2841z.f37250o.D();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionD) {
            if (((n) obj).H()) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Lc.g.d(p277rc.I.d(C3181o.w(arrayList, 10)), 16));
        for (Object obj2 : arrayList) {
            linkedHashMap.put(((n) obj2).getName(), obj2);
        }
        return linkedHashMap;
    }

    private final h0 V0(a0 a0Var, String str, Function1<? super f, ? extends Collection<? extends h0>> function1) {
        h0 h0Var;
        f fVarJ = f.j(str);
        l.f(fVarJ, "identifier(...)");
        Iterator<T> it = function1.invoke(fVarJ).iterator();
        do {
            h0Var = null;
            if (!it.hasNext()) {
                break;
            }
            h0 h0Var2 = (h0) it.next();
            if (h0Var2.h().size() == 0) {
                Nd.e eVar = Nd.e.f6346a;
                U returnType = h0Var2.getReturnType();
                if (returnType == null ? false : eVar.b(returnType, a0Var.getType())) {
                    h0Var = h0Var2;
                }
            }
        } while (h0Var == null);
        return h0Var;
    }

    private final h0 W0(a0 a0Var, Function1<? super f, ? extends Collection<? extends h0>> function1) {
        b0 b0VarF = a0Var.f();
        b0 b0Var = b0VarF != null ? (b0) T.g(b0VarF) : null;
        String strB = b0Var != null ? C2149m.f32251a.b(b0Var) : null;
        if (strB != null && !T.l(R(), b0Var)) {
            return V0(a0Var, strB, function1);
        }
        String strD = a0Var.getName().d();
        l.f(strD, "asString(...)");
        return V0(a0Var, H.b(strD), function1);
    }

    private final h0 X0(a0 a0Var, Function1<? super f, ? extends Collection<? extends h0>> function1) {
        h0 h0Var;
        U returnType;
        String strD = a0Var.getName().d();
        l.f(strD, "asString(...)");
        f fVarJ = f.j(H.e(strD));
        l.f(fVarJ, "identifier(...)");
        Iterator<T> it = function1.invoke(fVarJ).iterator();
        do {
            h0Var = null;
            if (!it.hasNext()) {
                break;
            }
            h0 h0Var2 = (h0) it.next();
            if (h0Var2.h().size() == 1 && (returnType = h0Var2.getReturnType()) != null && j.C0(returnType)) {
                Nd.e eVar = Nd.e.f6346a;
                List<u0> listH = h0Var2.h();
                l.f(listH, "getValueParameters(...)");
                if (eVar.d(((u0) C3181o.D0(listH)).getType(), a0Var.getType())) {
                    h0Var = h0Var2;
                }
            }
        } while (h0Var == null);
        return h0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set Y0(k kVar, C2841z c2841z) {
        return C3181o.T0(kVar.a().w().g(c2841z.R(), kVar));
    }

    private final AbstractC1181u Z0(InterfaceC1166e interfaceC1166e) {
        AbstractC1181u visibility = interfaceC1166e.getVisibility();
        l.f(visibility, "getVisibility(...)");
        if (!l.c(visibility, y.f32271b)) {
            return visibility;
        }
        AbstractC1181u PROTECTED_AND_PACKAGE = y.f32272c;
        l.f(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
        return PROTECTED_AND_PACKAGE;
    }

    private final Set<h0> b1(f fVar) {
        Collection<U> collectionC0 = C0();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = collectionC0.iterator();
        while (it.hasNext()) {
            C3181o.C(linkedHashSet, ((U) it.next()).r().a(fVar, p065dd.d.WHEN_GET_SUPER_MEMBERS));
        }
        return linkedHashSet;
    }

    private final Set<a0> d1(f fVar) {
        Collection<U> collectionC0 = C0();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionC0.iterator();
        while (it.hasNext()) {
            Collection<? extends a0> collectionC = ((U) it.next()).r().c(fVar, p065dd.d.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(C3181o.w(collectionC, 10));
            Iterator<T> it2 = collectionC.iterator();
            while (it2.hasNext()) {
                arrayList2.add((a0) it2.next());
            }
            C3181o.C(arrayList, arrayList2);
        }
        return C3181o.T0(arrayList);
    }

    private final boolean e1(h0 h0Var, InterfaceC1186z interfaceC1186z) {
        String strC = C.c(h0Var, false, false, 2, null);
        InterfaceC1186z interfaceC1186zK0 = interfaceC1186z.K0();
        l.f(interfaceC1186zK0, "getOriginal(...)");
        return l.c(strC, C.c(interfaceC1186zK0, false, false, 2, null)) && !Q0(h0Var, interfaceC1186z);
    }

    private final boolean f1(h0 h0Var) {
        f name = h0Var.getName();
        l.f(name, "getName(...)");
        List<f> listA = N.a(name);
        if (listA == null || !listA.isEmpty()) {
            Iterator<T> it = listA.iterator();
            while (it.hasNext()) {
                Set<a0> setD1 = d1((f) it.next());
                if (setD1 == null || !setD1.isEmpty()) {
                    for (a0 a0Var : setD1) {
                        if (P0(a0Var, new C2837v(h0Var, this))) {
                            if (!a0Var.g0()) {
                                String strD = h0Var.getName().d();
                                l.f(strD, "asString(...)");
                                if (!H.d(strD)) {
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return (R0(h0Var) || s1(h0Var) || T0(h0Var)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection g1(h0 h0Var, C2841z c2841z, f accessorName) {
        l.g(accessorName, "accessorName");
        return l.c(h0Var.getName(), accessorName) ? C3181o.e(h0Var) : C3181o.z0(c2841z.q1(accessorName), c2841z.r1(accessorName));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set h1(C2841z c2841z) {
        return C3181o.T0(c2841z.f37250o.L());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1166e i1(C2841z c2841z, k kVar, f name) {
        l.g(name, "name");
        if (c2841z.f37253r.invoke().contains(name)) {
            InterfaceC2156u interfaceC2156uD = kVar.a().d();
            p323ud.b bVarN = Cd.e.n(c2841z.R());
            l.d(bVarN);
            g gVarB = interfaceC2156uD.b(new InterfaceC2156u.a(bVarN.d(name), null, c2841z.f37250o, 2, null));
            if (gVarB == null) {
                return null;
            }
            C2830n c2830n = new C2830n(kVar, c2841z.R(), gVarB, null, 8, null);
            kVar.a().e().a(c2830n);
            return c2830n;
        }
        if (!c2841z.f37254s.invoke().contains(name)) {
            n nVar = c2841z.f37255t.invoke().get(name);
            if (nVar == null) {
                return null;
            }
            return C1249q.L0(kVar.e(), c2841z.R(), name, kVar.e().f(new C2840y(c2841z)), p128hd.h.a(kVar, nVar), kVar.a().t().a(nVar));
        }
        List<InterfaceC1166e> listC = C3181o.c();
        kVar.a().w().a(c2841z.R(), name, listC, kVar);
        List listA = C3181o.a(listC);
        int size = listA.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return (InterfaceC1166e) C3181o.D0(listA);
        }
        throw new IllegalStateException(("Multiple classes with same name are generated: " + listA).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set j1(C2841z c2841z) {
        return Q.k(c2841z.b(), c2841z.d());
    }

    private final h0 k1(h0 h0Var, Function1<? super f, ? extends Collection<? extends h0>> function1, Collection<? extends h0> collection) {
        h0 h0VarI0;
        InterfaceC1186z interfaceC1186zL = C2145i.l(h0Var);
        if (interfaceC1186zL == null || (h0VarI0 = I0(interfaceC1186zL, function1)) == null) {
            return null;
        }
        if (!f1(h0VarI0)) {
            h0VarI0 = null;
        }
        if (h0VarI0 != null) {
            return H0(h0VarI0, interfaceC1186zL, collection);
        }
        return null;
    }

    private final h0 l1(h0 h0Var, Function1<? super f, ? extends Collection<? extends h0>> function1, f fVar, Collection<? extends h0> collection) {
        h0 h0Var2 = (h0) T.g(h0Var);
        if (h0Var2 == null) {
            return null;
        }
        String strE = T.e(h0Var2);
        l.d(strE);
        f fVarJ = f.j(strE);
        l.f(fVarJ, "identifier(...)");
        Iterator<? extends h0> it = function1.invoke(fVarJ).iterator();
        while (it.hasNext()) {
            h0 h0VarN0 = N0(it.next(), fVar);
            if (S0(h0Var2, h0VarN0)) {
                return H0(h0VarN0, h0Var2, collection);
            }
        }
        return null;
    }

    private final h0 m1(h0 h0Var, Function1<? super f, ? extends Collection<? extends h0>> function1) {
        if (!h0Var.isSuspend()) {
            return null;
        }
        f name = h0Var.getName();
        l.f(name, "getName(...)");
        Iterator<T> it = function1.invoke(name).iterator();
        while (it.hasNext()) {
            h0 h0VarO0 = O0((h0) it.next());
            if (h0VarO0 == null || !Q0(h0VarO0, h0Var)) {
                h0VarO0 = null;
            }
            if (h0VarO0 != null) {
                return h0VarO0;
            }
        }
        return null;
    }

    private final p113gd.b o1(p188ld.k kVar) {
        InterfaceC1166e interfaceC1166eR = R();
        p113gd.b bVarT1 = p113gd.b.t1(interfaceC1166eR, p128hd.h.a(L(), kVar), false, L().a().t().a(kVar));
        l.f(bVarT1, "createJavaConstructor(...)");
        k kVarH = c.h(L(), bVarT1, kVar, interfaceC1166eR.v().size());
        U.b bVarD0 = d0(kVarH, bVarT1, kVar.h());
        List<n0> listV = interfaceC1166eR.v();
        l.f(listV, "getDeclaredTypeParameters(...)");
        List<p188ld.y> typeParameters = kVar.getTypeParameters();
        ArrayList arrayList = new ArrayList(C3181o.w(typeParameters, 10));
        Iterator<T> it = typeParameters.iterator();
        while (it.hasNext()) {
            n0 n0VarA = kVarH.f().a((p188ld.y) it.next());
            l.d(n0VarA);
            arrayList.add(n0VarA);
        }
        bVarT1.r1(bVarD0.a(), V.d(kVar.getVisibility()), C3181o.z0(listV, arrayList));
        bVarT1.Y0(false);
        bVarT1.Z0(bVarD0.b());
        bVarT1.g1(interfaceC1166eR.t());
        kVarH.a().h().b(kVar, bVarT1);
        return bVarT1;
    }

    private final e p1(w wVar) {
        e eVarP1 = e.p1(R(), p128hd.h.a(L(), wVar), wVar.getName(), L().a().t().a(wVar), true);
        l.f(eVarP1, "createJavaMethod(...)");
        eVarP1.o1(null, O(), C3181o.l(), C3181o.l(), C3181o.l(), L().g().p(wVar.getType(), p158jd.b.b(L0.COMMON, false, false, null, 6, null)), F.f10071q.a(false, false, true), C1180t.f10136e, null);
        eVarP1.s1(false, false);
        L().a().h().e(wVar, eVarP1);
        return eVarP1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Collection<h0> q1(f fVar) {
        Collection<r> collectionC = N().invoke().c(fVar);
        ArrayList arrayList = new ArrayList(C3181o.w(collectionC, 10));
        Iterator<T> it = collectionC.iterator();
        while (it.hasNext()) {
            arrayList.add(Z((r) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Collection<h0> r1(f fVar) {
        Set<h0> setB1 = b1(fVar);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setB1) {
            h0 h0Var = (h0) obj;
            if (!T.d(h0Var) && C2145i.l(h0Var) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final void s0(List<u0> list, InterfaceC1173l interfaceC1173l, int i10, r rVar, U u10, U u11) {
        Wc.h hVarB = Wc.h.f10353d.b();
        f name = rVar.getName();
        U uN = M0.n(u10);
        l.f(uN, "makeNotNullable(...)");
        list.add(new Yc.V(interfaceC1173l, null, i10, hVarB, name, uN, rVar.M(), false, false, u11 != null ? M0.n(u11) : null, L().a().t().a(rVar)));
    }

    private final boolean s1(h0 h0Var) {
        C2145i c2145i = C2145i.f32243o;
        f name = h0Var.getName();
        l.f(name, "getName(...)");
        if (!c2145i.n(name)) {
            return false;
        }
        f name2 = h0Var.getName();
        l.f(name2, "getName(...)");
        Set<h0> setB1 = b1(name2);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setB1.iterator();
        while (it.hasNext()) {
            InterfaceC1186z interfaceC1186zL = C2145i.l((h0) it.next());
            if (interfaceC1186zL != null) {
                arrayList.add(interfaceC1186zL);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (e1(h0Var, (InterfaceC1186z) it2.next())) {
                return true;
            }
        }
        return false;
    }

    private final void t0(Collection<h0> collection, f fVar, Collection<? extends h0> collection2, boolean z10) {
        Collection<? extends h0> collectionD = p097fd.a.d(fVar, collection2, collection, R(), L().a().c(), L().a().k().a());
        l.f(collectionD, "resolveOverridesForNonStaticMembers(...)");
        if (!z10) {
            collection.addAll(collectionD);
            return;
        }
        List listZ0 = C3181o.z0(collection, collectionD);
        ArrayList arrayList = new ArrayList(C3181o.w(collectionD, 10));
        for (h0 h0VarH0 : collectionD) {
            h0 h0Var = (h0) T.j(h0VarH0);
            if (h0Var == null) {
                l.d(h0VarH0);
            } else {
                l.d(h0VarH0);
                h0VarH0 = H0(h0VarH0, h0Var, listZ0);
            }
            arrayList.add(h0VarH0);
        }
        collection.addAll(arrayList);
    }

    private final void u0(f fVar, Collection<? extends h0> collection, Collection<? extends h0> collection2, Collection<h0> collection3, Function1<? super f, ? extends Collection<? extends h0>> function1) {
        for (h0 h0Var : collection2) {
            Wd.a.a(collection3, l1(h0Var, function1, fVar, collection));
            Wd.a.a(collection3, k1(h0Var, function1, collection));
            Wd.a.a(collection3, m1(h0Var, function1));
        }
    }

    private final void v0(Set<? extends a0> set, Collection<a0> collection, Set<a0> set2, Function1<? super f, ? extends Collection<? extends h0>> function1) {
        for (a0 a0Var : set) {
            p113gd.f fVarJ0 = J0(a0Var, function1);
            if (fVarJ0 != null) {
                collection.add(fVarJ0);
                if (set2 != null) {
                    set2.add(a0Var);
                    return;
                }
                return;
            }
        }
    }

    private final void w0(f fVar, Collection<a0> collection) {
        r rVar = (r) C3181o.E0(N().invoke().c(fVar));
        if (rVar == null) {
            return;
        }
        collection.add(L0(this, rVar, null, F.FINAL, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z0(q it) {
        l.g(it, "it");
        return !it.i();
    }

    @Override // p143id.U
    protected void B(Collection<h0> result, f name) {
        l.g(result, "result");
        l.g(name, "name");
        Set<h0> setB1 = b1(name);
        if (!p081ed.U.f32192a.k(name) && !C2145i.f32243o.n(name)) {
            if (setB1 == null || !setB1.isEmpty()) {
                Iterator<T> it = setB1.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((InterfaceC1186z) it.next()).isSuspend()) {
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : setB1) {
                if (f1((h0) obj)) {
                    arrayList.add(obj);
                }
            }
            t0(result, name, arrayList, false);
            return;
        }
        Wd.l lVarA = Wd.l.f10459v.a();
        Collection<? extends h0> collectionD = p097fd.a.d(name, setB1, C3181o.l(), R(), InterfaceC0770w.f4081a, L().a().k().a());
        l.f(collectionD, "resolveOverridesForNonStaticMembers(...)");
        u0(name, result, collectionD, result, new a(this));
        u0(name, result, collectionD, lVarA, new b(this));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setB1) {
            if (f1((h0) obj2)) {
                arrayList2.add(obj2);
            }
        }
        t0(result, name, C3181o.z0(arrayList2, lVarA), true);
    }

    @Override // p143id.U
    protected void C(f name, Collection<a0> result) {
        l.g(name, "name");
        l.g(result, "result");
        if (this.f37250o.q()) {
            w0(name, result);
        }
        Set<a0> setD1 = d1(name);
        if (setD1.isEmpty()) {
            return;
        }
        Wd.l.b bVar = Wd.l.f10459v;
        Wd.l lVarA = bVar.a();
        Wd.l lVarA2 = bVar.a();
        v0(setD1, result, lVarA, new C2838w(this));
        v0(Q.i(setD1, lVarA), lVarA2, null, new C2839x(this));
        Collection<? extends a0> collectionD = p097fd.a.d(name, Q.k(setD1, lVarA2), result, R(), L().a().c(), L().a().k().a());
        l.f(collectionD, "resolveOverridesForNonStaticMembers(...)");
        result.addAll(collectionD);
    }

    @Override // p143id.U
    protected Set<f> D(Fd.d kindFilter, Function1<? super f, Boolean> function1) {
        l.g(kindFilter, "kindFilter");
        if (this.f37250o.q()) {
            return b();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(N().invoke().f());
        Collection<U> collectionR = R().l().r();
        l.f(collectionR, "getSupertypes(...)");
        Iterator<T> it = collectionR.iterator();
        while (it.hasNext()) {
            C3181o.C(linkedHashSet, ((U) it.next()).r().d());
        }
        return linkedHashSet;
    }

    @Override // p143id.U
    protected d0 O() {
        return p383yd.i.l(R());
    }

    @Override // p143id.U
    protected boolean V(e eVar) {
        l.g(eVar, "<this>");
        if (this.f37250o.q()) {
            return false;
        }
        return f1(eVar);
    }

    @Override // p143id.U
    protected U.a Y(r method, List<? extends n0> methodTypeParameters, U returnType, List<? extends u0> valueParameters) {
        l.g(method, "method");
        l.g(methodTypeParameters, "methodTypeParameters");
        l.g(returnType, "returnType");
        l.g(valueParameters, "valueParameters");
        fd.o.b bVarB = L().a().s().b(method, R(), returnType, null, valueParameters, methodTypeParameters);
        l.f(bVarB, "resolvePropagatedSignature(...)");
        U uD = bVarB.d();
        l.f(uD, "getReturnType(...)");
        U uC = bVarB.c();
        List<u0> listF = bVarB.f();
        l.f(listF, "getValueParameters(...)");
        List<n0> listE = bVarB.e();
        l.f(listE, "getTypeParameters(...)");
        boolean zG = bVarB.g();
        List<String> listB = bVarB.b();
        l.f(listB, "getErrors(...)");
        return new U.a(uD, uC, listF, listE, zG, listB);
    }

    @Override // p143id.U, Fd.l, Fd.k
    public Collection<h0> a(f name, p065dd.b location) {
        l.g(name, "name");
        l.g(location, "location");
        n1(name, location);
        return super.a(name, location);
    }

    public final i<List<InterfaceC1165d>> a1() {
        return this.f37252q;
    }

    @Override // p143id.U, Fd.l, Fd.k
    public Collection<a0> c(f name, p065dd.b location) {
        l.g(name, "name");
        l.g(location, "location");
        n1(name, location);
        return super.c(name, location);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p143id.U
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public InterfaceC1166e R() {
        return this.f37249n;
    }

    @Override // Fd.l, Fd.n
    public InterfaceC1169h g(f name, p065dd.b location) {
        h<f, InterfaceC1166e> hVar;
        InterfaceC1166e interfaceC1166eInvoke;
        l.g(name, "name");
        l.g(location, "location");
        n1(name, location);
        C2841z c2841z = (C2841z) Q();
        return (c2841z == null || (hVar = c2841z.f37256u) == null || (interfaceC1166eInvoke = hVar.invoke(name)) == null) ? this.f37256u.invoke(name) : interfaceC1166eInvoke;
    }

    public void n1(f name, p065dd.b location) {
        l.g(name, "name");
        l.g(location, "location");
        p049cd.a.a(L().a().l(), location, R(), name);
    }

    @Override // p143id.U
    public String toString() {
        return "Lazy Java member scope for " + this.f37250o.d();
    }

    @Override // p143id.U
    protected Set<f> v(Fd.d kindFilter, Function1<? super f, Boolean> function1) {
        l.g(kindFilter, "kindFilter");
        return Q.k(this.f37253r.invoke(), this.f37255t.invoke().keySet());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p143id.U
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet<f> x(Fd.d kindFilter, Function1<? super f, Boolean> function1) {
        l.g(kindFilter, "kindFilter");
        Collection<U> collectionR = R().l().r();
        l.f(collectionR, "getSupertypes(...)");
        LinkedHashSet<f> linkedHashSet = new LinkedHashSet<>();
        Iterator<T> it = collectionR.iterator();
        while (it.hasNext()) {
            C3181o.C(linkedHashSet, ((U) it.next()).r().b());
        }
        linkedHashSet.addAll(N().invoke().a());
        linkedHashSet.addAll(N().invoke().d());
        linkedHashSet.addAll(v(kindFilter, function1));
        linkedHashSet.addAll(L().a().w().d(R(), L()));
        return linkedHashSet;
    }

    @Override // p143id.U
    protected void y(Collection<h0> result, f name) {
        l.g(result, "result");
        l.g(name, "name");
        if (this.f37250o.t() && N().invoke().e(name) != null) {
            if (result.isEmpty()) {
                w wVarE = N().invoke().e(name);
                l.d(wVarE);
                result.add(p1(wVarE));
            } else {
                Iterator<T> it = result.iterator();
                while (it.hasNext()) {
                    if (((h0) it.next()).h().isEmpty()) {
                    }
                }
                w wVarE2 = N().invoke().e(name);
                l.d(wVarE2);
                result.add(p1(wVarE2));
            }
        }
        L().a().w().e(R(), name, result, L());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p143id.U
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public C2818b z() {
        return new C2818b(this.f37250o, C2836u.f37243q);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2841z(k c10, InterfaceC1166e ownerDescriptor, g jClass, boolean z10, C2841z c2841z) {
        super(c10, c2841z);
        l.g(c10, "c");
        l.g(ownerDescriptor, "ownerDescriptor");
        l.g(jClass, "jClass");
        this.f37249n = ownerDescriptor;
        this.f37250o = jClass;
        this.f37251p = z10;
        this.f37252q = c10.e().f(new C2832p(this, c10));
        this.f37253r = c10.e().f(new C2833q(this));
        this.f37254s = c10.e().f(new r(c10, this));
        this.f37255t = c10.e().f(new C2834s(this));
        this.f37256u = c10.e().i(new C2835t(this, c10));
    }
}
