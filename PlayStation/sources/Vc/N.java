package Vc;

import Md.AbstractC0880f0;
import Md.C0907v;
import Md.Q0;
import Yc.AbstractC1242j;
import Yc.C1248p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p277rc.C3181o;

/* JADX INFO: compiled from: NotFoundClasses.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Ld.n f10083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I f10084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Ld.g<p323ud.c, O> f10085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Ld.g<a, InterfaceC1166e> f10086d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: NotFoundClasses.kt */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p323ud.b f10087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<Integer> f10088b;

        public a(p323ud.b classId, List<Integer> typeParametersCount) {
            kotlin.jvm.internal.l.g(classId, "classId");
            kotlin.jvm.internal.l.g(typeParametersCount, "typeParametersCount");
            this.f10087a = classId;
            this.f10088b = typeParametersCount;
        }

        public final p323ud.b a() {
            return this.f10087a;
        }

        public final List<Integer> b() {
            return this.f10088b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f10087a, aVar.f10087a) && kotlin.jvm.internal.l.c(this.f10088b, aVar.f10088b);
        }

        public int hashCode() {
            return (this.f10087a.hashCode() * 31) + this.f10088b.hashCode();
        }

        public String toString() {
            return "ClassRequest(classId=" + this.f10087a + ", typeParametersCount=" + this.f10088b + ')';
        }
    }

    /* JADX INFO: compiled from: NotFoundClasses.kt */
    public static final class b extends AbstractC1242j {

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private final boolean f10089B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private final List<n0> f10090C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private final C0907v f10091D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ld.n storageManager, InterfaceC1174m container, p323ud.f name, boolean z10, int i10) {
            super(storageManager, container, name, i0.f10124a, false);
            kotlin.jvm.internal.l.g(storageManager, "storageManager");
            kotlin.jvm.internal.l.g(container, "container");
            kotlin.jvm.internal.l.g(name, "name");
            this.f10089B = z10;
            Lc.f fVarP = Lc.g.p(0, i10);
            ArrayList arrayList = new ArrayList(C3181o.w(fVarP, 10));
            Iterator<Integer> it = fVarP.iterator();
            while (it.hasNext()) {
                int iC = ((p277rc.G) it).c();
                Wc.h hVarB = Wc.h.f10353d.b();
                Q0 q10 = Q0.INVARIANT;
                StringBuilder sb2 = new StringBuilder();
                sb2.append('T');
                sb2.append(iC);
                arrayList.add(Yc.U.R0(this, hVarB, false, q10, p323ud.f.j(sb2.toString()), iC, storageManager));
            }
            this.f10090C = arrayList;
            this.f10091D = new C0907v(this, r0.g(this), p277rc.Q.c(Cd.e.s(this).q().i()), storageManager);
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
            return C3181o.l();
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
            return this.f10089B;
        }

        @Override // Vc.InterfaceC1166e
        /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
        public Fd.k.b O() {
            return Fd.k.b.f2600b;
        }

        @Override // Vc.InterfaceC1169h
        /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
        public C0907v l() {
            return this.f10091D;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Yc.z
        /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
        public Fd.k.b Y(Nd.g kotlinTypeRefiner) {
            kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
            return Fd.k.b.f2600b;
        }

        @Override // Vc.InterfaceC1166e
        public InterfaceC1165d N() {
            return null;
        }

        @Override // Vc.InterfaceC1166e
        public InterfaceC1166e Q() {
            return null;
        }

        @Override // Wc.a
        public Wc.h getAnnotations() {
            return Wc.h.f10353d.b();
        }

        @Override // Vc.InterfaceC1166e, Vc.E, Vc.InterfaceC1178q
        public AbstractC1181u getVisibility() {
            AbstractC1181u PUBLIC = C1180t.f10136e;
            kotlin.jvm.internal.l.f(PUBLIC, "PUBLIC");
            return PUBLIC;
        }

        @Override // Vc.InterfaceC1166e
        public EnumC1167f i() {
            return EnumC1167f.CLASS;
        }

        @Override // Yc.AbstractC1242j, Vc.E
        public boolean isExternal() {
            return false;
        }

        @Override // Vc.InterfaceC1166e
        public boolean isInline() {
            return false;
        }

        @Override // Vc.InterfaceC1166e, Vc.E
        public F m() {
            return F.FINAL;
        }

        @Override // Vc.InterfaceC1166e
        public Collection<InterfaceC1165d> n() {
            return p277rc.Q.d();
        }

        @Override // Vc.InterfaceC1166e
        public boolean o() {
            return false;
        }

        public String toString() {
            return "class " + getName() + " (not found)";
        }

        @Override // Vc.InterfaceC1166e, Vc.InterfaceC1170i
        public List<n0> v() {
            return this.f10090C;
        }

        @Override // Vc.InterfaceC1166e
        public boolean x() {
            return false;
        }

        @Override // Vc.InterfaceC1166e
        public s0<AbstractC0880f0> z0() {
            return null;
        }
    }

    public N(Ld.n storageManager, I module) {
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(module, "module");
        this.f10083a = storageManager;
        this.f10084b = module;
        this.f10085c = storageManager.h(new L(this));
        this.f10086d = storageManager.h(new M(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1166e c(N n10, a aVar) {
        O oInvoke;
        kotlin.jvm.internal.l.g(aVar, "<destruct>");
        p323ud.b bVarA = aVar.a();
        List<Integer> listB = aVar.b();
        if (bVarA.i()) {
            throw new UnsupportedOperationException("Unresolved local class: " + bVarA);
        }
        p323ud.b bVarE = bVarA.e();
        if (bVarE == null || (oInvoke = n10.d(bVarE, C3181o.a0(listB, 1))) == null) {
            oInvoke = n10.f10085c.invoke(bVarA.f());
        }
        InterfaceC1174m interfaceC1174m = oInvoke;
        boolean zJ = bVarA.j();
        Ld.n nVar = n10.f10083a;
        p323ud.f fVarH = bVarA.h();
        Integer num = (Integer) C3181o.i0(listB);
        return new b(nVar, interfaceC1174m, fVarH, zJ, num != null ? num.intValue() : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final O e(N n10, p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        return new C1248p(n10.f10084b, fqName);
    }

    public final InterfaceC1166e d(p323ud.b classId, List<Integer> typeParametersCount) {
        kotlin.jvm.internal.l.g(classId, "classId");
        kotlin.jvm.internal.l.g(typeParametersCount, "typeParametersCount");
        return this.f10086d.invoke(new a(classId, typeParametersCount));
    }
}
