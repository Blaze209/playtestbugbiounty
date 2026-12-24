package Id;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: renamed from: Id.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractDeserializedPackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0751c implements Vc.V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Ld.n f4011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f4012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Vc.I f4013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected C0762n f4014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Ld.h<p323ud.c, Vc.O> f4015e;

    public AbstractC0751c(Ld.n storageManager, A finder, Vc.I moduleDescriptor) {
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(finder, "finder");
        kotlin.jvm.internal.l.g(moduleDescriptor, "moduleDescriptor");
        this.f4011a = storageManager;
        this.f4012b = finder;
        this.f4013c = moduleDescriptor;
        this.f4015e = storageManager.i(new C0750b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Vc.O f(AbstractC0751c abstractC0751c, p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        r rVarE = abstractC0751c.e(fqName);
        if (rVarE == null) {
            return null;
        }
        rVarE.L0(abstractC0751c.g());
        return rVarE;
    }

    @Override // Vc.P
    public List<Vc.O> a(p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        return C3181o.p(this.f4015e.invoke(fqName));
    }

    @Override // Vc.V
    public void b(p323ud.c fqName, Collection<Vc.O> packageFragments) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(packageFragments, "packageFragments");
        Wd.a.a(packageFragments, this.f4015e.invoke(fqName));
    }

    @Override // Vc.V
    public boolean c(p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        return (this.f4015e.n(fqName) ? (Vc.O) this.f4015e.invoke(fqName) : e(fqName)) == null;
    }

    protected abstract r e(p323ud.c cVar);

    protected final C0762n g() {
        C0762n c0762n = this.f4014d;
        if (c0762n != null) {
            return c0762n;
        }
        kotlin.jvm.internal.l.u("components");
        return null;
    }

    protected final A h() {
        return this.f4012b;
    }

    protected final Vc.I i() {
        return this.f4013c;
    }

    protected final Ld.n j() {
        return this.f4011a;
    }

    @Override // Vc.P
    public Collection<p323ud.c> k(p323ud.c fqName, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        return p277rc.Q.d();
    }

    protected final void l(C0762n c0762n) {
        kotlin.jvm.internal.l.g(c0762n, "<set-?>");
        this.f4014d = c0762n;
    }
}
