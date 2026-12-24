package p368xd;

import Ad.C0654a;
import Ad.C0655b;
import Ad.g;
import Ad.t;
import Md.AbstractC0880f0;
import Md.C0869a;
import Md.C0888j0;
import Md.C0898o0;
import Md.C0911z;
import Md.E0;
import Md.K;
import Md.M0;
import Md.P0;
import Md.Q0;
import Md.R0;
import Md.T;
import Md.U;
import Md.Y;
import Md.y0;
import Rd.d;
import Sc.j;
import Sc.p;
import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.EnumC1167f;
import Vc.F;
import Vc.I;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1170i;
import Vc.InterfaceC1173l;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1176o;
import Vc.InterfaceC1177p;
import Vc.InterfaceC1183w;
import Vc.InterfaceC1186z;
import Vc.N;
import Vc.O;
import Vc.W;
import Vc.Z;
import Vc.a0;
import Vc.b0;
import Vc.c0;
import Vc.d0;
import Vc.m0;
import Vc.n0;
import Vc.r0;
import Vc.u0;
import Vc.v0;
import Wc.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import p262qc.E;
import p262qc.h;
import p262qc.l;
import p277rc.C3181o;
import p277rc.Q;
import p277rc.y;
import p323ud.c;
import p323ud.f;
import p383yd.i;

