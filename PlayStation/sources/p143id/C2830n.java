package p143id;

import Ad.y;
import Cd.e;
import Id.InterfaceC0770w;
import Lc.f;
import Ld.i;
import Md.AbstractC0871b;
import Md.AbstractC0880f0;
import Md.G0;
import Md.L0;
import Md.Q0;
import Md.U;
import Md.X;
import Md.u0;
import Sc.p;
import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.EnumC1167f;
import Vc.F;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.N;
import Vc.g0;
import Vc.l0;
import Vc.n0;
import Vc.r0;
import Vc.s0;
import Vc.y0;
import Wc.h;
import Yc.AbstractC1242j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p065dd.d;
import p081ed.I;
import p081ed.V;
import p081ed.r;
import p128hd.k;
import p188ld.InterfaceC2969a;
import p188ld.g;
import p188ld.j;
import p188ld.x;
import p277rc.C3181o;
import p277rc.G;
import p277rc.Q;

/* JADX INFO: renamed from: id.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2830n extends AbstractC1242j implements p113gd.c {

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final a f37214R = new a(null);

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final Set<String> f37215S = Q.h("equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final k f37216B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final g f37217C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final InterfaceC1166e f37218D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final k f37219E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Lazy f37220F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final EnumC1167f f37221G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final F f37222H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final y0 f37223I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final boolean f37224J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final b f37225K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final C2841z f37226L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final g0<C2841z> f37227M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final Fd.g f37228N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final a0 f37229O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final h f37230P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final i<List<n0>> f37231Q;

    /* JADX INFO: renamed from: id.n$a */
    /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: id.n$b */
    /* JADX INFO: compiled from: LazyJavaClassDescriptor.kt */
    final class b extends AbstractC0871b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final i<List<n0>> f37232d;

        public b() {
            super(C2830n.this.f37219E.e());
            this.f37232d = C2830n.this.f37219E.e().f(new C2831o(C2830n.this));
        }

        private final U L() {
            p323ud.c cVarB;
            ArrayList arrayList;
            p323ud.c cVarM = M();
            if (cVarM == null || cVarM.d() || !cVarM.i(p.f8316z)) {
                cVarM = null;
            }
            if (cVarM == null) {
                cVarB = r.f32255a.b(e.o(C2830n.this));
                if (cVarB == null) {
                    return null;
                }
            } else {
                cVarB = cVarM;
            }
            InterfaceC1166e interfaceC1166eB = e.B(C2830n.this.f37219E.d(), cVarB, d.FROM_JAVA_LOADER);
            if (interfaceC1166eB == null) {
                return null;
            }
            int size = interfaceC1166eB.l().getParameters().size();
            List<n0> parameters = C2830n.this.l().getParameters();
            l.f(parameters, "getParameters(...)");
            int size2 = parameters.size();
            if (size2 == size) {
                arrayList = new ArrayList(C3181o.w(parameters, 10));
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(new G0(Q0.INVARIANT, ((n0) it.next()).t()));
                }
            } else {
                if (size2 != 1 || size <= 1 || cVarM != null) {
                    return null;
                }
                G0 g10 = new G0(Q0.INVARIANT, ((n0) C3181o.D0(parameters)).t());
                f fVar = new f(1, size);
                ArrayList arrayList2 = new ArrayList(C3181o.w(fVar, 10));
                Iterator<Integer> it2 = fVar.iterator();
                while (it2.hasNext()) {
                    ((G) it2).c();
                    arrayList2.add(g10);
                }
                arrayList = arrayList2;
            }
            return X.h(u0.f6192u.j(), interfaceC1166eB, arrayList);
        }

        private final p323ud.c M() {
            String strB;
            h annotations = C2830n.this.getAnnotations();
            p323ud.c PURELY_IMPLEMENTS_ANNOTATION = I.f32144r;
            l.f(PURELY_IMPLEMENTS_ANNOTATION, "PURELY_IMPLEMENTS_ANNOTATION");
            Wc.c cVarE = annotations.e(PURELY_IMPLEMENTS_ANNOTATION);
            if (cVarE == null) {
                return null;
            }
            Object objE0 = C3181o.E0(cVarE.a().values());
            y yVar = objE0 instanceof y ? (y) objE0 : null;
            if (yVar == null || (strB = yVar.b()) == null || !p323ud.e.e(strB)) {
                return null;
            }
            return new p323ud.c(strB);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List N(C2830n c2830n) {
            return r0.g(c2830n);
        }

        @Override // Md.AbstractC0908w, Md.y0
        /* JADX INFO: renamed from: J */
        public InterfaceC1166e t() {
            return C2830n.this;
        }

        @Override // Md.y0
        public List<n0> getParameters() {
            return this.f37232d.invoke();
        }

        @Override // Md.AbstractC0901q
        protected Collection<U> n() {
            Collection<j> collectionR = C2830n.this.S0().r();
            ArrayList arrayList = new ArrayList(collectionR.size());
            ArrayList<x> arrayList2 = new ArrayList(0);
            U uL = L();
            Iterator<j> it = collectionR.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                j next = it.next();
                U uQ = C2830n.this.f37219E.a().r().q(C2830n.this.f37219E.g().p(next, p158jd.b.b(L0.SUPERTYPE, false, false, null, 7, null)), C2830n.this.f37219E);
                if (uQ.N0().t() instanceof N.b) {
                    arrayList2.add(next);
                }
                if (!l.c(uQ.N0(), uL != null ? uL.N0() : null) && !Sc.j.b0(uQ)) {
                    arrayList.add(uQ);
                }
            }
            InterfaceC1166e interfaceC1166e = C2830n.this.f37218D;
            Wd.a.a(arrayList, interfaceC1166e != null ? Uc.y.a(interfaceC1166e, C2830n.this).c().p(interfaceC1166e.t(), Q0.INVARIANT) : null);
            Wd.a.a(arrayList, uL);
            if (!arrayList2.isEmpty()) {
                InterfaceC0770w interfaceC0770wC = C2830n.this.f37219E.a().c();
                InterfaceC1166e interfaceC1166eT = t();
                ArrayList arrayList3 = new ArrayList(C3181o.w(arrayList2, 10));
                for (x xVar : arrayList2) {
                    l.e(xVar, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                    arrayList3.add(((j) xVar).o());
                }
                interfaceC0770wC.a(interfaceC1166eT, arrayList3);
            }
            return !arrayList.isEmpty() ? C3181o.P0(arrayList) : C3181o.e(C2830n.this.f37219E.d().q().i());
        }

        public String toString() {
            String strD = C2830n.this.getName().d();
            l.f(strD, "asString(...)");
            return strD;
        }

        @Override // Md.y0
        public boolean u() {
            return true;
        }

        @Override // Md.AbstractC0901q
        protected l0 w() {
            return C2830n.this.f37219E.a().v();
        }
    }

    /* JADX INFO: renamed from: id.n$c */
    /* JADX INFO: compiled from: Comparisons.kt */
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return p322uc.a.d(e.o((InterfaceC1166e) t10).b(), e.o((InterfaceC1166e) t11).b());
        }
    }

    public /* synthetic */ C2830n(k kVar, InterfaceC1174m interfaceC1174m, g gVar, InterfaceC1166e interfaceC1166e, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, interfaceC1174m, gVar, (i10 & 8) != 0 ? null : interfaceC1166e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Q0(C2830n c2830n) {
        List<p188ld.y> typeParameters = c2830n.f37217C.getTypeParameters();
        ArrayList arrayList = new ArrayList(C3181o.w(typeParameters, 10));
        for (p188ld.y yVar : typeParameters) {
            n0 n0VarA = c2830n.f37219E.f().a(yVar);
            if (n0VarA == null) {
                throw new AssertionError("Parameter " + yVar + " surely belongs to class " + c2830n.f37217C + ", so it must be resolved");
            }
            arrayList.add(n0VarA);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List W0(C2830n c2830n) {
        p323ud.b bVarN = e.n(c2830n);
        if (bVarN != null) {
            return c2830n.f37216B.a().f().a(bVarN);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2841z X0(C2830n c2830n, Nd.g it) {
        l.g(it, "it");
        return new C2841z(c2830n.f37219E, c2830n, c2830n.f37217C, c2830n.f37218D != null, c2830n.f37226L);
    }

    @Override // Vc.InterfaceC1166e
    public boolean C() {
        return false;
    }

    @Override // Vc.E
    public boolean E0() {
        return false;
    }

    @Override // Vc.InterfaceC1166e
    public Collection<InterfaceC1166e> I() {
        if (this.f37222H != F.SEALED) {
            return C3181o.l();
        }
        p158jd.a aVarB = p158jd.b.b(L0.COMMON, false, false, null, 7, null);
        Yd.i<j> iVarO = this.f37217C.O();
        ArrayList arrayList = new ArrayList();
        Iterator<j> it = iVarO.iterator();
        while (it.hasNext()) {
            InterfaceC1169h interfaceC1169hT = this.f37219E.g().p(it.next(), aVarB).N0().t();
            InterfaceC1166e interfaceC1166e = interfaceC1169hT instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hT : null;
            if (interfaceC1166e != null) {
                arrayList.add(interfaceC1166e);
            }
        }
        return C3181o.J0(arrayList, new c());
    }

    @Override // Vc.InterfaceC1166e
    public boolean I0() {
        return false;
    }

    @Override // Vc.E
    public boolean J() {
        return false;
    }

    @Override // Vc.InterfaceC1170i
    public boolean K() {
        return this.f37224J;
    }

    @Override // Vc.InterfaceC1166e
    public InterfaceC1165d N() {
        return null;
    }

    @Override // Vc.InterfaceC1166e
    public Fd.k O() {
        return this.f37229O;
    }

    public final C2830n P0(p097fd.j javaResolverCache, InterfaceC1166e interfaceC1166e) {
        l.g(javaResolverCache, "javaResolverCache");
        k kVar = this.f37219E;
        k kVarM = p128hd.c.m(kVar, kVar.a().x(javaResolverCache));
        InterfaceC1174m interfaceC1174mB = b();
        l.f(interfaceC1174mB, "getContainingDeclaration(...)");
        return new C2830n(kVarM, interfaceC1174mB, this.f37217C, interfaceC1166e);
    }

    @Override // Vc.InterfaceC1166e
    public InterfaceC1166e Q() {
        return null;
    }

    @Override // Vc.InterfaceC1166e
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public List<InterfaceC1165d> n() {
        return this.f37226L.a1().invoke();
    }

    public final g S0() {
        return this.f37217C;
    }

    public final List<InterfaceC2969a> T0() {
        return (List) this.f37220F.getValue();
    }

    @Override // Yc.AbstractC1233a, Vc.InterfaceC1166e
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public C2841z D0() {
        Fd.k kVarD0 = super.D0();
        l.e(kVarD0, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope");
        return (C2841z) kVarD0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Yc.z
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public C2841z Y(Nd.g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return (C2841z) this.f37227M.c(kotlinTypeRefiner);
    }

    @Override // Wc.a
    public h getAnnotations() {
        return this.f37230P;
    }

    @Override // Vc.InterfaceC1166e, Vc.E, Vc.InterfaceC1178q
    public AbstractC1181u getVisibility() {
        if (!l.c(this.f37223I, C1180t.f10132a) || this.f37217C.j() != null) {
            return V.d(this.f37223I);
        }
        AbstractC1181u abstractC1181u = p081ed.y.f32270a;
        l.d(abstractC1181u);
        return abstractC1181u;
    }

    @Override // Vc.InterfaceC1166e
    public EnumC1167f i() {
        return this.f37221G;
    }

    @Override // Vc.InterfaceC1166e
    public boolean isInline() {
        return false;
    }

    @Override // Vc.InterfaceC1169h
    public Md.y0 l() {
        return this.f37225K;
    }

    @Override // Vc.InterfaceC1166e, Vc.E
    public F m() {
        return this.f37222H;
    }

    @Override // Vc.InterfaceC1166e
    public boolean o() {
        return false;
    }

    public String toString() {
        return "Lazy Java class " + e.p(this);
    }

    @Override // Vc.InterfaceC1166e, Vc.InterfaceC1170i
    public List<n0> v() {
        return this.f37231Q.invoke();
    }

    @Override // Vc.InterfaceC1166e
    public boolean x() {
        return false;
    }

    @Override // Yc.AbstractC1233a, Vc.InterfaceC1166e
    public Fd.k y0() {
        return this.f37228N;
    }

    @Override // Vc.InterfaceC1166e
    public s0<AbstractC0880f0> z0() {
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2830n(k outerContext, InterfaceC1174m containingDeclaration, g jClass, InterfaceC1166e interfaceC1166e) {
        F fA;
        super(outerContext.e(), containingDeclaration, jClass.getName(), outerContext.a().t().a(jClass), false);
        l.g(outerContext, "outerContext");
        l.g(containingDeclaration, "containingDeclaration");
        l.g(jClass, "jClass");
        this.f37216B = outerContext;
        this.f37217C = jClass;
        this.f37218D = interfaceC1166e;
        k kVarF = p128hd.c.f(outerContext, this, jClass, 0, 4, null);
        this.f37219E = kVarF;
        kVarF.a().h().d(jClass, this);
        jClass.J();
        this.f37220F = p262qc.h.a(new C2827k(this));
        this.f37221G = jClass.q() ? EnumC1167f.ANNOTATION_CLASS : jClass.I() ? EnumC1167f.INTERFACE : jClass.B() ? EnumC1167f.ENUM_CLASS : EnumC1167f.CLASS;
        if (jClass.q() || jClass.B()) {
            fA = F.FINAL;
        } else {
            fA = F.f10071q.a(jClass.F(), jClass.F() || jClass.isAbstract() || jClass.I(), !jClass.isFinal());
        }
        this.f37222H = fA;
        this.f37223I = jClass.getVisibility();
        this.f37224J = (jClass.j() == null || jClass.i()) ? false : true;
        this.f37225K = new b();
        C2841z c2841z = new C2841z(kVarF, this, jClass, interfaceC1166e != null, null, 16, null);
        this.f37226L = c2841z;
        this.f37227M = g0.f10118e.a(this, kVarF.e(), kVarF.a().k().c(), new C2828l(this));
        this.f37228N = new Fd.g(c2841z);
        this.f37229O = new a0(kVarF, jClass, this);
        this.f37230P = p128hd.h.a(kVarF, jClass);
        this.f37231Q = kVarF.e().f(new C2829m(this));
    }
}
