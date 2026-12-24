package p203md;

import Bd.d;
import Cd.e;
import Md.InterfaceC0878e0;
import Md.M0;
import Md.P0;
import Md.U;
import Uc.c;
import Vc.C1179s;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.a0;
import Vc.d0;
import Vc.n0;
import Vc.u0;
import Wc.a;
import Wc.h;
import Yc.K;
import Yc.L;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p081ed.C2150n;
import p081ed.EnumC2139c;
import p081ed.V;
import p128hd.k;
import p143id.C2820d;
import p143id.C2826j;
import p143id.C2830n;
import p188ld.InterfaceC2969a;
import p218nd.B;
import p218nd.C;
import p218nd.F;
import p262qc.n;
import p262qc.t;
import p277rc.C3181o;
import p323ud.f;

/* JADX INFO: compiled from: signatureEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2992g f40345a;

    public e0(C2992g typeEnhancement) {
        l.g(typeEnhancement, "typeEnhancement");
        this.f40345a = typeEnhancement;
    }

    private final boolean f(U u10) {
        return M0.c(u10, d0.f40343q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean g(P0 p10) {
        InterfaceC1169h interfaceC1169hT = p10.N0().t();
        if (interfaceC1169hT == null) {
            return Boolean.FALSE;
        }
        f name = interfaceC1169hT.getName();
        c cVar = c.f9571a;
        return Boolean.valueOf(l.c(name, cVar.h().g()) && l.c(e.k(interfaceC1169hT), cVar.h()));
    }

    private final U h(InterfaceC1163b interfaceC1163b, a aVar, boolean z10, k kVar, EnumC2139c enumC2139c, j0 j0Var, boolean z11, Function1<? super InterfaceC1163b, ? extends U> function1) {
        g0 g0Var = new g0(aVar, z10, kVar, enumC2139c, false, 16, null);
        U uInvoke = function1.invoke(interfaceC1163b);
        Collection<? extends InterfaceC1163b> collectionE = interfaceC1163b.e();
        l.f(collectionE, "getOverriddenDescriptors(...)");
        ArrayList arrayList = new ArrayList(C3181o.w(collectionE, 10));
        for (InterfaceC1163b interfaceC1163b2 : collectionE) {
            l.d(interfaceC1163b2);
            arrayList.add(function1.invoke(interfaceC1163b2));
        }
        return i(g0Var, uInvoke, arrayList, j0Var, z11);
    }

    private final U i(g0 g0Var, U u10, List<? extends U> list, j0 j0Var, boolean z10) {
        return this.f40345a.a(u10, g0Var.d(u10, list, j0Var, z10), g0Var.z());
    }

    static /* synthetic */ U j(e0 e0Var, InterfaceC1163b interfaceC1163b, a aVar, boolean z10, k kVar, EnumC2139c enumC2139c, j0 j0Var, boolean z11, Function1 function1, int i10, Object obj) {
        return e0Var.h(interfaceC1163b, aVar, z10, kVar, enumC2139c, j0Var, (i10 & 32) != 0 ? false : z11, function1);
    }

    static /* synthetic */ U k(e0 e0Var, g0 g0Var, U u10, List list, j0 j0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j0Var = null;
        }
        j0 j0Var2 = j0Var;
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return e0Var.i(g0Var, u10, list, j0Var2, z10);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0206  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d3  */
    private final <D extends InterfaceC1163b> D l(D d10, k kVar) {
        D d11;
        U type;
        Y y10;
        boolean z10;
        boolean z11;
        U type2;
        List<j0> listB;
        String strA;
        K k10;
        L lR0;
        if (!(d10 instanceof p113gd.a)) {
            return d10;
        }
        boolean z12 = true;
        if (d10.i() == InterfaceC1163b.a.FAKE_OVERRIDE && d10.K0().e().size() == 1) {
            return d10;
        }
        k kVarK = p128hd.c.k(kVar, u(d10, kVar));
        if (!(d10 instanceof p113gd.f) || (lR0 = (k10 = (K) d10).f()) == null || lR0.R()) {
            d11 = d10;
        } else {
            L lR1 = k10.f();
            l.d(lR1);
            d11 = lR1;
        }
        j0 j0Var = null;
        if (d10.j0() != null) {
            InterfaceC1186z interfaceC1186z = d11 instanceof InterfaceC1186z ? (InterfaceC1186z) d11 : null;
            type = t(d10, interfaceC1186z != null ? (u0) interfaceC1186z.H0(p113gd.e.f35338Z) : null, kVarK, null, false, Z.f40330q);
        } else {
            type = null;
        }
        p113gd.e eVar = d10 instanceof p113gd.e ? (p113gd.e) d10 : null;
        if (eVar != null) {
            F f10 = F.f40920a;
            InterfaceC1174m interfaceC1174mB = eVar.b();
            l.e(interfaceC1174mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            String strA2 = B.a(f10, (InterfaceC1166e) interfaceC1174mB, C.c(eVar, false, false, 3, null));
            if (strA2 != null) {
                Y yD = X.u0().get(strA2);
                if (yD == null) {
                    yD = null;
                } else {
                    if (yD.a() != null && ((strA = yD.a()) == null || !Zd.l.H(strA, "2.", false, 2, null))) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (yD.a() != null) {
                        yD = yD.d();
                    }
                }
                y10 = yD;
            } else {
                y10 = null;
            }
        } else {
            y10 = null;
        }
        if (y10 != null) {
            y10.b().size();
            ((p113gd.e) d10).h().size();
        }
        boolean z13 = (V.c(kVar.a().i()) || kVarK.a().q().b()) && V.b(d10);
        List<u0> listH = d11.h();
        String str = "getValueParameters(...)";
        l.f(listH, "getValueParameters(...)");
        char c10 = '\n';
        ArrayList arrayList = new ArrayList(C3181o.w(listH, 10));
        for (u0 u0Var : listH) {
            j0 j0Var2 = (y10 == null || (listB = y10.b()) == null) ? j0Var : (j0) C3181o.j0(listB, u0Var.getIndex());
            ArrayList arrayList2 = arrayList;
            arrayList2.add(t(d10, u0Var, kVarK, j0Var2, z13, new a0(u0Var)));
            arrayList = arrayList2;
            str = str;
            c10 = '\n';
            j0Var = null;
        }
        ArrayList arrayList3 = arrayList;
        String str2 = str;
        a0 a0Var = d10 instanceof a0 ? (a0) d10 : null;
        U uJ = j(this, d10, d11, true, kVarK, (a0Var == null || !C2820d.a(a0Var)) ? EnumC2139c.METHOD_RETURN_TYPE : EnumC2139c.FIELD, y10 != null ? y10.c() : null, false, b0.f40336q, 32, null);
        U returnType = d10.getReturnType();
        l.d(returnType);
        if (f(returnType)) {
            z10 = true;
        } else {
            d0 d0VarJ0 = d10.j0();
            if ((d0VarJ0 == null || (type2 = d0VarJ0.getType()) == null) ? false : f(type2)) {
                z10 = true;
            } else {
                List<u0> listH2 = d10.h();
                l.f(listH2, str2);
                if (listH2 != null && listH2.isEmpty()) {
                    z11 = false;
                    break;
                }
                Iterator<T> it = listH2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z11 = false;
                        break;
                    }
                    U type3 = ((u0) it.next()).getType();
                    l.f(type3, "getType(...)");
                    if (f(type3)) {
                        z11 = true;
                        break;
                    }
                }
                if (z11) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
        }
        n<InterfaceC1162a.InterfaceC0146a<?>, ?> nVarA = z10 ? t.a(d.a(), new C2150n(d10)) : null;
        if (type == null && uJ == null) {
            if (arrayList3.isEmpty()) {
                z12 = false;
                break;
            }
            Iterator it2 = arrayList3.iterator();
            do {
                if (!it2.hasNext()) {
                    z12 = false;
                    break;
                }
            } while (!(((U) it2.next()) != null));
            if (!z12 && nVarA == null) {
                return d10;
            }
        }
        p113gd.a aVar = (p113gd.a) d10;
        if (type == null) {
            d0 d0VarJ1 = d10.j0();
            type = d0VarJ1 != null ? d0VarJ1.getType() : null;
        }
        ArrayList arrayList4 = new ArrayList(C3181o.w(arrayList3, 10));
        int i10 = 0;
        for (Object obj : arrayList3) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C3181o.v();
            }
            U type4 = (U) obj;
            if (type4 == null) {
                type4 = d10.h().get(i10).getType();
                l.f(type4, "getType(...)");
            }
            arrayList4.add(type4);
            i10 = i11;
        }
        if (uJ == null) {
            uJ = d10.getReturnType();
            l.d(uJ);
        }
        p113gd.a aVarV0 = aVar.v0(type, arrayList4, uJ, nVarA);
        l.e(aVarV0, "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature");
        return aVarV0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U m(InterfaceC1163b it) {
        l.g(it, "it");
        U returnType = it.getReturnType();
        l.d(returnType);
        return returnType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U n(InterfaceC1163b it) {
        l.g(it, "it");
        d0 d0VarJ0 = it.j0();
        l.d(d0VarJ0);
        U type = d0VarJ0.getType();
        l.f(type, "getType(...)");
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U o(u0 u0Var, InterfaceC1163b it) {
        l.g(it, "it");
        U type = it.h().get(u0Var.getIndex()).getType();
        l.f(type, "getType(...)");
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(P0 it) {
        l.g(it, "it");
        return it instanceof InterfaceC0878e0;
    }

    private final U t(InterfaceC1163b interfaceC1163b, u0 u0Var, k kVar, j0 j0Var, boolean z10, Function1<? super InterfaceC1163b, ? extends U> function1) {
        k kVarK;
        return h(interfaceC1163b, u0Var, false, (u0Var == null || (kVarK = p128hd.c.k(kVar, u0Var.getAnnotations())) == null) ? kVar : kVarK, EnumC2139c.VALUE_PARAMETER, j0Var, z10, function1);
    }

    private final <D extends InterfaceC1163b> h u(D d10, k kVar) {
        InterfaceC1169h interfaceC1169hA = C1179s.a(d10);
        if (interfaceC1169hA == null) {
            return d10.getAnnotations();
        }
        C2830n c2830n = interfaceC1169hA instanceof C2830n ? (C2830n) interfaceC1169hA : null;
        List<InterfaceC2969a> listT0 = c2830n != null ? c2830n.T0() : null;
        if (listT0 == null || listT0.isEmpty()) {
            return d10.getAnnotations();
        }
        ArrayList arrayList = new ArrayList(C3181o.w(listT0, 10));
        Iterator<T> it = listT0.iterator();
        while (it.hasNext()) {
            arrayList.add(new C2826j(kVar, (InterfaceC2969a) it.next(), true));
        }
        return h.f10353d.a(C3181o.x0(d10.getAnnotations(), arrayList));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <D extends InterfaceC1163b> Collection<D> p(k c10, Collection<? extends D> platformSignatures) {
        l.g(c10, "c");
        l.g(platformSignatures, "platformSignatures");
        ArrayList arrayList = new ArrayList(C3181o.w(platformSignatures, 10));
        Iterator<T> it = platformSignatures.iterator();
        while (it.hasNext()) {
            arrayList.add(l((InterfaceC1163b) it.next(), c10));
        }
        return arrayList;
    }

    public final U q(U type, k context) {
        l.g(type, "type");
        l.g(context, "context");
        U uK = k(this, new g0(null, false, context, EnumC2139c.TYPE_USE, true), type, C3181o.l(), null, false, 12, null);
        return uK == null ? type : uK;
    }

    public final List<U> r(n0 typeParameter, List<? extends U> bounds, k context) {
        l.g(typeParameter, "typeParameter");
        l.g(bounds, "bounds");
        l.g(context, "context");
        ArrayList arrayList = new ArrayList(C3181o.w(bounds, 10));
        for (U u10 : bounds) {
            if (!Rd.d.e(u10, c0.f40339q)) {
                U uK = k(this, new g0(typeParameter, false, context, EnumC2139c.TYPE_PARAMETER_BOUNDS, false, 16, null), u10, C3181o.l(), null, false, 12, null);
                if (uK != null) {
                    u10 = uK;
                }
            }
            arrayList.add(u10);
        }
        return arrayList;
    }
}
