package Md;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p277rc.C3181o;

/* JADX INFO: renamed from: Md.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0883h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0883h f6149a = new C0883h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f6150b;

    /* JADX INFO: renamed from: Md.h$a */
    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f6152b;

        static {
            int[] iArr = new int[Qd.t.values().length];
            try {
                iArr[Qd.t.INV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Qd.t.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Qd.t.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f6151a = iArr;
            int[] iArr2 = new int[x0.b.values().length];
            try {
                iArr2[x0.b.CHECK_ONLY_LOWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[x0.b.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[x0.b.SKIP_LOWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f6152b = iArr2;
        }
    }

    private C0883h() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<Qd.j> A(x0 x0Var, List<? extends Qd.j> list) {
        Qd.o oVarJ = x0Var.j();
        if (list.size() < 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Qd.k kVarS0 = oVarJ.s0((Qd.j) obj);
            int iE0 = oVarJ.E0(kVarS0);
            int i10 = 0;
            while (true) {
                if (i10 >= iE0) {
                    arrayList.add(obj);
                    break;
                }
                if (oVarJ.i0(oVarJ.x(oVarJ.b0(kVarS0, i10))) != null) {
                    break;
                }
                i10++;
            }
        }
        return !arrayList.isEmpty() ? arrayList : list;
    }

    private final Boolean c(x0 x0Var, Qd.j jVar, Qd.j jVar2) {
        Qd.o oVarJ = x0Var.j();
        if (!oVarJ.O(jVar) && !oVarJ.O(jVar2)) {
            return null;
        }
        if (f(oVarJ, jVar) && f(oVarJ, jVar2)) {
            return Boolean.TRUE;
        }
        if (oVarJ.O(jVar)) {
            if (g(oVarJ, x0Var, jVar, jVar2, false)) {
                return Boolean.TRUE;
            }
        } else if (oVarJ.O(jVar2) && (e(oVarJ, jVar) || g(oVarJ, x0Var, jVar2, jVar, true))) {
            return Boolean.TRUE;
        }
        return null;
    }

    private static final boolean d(Qd.o oVar, Qd.j jVar) {
        if (!(jVar instanceof Qd.d)) {
            return false;
        }
        Qd.l lVarT = oVar.t(oVar.A((Qd.d) jVar));
        return !oVar.Z(lVarT) && oVar.O(oVar.e0(oVar.x(lVarT)));
    }

    private static final boolean e(Qd.o oVar, Qd.j jVar) {
        Collection<Qd.i> collectionN;
        Qd.m mVarE = oVar.e(jVar);
        if ((mVarE instanceof Qd.h) && ((collectionN = oVar.N(mVarE)) == null || !collectionN.isEmpty())) {
            Iterator<T> it = collectionN.iterator();
            while (it.hasNext()) {
                Qd.j jVarD = oVar.d((Qd.i) it.next());
                if (jVarD != null && oVar.O(jVarD)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static final boolean f(Qd.o oVar, Qd.j jVar) {
        return oVar.O(jVar) || d(oVar, jVar);
    }

    private static final boolean g(Qd.o oVar, x0 x0Var, Qd.j jVar, Qd.j jVar2, boolean z10) {
        Collection<Qd.i> collectionU = oVar.U(jVar);
        if (collectionU != null && collectionU.isEmpty()) {
            return false;
        }
        for (Qd.i iVar : collectionU) {
            if (kotlin.jvm.internal.l.c(oVar.s(iVar), oVar.e(jVar2)) || (z10 && v(f6149a, x0Var, jVar2, iVar, false, 8, null))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x012e  */
    /* JADX WARN: Code duplicated, block: B:88:0x013a  */
    private final Boolean h(x0 x0Var, Qd.j jVar, Qd.j jVar2) {
        Qd.j jVarD0;
        Qd.n nVarO;
        Qd.o oVarJ = x0Var.j();
        boolean z10 = false;
        if (oVarJ.I0(jVar) || oVarJ.I0(jVar2)) {
            if (x0Var.m()) {
                return Boolean.TRUE;
            }
            return (!oVarJ.f0(jVar) || oVarJ.f0(jVar2)) ? Boolean.valueOf(C0875d.f6131a.b(oVarJ, oVarJ.g(jVar, false), oVarJ.g(jVar2, false))) : Boolean.FALSE;
        }
        if (oVarJ.h(jVar) && oVarJ.h(jVar2)) {
            return Boolean.valueOf(f6149a.r(oVarJ, jVar, jVar2) || x0Var.n());
        }
        if (oVarJ.r(jVar) || oVarJ.r(jVar2)) {
            return Boolean.valueOf(x0Var.n());
        }
        Qd.e eVarF0 = oVarJ.F0(jVar2);
        if (eVarF0 == null || (jVarD0 = oVarJ.D0(eVarF0)) == null) {
            jVarD0 = jVar2;
        }
        Qd.d dVarF = oVarJ.f(jVarD0);
        Qd.i iVarY0 = dVarF != null ? oVarJ.y0(dVarF) : null;
        if (dVarF != null && iVarY0 != null) {
            if (oVarJ.f0(jVar2)) {
                iVarY0 = oVarJ.v(iVarY0, true);
            } else if (oVarJ.F(jVar2)) {
                iVarY0 = oVarJ.G0(iVarY0);
            }
            Qd.i iVar = iVarY0;
            int i10 = a.f6152b[x0Var.g(jVar, dVarF).ordinal()];
            if (i10 == 1) {
                return Boolean.valueOf(v(f6149a, x0Var, jVar, iVar, false, 8, null));
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new p262qc.l();
                }
            } else if (v(f6149a, x0Var, jVar, iVar, false, 8, null)) {
                return Boolean.TRUE;
            }
        }
        Qd.m mVarE = oVarJ.e(jVar2);
        if (oVarJ.t0(mVarE)) {
            oVarJ.f0(jVar2);
            Collection<Qd.i> collectionN = oVarJ.N(mVarE);
            if (collectionN == null || !collectionN.isEmpty()) {
                Iterator<T> it = collectionN.iterator();
                while (it.hasNext()) {
                    if (!v(f6149a, x0Var, jVar, (Qd.i) it.next(), false, 8, null)) {
                    }
                }
                z10 = true;
            } else {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
        Qd.m mVarE2 = oVarJ.e(jVar);
        if (jVar instanceof Qd.d) {
            nVarO = f6149a.o(x0Var.j(), jVar2, jVar);
            if (nVarO != null && oVarJ.q(nVarO, oVarJ.e(jVar2))) {
                return Boolean.TRUE;
            }
        } else if (oVarJ.t0(mVarE2)) {
            Collection<Qd.i> collectionN2 = oVarJ.N(mVarE2);
            if (collectionN2 == null || !collectionN2.isEmpty()) {
                Iterator<T> it2 = collectionN2.iterator();
                while (it2.hasNext()) {
                    if (!(((Qd.i) it2.next()) instanceof Qd.d)) {
                    }
                }
                nVarO = f6149a.o(x0Var.j(), jVar2, jVar);
                if (nVarO != null) {
                    return Boolean.TRUE;
                }
            } else {
                nVarO = f6149a.o(x0Var.j(), jVar2, jVar);
                if (nVarO != null) {
                    return Boolean.TRUE;
                }
            }
        }
        return null;
    }

    private final List<Qd.j> i(x0 x0Var, Qd.j jVar, Qd.m mVar) {
        x0.c cVarE;
        Qd.o oVarJ = x0Var.j();
        List<Qd.j> listW = oVarJ.W(jVar, mVar);
        if (listW != null) {
            return listW;
        }
        if (!oVarJ.d0(mVar) && oVarJ.m0(jVar)) {
            return C3181o.l();
        }
        if (oVarJ.u0(mVar)) {
            if (!oVarJ.D(oVarJ.e(jVar), mVar)) {
                return C3181o.l();
            }
            Qd.j jVarH0 = oVarJ.H0(jVar, Qd.b.FOR_SUBTYPING);
            if (jVarH0 != null) {
                jVar = jVarH0;
            }
            return C3181o.e(jVar);
        }
        Wd.k kVar = new Wd.k();
        x0Var.k();
        ArrayDeque<Qd.j> arrayDequeH = x0Var.h();
        kotlin.jvm.internal.l.d(arrayDequeH);
        Set<Qd.j> setI = x0Var.i();
        kotlin.jvm.internal.l.d(setI);
        arrayDequeH.push(jVar);
        while (!arrayDequeH.isEmpty()) {
            if (setI.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + jVar + ". Supertypes = " + C3181o.p0(setI, null, null, null, 0, null, null, 63, null)).toString());
            }
            Qd.j jVarPop = arrayDequeH.pop();
            kotlin.jvm.internal.l.d(jVarPop);
            if (setI.add(jVarPop)) {
                Qd.j jVarH1 = oVarJ.H0(jVarPop, Qd.b.FOR_SUBTYPING);
                if (jVarH1 == null) {
                    jVarH1 = jVarPop;
                }
                if (oVarJ.D(oVarJ.e(jVarH1), mVar)) {
                    kVar.add(jVarH1);
                    cVarE = x0.c.C0087c.f6215a;
                } else {
                    cVarE = oVarJ.p0(jVarH1) == 0 ? x0.c.b.f6214a : x0Var.j().E(jVarH1);
                }
                if (kotlin.jvm.internal.l.c(cVarE, x0.c.C0087c.f6215a)) {
                    cVarE = null;
                }
                if (cVarE != null) {
                    Qd.o oVarJ2 = x0Var.j();
                    Iterator<Qd.i> it = oVarJ2.N(oVarJ2.e(jVarPop)).iterator();
                    while (it.hasNext()) {
                        arrayDequeH.add(cVarE.a(x0Var, it.next()));
                    }
                }
            }
        }
        x0Var.e();
        return kVar;
    }

    private final List<Qd.j> j(x0 x0Var, Qd.j jVar, Qd.m mVar) {
        return A(x0Var, i(x0Var, jVar, mVar));
    }

    private final boolean k(x0 x0Var, Qd.i iVar, Qd.i iVar2, boolean z10) {
        Qd.o oVarJ = x0Var.j();
        Qd.i iVarO = x0Var.o(x0Var.p(iVar));
        Qd.i iVarO2 = x0Var.o(x0Var.p(iVar2));
        C0883h c0883h = f6149a;
        Boolean boolH = c0883h.h(x0Var, oVarJ.m(iVarO), oVarJ.e0(iVarO2));
        if (boolH == null) {
            Boolean boolC = x0Var.c(iVarO, iVarO2, z10);
            return boolC != null ? boolC.booleanValue() : c0883h.w(x0Var, oVarJ.m(iVarO), oVarJ.e0(iVarO2));
        }
        boolean zBooleanValue = boolH.booleanValue();
        x0Var.c(iVarO, iVarO2, z10);
        return zBooleanValue;
    }

    private final Qd.n o(Qd.o oVar, Qd.i iVar, Qd.i iVar2) {
        Qd.i iVarX;
        int iP0 = oVar.p0(iVar);
        int i10 = 0;
        while (true) {
            if (i10 >= iP0) {
                return null;
            }
            Qd.l lVarO = oVar.o(iVar, i10);
            Qd.l lVar = oVar.Z(lVarO) ? null : lVarO;
            if (lVar != null && (iVarX = oVar.x(lVar)) != null) {
                boolean z10 = oVar.I(oVar.j0(oVar.m(iVarX))) && oVar.I(oVar.j0(oVar.m(iVar2)));
                if (kotlin.jvm.internal.l.c(iVarX, iVar2) || (z10 && kotlin.jvm.internal.l.c(oVar.s(iVarX), oVar.s(iVar2)))) {
                    return oVar.B0(oVar.s(iVar), i10);
                }
                Qd.n nVarO = o(oVar, iVarX, iVar2);
                if (nVarO != null) {
                    return nVarO;
                }
            }
            i10++;
        }
    }

    private final boolean p(x0 x0Var, Qd.j jVar) {
        Qd.o oVarJ = x0Var.j();
        Qd.m mVarE = oVarJ.e(jVar);
        if (oVarJ.d0(mVarE)) {
            return oVarJ.x0(mVarE);
        }
        if (oVarJ.x0(oVarJ.e(jVar))) {
            return true;
        }
        x0Var.k();
        ArrayDeque<Qd.j> arrayDequeH = x0Var.h();
        kotlin.jvm.internal.l.d(arrayDequeH);
        Set<Qd.j> setI = x0Var.i();
        kotlin.jvm.internal.l.d(setI);
        arrayDequeH.push(jVar);
        while (!arrayDequeH.isEmpty()) {
            if (setI.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + jVar + ". Supertypes = " + C3181o.p0(setI, null, null, null, 0, null, null, 63, null)).toString());
            }
            Qd.j jVarPop = arrayDequeH.pop();
            kotlin.jvm.internal.l.d(jVarPop);
            if (setI.add(jVarPop)) {
                x0.c cVar = oVarJ.m0(jVarPop) ? x0.c.C0087c.f6215a : x0.c.b.f6214a;
                if (kotlin.jvm.internal.l.c(cVar, x0.c.C0087c.f6215a)) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    Qd.o oVarJ2 = x0Var.j();
                    Iterator<Qd.i> it = oVarJ2.N(oVarJ2.e(jVarPop)).iterator();
                    while (it.hasNext()) {
                        Qd.j jVarA = cVar.a(x0Var, it.next());
                        if (oVarJ.x0(oVarJ.e(jVarA))) {
                            x0Var.e();
                            return true;
                        }
                        arrayDequeH.add(jVarA);
                    }
                }
            }
        }
        x0Var.e();
        return false;
    }

    private final boolean q(Qd.o oVar, Qd.i iVar) {
        return (!oVar.T(oVar.s(iVar)) || oVar.n(iVar) || oVar.F(iVar) || oVar.p(iVar) || oVar.n0(iVar)) ? false : true;
    }

    private final boolean r(Qd.o oVar, Qd.j jVar, Qd.j jVar2) {
        Qd.j jVarD0;
        Qd.j jVarD1;
        Qd.e eVarF0 = oVar.F0(jVar);
        if (eVarF0 == null || (jVarD0 = oVar.D0(eVarF0)) == null) {
            jVarD0 = jVar;
        }
        Qd.e eVarF1 = oVar.F0(jVar2);
        if (eVarF1 == null || (jVarD1 = oVar.D0(eVarF1)) == null) {
            jVarD1 = jVar2;
        }
        if (oVar.e(jVarD0) != oVar.e(jVarD1)) {
            return false;
        }
        if (oVar.F(jVar) || !oVar.F(jVar2)) {
            return !oVar.f0(jVar) || oVar.f0(jVar2);
        }
        return false;
    }

    public static /* synthetic */ boolean v(C0883h c0883h, x0 x0Var, Qd.i iVar, Qd.i iVar2, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return c0883h.u(x0Var, iVar, iVar2, z10);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e1  */
    private final boolean w(x0 x0Var, Qd.j jVar, Qd.j jVar2) {
        Collection<Qd.j> arrayList;
        Qd.j jVarD;
        Qd.i iVarX;
        Qd.o oVarJ = x0Var.j();
        if (f6150b) {
            if (!oVarJ.c(jVar) && !oVarJ.t0(oVarJ.e(jVar))) {
                x0Var.l(jVar);
            }
            if (!oVarJ.c(jVar2)) {
                x0Var.l(jVar2);
            }
        }
        boolean z10 = false;
        if (!C0873c.f6130a.d(x0Var, jVar, jVar2)) {
            return false;
        }
        C0883h c0883h = f6149a;
        Boolean boolC = c0883h.c(x0Var, oVarJ.m(jVar), oVarJ.e0(jVar2));
        if (boolC != null) {
            boolean zBooleanValue = boolC.booleanValue();
            x0.d(x0Var, jVar, jVar2, false, 4, null);
            return zBooleanValue;
        }
        Qd.m mVarE = oVarJ.e(jVar2);
        boolean z11 = true;
        if ((oVarJ.D(oVarJ.e(jVar), mVarE) && oVarJ.q0(mVarE) == 0) || oVarJ.P(oVarJ.e(jVar2))) {
            return true;
        }
        List<Qd.j> listN = c0883h.n(x0Var, jVar, mVarE);
        int i10 = 10;
        if (listN.size() > 1) {
            Qd.o oVarJ2 = x0Var.j();
            Qd.q qVar = oVarJ2 instanceof Qd.q ? (Qd.q) oVarJ2 : null;
            if (qVar == null || !qVar.a0()) {
                arrayList = new ArrayList(C3181o.w(listN, 10));
                for (Qd.j jVar3 : listN) {
                    jVarD = oVarJ.d(x0Var.o(jVar3));
                    if (jVarD == null) {
                        jVar3 = jVarD;
                    }
                    arrayList.add(jVar3);
                }
            } else {
                arrayList = new LinkedHashSet();
                for (Qd.j jVar4 : listN) {
                    Qd.j jVarD2 = oVarJ.d(x0Var.o(jVar4));
                    if (jVarD2 != null) {
                        jVar4 = jVarD2;
                    }
                    arrayList.add(jVar4);
                }
            }
        } else {
            arrayList = new ArrayList(C3181o.w(listN, 10));
            while (r4.hasNext()) {
                jVarD = oVarJ.d(x0Var.o(jVar3));
                if (jVarD == null) {
                    jVar3 = jVarD;
                }
                arrayList.add(jVar3);
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return f6149a.p(x0Var, jVar);
        }
        if (size == 1) {
            return f6149a.s(x0Var, oVarJ.s0((Qd.j) C3181o.f0(arrayList)), jVar2);
        }
        Qd.a aVar = new Qd.a(oVarJ.q0(mVarE));
        int iQ0 = oVarJ.q0(mVarE);
        int i11 = 0;
        boolean z12 = false;
        while (i11 < iQ0) {
            z12 = (z12 || oVarJ.S(oVarJ.B0(mVarE, i11)) != Qd.t.OUT) ? z11 : z10;
            if (!z12) {
                ArrayList arrayList2 = new ArrayList(C3181o.w(arrayList, i10));
                for (Qd.j jVar5 : arrayList) {
                    Qd.l lVarL0 = oVarJ.l0(jVar5, i11);
                    if (lVarL0 != null) {
                        if (oVarJ.z(lVarL0) != Qd.t.INV) {
                            lVarL0 = null;
                        }
                        if (lVarL0 != null && (iVarX = oVarJ.x(lVarL0)) != null) {
                            arrayList2.add(iVarX);
                        }
                    }
                    throw new IllegalStateException(("Incorrect type: " + jVar5 + ", subType: " + jVar + ", superType: " + jVar2).toString());
                }
                aVar.add(oVarJ.Q(oVarJ.R(arrayList2)));
            }
            i11++;
            z10 = false;
            z11 = true;
            i10 = 10;
        }
        if (z12 || !f6149a.s(x0Var, aVar, jVar2)) {
            return x0Var.q(new C0879f(arrayList, x0Var, oVarJ, jVar2));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p262qc.E x(Collection collection, x0 x0Var, Qd.o oVar, Qd.j jVar, x0.a runForkingPoint) {
        kotlin.jvm.internal.l.g(runForkingPoint, "$this$runForkingPoint");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            runForkingPoint.a(new C0881g(x0Var, oVar, (Qd.j) it.next(), jVar));
        }
        return p262qc.E.f45250a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y(x0 x0Var, Qd.o oVar, Qd.j jVar, Qd.j jVar2) {
        return f6149a.s(x0Var, oVar.s0(jVar), jVar2);
    }

    private final boolean z(Qd.o oVar, Qd.i iVar, Qd.i iVar2, Qd.m mVar) {
        Qd.n nVarG0;
        Qd.j jVarD = oVar.d(iVar);
        if (!(jVarD instanceof Qd.d)) {
            return false;
        }
        Qd.d dVar = (Qd.d) jVarD;
        if (oVar.H(dVar) || !oVar.Z(oVar.t(oVar.A(dVar))) || oVar.j(dVar) != Qd.b.FOR_SUBTYPING) {
            return false;
        }
        Qd.m mVarS = oVar.s(iVar2);
        Qd.s sVar = mVarS instanceof Qd.s ? (Qd.s) mVarS : null;
        return (sVar == null || (nVarG0 = oVar.g0(sVar)) == null || !oVar.q(nVarG0, mVar)) ? false : true;
    }

    public final Qd.t l(Qd.t declared, Qd.t useSite) {
        kotlin.jvm.internal.l.g(declared, "declared");
        kotlin.jvm.internal.l.g(useSite, "useSite");
        Qd.t tVar = Qd.t.INV;
        if (declared == tVar) {
            return useSite;
        }
        if (useSite == tVar || declared == useSite) {
            return declared;
        }
        return null;
    }

    public final boolean m(x0 state, Qd.i a10, Qd.i b10) {
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(a10, "a");
        kotlin.jvm.internal.l.g(b10, "b");
        Qd.o oVarJ = state.j();
        if (a10 == b10) {
            return true;
        }
        C0883h c0883h = f6149a;
        if (c0883h.q(oVarJ, a10) && c0883h.q(oVarJ, b10)) {
            Qd.i iVarO = state.o(state.p(a10));
            Qd.i iVarO2 = state.o(state.p(b10));
            Qd.j jVarM = oVarJ.m(iVarO);
            if (!oVarJ.D(oVarJ.s(iVarO), oVarJ.s(iVarO2))) {
                return false;
            }
            if (oVarJ.p0(jVarM) == 0) {
                return oVarJ.Y(iVarO) || oVarJ.Y(iVarO2) || oVarJ.f0(jVarM) == oVarJ.f0(oVarJ.m(iVarO2));
            }
        }
        return v(c0883h, state, a10, b10, false, 8, null) && v(c0883h, state, b10, a10, false, 8, null);
    }

    public final List<Qd.j> n(x0 state, Qd.j subType, Qd.m superConstructor) {
        x0.c cVar;
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(subType, "subType");
        kotlin.jvm.internal.l.g(superConstructor, "superConstructor");
        Qd.o oVarJ = state.j();
        if (oVarJ.m0(subType)) {
            return f6149a.j(state, subType, superConstructor);
        }
        if (!oVarJ.d0(superConstructor) && !oVarJ.z0(superConstructor)) {
            return f6149a.i(state, subType, superConstructor);
        }
        Wd.k<Qd.j> kVar = new Wd.k();
        state.k();
        ArrayDeque<Qd.j> arrayDequeH = state.h();
        kotlin.jvm.internal.l.d(arrayDequeH);
        Set<Qd.j> setI = state.i();
        kotlin.jvm.internal.l.d(setI);
        arrayDequeH.push(subType);
        while (!arrayDequeH.isEmpty()) {
            if (setI.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + subType + ". Supertypes = " + C3181o.p0(setI, null, null, null, 0, null, null, 63, null)).toString());
            }
            Qd.j jVarPop = arrayDequeH.pop();
            kotlin.jvm.internal.l.d(jVarPop);
            if (setI.add(jVarPop)) {
                if (oVarJ.m0(jVarPop)) {
                    kVar.add(jVarPop);
                    cVar = x0.c.C0087c.f6215a;
                } else {
                    cVar = x0.c.b.f6214a;
                }
                if (kotlin.jvm.internal.l.c(cVar, x0.c.C0087c.f6215a)) {
                    cVar = null;
                }
                if (cVar != null) {
                    Qd.o oVarJ2 = state.j();
                    Iterator<Qd.i> it = oVarJ2.N(oVarJ2.e(jVarPop)).iterator();
                    while (it.hasNext()) {
                        arrayDequeH.add(cVar.a(state, it.next()));
                    }
                }
            }
        }
        state.e();
        ArrayList arrayList = new ArrayList();
        for (Qd.j jVar : kVar) {
            C0883h c0883h = f6149a;
            kotlin.jvm.internal.l.d(jVar);
            C3181o.C(arrayList, c0883h.j(state, jVar, superConstructor));
        }
        return arrayList;
    }

    public final boolean s(x0 x0Var, Qd.k capturedSubArguments, Qd.j superType) {
        boolean zM;
        kotlin.jvm.internal.l.g(x0Var, "<this>");
        kotlin.jvm.internal.l.g(capturedSubArguments, "capturedSubArguments");
        kotlin.jvm.internal.l.g(superType, "superType");
        Qd.o oVarJ = x0Var.j();
        Qd.m mVarE = oVarJ.e(superType);
        int iE0 = oVarJ.E0(capturedSubArguments);
        int iQ0 = oVarJ.q0(mVarE);
        if (iE0 != iQ0 || iE0 != oVarJ.p0(superType)) {
            return false;
        }
        for (int i10 = 0; i10 < iQ0; i10++) {
            Qd.l lVarO = oVarJ.o(superType, i10);
            if (!oVarJ.Z(lVarO)) {
                Qd.i iVarX = oVarJ.x(lVarO);
                Qd.l lVarB0 = oVarJ.b0(capturedSubArguments, i10);
                oVarJ.z(lVarB0);
                Qd.t tVar = Qd.t.INV;
                Qd.i iVarX2 = oVarJ.x(lVarB0);
                C0883h c0883h = f6149a;
                Qd.t tVarL = c0883h.l(oVarJ.S(oVarJ.B0(mVarE, i10)), oVarJ.z(lVarO));
                if (tVarL == null) {
                    return x0Var.m();
                }
                if (tVarL != tVar || (!c0883h.z(oVarJ, iVarX2, iVarX, mVarE) && !c0883h.z(oVarJ, iVarX, iVarX2, mVarE))) {
                    if (x0Var.f6204g > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + iVarX2).toString());
                    }
                    x0Var.f6204g++;
                    int i11 = a.f6151a[tVarL.ordinal()];
                    if (i11 == 1) {
                        zM = c0883h.m(x0Var, iVarX2, iVarX);
                    } else if (i11 == 2) {
                        zM = v(c0883h, x0Var, iVarX2, iVarX, false, 8, null);
                    } else {
                        if (i11 != 3) {
                            throw new p262qc.l();
                        }
                        zM = v(c0883h, x0Var, iVarX, iVarX2, false, 8, null);
                    }
                    x0Var.f6204g--;
                    if (!zM) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final boolean t(x0 state, Qd.i subType, Qd.i superType) {
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(subType, "subType");
        kotlin.jvm.internal.l.g(superType, "superType");
        return v(this, state, subType, superType, false, 8, null);
    }

    public final boolean u(x0 state, Qd.i subType, Qd.i superType, boolean z10) {
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(subType, "subType");
        kotlin.jvm.internal.l.g(superType, "superType");
        if (subType == superType) {
            return true;
        }
        if (state.f(subType, superType)) {
            return k(state, subType, superType, z10);
        }
        return false;
    }
}
