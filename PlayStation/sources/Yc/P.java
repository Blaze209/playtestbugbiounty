package Yc;

import Vc.InterfaceC1174m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: compiled from: SubpackagesScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public class P extends Fd.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Vc.I f11448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p323ud.c f11449c;

    public P(Vc.I moduleDescriptor, p323ud.c fqName) {
        kotlin.jvm.internal.l.g(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        this.f11448b = moduleDescriptor;
        this.f11449c = fqName;
    }

    @Override // Fd.l, Fd.n
    public Collection<InterfaceC1174m> e(Fd.d kindFilter, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        if (!kindFilter.a(Fd.d.f2559c.f())) {
            return C3181o.l();
        }
        if (this.f11449c.d() && kindFilter.l().contains(Fd.c.b.f2558a)) {
            return C3181o.l();
        }
        Collection<p323ud.c> collectionK = this.f11448b.k(this.f11449c, nameFilter);
        ArrayList arrayList = new ArrayList(collectionK.size());
        Iterator<p323ud.c> it = collectionK.iterator();
        while (it.hasNext()) {
            p323ud.f fVarG = it.next().g();
            kotlin.jvm.internal.l.f(fVarG, "shortName(...)");
            if (nameFilter.invoke(fVarG).booleanValue()) {
                Wd.a.a(arrayList, h(fVarG));
            }
        }
        return arrayList;
    }

    @Override // Fd.l, Fd.k
    public Set<p323ud.f> f() {
        return p277rc.Q.d();
    }

    protected final Vc.W h(p323ud.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        if (name.k()) {
            return null;
        }
        Vc.I i10 = this.f11448b;
        p323ud.c cVarC = this.f11449c.c(name);
        kotlin.jvm.internal.l.f(cVarC, "child(...)");
        Vc.W W10 = i10.W(cVarC);
        if (W10.isEmpty()) {
            return null;
        }
        return W10;
    }

    public String toString() {
        return "subpackages of " + this.f11449c + " from " + this.f11448b;
    }
}