/* JADX INFO: compiled from: DescriptorRendererImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class u extends n implements w {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final z f49730m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Lazy f49731n;

    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    private final class a implements InterfaceC1176o<E, StringBuilder> {

        /* JADX INFO: renamed from: xd.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
        public /* synthetic */ class C0586a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f49733a;

            static {
                int[] iArr = new int[E.values().length];
                try {
                    iArr[E.PRETTY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[E.DEBUG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[E.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f49733a = iArr;
            }
        }

        public a() {
        }

        private final void t(Z z10, StringBuilder sb2, String str) throws IOException {
            int i10 = C0586a.f49733a[u.this.P0().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    p(z10, sb2);
                    return;
                } else {
                    if (i10 != 3) {
                        throw new l();
                    }
                    return;
                }
            }
            u.this.w1(z10, sb2);
            sb2.append(str + " for ");
            u uVar = u.this;
            a0 a0VarB0 = z10.B0();
            kotlin.jvm.internal.l.f(a0VarB0, "getCorrespondingProperty(...)");
            uVar.h2(a0VarB0, sb2);
        }

        public void A(u0 descriptor, StringBuilder builder) {
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
            kotlin.jvm.internal.l.g(builder, "builder");
            u.this.B2(descriptor, true, builder, true);
        }

        @Override // Vc.InterfaceC1176o
        public /* bridge */ /* synthetic */ E a(W w10, StringBuilder sb2) {
            s(w10, sb2);
            return E.f45250a;
        }

        @Override // Vc.InterfaceC1176o
        public /* bridge */ /* synthetic */ E b(c0 c0Var, StringBuilder sb2) throws IOException {
            w(c0Var, sb2);
            return E.f45250a;
        }

        @Override // Vc.InterfaceC1176o
        public /* bridge */ /* synthetic */ E c(b0 b0Var, StringBuilder sb2) throws IOException {
            v(b0Var, sb2);
            return E.f45250a;
        }

        @Override // Vc.InterfaceC1176o
        public /* bridge */ /* synthetic */ E d(InterfaceC1173l interfaceC1173l, StringBuilder sb2) throws IOException {
            o(interfaceC1173l, sb2);
            return E.f45250a;
        }

        @Override // Vc.InterfaceC1176o
        public /* bridge */ /* synthetic */ E e(InterfaceC1186z interfaceC1186z, StringBuilder sb2) throws IOException {
            p(interfaceC1186z, sb2);
            return E.f45250a;
        }

        @Override // Vc.InterfaceC1176o
        public /* bridge */ /* synthetic */ E f(InterfaceC1166e interfaceC1166e, StringBuilder sb2) throws IOException {
            n(interfaceC1166e, sb2);
            return E.f45250a;
        }

        @Override // Vc.InterfaceC1176o
        public /* bridge */ /* synthetic */ E g(a0 a0Var, StringBuilder sb2) throws IOException {
            u(a0Var, sb2);
            return E.f45250a;
        }

        @Override // Vc.InterfaceC1176o
        public /* bridge */ /* synthetic */ E h(d0 d0Var, StringBuilder sb2) {
            x(d0Var, sb2);
            return E.f45250a;
        }

        @Override // Vc.InterfaceC1176o
        public /* bridge */ /* synthetic */ E i(I i10, StringBuilder sb2) {
            q(i10, sb2);
            return E.f45250a;
        }

        @Override // Vc.InterfaceC1176o
        public /* bridge */ /* synthetic */ E j(m0 m0Var, StringBuilder sb2) {
            y(m0Var, sb2);
            return E.f45250a;
        }

        @Override // Vc.InterfaceC1176o
        public /* bridge */ /* synthetic */ E k(n0 n0Var, StringBuilder sb2) {
            z(n0Var, sb2);
            return E.f45250a;
        }

        @Override // Vc.InterfaceC1176o
        public /* bridge */ /* synthetic */ E l(O o10, StringBuilder sb2) {
            r(o10, sb2);
            return E.f45250a;
        }

        @Override // Vc.InterfaceC1176o
        public /* bridge */ /* synthetic */ E m(u0 u0Var, StringBuilder sb2) {
            A(u0Var, sb2);
            return E.f45250a;
        }

        public void n(InterfaceC1166e descriptor, StringBuilder builder) throws IOException {
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
            kotlin.jvm.internal.l.g(builder, "builder");
            u.this.C1(descriptor, builder);
        }

        public void o(InterfaceC1173l constructorDescriptor, StringBuilder builder) throws IOException {
            kotlin.jvm.internal.l.g(constructorDescriptor, "constructorDescriptor");
            kotlin.jvm.internal.l.g(builder, "builder");
            u.this.H1(constructorDescriptor, builder);
        }

        public void p(InterfaceC1186z descriptor, StringBuilder builder) throws IOException {
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
            kotlin.jvm.internal.l.g(builder, "builder");
            u.this.P1(descriptor, builder);
        }

        public void q(I descriptor, StringBuilder builder) {
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
            kotlin.jvm.internal.l.g(builder, "builder");
            u.this.Z1(descriptor, builder, true);
        }

        public void r(O descriptor, StringBuilder builder) {
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
            kotlin.jvm.internal.l.g(builder, "builder");
            u.this.d2(descriptor, builder);
        }

        public void s(W descriptor, StringBuilder builder) {
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
            kotlin.jvm.internal.l.g(builder, "builder");
            u.this.f2(descriptor, builder);
        }

        public void u(a0 descriptor, StringBuilder builder) throws IOException {
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
            kotlin.jvm.internal.l.g(builder, "builder");
            u.this.h2(descriptor, builder);
        }

        public void v(b0 descriptor, StringBuilder builder) throws IOException {
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
            kotlin.jvm.internal.l.g(builder, "builder");
            t(descriptor, builder, "getter");
        }

        public void w(c0 descriptor, StringBuilder builder) throws IOException {
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
            kotlin.jvm.internal.l.g(builder, "builder");
            t(descriptor, builder, "setter");
        }

        public void x(d0 descriptor, StringBuilder builder) {
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
            kotlin.jvm.internal.l.g(builder, "builder");
            builder.append(descriptor.getName());
        }

        public void y(m0 descriptor, StringBuilder builder) {
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
            kotlin.jvm.internal.l.g(builder, "builder");
            u.this.q2(descriptor, builder);
        }

        public void z(n0 descriptor, StringBuilder builder) {
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
            kotlin.jvm.internal.l.g(builder, "builder");
            u.this.w2(descriptor, builder, true);
        }
    }

    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f49735b;

        static {
            int[] iArr = new int[F.values().length];
            try {
                iArr[F.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[F.HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f49734a = iArr;
            int[] iArr2 = new int[D.values().length];
            try {
                iArr2[D.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[D.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[D.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f49735b = iArr2;
        }
    }

    public u(z options) {
        kotlin.jvm.internal.l.g(options, "options");
        this.f49730m = options;
        options.p0();
        this.f49731n = h.a(new o(this));
    }

    static /* synthetic */ void A1(u uVar, StringBuilder sb2, Wc.a aVar, e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            eVar = null;
        }
        uVar.z1(sb2, aVar, eVar);
    }

    static /* synthetic */ void A2(u uVar, v0 v0Var, StringBuilder sb2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        uVar.z2(v0Var, sb2, z10);
    }

    private final void B1(InterfaceC1170i interfaceC1170i, StringBuilder sb2) {
        List<n0> listV = interfaceC1170i.v();
        kotlin.jvm.internal.l.f(listV, "getDeclaredTypeParameters(...)");
        List<n0> parameters = interfaceC1170i.l().getParameters();
        kotlin.jvm.internal.l.f(parameters, "getParameters(...)");
        if (j1() && interfaceC1170i.K() && parameters.size() > listV.size()) {
            sb2.append(" /*captured type parameters: ");
            x2(sb2, parameters.subList(listV.size(), parameters.size()));
            sb2.append("*/");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0060  */
    public final void B2(u0 u0Var, boolean z10, StringBuilder sb2, boolean z11) {
        boolean z12;
        if (z11) {
            sb2.append(S1("value-parameter"));
            sb2.append(" ");
        }
        if (j1()) {
            sb2.append("/*");
            sb2.append(u0Var.getIndex());
            sb2.append("*/ ");
        }
        A1(this, sb2, u0Var, null, 2, null);
        Y1(sb2, u0Var.X(), "crossinline");
        Y1(sb2, u0Var.U(), "noinline");
        boolean z13 = false;
        if (Y0()) {
            InterfaceC1162a interfaceC1162aB = u0Var.b();
            InterfaceC1165d interfaceC1165d = interfaceC1162aB instanceof InterfaceC1165d ? (InterfaceC1165d) interfaceC1162aB : null;
            if (interfaceC1165d == null || !interfaceC1165d.A()) {
                z12 = false;
            } else {
                z12 = true;
            }
        } else {
            z12 = false;
        }
        if (z12) {
            Y1(sb2, v0(), "actual");
        }
        D2(u0Var, z10, sb2, z11, z12);
        if (B0() != null) {
            if (p() ? u0Var.s0() : Cd.e.f(u0Var)) {
                z13 = true;
            }
        }
        if (z13) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(" = ");
            Function1<u0, String> function1B0 = B0();
            kotlin.jvm.internal.l.d(function1B0);
            sb3.append(function1B0.invoke(u0Var));
            sb2.append(sb3.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C1(InterfaceC1166e interfaceC1166e, StringBuilder sb2) throws IOException {
        InterfaceC1165d interfaceC1165dN;
        boolean z10 = interfaceC1166e.i() == EnumC1167f.ENUM_ENTRY;
        if (!d1()) {
            List<d0> listG0 = interfaceC1166e.G0();
            kotlin.jvm.internal.l.f(listG0, "getContextReceivers(...)");
            J1(listG0, sb2);
            A1(this, sb2, interfaceC1166e, null, 2, null);
            if (!z10) {
                AbstractC1181u visibility = interfaceC1166e.getVisibility();
                kotlin.jvm.internal.l.f(visibility, "getVisibility(...)");
                E2(visibility, sb2);
            }
            if ((interfaceC1166e.i() != EnumC1167f.INTERFACE || interfaceC1166e.m() != F.ABSTRACT) && (!interfaceC1166e.i().d() || interfaceC1166e.m() != F.FINAL)) {
                F fM = interfaceC1166e.m();
                kotlin.jvm.internal.l.f(fM, "getModality(...)");
                W1(fM, sb2, r1(interfaceC1166e));
            }
            U1(interfaceC1166e, sb2);
            Y1(sb2, I0().contains(v.INNER) && interfaceC1166e.K(), "inner");
            Y1(sb2, I0().contains(v.DATA) && interfaceC1166e.I0(), "data");
            Y1(sb2, I0().contains(v.INLINE) && interfaceC1166e.isInline(), "inline");
            Y1(sb2, I0().contains(v.VALUE) && interfaceC1166e.o(), "value");
            Y1(sb2, I0().contains(v.FUN) && interfaceC1166e.C(), "fun");
            D1(interfaceC1166e, sb2);
        }
        if (i.x(interfaceC1166e)) {
            F1(interfaceC1166e, sb2);
        } else {
            if (!d1()) {
                m2(sb2);
            }
            Z1(interfaceC1166e, sb2, true);
        }
        if (z10) {
            return;
        }
        List<n0> listV = interfaceC1166e.v();
        kotlin.jvm.internal.l.f(listV, "getDeclaredTypeParameters(...)");
        y2(listV, sb2, false);
        B1(interfaceC1166e, sb2);
        if (!interfaceC1166e.i().d() && z0() && (interfaceC1165dN = interfaceC1166e.N()) != null) {
            sb2.append(" ");
            A1(this, sb2, interfaceC1165dN, null, 2, null);
            AbstractC1181u visibility2 = interfaceC1165dN.getVisibility();
            kotlin.jvm.internal.l.f(visibility2, "getVisibility(...)");
            E2(visibility2, sb2);
            sb2.append(S1("constructor"));
            List<u0> listH = interfaceC1165dN.h();
            kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
            C2(listH, interfaceC1165dN.F(), sb2);
        }
        n2(interfaceC1166e, sb2);
        F2(listV, sb2);
    }

    private final void C2(Collection<? extends u0> collection, boolean z10, StringBuilder sb2) {
        boolean zH2 = H2(z10);
        int size = collection.size();
        i1().c(size, sb2);
        int i10 = 0;
        for (u0 u0Var : collection) {
            i1().b(u0Var, i10, size, sb2);
            B2(u0Var, zH2, sb2, false);
            i1().a(u0Var, i10, size, sb2);
            i10++;
        }
        i1().d(size, sb2);
    }

    private final void D1(InterfaceC1166e interfaceC1166e, StringBuilder sb2) {
        sb2.append(S1(n.f49710a.a(interfaceC1166e)));
    }

    private final void D2(v0 v0Var, boolean z10, StringBuilder sb2, boolean z11, boolean z12) {
        U type = v0Var.getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        u0 u0Var = v0Var instanceof u0 ? (u0) v0Var : null;
        U uI0 = u0Var != null ? u0Var.i0() : null;
        U u10 = uI0 == null ? type : uI0;
        Y1(sb2, uI0 != null, "vararg");
        if (z12 || (z11 && !d1())) {
            z2(v0Var, sb2, z12);
        }
        if (z10) {
            Z1(v0Var, sb2, z11);
            sb2.append(": ");
        }
        sb2.append(U(u10));
        R1(v0Var, sb2);
        if (!j1() || uI0 == null) {
            return;
        }
        sb2.append(" /*");
        sb2.append(U(type));
        sb2.append("*/");
    }

    private final u E0() {
        return (u) this.f49731n.getValue();
    }

    private final boolean E2(AbstractC1181u abstractC1181u, StringBuilder sb2) {
        if (!I0().contains(v.VISIBILITY)) {
            return false;
        }
        if (J0()) {
            abstractC1181u = abstractC1181u.f();
        }
        if (!X0() && kotlin.jvm.internal.l.c(abstractC1181u, C1180t.f10143l)) {
            return false;
        }
        sb2.append(S1(abstractC1181u.c()));
        sb2.append(" ");
        return true;
    }

    private final void F1(InterfaceC1174m interfaceC1174m, StringBuilder sb2) {
        if (S0()) {
            if (d1()) {
                sb2.append("companion object");
            }
            m2(sb2);
            InterfaceC1174m interfaceC1174mB = interfaceC1174m.b();
            if (interfaceC1174mB != null) {
                sb2.append("of ");
                f name = interfaceC1174mB.getName();
                kotlin.jvm.internal.l.f(name, "getName(...)");
                sb2.append(T(name, false));
            }
        }
        if (j1() || !kotlin.jvm.internal.l.c(interfaceC1174m.getName(), p323ud.h.f47564d)) {
            if (!d1()) {
                m2(sb2);
            }
            f name2 = interfaceC1174m.getName();
            kotlin.jvm.internal.l.f(name2, "getName(...)");
            sb2.append(T(name2, true));
        }
    }

    private final void F2(List<? extends n0> list, StringBuilder sb2) throws IOException {
        if (o1()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        for (n0 n0Var : list) {
            List<U> upperBounds = n0Var.getUpperBounds();
            kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
            for (U u10 : C3181o.a0(upperBounds, 1)) {
                StringBuilder sb3 = new StringBuilder();
                f name = n0Var.getName();
                kotlin.jvm.internal.l.f(name, "getName(...)");
                sb3.append(T(name, false));
                sb3.append(" : ");
                kotlin.jvm.internal.l.d(u10);
                sb3.append(U(u10));
                arrayList.add(sb3.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb2.append(" ");
        sb2.append(S1("where"));
        sb2.append(" ");
        y.m0(arrayList, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
    }

    private final String G1(g<?> gVar) {
        Function1<g<?>, String> function1P = this.f49730m.P();
        if (function1P != null) {
            return function1P.invoke(gVar);
        }
        if (gVar instanceof C0655b) {
            List<? extends g<?>> listB = ((C0655b) gVar).b();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                String strG1 = G1((g) it.next());
                if (strG1 != null) {
                    arrayList.add(strG1);
                }
            }
            return C3181o.p0(arrayList, ", ", "{", "}", 0, null, null, 56, null);
        }
        if (gVar instanceof C0654a) {
            return Zd.l.q0(n.Q(this, ((C0654a) gVar).b(), null, 2, null), "@");
        }
        if (!(gVar instanceof t)) {
            return gVar.toString();
        }
        t.b bVarB = ((t) gVar).b();
        if (bVarB instanceof t.b.a) {
            return ((t.b.a) bVarB).a() + "::class";
        }
        if (!(bVarB instanceof t.b.C0007b)) {
            throw new l();
        }
        t.b.C0007b c0007b = (t.b.C0007b) bVarB;
        String strB = c0007b.b().a().b();
        kotlin.jvm.internal.l.f(strB, "asString(...)");
        for (int i10 = 0; i10 < c0007b.a(); i10++) {
            strB = "kotlin.Array<" + strB + '>';
        }
        return strB + "::class";
    }

    private final boolean G2(U u10) {
        if (Sc.i.p(u10)) {
            List<E0> listL0 = u10.L0();
            if (listL0 == null || !listL0.isEmpty()) {
                Iterator<T> it = listL0.iterator();
                while (it.hasNext()) {
                    if (((E0) it.next()).b()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    public final void H1(InterfaceC1173l interfaceC1173l, StringBuilder sb2) throws IOException {
        boolean z10;
        InterfaceC1165d interfaceC1165dN;
        A1(this, sb2, interfaceC1173l, null, 2, null);
        if (this.f49730m.X() || interfaceC1173l.B().m() != F.SEALED) {
            AbstractC1181u visibility = interfaceC1173l.getVisibility();
            kotlin.jvm.internal.l.f(visibility, "getVisibility(...)");
            if (E2(visibility, sb2)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        T1(interfaceC1173l, sb2);
        boolean z11 = U0() || !interfaceC1173l.A() || z10;
        if (z11) {
            sb2.append(S1("constructor"));
        }
        InterfaceC1170i interfaceC1170iB = interfaceC1173l.b();
        kotlin.jvm.internal.l.f(interfaceC1170iB, "getContainingDeclaration(...)");
        if (b1()) {
            if (z11) {
                sb2.append(" ");
            }
            Z1(interfaceC1170iB, sb2, true);
            List<n0> typeParameters = interfaceC1173l.getTypeParameters();
            kotlin.jvm.internal.l.f(typeParameters, "getTypeParameters(...)");
            y2(typeParameters, sb2, false);
        }
        List<u0> listH = interfaceC1173l.h();
        kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
        C2(listH, interfaceC1173l.F(), sb2);
        if (T0() && !interfaceC1173l.A() && (interfaceC1170iB instanceof InterfaceC1166e) && (interfaceC1165dN = ((InterfaceC1166e) interfaceC1170iB).N()) != null) {
            List<u0> listH2 = interfaceC1165dN.h();
            kotlin.jvm.internal.l.f(listH2, "getValueParameters(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : listH2) {
                u0 u0Var = (u0) obj;
                if (!u0Var.s0() && u0Var.i0() == null) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                sb2.append(" : ");
                sb2.append(S1("this"));
                sb2.append(C3181o.p0(arrayList, ", ", "(", ")", 0, null, r.f49727q, 24, null));
            }
        }
        if (b1()) {
            List<n0> typeParameters2 = interfaceC1173l.getTypeParameters();
            kotlin.jvm.internal.l.f(typeParameters2, "getTypeParameters(...)");
            F2(typeParameters2, sb2);
        }
    }

    private final boolean H2(boolean z10) {
        int i10 = b.f49735b[M0().ordinal()];
        if (i10 == 1) {
            return true;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                throw new l();
            }
        } else if (!z10) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence I1(u0 u0Var) {
        return "";
    }

    private final void J1(List<? extends d0> list, StringBuilder sb2) {
        if (list.isEmpty()) {
            return;
        }
        sb2.append("context(");
        int i10 = 0;
        for (d0 d0Var : list) {
            int i11 = i10 + 1;
            z1(sb2, d0Var, e.RECEIVER);
            U type = d0Var.getType();
            kotlin.jvm.internal.l.f(type, "getType(...)");
            sb2.append(N1(type));
            if (i10 == C3181o.n(list)) {
                sb2.append(") ");
            } else {
                sb2.append(", ");
            }
            i10 = i11;
        }
    }

    private final void K1(StringBuilder sb2, U u10) {
        A1(this, sb2, u10, null, 2, null);
        C0911z c0911z = u10 instanceof C0911z ? (C0911z) u10 : null;
        AbstractC0880f0 abstractC0880f0Z0 = c0911z != null ? c0911z.Z0() : null;
        if (Y.a(u10)) {
            if (d.z(u10) && O0()) {
                sb2.append(L1(Od.l.f6824a.p(u10)));
            } else {
                if (!(u10 instanceof Od.i) || H0()) {
                    sb2.append(u10.N0().toString());
                } else {
                    sb2.append(((Od.i) u10).W0());
                }
                sb2.append(r2(u10.L0()));
            }
        } else if (u10 instanceof C0898o0) {
            sb2.append(((C0898o0) u10).W0().toString());
        } else if (abstractC0880f0Z0 instanceof C0898o0) {
            sb2.append(((C0898o0) abstractC0880f0Z0).W0().toString());
        } else {
            v2(this, sb2, u10, null, 2, null);
            E e10 = E.f45250a;
        }
        if (u10.O0()) {
            sb2.append("?");
        }
        if (C0888j0.c(u10)) {
            sb2.append(" & Any");
        }
    }

    private final String L1(String str) {
        int i10 = b.f49734a[e1().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 != 2) {
            throw new l();
        }
        return "<font color=red><b>" + str + "</b></font>";
    }

    private final void M1(StringBuilder sb2, C0869a c0869a) {
        F fE1 = e1();
        F f10 = F.HTML;
        if (fE1 == f10) {
            sb2.append("<font color=\"808080\"><i>");
        }
        sb2.append(" /* ");
        sb2.append("= ");
        b2(sb2, c0869a.S());
        sb2.append(" */");
        if (e1() == f10) {
            sb2.append("</i></font>");
        }
    }

    private final String N1(U u10) {
        String strU = U(u10);
        if ((!G2(u10) || M0.l(u10)) && !(u10 instanceof C0911z)) {
            return strU;
        }
        return '(' + strU + ')';
    }

    private final String O1(List<f> list) {
        return s0(G.c(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P1(InterfaceC1186z interfaceC1186z, StringBuilder sb2) throws IOException {
        if (!d1()) {
            if (!c1()) {
                List<d0> listO0 = interfaceC1186z.o0();
                kotlin.jvm.internal.l.f(listO0, "getContextReceiverParameters(...)");
                J1(listO0, sb2);
                A1(this, sb2, interfaceC1186z, null, 2, null);
                AbstractC1181u visibility = interfaceC1186z.getVisibility();
                kotlin.jvm.internal.l.f(visibility, "getVisibility(...)");
                E2(visibility, sb2);
                X1(interfaceC1186z, sb2);
                if (F0()) {
                    U1(interfaceC1186z, sb2);
                }
                c2(interfaceC1186z, sb2);
                if (F0()) {
                    x1(interfaceC1186z, sb2);
                } else {
                    p2(interfaceC1186z, sb2);
                }
                T1(interfaceC1186z, sb2);
                if (j1()) {
                    if (interfaceC1186z.w0()) {
                        sb2.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (interfaceC1186z.C0()) {
                        sb2.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            sb2.append(S1("fun"));
            sb2.append(" ");
            List<n0> typeParameters = interfaceC1186z.getTypeParameters();
            kotlin.jvm.internal.l.f(typeParameters, "getTypeParameters(...)");
            y2(typeParameters, sb2, true);
            j2(interfaceC1186z, sb2);
        }
        Z1(interfaceC1186z, sb2, true);
        List<u0> listH = interfaceC1186z.h();
        kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
        C2(listH, interfaceC1186z.F(), sb2);
        k2(interfaceC1186z, sb2);
        U returnType = interfaceC1186z.getReturnType();
        if (!m1() && (h1() || returnType == null || !j.C0(returnType))) {
            sb2.append(": ");
            sb2.append(returnType == null ? "[NULL]" : U(returnType));
        }
        List<n0> typeParameters2 = interfaceC1186z.getTypeParameters();
        kotlin.jvm.internal.l.f(typeParameters2, "getTypeParameters(...)");
        F2(typeParameters2, sb2);
    }

    private final void Q1(StringBuilder sb2, U u10) {
        f fVarD;
        int length = sb2.length();
        A1(E0(), sb2, u10, null, 2, null);
        boolean z10 = sb2.length() != length;
        U uK = Sc.i.k(u10);
        List<U> listE = Sc.i.e(u10);
        boolean zR = Sc.i.r(u10);
        boolean zO0 = u10.O0();
        boolean z11 = zO0 || (z10 && uK != null);
        if (z11) {
            if (zR) {
                sb2.insert(length, '(');
            } else {
                if (z10) {
                    Zd.a.c(Zd.l.c1(sb2));
                    if (sb2.charAt(Zd.l.T(sb2) - 1) != ')') {
                        sb2.insert(Zd.l.T(sb2), "()");
                    }
                }
                sb2.append("(");
            }
        }
        if (!listE.isEmpty()) {
            sb2.append("context(");
            Iterator<U> it = listE.subList(0, C3181o.n(listE)).iterator();
            while (it.hasNext()) {
                a2(sb2, it.next());
                sb2.append(", ");
            }
            a2(sb2, (U) C3181o.r0(listE));
            sb2.append(") ");
        }
        Y1(sb2, zR, "suspend");
        if (uK != null) {
            boolean z12 = (G2(uK) && !uK.O0()) || q1(uK) || (uK instanceof C0911z);
            if (z12) {
                sb2.append("(");
            }
            a2(sb2, uK);
            if (z12) {
                sb2.append(")");
            }
            sb2.append(".");
        }
        sb2.append("(");
        if (!Sc.i.n(u10) || u10.L0().size() > 1) {
            int i10 = 0;
            for (E0 e10 : Sc.i.m(u10)) {
                int i11 = i10 + 1;
                if (i10 > 0) {
                    sb2.append(", ");
                }
                if (N0()) {
                    U type = e10.getType();
                    kotlin.jvm.internal.l.f(type, "getType(...)");
                    fVarD = Sc.i.d(type);
                } else {
                    fVarD = null;
                }
                if (fVarD != null) {
                    sb2.append(T(fVarD, false));
                    sb2.append(": ");
                }
                sb2.append(V(e10));
                i10 = i11;
            }
        } else {
            sb2.append("???");
        }
        sb2.append(") ");
        sb2.append(r0());
        sb2.append(" ");
        a2(sb2, Sc.i.l(u10));
        if (z11) {
            sb2.append(")");
        }
        if (zO0) {
            sb2.append("?");
        }
    }

    private final void R1(v0 v0Var, StringBuilder sb2) {
        g<?> gVarT;
        String strG1;
        if (!G0() || (gVarT = v0Var.T()) == null || (strG1 = G1(gVarT)) == null) {
            return;
        }
        sb2.append(" = ");
        sb2.append(s0(strG1));
    }

    private final String S1(String str) {
        int i10 = b.f49734a[e1().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 != 2) {
            throw new l();
        }
        if (y0()) {
            return str;
        }
        return "<b>" + str + "</b>";
    }

    private final void T1(InterfaceC1163b interfaceC1163b, StringBuilder sb2) {
        if (I0().contains(v.MEMBER_KIND) && j1() && interfaceC1163b.i() != InterfaceC1163b.a.DECLARATION) {
            sb2.append("/*");
            sb2.append(Ud.a.f(interfaceC1163b.i().name()));
            sb2.append("*/ ");
        }
    }

    private final void U1(Vc.E e10, StringBuilder sb2) {
        Y1(sb2, e10.isExternal(), "external");
        boolean z10 = false;
        Y1(sb2, I0().contains(v.EXPECT) && e10.J(), "expect");
        if (I0().contains(v.ACTUAL) && e10.E0()) {
            z10 = true;
        }
        Y1(sb2, z10, "actual");
    }

    private final void W1(F f10, StringBuilder sb2, F f11) {
        if (W0() || f10 != f11) {
            Y1(sb2, I0().contains(v.MODALITY), Ud.a.f(f10.name()));
        }
    }

    private final void X1(InterfaceC1163b interfaceC1163b, StringBuilder sb2) {
        if (i.J(interfaceC1163b) && interfaceC1163b.m() == F.FINAL) {
            return;
        }
        if (L0() == C.RENDER_OVERRIDE && interfaceC1163b.m() == F.OPEN && u1(interfaceC1163b)) {
            return;
        }
        F fM = interfaceC1163b.m();
        kotlin.jvm.internal.l.f(fM, "getModality(...)");
        W1(fM, sb2, r1(interfaceC1163b));
    }

    private final void Y1(StringBuilder sb2, boolean z10, String str) {
        if (z10) {
            sb2.append(S1(str));
            sb2.append(" ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z1(InterfaceC1174m interfaceC1174m, StringBuilder sb2, boolean z10) {
        f name = interfaceC1174m.getName();
        kotlin.jvm.internal.l.f(name, "getName(...)");
        sb2.append(T(name, z10));
    }

    private final void a2(StringBuilder sb2, U u10) {
        P0 p0Q0 = u10.Q0();
        C0869a c0869a = p0Q0 instanceof C0869a ? (C0869a) p0Q0 : null;
        if (c0869a == null) {
            b2(sb2, u10);
            return;
        }
        if (Z0()) {
            b2(sb2, c0869a.S());
            if (R0()) {
                v1(sb2, c0869a);
                return;
            }
            return;
        }
        b2(sb2, c0869a.Z0());
        if (a1()) {
            M1(sb2, c0869a);
        }
    }

    private final void b2(StringBuilder sb2, U u10) {
        if ((u10 instanceof R0) && p() && !((R0) u10).S0()) {
            sb2.append("<Not computed yet>");
            return;
        }
        P0 p0Q0 = u10.Q0();
        if (p0Q0 instanceof K) {
            sb2.append(((K) p0Q0).X0(this, this));
        } else {
            if (!(p0Q0 instanceof AbstractC0880f0)) {
                throw new l();
            }
            l2(sb2, (AbstractC0880f0) p0Q0);
        }
    }

    private final void c2(InterfaceC1163b interfaceC1163b, StringBuilder sb2) {
        if (I0().contains(v.OVERRIDE) && u1(interfaceC1163b) && L0() != C.RENDER_OPEN) {
            Y1(sb2, true, "override");
            if (j1()) {
                sb2.append("/*");
                sb2.append(interfaceC1163b.e().size());
                sb2.append("*/ ");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d2(O o10, StringBuilder sb2) {
        e2(o10.d(), "package-fragment", sb2);
        if (p()) {
            sb2.append(" in ");
            Z1(o10.b(), sb2, false);
        }
    }

    private final void e2(c cVar, String str, StringBuilder sb2) {
        sb2.append(S1(str));
        p323ud.d dVarJ = cVar.j();
        kotlin.jvm.internal.l.f(dVarJ, "toUnsafe(...)");
        String strS = S(dVarJ);
        if (strS.length() > 0) {
            sb2.append(" ");
            sb2.append(strS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f2(W w10, StringBuilder sb2) {
        e2(w10.d(), "package", sb2);
        if (p()) {
            sb2.append(" in context of ");
            Z1(w10.t0(), sb2, false);
        }
    }

    private final void g2(StringBuilder sb2, Vc.Y y10) {
        Vc.Y yC = y10.c();
        if (yC != null) {
            g2(sb2, yC);
            sb2.append('.');
            f name = y10.b().getName();
            kotlin.jvm.internal.l.f(name, "getName(...)");
            sb2.append(T(name, false));
        } else {
            y0 y0VarL = y10.b().l();
            kotlin.jvm.internal.l.f(y0VarL, "getTypeConstructor(...)");
            sb2.append(s2(y0VarL));
        }
        sb2.append(r2(y10.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h2(a0 a0Var, StringBuilder sb2) throws IOException {
        if (!d1()) {
            if (!c1()) {
                List<d0> listO0 = a0Var.o0();
                kotlin.jvm.internal.l.f(listO0, "getContextReceiverParameters(...)");
                J1(listO0, sb2);
                i2(a0Var, sb2);
                AbstractC1181u visibility = a0Var.getVisibility();
                kotlin.jvm.internal.l.f(visibility, "getVisibility(...)");
                E2(visibility, sb2);
                boolean z10 = false;
                Y1(sb2, I0().contains(v.CONST) && a0Var.y(), "const");
                U1(a0Var, sb2);
                X1(a0Var, sb2);
                c2(a0Var, sb2);
                if (I0().contains(v.LATEINIT) && a0Var.p0()) {
                    z10 = true;
                }
                Y1(sb2, z10, "lateinit");
                T1(a0Var, sb2);
            }
            A2(this, a0Var, sb2, false, 4, null);
            List<n0> typeParameters = a0Var.getTypeParameters();
            kotlin.jvm.internal.l.f(typeParameters, "getTypeParameters(...)");
            y2(typeParameters, sb2, true);
            j2(a0Var, sb2);
        }
        Z1(a0Var, sb2, true);
        sb2.append(": ");
        U type = a0Var.getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        sb2.append(U(type));
        k2(a0Var, sb2);
        R1(a0Var, sb2);
        List<n0> typeParameters2 = a0Var.getTypeParameters();
        kotlin.jvm.internal.l.f(typeParameters2, "getTypeParameters(...)");
        F2(typeParameters2, sb2);
    }

    private final void i2(a0 a0Var, StringBuilder sb2) {
        if (I0().contains(v.ANNOTATIONS)) {
            A1(this, sb2, a0Var, null, 2, null);
            InterfaceC1183w interfaceC1183wN0 = a0Var.n0();
            if (interfaceC1183wN0 != null) {
                z1(sb2, interfaceC1183wN0, e.FIELD);
            }
            InterfaceC1183w interfaceC1183wK0 = a0Var.k0();
            if (interfaceC1183wK0 != null) {
                z1(sb2, interfaceC1183wK0, e.PROPERTY_DELEGATE_FIELD);
            }
            if (P0() == E.NONE) {
                b0 b0VarF = a0Var.f();
                if (b0VarF != null) {
                    z1(sb2, b0VarF, e.PROPERTY_GETTER);
                }
                c0 c0VarG = a0Var.g();
                if (c0VarG != null) {
                    z1(sb2, c0VarG, e.PROPERTY_SETTER);
                    List<u0> listH = c0VarG.h();
                    kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
                    u0 u0Var = (u0) C3181o.D0(listH);
                    kotlin.jvm.internal.l.d(u0Var);
                    z1(sb2, u0Var, e.SETTER_PARAMETER);
                }
            }
        }
    }

    private final void j2(InterfaceC1162a interfaceC1162a, StringBuilder sb2) {
        d0 d0VarJ0 = interfaceC1162a.j0();
        if (d0VarJ0 != null) {
            z1(sb2, d0VarJ0, e.RECEIVER);
            U type = d0VarJ0.getType();
            kotlin.jvm.internal.l.f(type, "getType(...)");
            sb2.append(N1(type));
            sb2.append(".");
        }
    }

    private final void k2(InterfaceC1162a interfaceC1162a, StringBuilder sb2) {
        d0 d0VarJ0;
        if (Q0() && (d0VarJ0 = interfaceC1162a.j0()) != null) {
            sb2.append(" on ");
            U type = d0VarJ0.getType();
            kotlin.jvm.internal.l.f(type, "getType(...)");
            sb2.append(U(type));
        }
    }

    private final void l2(StringBuilder sb2, AbstractC0880f0 abstractC0880f0) {
        if (kotlin.jvm.internal.l.c(abstractC0880f0, M0.f6085b) || M0.k(abstractC0880f0)) {
            sb2.append("???");
            return;
        }
        if (Od.l.o(abstractC0880f0)) {
            if (!g1()) {
                sb2.append("???");
                return;
            }
            y0 y0VarN0 = abstractC0880f0.N0();
            kotlin.jvm.internal.l.e(y0VarN0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb2.append(L1(((Od.j) y0VarN0).d(0)));
            return;
        }
        if (Y.a(abstractC0880f0)) {
            K1(sb2, abstractC0880f0);
        } else if (G2(abstractC0880f0)) {
            Q1(sb2, abstractC0880f0);
        } else {
            K1(sb2, abstractC0880f0);
        }
    }

    private final void m2(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0 || sb2.charAt(length - 1) != ' ') {
            sb2.append(' ');
        }
    }

    private final void n2(InterfaceC1166e interfaceC1166e, StringBuilder sb2) throws IOException {
        if (n1() || j.n0(interfaceC1166e.t())) {
            return;
        }
        Collection<U> collectionR = interfaceC1166e.l().r();
        kotlin.jvm.internal.l.f(collectionR, "getSupertypes(...)");
        if (collectionR.isEmpty()) {
            return;
        }
        if (collectionR.size() == 1 && j.b0(collectionR.iterator().next())) {
            return;
        }
        m2(sb2);
        sb2.append(": ");
        y.m0(collectionR, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new s(this));
    }

    private final void o0(StringBuilder sb2, InterfaceC1174m interfaceC1174m) {
        InterfaceC1174m interfaceC1174mB;
        String name;
        if ((interfaceC1174m instanceof O) || (interfaceC1174m instanceof W) || (interfaceC1174mB = interfaceC1174m.b()) == null || (interfaceC1174mB instanceof I)) {
            return;
        }
        sb2.append(" ");
        sb2.append(V1("defined in"));
        sb2.append(" ");
        p323ud.d dVarM = i.m(interfaceC1174mB);
        kotlin.jvm.internal.l.f(dVarM, "getFqName(...)");
        sb2.append(dVarM.e() ? "root package" : S(dVarM));
        if (l1() && (interfaceC1174mB instanceof O) && (interfaceC1174m instanceof InterfaceC1177p) && (name = ((InterfaceC1177p) interfaceC1174m).j().a().getName()) != null) {
            sb2.append(" ");
            sb2.append(V1("in file"));
            sb2.append(" ");
            sb2.append(name);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence o2(u uVar, U u10) {
        kotlin.jvm.internal.l.d(u10);
        return uVar.U(u10);
    }

    private final void p0(StringBuilder sb2, List<? extends E0> list) throws IOException {
        y.m0(list, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new q(this));
    }

    private final String p1() {
        return s0(">");
    }

    private final void p2(InterfaceC1186z interfaceC1186z, StringBuilder sb2) {
        Y1(sb2, interfaceC1186z.isSuspend(), "suspend");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence q0(u uVar, E0 it) {
        kotlin.jvm.internal.l.g(it, "it");
        if (it.b()) {
            return "*";
        }
        U type = it.getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        String strU = uVar.U(type);
        if (it.a() == Q0.INVARIANT) {
            return strU;
        }
        return it.a() + ' ' + strU;
    }

    private final boolean q1(U u10) {
        return Sc.i.r(u10) || !u10.getAnnotations().isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q2(m0 m0Var, StringBuilder sb2) {
        A1(this, sb2, m0Var, null, 2, null);
        AbstractC1181u visibility = m0Var.getVisibility();
        kotlin.jvm.internal.l.f(visibility, "getVisibility(...)");
        E2(visibility, sb2);
        U1(m0Var, sb2);
        sb2.append(S1("typealias"));
        sb2.append(" ");
        Z1(m0Var, sb2, true);
        List<n0> listV = m0Var.v();
        kotlin.jvm.internal.l.f(listV, "getDeclaredTypeParameters(...)");
        y2(listV, sb2, false);
        B1(m0Var, sb2);
        sb2.append(" = ");
        sb2.append(U(m0Var.d0()));
    }

    private final String r0() {
        int i10 = b.f49734a[e1().ordinal()];
        if (i10 == 1) {
            return s0("->");
        }
        if (i10 == 2) {
            return "&rarr;";
        }
        throw new l();
    }

    private final F r1(Vc.E e10) {
        if (e10 instanceof InterfaceC1166e) {
            return ((InterfaceC1166e) e10).i() == EnumC1167f.INTERFACE ? F.ABSTRACT : F.FINAL;
        }
        InterfaceC1174m interfaceC1174mB = e10.b();
        InterfaceC1166e interfaceC1166e = interfaceC1174mB instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1174mB : null;
        if (interfaceC1166e == null) {
            return F.FINAL;
        }
        if (!(e10 instanceof InterfaceC1163b)) {
            return F.FINAL;
        }
        InterfaceC1163b interfaceC1163b = (InterfaceC1163b) e10;
        Collection<? extends InterfaceC1163b> collectionE = interfaceC1163b.e();
        kotlin.jvm.internal.l.f(collectionE, "getOverriddenDescriptors(...)");
        if (!collectionE.isEmpty() && interfaceC1166e.m() != F.FINAL) {
            return F.OPEN;
        }
        if (interfaceC1166e.i() != EnumC1167f.INTERFACE || kotlin.jvm.internal.l.c(interfaceC1163b.getVisibility(), C1180t.f10132a)) {
            return F.FINAL;
        }
        F fM = interfaceC1163b.m();
        F f10 = F.ABSTRACT;
        return fM == f10 ? f10 : F.OPEN;
    }

    private final String s0(String str) {
        return e1().d(str);
    }

    private final boolean s1(Wc.c cVar) {
        return kotlin.jvm.internal.l.c(cVar.d(), p.a.f8325E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u t0(u uVar) {
        n nVarW = uVar.W(t.f49729q);
        kotlin.jvm.internal.l.e(nVarW, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        return (u) nVarW;
    }

    private final String t1() {
        return s0("<");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object t2(U it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it instanceof C0898o0 ? ((C0898o0) it).W0() : it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E u0(w withOptions) {
        kotlin.jvm.internal.l.g(withOptions, "$this$withOptions");
        withOptions.b(Q.k(withOptions.o(), C3181o.o(p.a.f8321C, p.a.f8323D)));
        return E.f45250a;
    }

    private final boolean u1(InterfaceC1163b interfaceC1163b) {
        return !interfaceC1163b.e().isEmpty();
    }

    private final void u2(StringBuilder sb2, U u10, y0 y0Var) {
        Vc.Y yD = r0.d(u10);
        if (yD != null) {
            g2(sb2, yD);
        } else {
            sb2.append(s2(y0Var));
            sb2.append(r2(u10.L0()));
        }
    }

    private final void v1(StringBuilder sb2, C0869a c0869a) {
        F fE1 = e1();
        F f10 = F.HTML;
        if (fE1 == f10) {
            sb2.append("<font color=\"808080\"><i>");
        }
        sb2.append(" /* ");
        sb2.append("from: ");
        b2(sb2, c0869a.Z0());
        sb2.append(" */");
        if (e1() == f10) {
            sb2.append("</i></font>");
        }
    }

    static /* synthetic */ void v2(u uVar, StringBuilder sb2, U u10, y0 y0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            y0Var = u10.N0();
        }
        uVar.u2(sb2, u10, y0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w1(Z z10, StringBuilder sb2) {
        U1(z10, sb2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w2(n0 n0Var, StringBuilder sb2, boolean z10) {
        if (z10) {
            sb2.append(t1());
        }
        if (j1()) {
            sb2.append("/*");
            sb2.append(n0Var.getIndex());
            sb2.append("*/ ");
        }
        Y1(sb2, n0Var.E(), "reified");
        String strE = n0Var.p().e();
        boolean z11 = true;
        Y1(sb2, strE.length() > 0, strE);
        A1(this, sb2, n0Var, null, 2, null);
        Z1(n0Var, sb2, z10);
        int size = n0Var.getUpperBounds().size();
        if ((size > 1 && !z10) || size == 1) {
            U next = n0Var.getUpperBounds().iterator().next();
            if (!j.j0(next)) {
                sb2.append(" : ");
                kotlin.jvm.internal.l.d(next);
                sb2.append(U(next));
            }
        } else if (z10) {
            for (U u10 : n0Var.getUpperBounds()) {
                if (!j.j0(u10)) {
                    if (z11) {
                        sb2.append(" : ");
                    } else {
                        sb2.append(" & ");
                    }
                    kotlin.jvm.internal.l.d(u10);
                    sb2.append(U(u10));
                    z11 = false;
                }
            }
        }
        if (z10) {
            sb2.append(p1());
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    private final void x1(InterfaceC1186z interfaceC1186z, StringBuilder sb2) {
        boolean z10;
        boolean z11 = false;
        if (interfaceC1186z.isOperator()) {
            Collection<? extends InterfaceC1186z> collectionE = interfaceC1186z.e();
            kotlin.jvm.internal.l.f(collectionE, "getOverriddenDescriptors(...)");
            if (!collectionE.isEmpty()) {
                Iterator<T> it = collectionE.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((InterfaceC1186z) it.next()).isOperator()) {
                            if (!w0()) {
                                z10 = false;
                            }
                        }
                    }
                }
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (interfaceC1186z.isInfix()) {
            Collection<? extends InterfaceC1186z> collectionE2 = interfaceC1186z.e();
            kotlin.jvm.internal.l.f(collectionE2, "getOverriddenDescriptors(...)");
            if (collectionE2.isEmpty()) {
                z11 = true;
            } else {
                Iterator<T> it2 = collectionE2.iterator();
                while (it2.hasNext()) {
                    if (((InterfaceC1186z) it2.next()).isInfix()) {
                        if (w0()) {
                            break;
                        }
                    }
                }
                z11 = true;
            }
        }
        Y1(sb2, interfaceC1186z.M(), "tailrec");
        p2(interfaceC1186z, sb2);
        Y1(sb2, interfaceC1186z.isInline(), "inline");
        Y1(sb2, z11, "infix");
        Y1(sb2, z10, "operator");
    }

    private final void x2(StringBuilder sb2, List<? extends n0> list) {
        Iterator<? extends n0> it = list.iterator();
        while (it.hasNext()) {
            w2(it.next(), sb2, false);
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
    }

    private final List<String> y1(Wc.c cVar) {
        InterfaceC1165d interfaceC1165dN;
        List<u0> listH;
        Map<f, g<?>> mapA = cVar.a();
        List listL = null;
        InterfaceC1166e interfaceC1166eL = V0() ? Cd.e.l(cVar) : null;
        if (interfaceC1166eL != null && (interfaceC1165dN = interfaceC1166eL.N()) != null && (listH = interfaceC1165dN.h()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listH) {
                if (((u0) obj).s0()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(C3181o.w(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((u0) it.next()).getName());
            }
            listL = arrayList2;
        }
        if (listL == null) {
            listL = C3181o.l();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listL) {
            if (!mapA.containsKey((f) obj2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(C3181o.w(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((f) it2.next()).d() + " = ...");
        }
        Set<Map.Entry<f, g<?>>> setEntrySet = mapA.entrySet();
        ArrayList arrayList5 = new ArrayList(C3181o.w(setEntrySet, 10));
        Iterator<T> it3 = setEntrySet.iterator();
        while (it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it3.next();
            f fVar = (f) entry.getKey();
            g<?> gVar = (g) entry.getValue();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(fVar.d());
            sb2.append(" = ");
            sb2.append(!listL.contains(fVar) ? G1(gVar) : "...");
            arrayList5.add(sb2.toString());
        }
        return C3181o.I0(C3181o.z0(arrayList4, arrayList5));
    }

    private final void y2(List<? extends n0> list, StringBuilder sb2, boolean z10) {
        if (o1() || list.isEmpty()) {
            return;
        }
        sb2.append(t1());
        x2(sb2, list);
        sb2.append(p1());
        if (z10) {
            sb2.append(" ");
        }
    }

    private final void z1(StringBuilder sb2, Wc.a aVar, e eVar) {
        if (I0().contains(v.ANNOTATIONS)) {
            Set<c> setO = aVar instanceof U ? o() : D0();
            Function1<Wc.c, Boolean> function1X0 = x0();
            for (Wc.c cVar : aVar.getAnnotations()) {
                if (!C3181o.Y(setO, cVar.d()) && !s1(cVar) && (function1X0 == null || function1X0.invoke(cVar).booleanValue())) {
                    sb2.append(P(cVar, eVar));
                    if (C0()) {
                        sb2.append('\n');
                        kotlin.jvm.internal.l.f(sb2, "append(...)");
                    } else {
                        sb2.append(" ");
                    }
                }
            }
        }
    }

    private final void z2(v0 v0Var, StringBuilder sb2, boolean z10) {
        if (z10 || !(v0Var instanceof u0)) {
            sb2.append(S1(v0Var.g0() ? "var" : "val"));
            sb2.append(" ");
        }
    }

    public InterfaceC3317b A0() {
        return this.f49730m.B();
    }

    public Function1<u0, String> B0() {
        return this.f49730m.C();
    }

    public boolean C0() {
        return this.f49730m.D();
    }

    public Set<c> D0() {
        return this.f49730m.E();
    }

    public String E1(InterfaceC1169h klass) {
        kotlin.jvm.internal.l.g(klass, "klass");
        return Od.l.m(klass) ? klass.l().toString() : A0().a(klass, this);
    }

    public boolean F0() {
        return this.f49730m.F();
    }

    public boolean G0() {
        return this.f49730m.G();
    }

    public boolean H0() {
        return this.f49730m.H();
    }

    public Set<v> I0() {
        return this.f49730m.I();
    }

    public boolean J0() {
        return this.f49730m.J();
    }

    public final z K0() {
        return this.f49730m;
    }

    public C L0() {
        return this.f49730m.K();
    }

    public D M0() {
        return this.f49730m.L();
    }

    public boolean N0() {
        return this.f49730m.M();
    }

    @Override // p368xd.n
    public String O(InterfaceC1174m declarationDescriptor) {
        kotlin.jvm.internal.l.g(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb2 = new StringBuilder();
        declarationDescriptor.b0(new a(), sb2);
        if (k1()) {
            o0(sb2, declarationDescriptor);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public boolean O0() {
        return this.f49730m.N();
    }

    @Override // p368xd.n
    public String P(Wc.c annotation, e eVar) throws IOException {
        kotlin.jvm.internal.l.g(annotation, "annotation");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        if (eVar != null) {
            sb2.append(eVar.d() + ':');
        }
        U type = annotation.getType();
        sb2.append(U(type));
        if (m()) {
            List<String> listY1 = y1(annotation);
            if (c() || !listY1.isEmpty()) {
                y.m0(listY1, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
            }
        }
        if (j1() && (Y.a(type) || (type.N0().t() instanceof N.b))) {
            sb2.append(" /* annotation class not found */");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public E P0() {
        return this.f49730m.O();
    }

    public boolean Q0() {
        return this.f49730m.Q();
    }

    @Override // p368xd.n
    public String R(String lowerRendered, String upperRendered, j builtIns) {
        kotlin.jvm.internal.l.g(lowerRendered, "lowerRendered");
        kotlin.jvm.internal.l.g(upperRendered, "upperRendered");
        kotlin.jvm.internal.l.g(builtIns, "builtIns");
        if (G.f(lowerRendered, upperRendered)) {
            if (!Zd.l.H(upperRendered, "(", false, 2, null)) {
                return lowerRendered + '!';
            }
            return '(' + lowerRendered + ")!";
        }
        InterfaceC3317b interfaceC3317bA0 = A0();
        InterfaceC1166e interfaceC1166eW = builtIns.w();
        kotlin.jvm.internal.l.f(interfaceC1166eW, "getCollection(...)");
        String strV0 = Zd.l.V0(interfaceC3317bA0.a(interfaceC1166eW, this), "Collection", null, 2, null);
        String strD = G.d(lowerRendered, strV0 + "Mutable", upperRendered, strV0, strV0 + "(Mutable)");
        if (strD != null) {
            return strD;
        }
        String strD2 = G.d(lowerRendered, strV0 + "MutableMap.MutableEntry", upperRendered, strV0 + "Map.Entry", strV0 + "(Mutable)Map.(Mutable)Entry");
        if (strD2 != null) {
            return strD2;
        }
        InterfaceC3317b interfaceC3317bA1 = A0();
        InterfaceC1166e interfaceC1166eJ = builtIns.j();
        kotlin.jvm.internal.l.f(interfaceC1166eJ, "getArray(...)");
        String strV1 = Zd.l.V0(interfaceC3317bA1.a(interfaceC1166eJ, this), "Array", null, 2, null);
        String strD3 = G.d(lowerRendered, strV1 + s0("Array<"), upperRendered, strV1 + s0("Array<out "), strV1 + s0("Array<(out) "));
        if (strD3 != null) {
            return strD3;
        }
        return '(' + lowerRendered + ".." + upperRendered + ')';
    }

    public boolean R0() {
        return this.f49730m.R();
    }

    @Override // p368xd.n
    public String S(p323ud.d fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        List<f> listH = fqName.h();
        kotlin.jvm.internal.l.f(listH, "pathSegments(...)");
        return O1(listH);
    }

    public boolean S0() {
        return this.f49730m.S();
    }

    @Override // p368xd.n
    public String T(f name, boolean z10) {
        kotlin.jvm.internal.l.g(name, "name");
        String strS0 = s0(G.b(name));
        if (!y0() || e1() != F.HTML || !z10) {
            return strS0;
        }
        return "<b>" + strS0 + "</b>";
    }

    public boolean T0() {
        return this.f49730m.T();
    }

    @Override // p368xd.n
    public String U(U type) {
        kotlin.jvm.internal.l.g(type, "type");
        StringBuilder sb2 = new StringBuilder();
        a2(sb2, f1().invoke(type));
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public boolean U0() {
        return this.f49730m.U();
    }

    @Override // p368xd.n
    public String V(E0 typeProjection) throws IOException {
        kotlin.jvm.internal.l.g(typeProjection, "typeProjection");
        StringBuilder sb2 = new StringBuilder();
        p0(sb2, C3181o.e(typeProjection));
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public boolean V0() {
        return this.f49730m.V();
    }

    public String V1(String message) {
        kotlin.jvm.internal.l.g(message, "message");
        int i10 = b.f49734a[e1().ordinal()];
        if (i10 == 1) {
            return message;
        }
        if (i10 != 2) {
            throw new l();
        }
        return "<i>" + message + "</i>";
    }

    public boolean W0() {
        return this.f49730m.W();
    }

    public boolean X0() {
        return this.f49730m.X();
    }

    public boolean Y0() {
        return this.f49730m.Y();
    }

    public boolean Z0() {
        return this.f49730m.Z();
    }

    @Override // p368xd.w
    public void a(InterfaceC3317b interfaceC3317b) {
        kotlin.jvm.internal.l.g(interfaceC3317b, "<set-?>");
        this.f49730m.a(interfaceC3317b);
    }

    public boolean a1() {
        return this.f49730m.a0();
    }

    @Override // p368xd.w
    public void b(Set<c> set) {
        kotlin.jvm.internal.l.g(set, "<set-?>");
        this.f49730m.b(set);
    }

    public boolean b1() {
        return this.f49730m.b0();
    }

    @Override // p368xd.w
    public boolean c() {
        return this.f49730m.c();
    }

    public boolean c1() {
        return this.f49730m.c0();
    }

    @Override // p368xd.w
    public void d(boolean z10) {
        this.f49730m.d(z10);
    }

    public boolean d1() {
        return this.f49730m.d0();
    }

    @Override // p368xd.w
    public void e(Set<? extends v> set) {
        kotlin.jvm.internal.l.g(set, "<set-?>");
        this.f49730m.e(set);
    }

    public F e1() {
        return this.f49730m.e0();
    }

    @Override // p368xd.w
    public void f(boolean z10) {
        this.f49730m.f(z10);
    }

    public Function1<U, U> f1() {
        return this.f49730m.f0();
    }

    @Override // p368xd.w
    public boolean g() {
        return this.f49730m.g();
    }

    public boolean g1() {
        return this.f49730m.g0();
    }

    @Override // p368xd.w
    public void h(boolean z10) {
        this.f49730m.h(z10);
    }

    public boolean h1() {
        return this.f49730m.h0();
    }

    @Override // p368xd.w
    public void i(F f10) {
        kotlin.jvm.internal.l.g(f10, "<set-?>");
        this.f49730m.i(f10);
    }

    public n.b i1() {
        return this.f49730m.i0();
    }

    @Override // p368xd.w
    public void j(boolean z10) {
        this.f49730m.j(z10);
    }

    public boolean j1() {
        return this.f49730m.j0();
    }

    @Override // p368xd.w
    public void k(boolean z10) {
        this.f49730m.k(z10);
    }

    public boolean k1() {
        return this.f49730m.k0();
    }

    @Override // p368xd.w
    public void l(boolean z10) {
        this.f49730m.l(z10);
    }

    public boolean l1() {
        return this.f49730m.l0();
    }

    @Override // p368xd.w
    public boolean m() {
        return this.f49730m.m();
    }

    public boolean m1() {
        return this.f49730m.m0();
    }

    @Override // p368xd.w
    public void n(D d10) {
        kotlin.jvm.internal.l.g(d10, "<set-?>");
        this.f49730m.n(d10);
    }

    public boolean n1() {
        return this.f49730m.n0();
    }

    @Override // p368xd.w
    public Set<c> o() {
        return this.f49730m.o();
    }

    public boolean o1() {
        return this.f49730m.o0();
    }

    @Override // p368xd.w
    public boolean p() {
        return this.f49730m.p();
    }

    @Override // p368xd.w
    public EnumC3316a q() {
        return this.f49730m.q();
    }

    @Override // p368xd.w
    public void r(boolean z10) {
        this.f49730m.r(z10);
    }

    public String r2(List<? extends E0> typeArguments) throws IOException {
        kotlin.jvm.internal.l.g(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(t1());
        p0(sb2, typeArguments);
        sb2.append(p1());
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public String s2(y0 typeConstructor) {
        kotlin.jvm.internal.l.g(typeConstructor, "typeConstructor");
        InterfaceC1169h interfaceC1169hT = typeConstructor.t();
        if ((interfaceC1169hT instanceof n0) || (interfaceC1169hT instanceof InterfaceC1166e) || (interfaceC1169hT instanceof m0)) {
            return E1(interfaceC1169hT);
        }
        if (interfaceC1169hT == null) {
            return typeConstructor instanceof T ? ((T) typeConstructor).j(p.f49725q) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + interfaceC1169hT.getClass()).toString());
    }

    public boolean v0() {
        return this.f49730m.w();
    }

    public boolean w0() {
        return this.f49730m.x();
    }

    public Function1<Wc.c, Boolean> x0() {
        return this.f49730m.y();
    }

    public boolean y0() {
        return this.f49730m.z();
    }

    public boolean z0() {
        return this.f49730m.A();
    }
}
