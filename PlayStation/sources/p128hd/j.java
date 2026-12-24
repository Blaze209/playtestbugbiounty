package p128hd;

import Ld.a;
import Vc.O;
import Vc.V;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p081ed.C2155t;
import p143id.D;
import p188ld.u;
import p262qc.h;
import p277rc.C3181o;
import p323ud.c;
import p323ud.f;

/* JADX INFO: compiled from: LazyJavaPackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f36763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a<c, D> f36764b;

    public j(d components) {
        l.g(components, "components");
        k kVar = new k(components, p.a.f36777a, h.c(null));
        this.f36763a = kVar;
        this.f36764b = kVar.e().c();
    }

    private final D e(c cVar) {
        u uVarA = C2155t.a(this.f36763a.a().d(), cVar, false, 2, null);
        if (uVarA == null) {
            return null;
        }
        return this.f36764b.a(cVar, new i(this, uVarA));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D f(j jVar, u uVar) {
        return new D(jVar.f36763a, uVar);
    }

    @Override // Vc.P
    public List<D> a(c fqName) {
        l.g(fqName, "fqName");
        return C3181o.p(e(fqName));
    }

    @Override // Vc.V
    public void b(c fqName, Collection<O> packageFragments) {
        l.g(fqName, "fqName");
        l.g(packageFragments, "packageFragments");
        Wd.a.a(packageFragments, e(fqName));
    }

    @Override // Vc.V
    public boolean c(c fqName) {
        l.g(fqName, "fqName");
        return C2155t.a(this.f36763a.a().d(), fqName, false, 2, null) == null;
    }

    @Override // Vc.P
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public List<c> k(c fqName, Function1<? super f, Boolean> nameFilter) {
        l.g(fqName, "fqName");
        l.g(nameFilter, "nameFilter");
        D dE = e(fqName);
        List<c> listQ0 = dE != null ? dE.Q0() : null;
        return listQ0 == null ? C3181o.l() : listQ0;
    }

    public String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f36763a.a().m();
    }
}
