package p203md;

import Md.AbstractC0880f0;
import Md.C0888j0;
import Md.E0;
import Md.InterfaceC0878e0;
import Md.K;
import Md.M0;
import Md.N;
import Md.O0;
import Md.P0;
import Md.Q0;
import Md.U;
import Md.X;
import Md.Y;
import Md.u0;
import Md.v0;
import Md.y0;
import Rd.d;
import Vc.InterfaceC1169h;
import Vc.n0;
import Wc.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p128hd.e;
import p158jd.k;
import p277rc.C3181o;

/* JADX INFO: renamed from: md.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2992g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f40355a;

    /* JADX INFO: renamed from: md.g$a */
    /* JADX INFO: compiled from: typeEnhancement.kt */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final U f40356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f40357b;

        public a(U u10, int i10) {
            this.f40356a = u10;
            this.f40357b = i10;
        }

        public final int a() {
            return this.f40357b;
        }

        public final U b() {
            return this.f40356a;
        }
    }

    /* JADX INFO: renamed from: md.g$b */
    /* JADX INFO: compiled from: typeEnhancement.kt */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC0880f0 f40358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f40359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f40360c;

        public b(AbstractC0880f0 abstractC0880f0, int i10, boolean z10) {
            this.f40358a = abstractC0880f0;
            this.f40359b = i10;
            this.f40360c = z10;
        }

        public final boolean a() {
            return this.f40360c;
        }

        public final int b() {
            return this.f40359b;
        }

        public final AbstractC0880f0 c() {
            return this.f40358a;
        }
    }

    public C2992g(e javaResolverSettings) {
        l.g(javaResolverSettings, "javaResolverSettings");
        this.f40355a = javaResolverSettings;
    }

    private final b b(AbstractC0880f0 abstractC0880f0, Function1<? super Integer, C2993h> function1, int i10, h0 h0Var, boolean z10, boolean z11) {
        y0 y0VarN0;
        boolean z12;
        a aVar;
        E0 e0S;
        Function1<? super Integer, C2993h> function2 = function1;
        boolean zA = i0.a(h0Var);
        boolean z13 = (z11 && z10) ? false : true;
        U u10 = null;
        if (!zA && abstractC0880f0.L0().isEmpty()) {
            return new b(null, 1, false);
        }
        InterfaceC1169h interfaceC1169hT = abstractC0880f0.N0().t();
        if (interfaceC1169hT == null) {
            return new b(null, 1, false);
        }
        C2993h c2993hInvoke = function2.invoke(Integer.valueOf(i10));
        InterfaceC1169h interfaceC1169hF = k0.f(interfaceC1169hT, c2993hInvoke, h0Var);
        Boolean boolH = k0.h(c2993hInvoke, h0Var);
        if (interfaceC1169hF == null || (y0VarN0 = interfaceC1169hF.l()) == null) {
            y0VarN0 = abstractC0880f0.N0();
        }
        y0 y0Var = y0VarN0;
        int iA = i10 + 1;
        List<E0> listL0 = abstractC0880f0.L0();
        List<n0> parameters = y0Var.getParameters();
        l.f(parameters, "getParameters(...)");
        Iterator<T> it = listL0.iterator();
        Iterator<T> it2 = parameters.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C3181o.w(listL0, 10), C3181o.w(parameters, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            n0 n0Var = (n0) it2.next();
            E0 e10 = (E0) next;
            if (z13) {
                z12 = z13;
                if (!e10.b()) {
                    aVar = d(e10.getType().Q0(), function2, iA, z11);
                } else if (function2.invoke(Integer.valueOf(iA)).f() == EnumC2996k.FORCE_FLEXIBILITY) {
                    P0 p0Q0 = e10.getType().Q0();
                    aVar = new a(X.e(N.c(p0Q0).R0(false), N.d(p0Q0).R0(true)), 1);
                } else {
                    aVar = new a(null, 1);
                }
            } else {
                z12 = z13;
                aVar = new a(u10, 0);
            }
            iA += aVar.a();
            if (aVar.b() != null) {
                U uB = aVar.b();
                Q0 q0A = e10.a();
                l.f(q0A, "getProjectionKind(...)");
                e0S = d.k(uB, q0A, n0Var);
            } else if (interfaceC1169hF == null || e10.b()) {
                e0S = interfaceC1169hF != null ? M0.s(n0Var) : null;
            } else {
                U type = e10.getType();
                l.f(type, "getType(...)");
                Q0 q0A2 = e10.a();
                l.f(q0A2, "getProjectionKind(...)");
                e0S = d.k(type, q0A2, n0Var);
            }
            arrayList.add(e0S);
            function2 = function1;
            z13 = z12;
            u10 = null;
        }
        int i11 = iA - i10;
        if (interfaceC1169hF == null && boolH == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (((E0) it3.next()) == null);
            }
            return new b(null, i11, false);
        }
        h annotations = abstractC0880f0.getAnnotations();
        C2991f c2991f = k0.f40389b;
        if (interfaceC1169hF == null) {
            c2991f = null;
        }
        boolean z14 = false;
        u0 u0VarB = v0.b(k0.e(C3181o.q(annotations, c2991f, boolH != null ? k0.g() : null)));
        List<E0> listL1 = abstractC0880f0.L0();
        Iterator it4 = arrayList.iterator();
        Iterator<T> it5 = listL1.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(C3181o.w(arrayList, 10), C3181o.w(listL1, 10)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            E0 e11 = (E0) it5.next();
            E0 e12 = (E0) next2;
            if (e12 != null) {
                e11 = e12;
            }
            arrayList2.add(e11);
        }
        AbstractC0880f0 abstractC0880f0K = X.k(u0VarB, y0Var, arrayList2, boolH != null ? boolH.booleanValue() : abstractC0880f0.O0(), null, 16, null);
        if (c2993hInvoke.d()) {
            abstractC0880f0K = e(abstractC0880f0K);
        }
        if (boolH != null && c2993hInvoke.g()) {
            z14 = true;
        }
        return new b(abstractC0880f0K, i11, z14);
    }

    static /* synthetic */ b c(C2992g c2992g, AbstractC0880f0 abstractC0880f0, Function1 function1, int i10, h0 h0Var, boolean z10, boolean z11, int i11, Object obj) {
        return c2992g.b(abstractC0880f0, function1, i10, h0Var, (i11 & 8) != 0 ? false : z10, (i11 & 16) != 0 ? false : z11);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0098  */
    private final a d(P0 p10, Function1<? super Integer, C2993h> function1, int i10, boolean z10) {
        U uC;
        U uD = null;
        if (Y.a(p10)) {
            return new a(null, 1);
        }
        if (!(p10 instanceof K)) {
            if (!(p10 instanceof AbstractC0880f0)) {
                throw new p262qc.l();
            }
            b bVarC = c(this, (AbstractC0880f0) p10, function1, i10, h0.INFLEXIBLE, false, z10, 8, null);
            return new a(bVarC.a() ? O0.d(p10, bVarC.c()) : bVarC.c(), bVarC.b());
        }
        boolean z11 = p10 instanceof InterfaceC0878e0;
        K k10 = (K) p10;
        b bVarB = b(k10.V0(), function1, i10, h0.FLEXIBLE_LOWER, z11, z10);
        b bVarB2 = b(k10.W0(), function1, i10, h0.FLEXIBLE_UPPER, z11, z10);
        bVarB.b();
        bVarB2.b();
        if (bVarB.c() != null || bVarB2.c() != null) {
            if (bVarB.a() || bVarB2.a()) {
                AbstractC0880f0 abstractC0880f0C = bVarB2.c();
                if (abstractC0880f0C == null) {
                    uC = bVarB.c();
                    l.d(uC);
                } else {
                    AbstractC0880f0 abstractC0880f0C2 = bVarB.c();
                    if (abstractC0880f0C2 == null) {
                        abstractC0880f0C2 = abstractC0880f0C;
                    }
                    uC = X.e(abstractC0880f0C2, abstractC0880f0C);
                    if (uC == null) {
                        uC = bVarB.c();
                        l.d(uC);
                    }
                }
                uD = O0.d(p10, uC);
            } else if (z11) {
                AbstractC0880f0 abstractC0880f0C3 = bVarB.c();
                if (abstractC0880f0C3 == null) {
                    abstractC0880f0C3 = k10.V0();
                }
                AbstractC0880f0 abstractC0880f0C4 = bVarB2.c();
                if (abstractC0880f0C4 == null) {
                    abstractC0880f0C4 = k10.W0();
                }
                uD = new k(abstractC0880f0C3, abstractC0880f0C4);
            } else {
                AbstractC0880f0 abstractC0880f0C5 = bVarB.c();
                if (abstractC0880f0C5 == null) {
                    abstractC0880f0C5 = k10.V0();
                }
                AbstractC0880f0 abstractC0880f0C6 = bVarB2.c();
                if (abstractC0880f0C6 == null) {
                    abstractC0880f0C6 = k10.W0();
                }
                uD = X.e(abstractC0880f0C5, abstractC0880f0C6);
            }
        }
        return new a(uD, bVarB.b());
    }

    private final AbstractC0880f0 e(AbstractC0880f0 abstractC0880f0) {
        return this.f40355a.a() ? C0888j0.h(abstractC0880f0, true) : new C2995j(abstractC0880f0);
    }

    public final U a(U u10, Function1<? super Integer, C2993h> qualifiers, boolean z10) {
        l.g(u10, "<this>");
        l.g(qualifiers, "qualifiers");
        return d(u10.Q0(), qualifiers, 0, z10).b();
    }
}
