package Uc;

import Id.L;
import Kd.C0813m;
import Md.AbstractC0880f0;
import Md.C0870a0;
import Md.J0;
import Md.U;
import Vc.C1179s;
import Vc.C1180t;
import Vc.C1185y;
import Vc.EnumC1167f;
import Vc.G;
import Vc.I;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1173l;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.N;
import Vc.h0;
import Vc.i0;
import Vc.u0;
import Yc.C1243k;
import Yc.H;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.D;
import p143id.C2830n;
import p143id.C2841z;
import p218nd.B;
import p218nd.F;
import p262qc.E;
import p277rc.C3181o;
import p277rc.Q;

/* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class u implements Xc.a, Xc.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f9631i = {D.h(new kotlin.jvm.internal.x(D.b(u.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;")), D.h(new kotlin.jvm.internal.x(D.b(u.class), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), D.h(new kotlin.jvm.internal.x(D.b(u.class), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I f9632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uc.d f9633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Ld.i f9634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final U f9635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Ld.i f9636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Ld.a<p323ud.c, InterfaceC1166e> f9637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Ld.i f9638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Ld.g<p262qc.n<String, String>, Wc.h> f9639h;

    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    private enum a {
        HIDDEN,
        VISIBLE,
        DEPRECATED_LIST_METHODS,
        NOT_CONSIDERED,
        DROP;


        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f9646z = p382yc.a.a(b());
    }

    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9647a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.DEPRECATED_LIST_METHODS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.NOT_CONSIDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.DROP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.VISIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f9647a = iArr;
        }
    }

    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class c extends H {
        c(I i10, p323ud.c cVar) {
            super(i10, cVar);
        }

        @Override // Vc.O
        /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
        public Fd.k.b r() {
            return Fd.k.b.f2600b;
        }
    }

    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class d extends Wd.b.AbstractC0151b<InterfaceC1166e, a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f9648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C<a> f9649b;

        d(String str, C<a> c10) {
            this.f9648a = str;
            this.f9649b = c10;
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [T, Uc.u$a] */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, Uc.u$a] */
        /* JADX WARN: Type inference failed for: r0v6, types: [T, Uc.u$a] */
        /* JADX WARN: Type inference failed for: r0v7, types: [T, Uc.u$a] */
        @Override // Wd.b.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean c(InterfaceC1166e javaClassDescriptor) {
            kotlin.jvm.internal.l.g(javaClassDescriptor, "javaClassDescriptor");
            String strA = B.a(F.f40920a, javaClassDescriptor, this.f9648a);
            x xVar = x.f9653a;
            if (xVar.f().contains(strA)) {
                this.f9649b.f38641q = a.HIDDEN;
            } else if (xVar.i().contains(strA)) {
                this.f9649b.f38641q = a.VISIBLE;
            } else if (xVar.c().contains(strA)) {
                this.f9649b.f38641q = a.DEPRECATED_LIST_METHODS;
            } else if (xVar.d().contains(strA)) {
                this.f9649b.f38641q = a.DROP;
            }
            return this.f9649b.f38641q == null;
        }

        @Override // Wd.b.d
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a a() {
            a aVar = this.f9649b.f38641q;
            return aVar == null ? a.NOT_CONSIDERED : aVar;
        }
    }

    public u(I moduleDescriptor, Ld.n storageManager, Fc.a<k.b> settingsComputation) {
        kotlin.jvm.internal.l.g(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(settingsComputation, "settingsComputation");
        this.f9632a = moduleDescriptor;
        this.f9633b = Uc.d.f9591a;
        this.f9634c = storageManager.f(settingsComputation);
        this.f9635d = q(storageManager);
        this.f9636e = storageManager.f(new l(this, storageManager));
        this.f9637f = storageManager.c();
        this.f9638g = storageManager.f(new m(this));
        this.f9639h = storageManager.h(new n(this));
    }

    private final a A(InterfaceC1186z interfaceC1186z) {
        InterfaceC1174m interfaceC1174mB = interfaceC1186z.b();
        kotlin.jvm.internal.l.e(interfaceC1174mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Object objB = Wd.b.b(C3181o.e((InterfaceC1166e) interfaceC1174mB), new t(this), new d(p218nd.C.c(interfaceC1186z, false, false, 3, null), new C()));
        kotlin.jvm.internal.l.f(objB, "dfs(...)");
        return (a) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable B(u uVar, InterfaceC1166e interfaceC1166e) {
        Collection<U> collectionR = interfaceC1166e.l().r();
        kotlin.jvm.internal.l.f(collectionR, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionR.iterator();
        while (it.hasNext()) {
            InterfaceC1169h interfaceC1169hT = ((U) it.next()).N0().t();
            InterfaceC1166e interfaceC1166eZ = null;
            InterfaceC1169h interfaceC1169hA = interfaceC1169hT != null ? interfaceC1169hT.K0() : null;
            InterfaceC1166e interfaceC1166e2 = interfaceC1169hA instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hA : null;
            if (interfaceC1166e2 != null && (interfaceC1166eZ = uVar.z(interfaceC1166e2)) == null) {
                interfaceC1166eZ = interfaceC1166e2;
            }
            if (interfaceC1166eZ != null) {
                arrayList.add(interfaceC1166eZ);
            }
        }
        return arrayList;
    }

    private final Wc.h C() {
        return (Wc.h) Ld.m.a(this.f9638g, this, f9631i[2]);
    }

    private final k.b D() {
        return (k.b) Ld.m.a(this.f9634c, this, f9631i[0]);
    }

    private final boolean E(h0 h0Var, boolean z10) {
        InterfaceC1174m interfaceC1174mB = h0Var.b();
        kotlin.jvm.internal.l.e(interfaceC1174mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        String strC = p218nd.C.c(h0Var, false, false, 3, null);
        if (z10 ^ x.f9653a.g().contains(B.a(F.f40920a, (InterfaceC1166e) interfaceC1174mB, strC))) {
            return true;
        }
        Boolean boolE = Wd.b.e(C3181o.e(h0Var), r.f9628a, new s(this));
        kotlin.jvm.internal.l.f(boolE, "ifAny(...)");
        return boolE.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable F(InterfaceC1163b interfaceC1163b) {
        return interfaceC1163b.K0().e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public static final Boolean G(u uVar, InterfaceC1163b interfaceC1163b) {
        boolean z10;
        if (interfaceC1163b.i() == InterfaceC1163b.a.DECLARATION) {
            Uc.d dVar = uVar.f9633b;
            InterfaceC1174m interfaceC1174mB = interfaceC1163b.b();
            kotlin.jvm.internal.l.e(interfaceC1174mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            if (dVar.c((InterfaceC1166e) interfaceC1174mB)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    private final boolean H(InterfaceC1173l interfaceC1173l, InterfaceC1166e interfaceC1166e) {
        if (interfaceC1173l.h().size() == 1) {
            List<u0> listH = interfaceC1173l.h();
            kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
            InterfaceC1169h interfaceC1169hT = ((u0) C3181o.D0(listH)).getType().N0().t();
            if (kotlin.jvm.internal.l.c(interfaceC1169hT != null ? Cd.e.p(interfaceC1169hT) : null, Cd.e.p(interfaceC1166e))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Wc.h I(u uVar) {
        return Wc.h.f10353d.a(C3181o.e(Wc.g.c(uVar.f9632a.q(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", null, null, true, 6, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC0880f0 o(u uVar, Ld.n nVar) {
        return C1185y.d(uVar.D().a(), g.f9595d.a(), new N(nVar, uVar.D().a())).t();
    }

    private final h0 p(C0813m c0813m, h0 h0Var) {
        InterfaceC1186z.a<? extends h0> aVarU = h0Var.u();
        aVarU.e(c0813m);
        aVarU.g(C1180t.f10136e);
        aVarU.r(c0813m.t());
        aVarU.q(c0813m.J0());
        InterfaceC1186z interfaceC1186zB = aVarU.b();
        kotlin.jvm.internal.l.d(interfaceC1186zB);
        return (h0) interfaceC1186zB;
    }

    private final U q(Ld.n nVar) {
        C1243k c1243k = new C1243k(new c(this.f9632a, new p323ud.c("java.io")), p323ud.f.j("Serializable"), Vc.F.ABSTRACT, EnumC1167f.INTERFACE, C3181o.e(new C0870a0(nVar, new o(this))), i0.f10124a, false, nVar);
        c1243k.K0(Fd.k.b.f2600b, Q.d(), null);
        AbstractC0880f0 abstractC0880f0T = c1243k.t();
        kotlin.jvm.internal.l.f(abstractC0880f0T, "getDefaultType(...)");
        return abstractC0880f0T;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U r(u uVar) {
        AbstractC0880f0 abstractC0880f0I = uVar.f9632a.q().i();
        kotlin.jvm.internal.l.f(abstractC0880f0I, "getAnyType(...)");
        return abstractC0880f0I;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Wc.h s(u uVar, p262qc.n nVar) {
        kotlin.jvm.internal.l.g(nVar, "<destruct>");
        String str = (String) nVar.a();
        String str2 = (String) nVar.b();
        return Wc.h.f10353d.a(C3181o.e(Wc.g.b(uVar.f9632a.q(), '\'' + str + "()' member of List is redundant in Kotlin and might be removed soon. Please use '" + str2 + "()' stdlib extension instead", str2 + "()", "HIDDEN", false)));
    }

    private final Collection<h0> t(InterfaceC1166e interfaceC1166e, Function1<? super Fd.k, ? extends Collection<? extends h0>> function1) {
        C2830n c2830nZ = z(interfaceC1166e);
        if (c2830nZ == null) {
            return C3181o.l();
        }
        Collection<InterfaceC1166e> collectionG = this.f9633b.g(Cd.e.o(c2830nZ), Uc.b.f9569h.a());
        InterfaceC1166e interfaceC1166e2 = (InterfaceC1166e) C3181o.s0(collectionG);
        if (interfaceC1166e2 == null) {
            return C3181o.l();
        }
        Wd.l.b bVar = Wd.l.f10459v;
        ArrayList arrayList = new ArrayList(C3181o.w(collectionG, 10));
        Iterator<T> it = collectionG.iterator();
        while (it.hasNext()) {
            arrayList.add(Cd.e.o((InterfaceC1166e) it.next()));
        }
        Wd.l lVarB = bVar.b(arrayList);
        boolean zC = this.f9633b.c(interfaceC1166e);
        Fd.k kVarD0 = this.f9637f.a(Cd.e.o(c2830nZ), new q(c2830nZ, interfaceC1166e2)).D0();
        kotlin.jvm.internal.l.f(kVarD0, "getUnsubstitutedMemberScope(...)");
        Collection<? extends h0> collectionInvoke = function1.invoke(kVarD0);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionInvoke) {
            h0 h0Var = (h0) obj;
            if (h0Var.i() == InterfaceC1163b.a.DECLARATION && h0Var.getVisibility().d() && !Sc.j.k0(h0Var)) {
                Collection<? extends InterfaceC1186z> collectionE = h0Var.e();
                kotlin.jvm.internal.l.f(collectionE, "getOverriddenDescriptors(...)");
                if (collectionE == null || !collectionE.isEmpty()) {
                    Iterator<T> it2 = collectionE.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            InterfaceC1174m interfaceC1174mB = ((InterfaceC1186z) it2.next()).b();
                            kotlin.jvm.internal.l.f(interfaceC1174mB, "getContainingDeclaration(...)");
                            if (lVarB.contains(Cd.e.o(interfaceC1174mB))) {
                            }
                        }
                    }
                }
                if (!E(h0Var, zC)) {
                    arrayList2.add(obj);
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1166e u(C2830n c2830n, InterfaceC1166e interfaceC1166e) {
        p097fd.j EMPTY = p097fd.j.f33656a;
        kotlin.jvm.internal.l.f(EMPTY, "EMPTY");
        return c2830n.P0(EMPTY, interfaceC1166e);
    }

    private final AbstractC0880f0 v() {
        return (AbstractC0880f0) Ld.m.a(this.f9636e, this, f9631i[1]);
    }

    private static final boolean w(InterfaceC1173l interfaceC1173l, J0 j10, InterfaceC1173l interfaceC1173l2) {
        return p383yd.o.x(interfaceC1173l, interfaceC1173l2.c(j10)) == yd.o.i.a.OVERRIDABLE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection x(p323ud.f fVar, Fd.k it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it.a(fVar, p065dd.d.FROM_BUILTINS);
    }

    private final C2830n z(InterfaceC1166e interfaceC1166e) {
        p323ud.b bVarN;
        p323ud.c cVarA;
        if (Sc.j.a0(interfaceC1166e) || !Sc.j.B0(interfaceC1166e)) {
            return null;
        }
        p323ud.d dVarP = Cd.e.p(interfaceC1166e);
        if (!dVarP.f() || (bVarN = Uc.c.f9571a.n(dVarP)) == null || (cVarA = bVarN.a()) == null) {
            return null;
        }
        InterfaceC1166e interfaceC1166eD = C1179s.d(D().a(), cVarA, p065dd.d.FROM_BUILTINS);
        if (interfaceC1166eD instanceof C2830n) {
            return (C2830n) interfaceC1166eD;
        }
        return null;
    }

    @Override // Xc.a
    public Collection<InterfaceC1165d> b(InterfaceC1166e classDescriptor) {
        kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
        if (classDescriptor.i() != EnumC1167f.CLASS || !D().b()) {
            return C3181o.l();
        }
        C2830n c2830nZ = z(classDescriptor);
        if (c2830nZ == null) {
            return C3181o.l();
        }
        InterfaceC1166e interfaceC1166eF = Uc.d.f(this.f9633b, Cd.e.o(c2830nZ), Uc.b.f9569h.a(), null, 4, null);
        if (interfaceC1166eF == null) {
            return C3181o.l();
        }
        J0 j0C = y.a(interfaceC1166eF, c2830nZ).c();
        List<InterfaceC1165d> listR0 = c2830nZ.n();
        ArrayList<InterfaceC1165d> arrayList = new ArrayList();
        for (Object obj : listR0) {
            InterfaceC1165d interfaceC1165d = (InterfaceC1165d) obj;
            if (interfaceC1165d.getVisibility().d()) {
                Collection<InterfaceC1165d> collectionN = interfaceC1166eF.n();
                kotlin.jvm.internal.l.f(collectionN, "getConstructors(...)");
                if (collectionN == null || !collectionN.isEmpty()) {
                    Iterator<T> it = collectionN.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            InterfaceC1165d interfaceC1165d2 = (InterfaceC1165d) it.next();
                            kotlin.jvm.internal.l.d(interfaceC1165d2);
                            if (w(interfaceC1165d2, j0C, interfaceC1165d)) {
                            }
                        }
                    }
                }
                if (!H(interfaceC1165d, classDescriptor) && !Sc.j.k0(interfaceC1165d) && !x.f9653a.e().contains(B.a(F.f40920a, c2830nZ, p218nd.C.c(interfaceC1165d, false, false, 3, null)))) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(C3181o.w(arrayList, 10));
        for (InterfaceC1165d interfaceC1165d3 : arrayList) {
            InterfaceC1186z.a<? extends InterfaceC1186z> aVarU = interfaceC1165d3.u();
            aVarU.e(classDescriptor);
            aVarU.r(classDescriptor.t());
            aVarU.h();
            aVarU.u(j0C.j());
            if (!x.f9653a.h().contains(B.a(F.f40920a, c2830nZ, p218nd.C.c(interfaceC1165d3, false, false, 3, null)))) {
                aVarU.l(C());
            }
            InterfaceC1186z interfaceC1186zB = aVarU.b();
            kotlin.jvm.internal.l.e(interfaceC1186zB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
            arrayList2.add((InterfaceC1165d) interfaceC1186zB);
        }
        return arrayList2;
    }

    @Override // Xc.c
    public boolean c(InterfaceC1166e classDescriptor, h0 functionDescriptor) {
        kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
        kotlin.jvm.internal.l.g(functionDescriptor, "functionDescriptor");
        C2830n c2830nZ = z(classDescriptor);
        if (c2830nZ == null || !functionDescriptor.getAnnotations().j(Xc.d.a())) {
            return true;
        }
        if (!D().b()) {
            return false;
        }
        String strC = p218nd.C.c(functionDescriptor, false, false, 3, null);
        C2841z c2841zU0 = c2830nZ.D0();
        p323ud.f name = functionDescriptor.getName();
        kotlin.jvm.internal.l.f(name, "getName(...)");
        Collection<h0> collectionA = c2841zU0.a(name, p065dd.d.FROM_BUILTINS);
        if (collectionA == null || !collectionA.isEmpty()) {
            Iterator<T> it = collectionA.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.l.c(p218nd.C.c((h0) it.next(), false, false, 3, null), strC)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // Xc.a
    public Collection<h0> d(p323ud.f name, InterfaceC1166e classDescriptor) {
        Wc.h hVarInvoke;
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
        if (kotlin.jvm.internal.l.c(name, Uc.a.f9567e.a()) && (classDescriptor instanceof C0813m) && Sc.j.e0(classDescriptor)) {
            C0813m c0813m = (C0813m) classDescriptor;
            List<p248pd.i> listJ0 = c0813m.e1().J0();
            kotlin.jvm.internal.l.f(listJ0, "getFunctionList(...)");
            if (listJ0 == null || !listJ0.isEmpty()) {
                Iterator<T> it = listJ0.iterator();
                while (it.hasNext()) {
                    if (kotlin.jvm.internal.l.c(L.b(c0813m.d1().g(), ((p248pd.i) it.next()).f0()), Uc.a.f9567e.a())) {
                        return C3181o.l();
                    }
                }
            }
            return C3181o.e(p(c0813m, (h0) C3181o.C0(v().r().a(name, p065dd.d.FROM_BUILTINS))));
        }
        if (!D().b()) {
            return C3181o.l();
        }
        Collection<h0> collectionT = t(classDescriptor, new p(name));
        ArrayList arrayList = new ArrayList();
        for (h0 h0Var : collectionT) {
            InterfaceC1174m interfaceC1174mB = h0Var.b();
            kotlin.jvm.internal.l.e(interfaceC1174mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            InterfaceC1186z interfaceC1186zC = h0Var.c(y.a((InterfaceC1166e) interfaceC1174mB, classDescriptor).c());
            kotlin.jvm.internal.l.e(interfaceC1186zC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            InterfaceC1186z.a<? extends h0> aVarU = ((h0) interfaceC1186zC).u();
            aVarU.e(classDescriptor);
            aVarU.q(classDescriptor.J0());
            aVarU.h();
            int i10 = b.f9647a[A(h0Var).ordinal()];
            h0 h0Var2 = null;
            if (i10 != 1) {
                if (i10 == 2) {
                    p323ud.f name2 = h0Var.getName();
                    if (kotlin.jvm.internal.l.c(name2, v.f9650a)) {
                        hVarInvoke = this.f9639h.invoke(p262qc.t.a(h0Var.getName().d(), "first"));
                    } else {
                        if (!kotlin.jvm.internal.l.c(name2, v.f9651b)) {
                            throw new IllegalStateException(("Unexpected name: " + h0Var.getName()).toString());
                        }
                        hVarInvoke = this.f9639h.invoke(p262qc.t.a(h0Var.getName().d(), "last"));
                    }
                    aVarU.l(hVarInvoke);
                } else if (i10 == 3) {
                    aVarU.l(C());
                } else if (i10 != 4) {
                    if (i10 != 5) {
                        throw new p262qc.l();
                    }
                    E e10 = E.f45250a;
                }
                InterfaceC1186z interfaceC1186zB = aVarU.b();
                kotlin.jvm.internal.l.d(interfaceC1186zB);
                h0Var2 = (h0) interfaceC1186zB;
            } else if (!G.a(classDescriptor)) {
                aVarU.i();
                InterfaceC1186z interfaceC1186zB2 = aVarU.b();
                kotlin.jvm.internal.l.d(interfaceC1186zB2);
                h0Var2 = (h0) interfaceC1186zB2;
            }
            if (h0Var2 != null) {
                arrayList.add(h0Var2);
            }
        }
        return arrayList;
    }

    @Override // Xc.a
    public Collection<U> e(InterfaceC1166e classDescriptor) {
        kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
        p323ud.d dVarP = Cd.e.p(classDescriptor);
        x xVar = x.f9653a;
        if (xVar.j(dVarP)) {
            return C3181o.o(v(), this.f9635d);
        }
        return xVar.k(dVarP) ? C3181o.e(this.f9635d) : C3181o.l();
    }

    @Override // Xc.a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Set<p323ud.f> a(InterfaceC1166e classDescriptor) {
        C2841z c2841zU0;
        Set<p323ud.f> setB;
        kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
        if (!D().b()) {
            return Q.d();
        }
        C2830n c2830nZ = z(classDescriptor);
        return (c2830nZ == null || (c2841zU0 = c2830nZ.D0()) == null || (setB = c2841zU0.b()) == null) ? Q.d() : setB;
    }
}
