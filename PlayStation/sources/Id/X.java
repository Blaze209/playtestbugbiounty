package Id;

import Kd.C0801a;
import Md.AbstractC0880f0;
import Md.C0888j0;
import Md.C0890k0;
import Md.C0894m0;
import Md.C0911z;
import Md.E0;
import Md.G0;
import Md.Q0;
import Md.t0;
import Md.u0;
import Md.y0;
import Vc.C1185y;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.m0;
import Vc.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: compiled from: TypeDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0764p f3999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X f4000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function1<Integer, InterfaceC1169h> f4003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Function1<Integer, InterfaceC1169h> f4004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<Integer, n0> f4005g;

    public X(C0764p c10, X x10, List<p248pd.s> typeParameterProtos, String debugName, String containerPresentableName) {
        Map<Integer, n0> linkedHashMap;
        kotlin.jvm.internal.l.g(c10, "c");
        kotlin.jvm.internal.l.g(typeParameterProtos, "typeParameterProtos");
        kotlin.jvm.internal.l.g(debugName, "debugName");
        kotlin.jvm.internal.l.g(containerPresentableName, "containerPresentableName");
        this.f3999a = c10;
        this.f4000b = x10;
        this.f4001c = debugName;
        this.f4002d = containerPresentableName;
        this.f4003e = c10.h().i(new S(this));
        this.f4004f = c10.h().i(new T(this));
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = p277rc.I.h();
        } else {
            linkedHashMap = new LinkedHashMap<>();
            int i10 = 0;
            for (p248pd.s sVar : typeParameterProtos) {
                linkedHashMap.put(Integer.valueOf(sVar.O()), new Kd.S(this.f3999a, sVar, i10));
                i10++;
            }
        }
        this.f4005g = linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int A(p248pd.q it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it.W();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1169h f(X x10, int i10) {
        return x10.g(i10);
    }

    private final InterfaceC1169h g(int i10) {
        p323ud.b bVarA = L.a(this.f3999a.g(), i10);
        return bVarA.i() ? this.f3999a.c().b(bVarA) : C1185y.c(this.f3999a.c().q(), bVarA);
    }

    private final AbstractC0880f0 h(int i10) {
        if (L.a(this.f3999a.g(), i10).i()) {
            return this.f3999a.c().o().a();
        }
        return null;
    }

    private final InterfaceC1169h i(int i10) {
        p323ud.b bVarA = L.a(this.f3999a.g(), i10);
        if (bVarA.i()) {
            return null;
        }
        return C1185y.f(this.f3999a.c().q(), bVarA);
    }

    private final AbstractC0880f0 j(Md.U u10, Md.U u11) {
        Sc.j jVarN = Rd.d.n(u10);
        Wc.h annotations = u10.getAnnotations();
        Md.U uK = Sc.i.k(u10);
        List<Md.U> listE = Sc.i.e(u10);
        List listB0 = C3181o.b0(Sc.i.m(u10), 1);
        ArrayList arrayList = new ArrayList(C3181o.w(listB0, 10));
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            arrayList.add(((E0) it.next()).getType());
        }
        return Sc.i.b(jVarN, annotations, uK, listE, arrayList, null, u11, true).R0(u10.O0());
    }

    private final AbstractC0880f0 k(u0 u0Var, y0 y0Var, List<? extends E0> list, boolean z10) {
        AbstractC0880f0 abstractC0880f0L;
        int size;
        int size2 = y0Var.getParameters().size() - list.size();
        if (size2 != 0) {
            abstractC0880f0L = null;
            if (size2 == 1 && (size = list.size() - 1) >= 0) {
                y0 y0VarL = y0Var.q().X(size).l();
                kotlin.jvm.internal.l.f(y0VarL, "getTypeConstructor(...)");
                abstractC0880f0L = Md.X.k(u0Var, y0VarL, list, z10, null, 16, null);
            }
        } else {
            abstractC0880f0L = l(u0Var, y0Var, list, z10);
        }
        return abstractC0880f0L == null ? Od.l.f6824a.f(Od.k.f6799i0, list, y0Var, new String[0]) : abstractC0880f0L;
    }

    private final AbstractC0880f0 l(u0 u0Var, y0 y0Var, List<? extends E0> list, boolean z10) {
        AbstractC0880f0 abstractC0880f0K = Md.X.k(u0Var, y0Var, list, z10, null, 16, null);
        if (Sc.i.q(abstractC0880f0K)) {
            return t(abstractC0880f0K);
        }
        return null;
    }

    private final n0 n(int i10) {
        n0 n0Var = this.f4005g.get(Integer.valueOf(i10));
        if (n0Var != null) {
            return n0Var;
        }
        X x10 = this.f4000b;
        if (x10 != null) {
            return x10.n(i10);
        }
        return null;
    }

    private static final List<pd.q.b> p(p248pd.q qVar, X x10) {
        List<pd.q.b> listX = qVar.X();
        kotlin.jvm.internal.l.f(listX, "getArgumentList(...)");
        p248pd.q qVarJ = p278rd.f.j(qVar, x10.f3999a.j());
        List<pd.q.b> listP = qVarJ != null ? p(qVarJ, x10) : null;
        if (listP == null) {
            listP = C3181o.l();
        }
        return C3181o.z0(listX, listP);
    }

    public static /* synthetic */ AbstractC0880f0 q(X x10, p248pd.q qVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return x10.o(qVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r(X x10, p248pd.q qVar) {
        return x10.f3999a.c().d().g(qVar, x10.f3999a.g());
    }

    private final u0 s(List<? extends t0> list, Wc.h hVar, y0 y0Var, InterfaceC1174m interfaceC1174m) {
        ArrayList arrayList = new ArrayList(C3181o.w(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((t0) it.next()).a(hVar, y0Var, interfaceC1174m));
        }
        return u0.f6192u.i(C3181o.y(arrayList));
    }

    private final AbstractC0880f0 t(Md.U u10) {
        Md.U type;
        E0 e10 = (E0) C3181o.t0(Sc.i.m(u10));
        if (e10 == null || (type = e10.getType()) == null) {
            return null;
        }
        InterfaceC1169h interfaceC1169hT = type.N0().t();
        p323ud.c cVarO = interfaceC1169hT != null ? Cd.e.o(interfaceC1169hT) : null;
        if (type.L0().size() != 1 || (!kotlin.jvm.internal.l.c(cVarO, Sc.p.f8312v) && !kotlin.jvm.internal.l.c(cVarO, Y.f4007a))) {
            return (AbstractC0880f0) u10;
        }
        Md.U type2 = ((E0) C3181o.D0(type.L0())).getType();
        kotlin.jvm.internal.l.f(type2, "getType(...)");
        InterfaceC1174m interfaceC1174mE = this.f3999a.e();
        InterfaceC1162a interfaceC1162a = interfaceC1174mE instanceof InterfaceC1162a ? (InterfaceC1162a) interfaceC1174mE : null;
        return kotlin.jvm.internal.l.c(interfaceC1162a != null ? Cd.e.k(interfaceC1162a) : null, Q.f3991a) ? j(u10, type2) : j(u10, type2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1169h v(X x10, int i10) {
        return x10.i(i10);
    }

    private final E0 w(n0 n0Var, pd.q.b bVar) {
        if (bVar.z() == pd.q.b.c.STAR) {
            return n0Var == null ? new C0890k0(this.f3999a.c().q().q()) : new C0894m0(n0Var);
        }
        O o10 = O.f3979a;
        pd.q.b.c cVarZ = bVar.z();
        kotlin.jvm.internal.l.f(cVarZ, "getProjection(...)");
        Q0 q0C = o10.c(cVarZ);
        p248pd.q qVarP = p278rd.f.p(bVar, this.f3999a.j());
        return qVarP == null ? new G0(Od.l.d(Od.k.f6773S0, bVar.toString())) : new G0(q0C, u(qVarP));
    }

    private final y0 x(p248pd.q qVar) {
        InterfaceC1169h interfaceC1169hInvoke;
        Object next;
        if (qVar.n0()) {
            interfaceC1169hInvoke = this.f4003e.invoke(Integer.valueOf(qVar.Y()));
            if (interfaceC1169hInvoke == null) {
                interfaceC1169hInvoke = y(this, qVar, qVar.Y());
            }
        } else if (qVar.w0()) {
            interfaceC1169hInvoke = n(qVar.j0());
            if (interfaceC1169hInvoke == null) {
                return Od.l.f6824a.e(Od.k.f6797g0, String.valueOf(qVar.j0()), this.f4002d);
            }
        } else if (qVar.x0()) {
            String string = this.f3999a.g().getString(qVar.k0());
            Iterator<T> it = m().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.l.c(((n0) next).getName().d(), string));
            interfaceC1169hInvoke = (n0) next;
            if (interfaceC1169hInvoke == null) {
                return Od.l.f6824a.e(Od.k.f6798h0, string, this.f3999a.e().toString());
            }
        } else {
            if (!qVar.v0()) {
                return Od.l.f6824a.e(Od.k.f6801k0, new String[0]);
            }
            interfaceC1169hInvoke = this.f4004f.invoke(Integer.valueOf(qVar.i0()));
            if (interfaceC1169hInvoke == null) {
                interfaceC1169hInvoke = y(this, qVar, qVar.i0());
            }
        }
        y0 y0VarL = interfaceC1169hInvoke.l();
        kotlin.jvm.internal.l.f(y0VarL, "getTypeConstructor(...)");
        return y0VarL;
    }

    private static final InterfaceC1166e y(X x10, p248pd.q qVar, int i10) {
        p323ud.b bVarA = L.a(x10.f3999a.g(), i10);
        List<Integer> listJ = Yd.l.J(Yd.l.A(Yd.l.i(qVar, new V(x10)), W.f3998q));
        int iN = Yd.l.n(Yd.l.i(bVarA, new kotlin.jvm.internal.w() { // from class: Id.X.a
            @Override // Mc.n
            public Object get(Object obj) {
                return ((p323ud.b) obj).e();
            }

            @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
            public String getName() {
                return "outerClassId";
            }

            @Override // kotlin.jvm.internal.AbstractC2919c
            public Mc.f getOwner() {
                return kotlin.jvm.internal.D.b(p323ud.b.class);
            }

            @Override // kotlin.jvm.internal.AbstractC2919c
            public String getSignature() {
                return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
            }
        }));
        while (listJ.size() < iN) {
            listJ.add(0);
        }
        return x10.f3999a.c().r().d(bVarA, listJ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p248pd.q z(X x10, p248pd.q it) {
        kotlin.jvm.internal.l.g(it, "it");
        return p278rd.f.j(it, x10.f3999a.j());
    }

    public final List<n0> m() {
        return C3181o.P0(this.f4005g.values());
    }

    public final AbstractC0880f0 o(p248pd.q proto, boolean z10) {
        AbstractC0880f0 abstractC0880f0K;
        AbstractC0880f0 abstractC0880f0J;
        kotlin.jvm.internal.l.g(proto, "proto");
        AbstractC0880f0 abstractC0880f0H = proto.n0() ? h(proto.Y()) : proto.v0() ? h(proto.i0()) : null;
        if (abstractC0880f0H != null) {
            return abstractC0880f0H;
        }
        y0 y0VarX = x(proto);
        if (Od.l.m(y0VarX.t())) {
            return Od.l.f6824a.c(Od.k.f6763N0, y0VarX, y0VarX.toString());
        }
        C0801a c0801a = new C0801a(this.f3999a.h(), new U(this, proto));
        u0 u0VarS = s(this.f3999a.c().v(), c0801a, y0VarX, this.f3999a.e());
        List<pd.q.b> listP = p(proto, this);
        ArrayList arrayList = new ArrayList(C3181o.w(listP, 10));
        int i10 = 0;
        for (Object obj : listP) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C3181o.v();
            }
            List<n0> parameters = y0VarX.getParameters();
            kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
            arrayList.add(w((n0) C3181o.j0(parameters, i10), (pd.q.b) obj));
            i10 = i11;
        }
        List<? extends E0> listP0 = C3181o.P0(arrayList);
        InterfaceC1169h interfaceC1169hT = y0VarX.t();
        if (z10 && (interfaceC1169hT instanceof m0)) {
            AbstractC0880f0 abstractC0880f0C = Md.X.c((m0) interfaceC1169hT, listP0);
            abstractC0880f0K = abstractC0880f0C.R0(Md.Y.b(abstractC0880f0C) || proto.f0()).T0(s(this.f3999a.c().v(), Wc.h.f10353d.a(C3181o.x0(c0801a, abstractC0880f0C.getAnnotations())), y0VarX, this.f3999a.e()));
        } else if (p278rd.b.f45826a.d(proto.b0()).booleanValue()) {
            abstractC0880f0K = k(u0VarS, y0VarX, listP0, proto.f0());
        } else {
            abstractC0880f0K = Md.X.k(u0VarS, y0VarX, listP0, proto.f0(), null, 16, null);
            if (p278rd.b.f45827b.d(proto.b0()).booleanValue()) {
                C0911z c0911zC = C0911z.a.c(C0911z.f6218w, abstractC0880f0K, true, false, 4, null);
                if (c0911zC == null) {
                    throw new IllegalStateException(("null DefinitelyNotNullType for '" + abstractC0880f0K + '\'').toString());
                }
                abstractC0880f0K = c0911zC;
            }
        }
        p248pd.q qVarA = p278rd.f.a(proto, this.f3999a.j());
        return (qVarA == null || (abstractC0880f0J = C0888j0.j(abstractC0880f0K, o(qVarA, false))) == null) ? abstractC0880f0K : abstractC0880f0J;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f4001c);
        if (this.f4000b == null) {
            str = "";
        } else {
            str = ". Child of " + this.f4000b.f4001c;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public final Md.U u(p248pd.q proto) {
        kotlin.jvm.internal.l.g(proto, "proto");
        if (!proto.p0()) {
            return o(proto, true);
        }
        String string = this.f3999a.g().getString(proto.c0());
        AbstractC0880f0 abstractC0880f0Q = q(this, proto, false, 2, null);
        p248pd.q qVarF = p278rd.f.f(proto, this.f3999a.j());
        kotlin.jvm.internal.l.d(qVarF);
        return this.f3999a.c().m().a(proto, string, abstractC0880f0Q, q(this, qVarF, false, 2, null));
    }
}
