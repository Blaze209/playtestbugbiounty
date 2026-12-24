package Id;

import Kd.C0801a;
import Kd.C0803c;
import Kd.C0813m;
import Vc.AbstractC1181u;
import Vc.EnumC1167f;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;
import Vc.a0;
import Vc.d0;
import Vc.h0;
import Vc.i0;
import Vc.m0;
import Vc.n0;
import Vc.u0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p277rc.C3181o;

/* JADX INFO: compiled from: MemberDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0764p f3963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0755g f3964b;

    public K(C0764p c10) {
        kotlin.jvm.internal.l.g(c10, "c");
        this.f3963a = c10;
        this.f3964b = new C0755g(c10.c().q(), c10.c().r());
    }

    private final d0 A(p248pd.q qVar, C0764p c0764p, InterfaceC1162a interfaceC1162a, int i10) {
        return p383yd.h.b(interfaceC1162a, c0764p.i().u(qVar), null, Wc.h.f10353d.b(), i10);
    }

    private final List<u0> B(List<p248pd.u> list, p353wd.q qVar, EnumC0752d enumC0752d) {
        InterfaceC1174m interfaceC1174mE = this.f3963a.e();
        kotlin.jvm.internal.l.e(interfaceC1174mE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        InterfaceC1162a interfaceC1162a = (InterfaceC1162a) interfaceC1174mE;
        InterfaceC1174m interfaceC1174mB = interfaceC1162a.b();
        kotlin.jvm.internal.l.f(interfaceC1174mB, "getContainingDeclaration(...)");
        N nI = i(interfaceC1174mB);
        ArrayList arrayList = new ArrayList(C3181o.w(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C3181o.v();
            }
            p248pd.u uVar = (p248pd.u) obj;
            int iM = uVar.S() ? uVar.M() : 0;
            Wc.h hVarB = (nI == null || !p278rd.b.f45828c.d(iM).booleanValue()) ? Wc.h.f10353d.b() : new Kd.T(this.f3963a.h(), new H(this, nI, qVar, enumC0752d, i10, uVar));
            p323ud.f fVarB = L.b(this.f3963a.g(), uVar.N());
            Md.U u10 = this.f3963a.i().u(p278rd.f.q(uVar, this.f3963a.j()));
            Boolean boolD = p278rd.b.f45817H.d(iM);
            kotlin.jvm.internal.l.f(boolD, "get(...)");
            boolean zBooleanValue = boolD.booleanValue();
            Boolean boolD2 = p278rd.b.f45818I.d(iM);
            kotlin.jvm.internal.l.f(boolD2, "get(...)");
            boolean zBooleanValue2 = boolD2.booleanValue();
            Boolean boolD3 = p278rd.b.f45819J.d(iM);
            kotlin.jvm.internal.l.f(boolD3, "get(...)");
            boolean zBooleanValue3 = boolD3.booleanValue();
            p248pd.q qVarT = p278rd.f.t(uVar, this.f3963a.j());
            Md.U u11 = qVarT != null ? this.f3963a.i().u(qVarT) : null;
            i0 NO_SOURCE = i0.f10124a;
            kotlin.jvm.internal.l.f(NO_SOURCE, "NO_SOURCE");
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new Yc.V(interfaceC1162a, null, i10, hVarB, fVarB, u10, zBooleanValue, zBooleanValue2, zBooleanValue3, u11, NO_SOURCE));
            arrayList = arrayList2;
            i10 = i11;
        }
        return C3181o.P0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List C(K k10, N n10, p353wd.q qVar, EnumC0752d enumC0752d, int i10, p248pd.u uVar) {
        return C3181o.P0(k10.f3963a.c().d().f(n10, qVar, enumC0752d, i10, uVar));
    }

    private final N i(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m instanceof Vc.O) {
            return new N.b(((Vc.O) interfaceC1174m).d(), this.f3963a.g(), this.f3963a.j(), this.f3963a.d());
        }
        if (interfaceC1174m instanceof C0813m) {
            return ((C0813m) interfaceC1174m).i1();
        }
        return null;
    }

    private final Wc.h j(p353wd.q qVar, int i10, EnumC0752d enumC0752d) {
        return !p278rd.b.f45828c.d(i10).booleanValue() ? Wc.h.f10353d.b() : new Kd.T(this.f3963a.h(), new E(this, qVar, enumC0752d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List k(K k10, p353wd.q qVar, EnumC0752d enumC0752d) {
        N nI = k10.i(k10.f3963a.e());
        List listP0 = nI != null ? C3181o.P0(k10.f3963a.c().d().e(nI, qVar, enumC0752d)) : null;
        return listP0 == null ? C3181o.l() : listP0;
    }

    private final d0 l() {
        InterfaceC1174m interfaceC1174mE = this.f3963a.e();
        InterfaceC1166e interfaceC1166e = interfaceC1174mE instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1174mE : null;
        if (interfaceC1166e != null) {
            return interfaceC1166e.J0();
        }
        return null;
    }

    private final Wc.h m(p248pd.n nVar, boolean z10) {
        return !p278rd.b.f45828c.d(nVar.c0()).booleanValue() ? Wc.h.f10353d.b() : new Kd.T(this.f3963a.h(), new F(this, z10, nVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List n(K k10, boolean z10, p248pd.n nVar) {
        List listP0;
        N nI = k10.i(k10.f3963a.e());
        if (nI != null) {
            listP0 = z10 ? C3181o.P0(k10.f3963a.c().d().c(nI, nVar)) : C3181o.P0(k10.f3963a.c().d().b(nI, nVar));
        } else {
            listP0 = null;
        }
        return listP0 == null ? C3181o.l() : listP0;
    }

    private final Wc.h o(p353wd.q qVar, EnumC0752d enumC0752d) {
        return new C0801a(this.f3963a.h(), new G(this, qVar, enumC0752d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p(K k10, p353wd.q qVar, EnumC0752d enumC0752d) {
        N nI = k10.i(k10.f3963a.e());
        List<Wc.c> listH = nI != null ? k10.f3963a.c().d().h(nI, qVar, enumC0752d) : null;
        return listH == null ? C3181o.l() : listH;
    }

    private final void q(Kd.O o10, d0 d0Var, d0 d0Var2, List<? extends d0> list, List<? extends n0> list2, List<? extends u0> list3, Md.U u10, Vc.F f10, AbstractC1181u abstractC1181u, Map<? extends InterfaceC1162a.InterfaceC0146a<?>, ?> map) {
        o10.o1(d0Var, d0Var2, list, list2, list3, u10, f10, abstractC1181u, map);
    }

    private final int t(int i10) {
        return (i10 & 63) + ((i10 >> 8) << 6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ld.j v(K k10, p248pd.n nVar, Kd.N n10) {
        return k10.f3963a.h().d(new I(k10, nVar, n10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ad.g w(K k10, p248pd.n nVar, Kd.N n10) {
        N nI = k10.i(k10.f3963a.e());
        kotlin.jvm.internal.l.d(nI);
        InterfaceC0753e<Wc.c, Ad.g<?>> interfaceC0753eD = k10.f3963a.c().d();
        Md.U returnType = n10.getReturnType();
        kotlin.jvm.internal.l.f(returnType, "getReturnType(...)");
        return interfaceC0753eD.j(nI, nVar, returnType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ld.j x(K k10, p248pd.n nVar, Kd.N n10) {
        return k10.f3963a.h().d(new J(k10, nVar, n10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ad.g y(K k10, p248pd.n nVar, Kd.N n10) {
        N nI = k10.i(k10.f3963a.e());
        kotlin.jvm.internal.l.d(nI);
        InterfaceC0753e<Wc.c, Ad.g<?>> interfaceC0753eD = k10.f3963a.c().d();
        Md.U returnType = n10.getReturnType();
        kotlin.jvm.internal.l.f(returnType, "getReturnType(...)");
        return interfaceC0753eD.d(nI, nVar, returnType);
    }

    public final InterfaceC1165d r(p248pd.d proto, boolean z10) {
        kotlin.jvm.internal.l.g(proto, "proto");
        InterfaceC1174m interfaceC1174mE = this.f3963a.e();
        kotlin.jvm.internal.l.e(interfaceC1174mE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        InterfaceC1166e interfaceC1166e = (InterfaceC1166e) interfaceC1174mE;
        int iL = proto.L();
        EnumC0752d enumC0752d = EnumC0752d.FUNCTION;
        C0803c c0803c = new C0803c(interfaceC1166e, null, j(proto, iL, enumC0752d), z10, InterfaceC1163b.a.DECLARATION, proto, this.f3963a.g(), this.f3963a.j(), this.f3963a.k(), this.f3963a.d(), null, 1024, null);
        K kF = C0764p.b(this.f3963a, c0803c, C3181o.l(), null, null, null, null, 60, null).f();
        List<p248pd.u> listO = proto.O();
        kotlin.jvm.internal.l.f(listO, "getValueParameterList(...)");
        c0803c.q1(kF.B(listO, proto, enumC0752d), P.a(O.f3979a, p278rd.b.f45829d.d(proto.L())));
        c0803c.g1(interfaceC1166e.t());
        c0803c.W0(interfaceC1166e.J());
        c0803c.Y0(!p278rd.b.f45840o.d(proto.L()).booleanValue());
        return c0803c;
    }

    public final h0 s(p248pd.i proto) {
        Md.U u10;
        kotlin.jvm.internal.l.g(proto, "proto");
        int iE0 = proto.u0() ? proto.e0() : t(proto.g0());
        EnumC0752d enumC0752d = EnumC0752d.FUNCTION;
        Wc.h hVarJ = j(proto, iE0, enumC0752d);
        Wc.h hVarO = p278rd.f.g(proto) ? o(proto, enumC0752d) : Wc.h.f10353d.b();
        Kd.O o10 = new Kd.O(this.f3963a.e(), null, hVarJ, L.b(this.f3963a.g(), proto.f0()), P.b(O.f3979a, p278rd.b.f45841p.d(iE0)), proto, this.f3963a.g(), this.f3963a.j(), kotlin.jvm.internal.l.c(Cd.e.o(this.f3963a.e()).c(L.b(this.f3963a.g(), proto.f0())), Q.f3991a) ? p278rd.h.f45859b.b() : this.f3963a.k(), this.f3963a.d(), null, 1024, null);
        C0764p c0764p = this.f3963a;
        List<p248pd.s> listN0 = proto.n0();
        kotlin.jvm.internal.l.f(listN0, "getTypeParameterList(...)");
        C0764p c0764pB = C0764p.b(c0764p, o10, listN0, null, null, null, null, 60, null);
        p248pd.q qVarK = p278rd.f.k(proto, this.f3963a.j());
        d0 d0VarI = (qVarK == null || (u10 = c0764pB.i().u(qVarK)) == null) ? null : p383yd.h.i(o10, u10, hVarO);
        d0 d0VarL = l();
        List<p248pd.q> listC = p278rd.f.c(proto, this.f3963a.j());
        List<? extends d0> arrayList = new ArrayList<>();
        int i10 = 0;
        for (Object obj : listC) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C3181o.v();
            }
            d0 d0VarA = A((p248pd.q) obj, c0764pB, o10, i10);
            if (d0VarA != null) {
                arrayList.add(d0VarA);
            }
            i10 = i11;
        }
        List<n0> listM = c0764pB.i().m();
        K kF = c0764pB.f();
        List<p248pd.u> listR0 = proto.r0();
        kotlin.jvm.internal.l.f(listR0, "getValueParameterList(...)");
        List<u0> listB = kF.B(listR0, proto, EnumC0752d.FUNCTION);
        Md.U u11 = c0764pB.i().u(p278rd.f.m(proto, this.f3963a.j()));
        O o11 = O.f3979a;
        q(o10, d0VarI, d0VarL, arrayList, listM, listB, u11, o11.b(p278rd.b.f45830e.d(iE0)), P.a(o11, p278rd.b.f45829d.d(iE0)), p277rc.I.h());
        o10.f1(p278rd.b.f45842q.d(iE0).booleanValue());
        o10.c1(p278rd.b.f45843r.d(iE0).booleanValue());
        o10.X0(p278rd.b.f45846u.d(iE0).booleanValue());
        o10.e1(p278rd.b.f45844s.d(iE0).booleanValue());
        o10.i1(p278rd.b.f45845t.d(iE0).booleanValue());
        o10.h1(p278rd.b.f45847v.d(iE0).booleanValue());
        o10.W0(p278rd.b.f45848w.d(iE0).booleanValue());
        o10.Y0(!p278rd.b.f45849x.d(iE0).booleanValue());
        p262qc.n<InterfaceC1162a.InterfaceC0146a<?>, Object> nVarA = this.f3963a.c().h().a(proto, o10, this.f3963a.j(), c0764pB.i());
        if (nVarA != null) {
            o10.U0(nVarA.c(), nVarA.d());
        }
        return o10;
    }

    public final a0 u(p248pd.n proto) {
        p248pd.n nVar;
        Wc.h hVarB;
        Kd.N n10;
        d0 d0VarI;
        rd.b.d<p248pd.k> dVar;
        rd.b.d<p248pd.x> dVar2;
        Kd.N n11;
        Yc.L l10;
        Yc.M mE;
        Yc.L l11;
        Md.U u10;
        kotlin.jvm.internal.l.g(proto, "proto");
        int iC0 = proto.q0() ? proto.c0() : t(proto.f0());
        InterfaceC1174m interfaceC1174mE = this.f3963a.e();
        Wc.h hVarJ = j(proto, iC0, EnumC0752d.PROPERTY);
        O o10 = O.f3979a;
        Vc.F fB = o10.b(p278rd.b.f45830e.d(iC0));
        AbstractC1181u abstractC1181uA = P.a(o10, p278rd.b.f45829d.d(iC0));
        Boolean boolD = p278rd.b.f45850y.d(iC0);
        kotlin.jvm.internal.l.f(boolD, "get(...)");
        boolean zBooleanValue = boolD.booleanValue();
        p323ud.f fVarB = L.b(this.f3963a.g(), proto.e0());
        InterfaceC1163b.a aVarB = P.b(o10, p278rd.b.f45841p.d(iC0));
        Boolean boolD2 = p278rd.b.f45812C.d(iC0);
        kotlin.jvm.internal.l.f(boolD2, "get(...)");
        boolean zBooleanValue2 = boolD2.booleanValue();
        Boolean boolD3 = p278rd.b.f45811B.d(iC0);
        kotlin.jvm.internal.l.f(boolD3, "get(...)");
        boolean zBooleanValue3 = boolD3.booleanValue();
        Boolean boolD4 = p278rd.b.f45814E.d(iC0);
        kotlin.jvm.internal.l.f(boolD4, "get(...)");
        boolean zBooleanValue4 = boolD4.booleanValue();
        Boolean boolD5 = p278rd.b.f45815F.d(iC0);
        kotlin.jvm.internal.l.f(boolD5, "get(...)");
        boolean zBooleanValue5 = boolD5.booleanValue();
        Boolean boolD6 = p278rd.b.f45816G.d(iC0);
        kotlin.jvm.internal.l.f(boolD6, "get(...)");
        Kd.N n12 = new Kd.N(interfaceC1174mE, null, hVarJ, fB, abstractC1181uA, zBooleanValue, fVarB, aVarB, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, boolD6.booleanValue(), proto, this.f3963a.g(), this.f3963a.j(), this.f3963a.k(), this.f3963a.d());
        C0764p c0764p = this.f3963a;
        List<p248pd.s> listO0 = proto.o0();
        kotlin.jvm.internal.l.f(listO0, "getTypeParameterList(...)");
        C0764p c0764pB = C0764p.b(c0764p, n12, listO0, null, null, null, null, 60, null);
        Boolean boolD7 = p278rd.b.f45851z.d(iC0);
        kotlin.jvm.internal.l.f(boolD7, "get(...)");
        boolean zBooleanValue6 = boolD7.booleanValue();
        if (zBooleanValue6 && p278rd.f.h(proto)) {
            nVar = proto;
            hVarB = o(nVar, EnumC0752d.PROPERTY_GETTER);
        } else {
            nVar = proto;
            hVarB = Wc.h.f10353d.b();
        }
        Md.U u11 = c0764pB.i().u(p278rd.f.n(nVar, this.f3963a.j()));
        List<n0> listM = c0764pB.i().m();
        d0 d0VarL = l();
        p248pd.q qVarL = p278rd.f.l(nVar, this.f3963a.j());
        if (qVarL == null || (u10 = c0764pB.i().u(qVarL)) == null) {
            n10 = n12;
            d0VarI = null;
        } else {
            n10 = n12;
            d0VarI = p383yd.h.i(n10, u10, hVarB);
        }
        List<p248pd.q> listD = p278rd.f.d(nVar, this.f3963a.j());
        ArrayList arrayList = new ArrayList(C3181o.w(listD, 10));
        int i10 = 0;
        for (Object obj : listD) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C3181o.v();
            }
            arrayList.add(A((p248pd.q) obj, c0764pB, n10, i10));
            i10 = i11;
        }
        n10.b1(u11, listM, d0VarL, d0VarI, arrayList);
        Boolean boolD8 = p278rd.b.f45828c.d(iC0);
        kotlin.jvm.internal.l.f(boolD8, "get(...)");
        boolean zBooleanValue7 = boolD8.booleanValue();
        rd.b.d<p248pd.x> dVar3 = p278rd.b.f45829d;
        p248pd.x xVarD = dVar3.d(iC0);
        rd.b.d<p248pd.k> dVar4 = p278rd.b.f45830e;
        int iB = p278rd.b.b(zBooleanValue7, xVarD, dVar4.d(iC0), false, false, false);
        if (zBooleanValue6) {
            int iD0 = proto.r0() ? proto.d0() : iB;
            Boolean boolD9 = p278rd.b.f45820K.d(iD0);
            kotlin.jvm.internal.l.f(boolD9, "get(...)");
            boolean zBooleanValue8 = boolD9.booleanValue();
            Boolean boolD10 = p278rd.b.f45821L.d(iD0);
            kotlin.jvm.internal.l.f(boolD10, "get(...)");
            boolean zBooleanValue9 = boolD10.booleanValue();
            Boolean boolD11 = p278rd.b.f45822M.d(iD0);
            kotlin.jvm.internal.l.f(boolD11, "get(...)");
            boolean zBooleanValue10 = boolD11.booleanValue();
            Wc.h hVarJ2 = j(nVar, iD0, EnumC0752d.PROPERTY_GETTER);
            if (zBooleanValue8) {
                O o11 = O.f3979a;
                dVar = dVar4;
                n11 = n10;
                dVar2 = dVar3;
                l11 = new Yc.L(n10, hVarJ2, o11.b(dVar4.d(iD0)), P.a(o11, dVar3.d(iD0)), !zBooleanValue8, zBooleanValue9, zBooleanValue10, n10.i(), null, i0.f10124a);
            } else {
                dVar = dVar4;
                dVar2 = dVar3;
                n11 = n10;
                Yc.L lD = p383yd.h.d(n11, hVarJ2);
                kotlin.jvm.internal.l.d(lD);
                l11 = lD;
            }
            l11.Q0(n11.getReturnType());
            l10 = l11;
        } else {
            c0764pB = c0764pB;
            dVar = dVar4;
            dVar2 = dVar3;
            n11 = n10;
            nVar = nVar;
            l10 = null;
        }
        if (p278rd.b.f45810A.d(iC0).booleanValue()) {
            if (proto.y0()) {
                iB = proto.k0();
            }
            int i12 = iB;
            Boolean boolD12 = p278rd.b.f45820K.d(i12);
            kotlin.jvm.internal.l.f(boolD12, "get(...)");
            boolean zBooleanValue11 = boolD12.booleanValue();
            Boolean boolD13 = p278rd.b.f45821L.d(i12);
            kotlin.jvm.internal.l.f(boolD13, "get(...)");
            boolean zBooleanValue12 = boolD13.booleanValue();
            Boolean boolD14 = p278rd.b.f45822M.d(i12);
            kotlin.jvm.internal.l.f(boolD14, "get(...)");
            boolean zBooleanValue13 = boolD14.booleanValue();
            EnumC0752d enumC0752d = EnumC0752d.PROPERTY_SETTER;
            Wc.h hVarJ3 = j(nVar, i12, enumC0752d);
            if (zBooleanValue11) {
                O o12 = O.f3979a;
                Yc.M m10 = new Yc.M(n11, hVarJ3, o12.b(dVar.d(i12)), P.a(o12, dVar2.d(i12)), !zBooleanValue11, zBooleanValue12, zBooleanValue13, n11.i(), null, i0.f10124a);
                m10.R0((u0) C3181o.D0(C0764p.b(c0764pB, m10, C3181o.l(), null, null, null, null, 60, null).f().B(C3181o.e(proto.l0()), nVar, enumC0752d)));
                mE = m10;
            } else {
                mE = p383yd.h.e(n11, hVarJ3, Wc.h.f10353d.b());
                kotlin.jvm.internal.l.d(mE);
            }
        } else {
            mE = null;
        }
        if (p278rd.b.f45813D.d(iC0).booleanValue()) {
            n11.L0(new C(this, nVar, n11));
        }
        InterfaceC1174m interfaceC1174mE2 = this.f3963a.e();
        InterfaceC1166e interfaceC1166e = interfaceC1174mE2 instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1174mE2 : null;
        if ((interfaceC1166e != null ? interfaceC1166e.i() : null) == EnumC1167f.ANNOTATION_CLASS) {
            n11.L0(new D(this, nVar, n11));
        }
        n11.V0(l10, mE, new Yc.r(m(nVar, false), n11), new Yc.r(m(nVar, true), n11));
        return n11;
    }

    public final m0 z(p248pd.r proto) {
        kotlin.jvm.internal.l.g(proto, "proto");
        Wc.h.a aVar = Wc.h.f10353d;
        List<p248pd.b> listS = proto.S();
        kotlin.jvm.internal.l.f(listS, "getAnnotationList(...)");
        ArrayList arrayList = new ArrayList(C3181o.w(listS, 10));
        for (p248pd.b bVar : listS) {
            C0755g c0755g = this.f3964b;
            kotlin.jvm.internal.l.d(bVar);
            arrayList.add(c0755g.a(bVar, this.f3963a.g()));
        }
        Kd.P p10 = new Kd.P(this.f3963a.h(), this.f3963a.e(), aVar.a(arrayList), L.b(this.f3963a.g(), proto.Y()), P.a(O.f3979a, p278rd.b.f45829d.d(proto.X())), proto, this.f3963a.g(), this.f3963a.j(), this.f3963a.k(), this.f3963a.d());
        C0764p c0764p = this.f3963a;
        List<p248pd.s> listB0 = proto.b0();
        kotlin.jvm.internal.l.f(listB0, "getTypeParameterList(...)");
        C0764p c0764pB = C0764p.b(c0764p, p10, listB0, null, null, null, null, 60, null);
        p10.W0(c0764pB.i().m(), c0764pB.i().o(p278rd.f.r(proto, this.f3963a.j()), false), c0764pB.i().o(p278rd.f.e(proto, this.f3963a.j()), false));
        return p10;
    }
}
