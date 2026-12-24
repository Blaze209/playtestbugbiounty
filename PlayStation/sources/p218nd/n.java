package p218nd;

import Fd.k;
import Id.C0757i;
import Id.C0762n;
import Id.C0772y;
import Kd.M;
import Kd.r;
import Vc.InterfaceC1166e;
import Vc.O;
import Wd.c;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p277rc.Q;
import p308td.e;
import p308td.f;
import p308td.i;

/* JADX INFO: compiled from: DeserializedDescriptorResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f40998b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<p233od.a.EnumC0474a> f40999c = Q.c(p233od.a.EnumC0474a.CLASS);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<p233od.a.EnumC0474a> f41000d = Q.h(p233od.a.EnumC0474a.FILE_FACADE, p233od.a.EnumC0474a.MULTIFILE_CLASS_PART);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f41001e = new e(1, 1, 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final e f41002f = new e(1, 1, 11);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final e f41003g = new e(1, 1, 13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0762n f41004a;

    /* JADX INFO: compiled from: DeserializedDescriptorResolver.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a() {
            return n.f41003g;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection d() {
        return C3181o.l();
    }

    private final r e(x xVar) {
        if (f().g().b()) {
            return r.STABLE;
        }
        return xVar.a().j() ? r.UNSTABLE : r.STABLE;
    }

    private final C0772y<e> g(x xVar) {
        if (i() || xVar.a().d().h(h())) {
            return null;
        }
        return new C0772y<>(xVar.a().d(), e.f46865i, h(), h().k(xVar.a().d().j()), xVar.b(), xVar.f());
    }

    private final e h() {
        return c.a(f().g());
    }

    private final boolean i() {
        return f().g().e();
    }

    private final boolean j(x xVar) {
        return !f().g().c() && xVar.a().i() && l.c(xVar.a().d(), f41002f);
    }

    private final boolean k(x xVar) {
        return (f().g().f() && (xVar.a().i() || l.c(xVar.a().d(), f41001e))) || j(xVar);
    }

    private final String[] m(x xVar, Set<? extends p233od.a.EnumC0474a> set) {
        p233od.a aVarA = xVar.a();
        String[] strArrA = aVarA.a();
        if (strArrA == null) {
            strArrA = aVarA.b();
        }
        if (strArrA == null || !set.contains(aVarA.c())) {
            return null;
        }
        return strArrA;
    }

    public final k c(O descriptor, x kotlinClass) {
        p262qc.n<f, p248pd.l> nVarM;
        l.g(descriptor, "descriptor");
        l.g(kotlinClass, "kotlinClass");
        String[] strArrM = m(kotlinClass, f41000d);
        if (strArrM == null) {
            return null;
        }
        String[] strArrG = kotlinClass.a().g();
        try {
            if (strArrG == null) {
                return null;
            }
            try {
                nVarM = i.m(strArrM, strArrG);
            } catch (p353wd.k e10) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.b(), e10);
            }
        } catch (Throwable th) {
            if (i() || kotlinClass.a().d().h(h())) {
                throw th;
            }
            nVarM = null;
        }
        if (nVarM == null) {
            return null;
        }
        f fVarA = nVarM.a();
        p248pd.l lVarB = nVarM.b();
        r rVar = new r(kotlinClass, lVarB, fVarA, g(kotlinClass), k(kotlinClass), e(kotlinClass));
        return new M(descriptor, lVarB, fVarA, kotlinClass.a().d(), rVar, f(), "scope for " + rVar + " in " + descriptor, m.f40997q);
    }

    public final C0762n f() {
        C0762n c0762n = this.f41004a;
        if (c0762n != null) {
            return c0762n;
        }
        l.u("components");
        return null;
    }

    public final C0757i l(x kotlinClass) {
        String[] strArrG;
        p262qc.n<f, p248pd.c> nVarI;
        l.g(kotlinClass, "kotlinClass");
        String[] strArrM = m(kotlinClass, f40999c);
        if (strArrM == null || (strArrG = kotlinClass.a().g()) == null) {
            return null;
        }
        try {
            try {
                nVarI = i.i(strArrM, strArrG);
            } catch (p353wd.k e10) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.b(), e10);
            }
        } catch (Throwable th) {
            if (i() || kotlinClass.a().d().h(h())) {
                throw th;
            }
            nVarI = null;
        }
        if (nVarI == null) {
            return null;
        }
        return new C0757i(nVarI.a(), nVarI.b(), kotlinClass.a().d(), new z(kotlinClass, g(kotlinClass), k(kotlinClass), e(kotlinClass)));
    }

    public final InterfaceC1166e n(x kotlinClass) {
        l.g(kotlinClass, "kotlinClass");
        C0757i c0757iL = l(kotlinClass);
        if (c0757iL == null) {
            return null;
        }
        return f().f().e(kotlinClass.f(), c0757iL);
    }

    public final void o(C0762n c0762n) {
        l.g(c0762n, "<set-?>");
        this.f41004a = c0762n;
    }

    public final void p(k components) {
        l.g(components, "components");
        o(components.a());
    }
}
