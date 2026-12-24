package p143id;

import Md.U;
import Sc.p;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.h0;
import Wd.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p065dd.d;
import p113gd.c;
import p113gd.h;
import p128hd.k;
import p188ld.g;
import p188ld.q;
import p262qc.E;
import p277rc.C3181o;
import p277rc.Q;
import p323ud.f;

/* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a0 extends b0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final g f37179n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final c f37180o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(k c10, g jClass, c ownerDescriptor) {
        super(c10);
        l.g(c10, "c");
        l.g(jClass, "jClass");
        l.g(ownerDescriptor, "ownerDescriptor");
        this.f37179n = jClass;
        this.f37180o = ownerDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m0(q it) {
        l.g(it, "it");
        return it.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection n0(f fVar, Fd.k it) {
        l.g(it, "it");
        return it.c(fVar, d.WHEN_GET_SUPER_MEMBERS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection o0(Fd.k it) {
        l.g(it, "it");
        return it.d();
    }

    private final <R> Set<R> p0(InterfaceC1166e interfaceC1166e, Set<R> set, Function1<? super Fd.k, ? extends Collection<? extends R>> function1) {
        b.b(C3181o.e(interfaceC1166e), Y.f37176a, new a(interfaceC1166e, set, function1));
        return set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable q0(InterfaceC1166e interfaceC1166e) {
        Collection<U> collectionR = interfaceC1166e.l().r();
        l.f(collectionR, "getSupertypes(...)");
        return Yd.l.l(Yd.l.B(C3181o.W(collectionR), Z.f37177q));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1166e r0(U u10) {
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        if (interfaceC1169hT instanceof InterfaceC1166e) {
            return (InterfaceC1166e) interfaceC1169hT;
        }
        return null;
    }

    private final Vc.a0 t0(Vc.a0 a0Var) {
        if (a0Var.i().b()) {
            return a0Var;
        }
        Collection<? extends Vc.a0> collectionE = a0Var.e();
        l.f(collectionE, "getOverriddenDescriptors(...)");
        ArrayList arrayList = new ArrayList(C3181o.w(collectionE, 10));
        for (Vc.a0 a0Var2 : collectionE) {
            l.d(a0Var2);
            arrayList.add(t0(a0Var2));
        }
        return (Vc.a0) C3181o.D0(C3181o.Z(arrayList));
    }

    private final Set<h0> u0(f fVar, InterfaceC1166e interfaceC1166e) {
        a0 a0VarB = h.b(interfaceC1166e);
        return a0VarB == null ? Q.d() : C3181o.T0(a0VarB.a(fVar, d.WHEN_GET_SUPER_MEMBERS));
    }

    @Override // p143id.U
    protected void B(Collection<h0> result, f name) {
        l.g(result, "result");
        l.g(name, "name");
        Collection<? extends h0> collectionE = p097fd.a.e(name, u0(name, R()), result, R(), L().a().c(), L().a().k().a());
        l.f(collectionE, "resolveOverridesForStaticMembers(...)");
        result.addAll(collectionE);
        if (this.f37179n.B()) {
            if (l.c(name, p.f8296f)) {
                h0 h0VarG = p383yd.h.g(R());
                l.f(h0VarG, "createEnumValueOfMethod(...)");
                result.add(h0VarG);
            } else if (l.c(name, p.f8294d)) {
                h0 h0VarH = p383yd.h.h(R());
                l.f(h0VarH, "createEnumValuesMethod(...)");
                result.add(h0VarH);
            }
        }
    }

    @Override // p143id.b0, p143id.U
    protected void C(f name, Collection<Vc.a0> result) {
        l.g(name, "name");
        l.g(result, "result");
        Set setP0 = p0(R(), new LinkedHashSet(), new X(name));
        if (result.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : setP0) {
                Vc.a0 a0VarT0 = t0((Vc.a0) obj);
                Object arrayList = linkedHashMap.get(a0VarT0);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(a0VarT0, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collectionE = p097fd.a.e(name, (Collection) ((Map.Entry) it.next()).getValue(), result, R(), L().a().c(), L().a().k().a());
                l.f(collectionE, "resolveOverridesForStaticMembers(...)");
                C3181o.C(arrayList2, collectionE);
            }
            result.addAll(arrayList2);
        } else {
            Collection<? extends Vc.a0> collectionE2 = p097fd.a.e(name, setP0, result, R(), L().a().c(), L().a().k().a());
            l.f(collectionE2, "resolveOverridesForStaticMembers(...)");
            result.addAll(collectionE2);
        }
        if (this.f37179n.B() && l.c(name, p.f8295e)) {
            Wd.a.a(result, p383yd.h.f(R()));
        }
    }

    @Override // p143id.U
    protected Set<f> D(Fd.d kindFilter, Function1<? super f, Boolean> function1) {
        l.g(kindFilter, "kindFilter");
        Set<f> setS0 = C3181o.S0(N().invoke().f());
        p0(R(), setS0, W.f37174q);
        if (this.f37179n.B()) {
            setS0.add(p.f8295e);
        }
        return setS0;
    }

    @Override // Fd.l, Fd.n
    public InterfaceC1169h g(f name, p065dd.b location) {
        l.g(name, "name");
        l.g(location, "location");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p143id.U
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public C2818b z() {
        return new C2818b(this.f37179n, V.f37173q);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p143id.U
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public c R() {
        return this.f37180o;
    }

    @Override // p143id.U
    protected Set<f> v(Fd.d kindFilter, Function1<? super f, Boolean> function1) {
        l.g(kindFilter, "kindFilter");
        return Q.d();
    }

    @Override // p143id.U
    protected Set<f> x(Fd.d kindFilter, Function1<? super f, Boolean> function1) {
        l.g(kindFilter, "kindFilter");
        Set<f> setS0 = C3181o.S0(N().invoke().a());
        a0 a0VarB = h.b(R());
        Set<f> setB = a0VarB != null ? a0VarB.b() : null;
        if (setB == null) {
            setB = Q.d();
        }
        setS0.addAll(setB);
        if (this.f37179n.B()) {
            setS0.addAll(C3181o.o(p.f8296f, p.f8294d));
        }
        setS0.addAll(L().a().w().f(R(), L()));
        return setS0;
    }

    @Override // p143id.U
    protected void y(Collection<h0> result, f name) {
        l.g(result, "result");
        l.g(name, "name");
        L().a().w().h(R(), name, result, L());
    }

    /* JADX INFO: compiled from: LazyJavaStaticClassScope.kt */
    public static final class a extends b.AbstractC0151b<InterfaceC1166e, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC1166e f37181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set<R> f37182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Fd.k, Collection<R>> f37183c;

        /* JADX WARN: Multi-variable type inference failed */
        a(InterfaceC1166e interfaceC1166e, Set<R> set, Function1<? super Fd.k, ? extends Collection<? extends R>> function1) {
            this.f37181a = interfaceC1166e;
            this.f37182b = set;
            this.f37183c = function1;
        }

        @Override // Wd.b.d
        public /* bridge */ /* synthetic */ Object a() {
            e();
            return E.f45250a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Wd.b.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean c(InterfaceC1166e current) {
            l.g(current, "current");
            if (current == this.f37181a) {
                return true;
            }
            Fd.k kVarO = current.O();
            l.f(kVarO, "getStaticScope(...)");
            if (!(kVarO instanceof b0)) {
                return true;
            }
            this.f37182b.addAll((Collection<? extends R>) ((Collection) this.f37183c.invoke(kVarO)));
            return false;
        }

        public void e() {
        }
    }
}
