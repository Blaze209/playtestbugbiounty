package p203md;

import Qd.i;
import Qd.m;
import Qd.n;
import Qd.o;
import Qd.t;
import Uc.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p081ed.AbstractC2138b;
import p081ed.E;
import p081ed.EnumC2139c;
import p081ed.w;
import p277rc.C3181o;
import p323ud.d;

/* JADX INFO: renamed from: md.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractSignatureParts.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2989d<TAnnotation> {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: md.d$a */
    /* JADX INFO: compiled from: AbstractSignatureParts.kt */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f40340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final E f40341b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final n f40342c;

        public a(i iVar, E e10, n nVar) {
            this.f40340a = iVar;
            this.f40341b = e10;
            this.f40342c = nVar;
        }

        public final E a() {
            return this.f40341b;
        }

        public final i b() {
            return this.f40340a;
        }

        public final n c() {
            return this.f40342c;
        }
    }

    private final C2997l G(C2997l c2997l, C2997l c2997l2) {
        if (c2997l == null) {
            return c2997l2;
        }
        if (c2997l2 == null) {
            return c2997l;
        }
        if (c2997l.d() && !c2997l2.d()) {
            return c2997l2;
        }
        if (c2997l.d() || !c2997l2.d()) {
            return (c2997l.c().compareTo(c2997l2.c()) >= 0 && c2997l.c().compareTo(c2997l2.c()) > 0) ? c2997l : c2997l2;
        }
        return c2997l;
    }

    private final List<a> H(i iVar) {
        return j(new a(iVar, f(iVar, r()), null), new C2988c(this, A()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable I(AbstractC2989d abstractC2989d, o oVar, a it) {
        i iVarB;
        m mVarS;
        List<n> listV0;
        a aVar;
        i iVarB2;
        l.g(it, "it");
        if ((abstractC2989d.z() && (iVarB2 = it.b()) != null && oVar.l(iVarB2)) || (iVarB = it.b()) == null || (mVarS = oVar.s(iVarB)) == null || (listV0 = oVar.v0(mVarS)) == null) {
            return null;
        }
        List<Qd.l> listL = oVar.L(it.b());
        Iterator<T> it2 = listV0.iterator();
        Iterator<T> it3 = listL.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C3181o.w(listV0, 10), C3181o.w(listL, 10)));
        while (it2.hasNext() && it3.hasNext()) {
            Object next = it2.next();
            Qd.l lVar = (Qd.l) it3.next();
            n nVar = (n) next;
            if (oVar.Z(lVar)) {
                aVar = new a(null, it.a(), nVar);
            } else {
                i iVarX = oVar.x(lVar);
                aVar = new a(iVarX, abstractC2989d.f(iVarX, it.a()), nVar);
            }
            arrayList.add(aVar);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2993h e(j0 j0Var, C2993h[] c2993hArr, int i10) {
        Map<Integer, C2993h> mapB;
        C2993h c2993h;
        if (j0Var == null || (mapB = j0Var.b()) == null || (c2993h = mapB.get(Integer.valueOf(i10))) == null) {
            return (i10 < 0 || i10 >= c2993hArr.length) ? C2993h.f40366e.a() : c2993hArr[i10];
        }
        return c2993h;
    }

    private final E f(i iVar, E e10) {
        return m().d(e10, n(iVar));
    }

    private final C2993h g(i iVar) {
        EnumC2996k enumC2996kY;
        EnumC2996k enumC2996kY2 = y(iVar);
        EnumC2994i enumC2994i = null;
        if (enumC2996kY2 == null) {
            i iVarV = v(iVar);
            enumC2996kY = iVarV != null ? y(iVarV) : null;
        } else {
            enumC2996kY = enumC2996kY2;
        }
        o oVarA = A();
        c cVar = c.f9571a;
        if (cVar.l(x(oVarA.m(iVar)))) {
            enumC2994i = EnumC2994i.READ_ONLY;
        } else if (cVar.k(x(oVarA.e0(iVar)))) {
            enumC2994i = EnumC2994i.MUTABLE;
        }
        return new C2993h(enumC2996kY, enumC2994i, A().F(iVar) || F(iVar), enumC2996kY != enumC2996kY2);
    }

    private final C2993h h(a aVar) {
        Iterable<? extends TAnnotation> iterableL;
        C2997l c2997lO;
        i iVarB;
        m mVarS;
        if (aVar.b() == null) {
            o oVarA = A();
            n nVarC = aVar.c();
            if ((nVarC != null ? oVarA.S(nVarC) : null) == t.IN) {
                return C2993h.f40366e.a();
            }
        }
        boolean z10 = false;
        boolean z11 = aVar.c() == null;
        i iVarB2 = aVar.b();
        if (iVarB2 == null || (iterableL = n(iVarB2)) == null) {
            iterableL = C3181o.l();
        }
        o oVarA2 = A();
        i iVarB3 = aVar.b();
        n nVarK = (iVarB3 == null || (mVarS = oVarA2.s(iVarB3)) == null) ? null : oVarA2.K(mVarS);
        boolean z12 = q() == EnumC2139c.TYPE_PARAMETER_BOUNDS;
        if (z11) {
            if (z12 || !u() || (iVarB = aVar.b()) == null || !B(iVarB)) {
                iterableL = C3181o.x0(p(), iterableL);
            } else {
                Iterable<TAnnotation> iterableP = p();
                ArrayList arrayList = new ArrayList();
                for (TAnnotation tannotation : iterableP) {
                    if (!m().p(tannotation)) {
                        arrayList.add(tannotation);
                    }
                }
                iterableL = C3181o.z0(arrayList, iterableL);
            }
        }
        EnumC2994i enumC2994iG = m().g(iterableL);
        C2997l c2997lH = m().h(iterableL, new C2986a(this, aVar));
        if (c2997lH != null) {
            EnumC2996k enumC2996kC = c2997lH.c();
            if (c2997lH.c() == EnumC2996k.NOT_NULL && nVarK != null) {
                z10 = true;
            }
            return new C2993h(enumC2996kC, enumC2994iG, z10, c2997lH.d());
        }
        EnumC2139c enumC2139cQ = (z11 || z12) ? q() : EnumC2139c.TYPE_USE;
        E eA = aVar.a();
        w wVarA = eA != null ? eA.a(enumC2139cQ) : null;
        C2997l c2997lO2 = nVarK != null ? o(nVarK) : null;
        C2997l c2997lT = t(c2997lO2, wVarA);
        boolean z13 = (c2997lO2 != null ? c2997lO2.c() : null) == EnumC2996k.NOT_NULL || !(nVarK == null || wVarA == null || !wVarA.c());
        n nVarC2 = aVar.c();
        if (nVarC2 == null || (c2997lO = o(nVarC2)) == null) {
            c2997lO = null;
        } else if (c2997lO.c() == EnumC2996k.NULLABLE) {
            c2997lO = C2997l.b(c2997lO, EnumC2996k.FORCE_FLEXIBILITY, false, 2, null);
        }
        C2997l c2997lG = G(c2997lO, c2997lT);
        EnumC2996k enumC2996kC2 = c2997lG != null ? c2997lG.c() : null;
        if (c2997lG != null && c2997lG.d()) {
            z10 = true;
        }
        return new C2993h(enumC2996kC2, enumC2994iG, z13, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(AbstractC2989d abstractC2989d, a aVar, Object extractNullability) {
        l.g(extractNullability, "$this$extractNullability");
        return abstractC2989d.l(extractNullability, aVar.b());
    }

    private final <T> List<T> j(T t10, Function1<? super T, ? extends Iterable<? extends T>> function1) {
        ArrayList arrayList = new ArrayList(1);
        k(t10, arrayList, function1);
        return arrayList;
    }

    private final <T> void k(T t10, List<T> list, Function1<? super T, ? extends Iterable<? extends T>> function1) {
        list.add(t10);
        Iterable<? extends T> iterableInvoke = function1.invoke(t10);
        if (iterableInvoke != null) {
            Iterator<? extends T> it = iterableInvoke.iterator();
            while (it.hasNext()) {
                k(it.next(), list, function1);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:60:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[LOOP:1: B:30:0x005e->B:62:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:? A[LOOP:3: B:45:0x009c->B:70:?, LOOP_END, SYNTHETIC] */
    private final C2997l o(n nVar) {
        List<i> arrayList;
        Iterator<T> it;
        EnumC2996k enumC2996k;
        boolean z10;
        Iterator<T> it2;
        Iterator<T> it3;
        i iVarV;
        o oVarA = A();
        C2997l c2997l = null;
        if (!E(nVar)) {
            return null;
        }
        List<i> listJ = oVarA.J(nVar);
        if (listJ == null || !listJ.isEmpty()) {
            Iterator<T> it4 = listJ.iterator();
            while (it4.hasNext()) {
                if (!oVarA.I0((i) it4.next())) {
                    if (listJ != null && listJ.isEmpty()) {
                        if (listJ != null) {
                            it2 = listJ.iterator();
                            while (it2.hasNext()) {
                                if (v((i) it2.next()) != null) {
                                    arrayList = new ArrayList<>();
                                    it3 = listJ.iterator();
                                    while (it3.hasNext()) {
                                        iVarV = v((i) it3.next());
                                        if (iVarV != null) {
                                            arrayList.add(iVarV);
                                        }
                                    }
                                    if (arrayList != null) {
                                        it = arrayList.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                enumC2996k = EnumC2996k.NULLABLE;
                                                break;
                                            }
                                            if (!oVarA.A0((i) it.next())) {
                                                enumC2996k = EnumC2996k.NOT_NULL;
                                                break;
                                            }
                                        }
                                    } else {
                                        it = arrayList.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                enumC2996k = EnumC2996k.NULLABLE;
                                                break;
                                            }
                                            if (!oVarA.A0((i) it.next())) {
                                                enumC2996k = EnumC2996k.NOT_NULL;
                                                break;
                                            }
                                        }
                                    }
                                    if (arrayList != listJ) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    c2997l = new C2997l(enumC2996k, z10);
                                    break;
                                }
                            }
                            break;
                            break;
                        }
                        it2 = listJ.iterator();
                        while (it2.hasNext()) {
                            if (v((i) it2.next()) != null) {
                                arrayList = new ArrayList<>();
                                it3 = listJ.iterator();
                                while (it3.hasNext()) {
                                    iVarV = v((i) it3.next());
                                    if (iVarV != null) {
                                        arrayList.add(iVarV);
                                    }
                                }
                                if (arrayList != null) {
                                    it = arrayList.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            enumC2996k = EnumC2996k.NULLABLE;
                                            break;
                                        }
                                        if (!oVarA.A0((i) it.next())) {
                                            enumC2996k = EnumC2996k.NOT_NULL;
                                            break;
                                        }
                                    }
                                } else {
                                    it = arrayList.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            enumC2996k = EnumC2996k.NULLABLE;
                                            break;
                                        }
                                        if (!oVarA.A0((i) it.next())) {
                                            enumC2996k = EnumC2996k.NOT_NULL;
                                            break;
                                        }
                                    }
                                }
                                if (arrayList != listJ) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                c2997l = new C2997l(enumC2996k, z10);
                                break;
                            }
                        }
                        break;
                        break;
                    }
                    Iterator<T> it5 = listJ.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            if (listJ != null && listJ.isEmpty()) {
                                break;
                            }
                            it2 = listJ.iterator();
                            while (it2.hasNext()) {
                                if (v((i) it2.next()) != null) {
                                    arrayList = new ArrayList<>();
                                    it3 = listJ.iterator();
                                    while (it3.hasNext()) {
                                        iVarV = v((i) it3.next());
                                        if (iVarV != null) {
                                            arrayList.add(iVarV);
                                        }
                                    }
                                }
                            }
                            break;
                        }
                        if (y((i) it5.next()) != null) {
                            arrayList = listJ;
                        }
                        if (arrayList != null || !arrayList.isEmpty()) {
                            it = arrayList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    enumC2996k = EnumC2996k.NULLABLE;
                                    break;
                                }
                                if (!oVarA.A0((i) it.next())) {
                                    enumC2996k = EnumC2996k.NOT_NULL;
                                    break;
                                }
                            }
                        } else {
                            enumC2996k = EnumC2996k.NULLABLE;
                            break;
                        }
                        if (arrayList != listJ) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        c2997l = new C2997l(enumC2996k, z10);
                        break;
                    }
                }
            }
        }
        return c2997l;
    }

    private final EnumC2996k y(i iVar) {
        o oVarA = A();
        if (oVarA.f0(oVarA.m(iVar))) {
            return EnumC2996k.NULLABLE;
        }
        if (oVarA.f0(oVarA.e0(iVar))) {
            return null;
        }
        return EnumC2996k.NOT_NULL;
    }

    public abstract o A();

    public abstract boolean B(i iVar);

    public abstract boolean C();

    public abstract boolean D(i iVar, i iVar2);

    public abstract boolean E(n nVar);

    public abstract boolean F(i iVar);

    public final Function1<Integer, C2993h> d(i iVar, Iterable<? extends i> overrides, j0 j0Var, boolean z10) {
        int size;
        i iVarB;
        l.g(iVar, "<this>");
        l.g(overrides, "overrides");
        List<a> listH = H(iVar);
        ArrayList arrayList = new ArrayList(C3181o.w(overrides, 10));
        Iterator<? extends i> it = overrides.iterator();
        while (it.hasNext()) {
            arrayList.add(H(it.next()));
        }
        if (w()) {
            size = 1;
        } else {
            if (C() && (!(overrides instanceof Collection) || !((Collection) overrides).isEmpty())) {
                Iterator<? extends i> it2 = overrides.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!D(iVar, it2.next())) {
                            size = 1;
                        }
                    }
                }
            }
            size = listH.size();
        }
        C2993h[] c2993hArr = new C2993h[size];
        int i10 = 0;
        while (i10 < size) {
            C2993h c2993hH = h(listH.get(i10));
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                a aVar = (a) C3181o.j0((List) it3.next(), i10);
                C2993h c2993hG = (aVar == null || (iVarB = aVar.b()) == null) ? null : g(iVarB);
                if (c2993hG != null) {
                    arrayList2.add(c2993hG);
                }
            }
            c2993hArr[i10] = l0.a(c2993hH, arrayList2, i10 == 0 && C(), i10 == 0 && s(), z10);
            i10++;
        }
        return new C2987b(j0Var, c2993hArr);
    }

    public abstract boolean l(TAnnotation tannotation, i iVar);

    public abstract AbstractC2138b<TAnnotation> m();

    public abstract Iterable<TAnnotation> n(i iVar);

    public abstract Iterable<TAnnotation> p();

    public abstract EnumC2139c q();

    public abstract E r();

    public abstract boolean s();

    protected abstract C2997l t(C2997l c2997l, w wVar);

    public abstract boolean u();

    public abstract i v(i iVar);

    public boolean w() {
        return false;
    }

    public abstract d x(i iVar);

    public abstract boolean z();
}
