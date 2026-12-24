package Cd;

import Fd.k;
import Md.AbstractC0880f0;
import Md.U;
import Nd.g;
import Nd.h;
import Nd.t;
import Sc.j;
import Vc.A;
import Vc.I;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1170i;
import Vc.InterfaceC1174m;
import Vc.J;
import Vc.O;
import Vc.Z;
import Vc.a0;
import Vc.s0;
import Vc.u0;
import Yd.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.C2925i;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p323ud.f;

/* JADX INFO: compiled from: DescriptorUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f1437a;

    /* JADX INFO: compiled from: DescriptorUtils.kt */
    /* synthetic */ class a extends C2925i implements Function1<u0, Boolean> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f1438q = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "declaresDefaultValue";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final Mc.f getOwner() {
            return D.b(u0.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "declaresDefaultValue()Z";
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(u0 p10) {
            l.g(p10, "p0");
            return Boolean.valueOf(p10.s0());
        }
    }

    /* JADX INFO: compiled from: DescriptorUtils.kt */
    public static final class b extends Wd.b.AbstractC0151b<InterfaceC1163b, InterfaceC1163b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C<InterfaceC1163b> f1439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<InterfaceC1163b, Boolean> f1440b;

        /* JADX WARN: Multi-variable type inference failed */
        b(C<InterfaceC1163b> c10, Function1<? super InterfaceC1163b, Boolean> function1) {
            this.f1439a = c10;
            this.f1440b = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // Wd.b.AbstractC0151b, Wd.b.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(InterfaceC1163b current) {
            l.g(current, "current");
            if (this.f1439a.f38641q == null && this.f1440b.invoke(current).booleanValue()) {
                this.f1439a.f38641q = current;
            }
        }

        @Override // Wd.b.d
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean c(InterfaceC1163b current) {
            l.g(current, "current");
            return this.f1439a.f38641q == null;
        }

        @Override // Wd.b.d
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public InterfaceC1163b a() {
            return this.f1439a.f38641q;
        }
    }

    static {
        f fVarJ = f.j("value");
        l.f(fVarJ, "identifier(...)");
        f1437a = fVarJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i A(boolean z10, InterfaceC1163b interfaceC1163b) {
        l.d(interfaceC1163b);
        return z(interfaceC1163b, z10);
    }

    public static final InterfaceC1166e B(I i10, p323ud.c topLevelClassFqName, p065dd.b location) {
        l.g(i10, "<this>");
        l.g(topLevelClassFqName, "topLevelClassFqName");
        l.g(location, "location");
        topLevelClassFqName.d();
        p323ud.c cVarE = topLevelClassFqName.e();
        l.f(cVarE, "parent(...)");
        k kVarR = i10.W(cVarE).r();
        f fVarG = topLevelClassFqName.g();
        l.f(fVarG, "shortName(...)");
        InterfaceC1169h interfaceC1169hG = kVarR.g(fVarG, location);
        if (interfaceC1169hG instanceof InterfaceC1166e) {
            return (InterfaceC1166e) interfaceC1169hG;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1174m a(InterfaceC1174m it) {
        l.g(it, "it");
        return it.b();
    }

    public static final boolean f(u0 u0Var) {
        l.g(u0Var, "<this>");
        Boolean boolE = Wd.b.e(C3181o.e(u0Var), Cd.a.f1433a, a.f1438q);
        l.f(boolE, "ifAny(...)");
        return boolE.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable g(u0 u0Var) {
        Collection<u0> collectionE = u0Var.e();
        ArrayList arrayList = new ArrayList(C3181o.w(collectionE, 10));
        Iterator<T> it = collectionE.iterator();
        while (it.hasNext()) {
            arrayList.add(((u0) it.next()).a());
        }
        return arrayList;
    }

    public static final InterfaceC1163b h(InterfaceC1163b interfaceC1163b, boolean z10, Function1<? super InterfaceC1163b, Boolean> predicate) {
        l.g(interfaceC1163b, "<this>");
        l.g(predicate, "predicate");
        return (InterfaceC1163b) Wd.b.b(C3181o.e(interfaceC1163b), new c(z10), new b(new C(), predicate));
    }

    public static /* synthetic */ InterfaceC1163b i(InterfaceC1163b interfaceC1163b, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return h(interfaceC1163b, z10, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable j(boolean z10, InterfaceC1163b interfaceC1163b) {
        Collection<? extends InterfaceC1163b> collectionE;
        if (z10) {
            interfaceC1163b = interfaceC1163b != null ? interfaceC1163b.a() : null;
        }
        return (interfaceC1163b == null || (collectionE = interfaceC1163b.e()) == null) ? C3181o.l() : collectionE;
    }

    public static final p323ud.c k(InterfaceC1174m interfaceC1174m) {
        l.g(interfaceC1174m, "<this>");
        p323ud.d dVarP = p(interfaceC1174m);
        if (!dVarP.f()) {
            dVarP = null;
        }
        if (dVarP != null) {
            return dVarP.l();
        }
        return null;
    }

    public static final InterfaceC1166e l(Wc.c cVar) {
        l.g(cVar, "<this>");
        InterfaceC1169h interfaceC1169hT = cVar.getType().N0().t();
        if (interfaceC1169hT instanceof InterfaceC1166e) {
            return (InterfaceC1166e) interfaceC1169hT;
        }
        return null;
    }

    public static final j m(InterfaceC1174m interfaceC1174m) {
        l.g(interfaceC1174m, "<this>");
        return s(interfaceC1174m).q();
    }

    public static final p323ud.b n(InterfaceC1169h interfaceC1169h) {
        InterfaceC1174m interfaceC1174mB;
        p323ud.b bVarN;
        if (interfaceC1169h == null || (interfaceC1174mB = interfaceC1169h.b()) == null) {
            return null;
        }
        if (interfaceC1174mB instanceof O) {
            p323ud.c cVarD = ((O) interfaceC1174mB).d();
            f name = interfaceC1169h.getName();
            l.f(name, "getName(...)");
            return new p323ud.b(cVarD, name);
        }
        if (!(interfaceC1174mB instanceof InterfaceC1170i) || (bVarN = n((InterfaceC1169h) interfaceC1174mB)) == null) {
            return null;
        }
        f name2 = interfaceC1169h.getName();
        l.f(name2, "getName(...)");
        return bVarN.d(name2);
    }

    public static final p323ud.c o(InterfaceC1174m interfaceC1174m) {
        l.g(interfaceC1174m, "<this>");
        p323ud.c cVarN = p383yd.i.n(interfaceC1174m);
        l.f(cVarN, "getFqNameSafe(...)");
        return cVarN;
    }

    public static final p323ud.d p(InterfaceC1174m interfaceC1174m) {
        l.g(interfaceC1174m, "<this>");
        p323ud.d dVarM = p383yd.i.m(interfaceC1174m);
        l.f(dVarM, "getFqName(...)");
        return dVarM;
    }

    public static final A<AbstractC0880f0> q(InterfaceC1166e interfaceC1166e) {
        s0<AbstractC0880f0> s0VarZ0 = interfaceC1166e != null ? interfaceC1166e.z0() : null;
        if (s0VarZ0 instanceof A) {
            return (A) s0VarZ0;
        }
        return null;
    }

    public static final g r(I i10) {
        l.g(i10, "<this>");
        t tVar = (t) i10.r0(h.a());
        Nd.C c10 = tVar != null ? (Nd.C) tVar.a() : null;
        return c10 instanceof Nd.C.a ? ((Nd.C.a) c10).b() : g.a.f6348a;
    }

    public static final I s(InterfaceC1174m interfaceC1174m) {
        l.g(interfaceC1174m, "<this>");
        I iG = p383yd.i.g(interfaceC1174m);
        l.f(iG, "getContainingModule(...)");
        return iG;
    }

    public static final J<AbstractC0880f0> t(InterfaceC1166e interfaceC1166e) {
        s0<AbstractC0880f0> s0VarZ0 = interfaceC1166e != null ? interfaceC1166e.z0() : null;
        if (s0VarZ0 instanceof J) {
            return (J) s0VarZ0;
        }
        return null;
    }

    public static final i<InterfaceC1174m> u(InterfaceC1174m interfaceC1174m) {
        l.g(interfaceC1174m, "<this>");
        return Yd.l.o(v(interfaceC1174m), 1);
    }

    public static final i<InterfaceC1174m> v(InterfaceC1174m interfaceC1174m) {
        l.g(interfaceC1174m, "<this>");
        return Yd.l.i(interfaceC1174m, Cd.b.f1434q);
    }

    public static final InterfaceC1163b w(InterfaceC1163b interfaceC1163b) {
        l.g(interfaceC1163b, "<this>");
        if (!(interfaceC1163b instanceof Z)) {
            return interfaceC1163b;
        }
        a0 a0VarB0 = ((Z) interfaceC1163b).B0();
        l.f(a0VarB0, "getCorrespondingProperty(...)");
        return a0VarB0;
    }

    public static final InterfaceC1166e x(InterfaceC1166e interfaceC1166e) {
        l.g(interfaceC1166e, "<this>");
        for (U u10 : interfaceC1166e.t().N0().r()) {
            if (!j.b0(u10)) {
                InterfaceC1169h interfaceC1169hT = u10.N0().t();
                if (p383yd.i.w(interfaceC1169hT)) {
                    l.e(interfaceC1169hT, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    return (InterfaceC1166e) interfaceC1169hT;
                }
            }
        }
        return null;
    }

    public static final boolean y(I i10) {
        Nd.C c10;
        l.g(i10, "<this>");
        t tVar = (t) i10.r0(h.a());
        return (tVar == null || (c10 = (Nd.C) tVar.a()) == null || !c10.a()) ? false : true;
    }

    public static final i<InterfaceC1163b> z(InterfaceC1163b interfaceC1163b, boolean z10) {
        l.g(interfaceC1163b, "<this>");
        if (z10) {
            interfaceC1163b = interfaceC1163b.a();
        }
        i iVarJ = Yd.l.j(interfaceC1163b);
        Collection<? extends InterfaceC1163b> collectionE = interfaceC1163b.e();
        l.f(collectionE, "getOverriddenDescriptors(...)");
        return Yd.l.D(iVarJ, Yd.l.u(C3181o.W(collectionE), new d(z10)));
    }
}
