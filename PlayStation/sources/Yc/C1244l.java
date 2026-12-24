package Yc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: renamed from: Yc.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompositePackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1244l implements Vc.V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Vc.P> f11516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11517b;

    /* JADX WARN: Multi-variable type inference failed */
    public C1244l(List<? extends Vc.P> providers, String debugName) {
        kotlin.jvm.internal.l.g(providers, "providers");
        kotlin.jvm.internal.l.g(debugName, "debugName");
        this.f11516a = providers;
        this.f11517b = debugName;
        providers.size();
        C3181o.T0(providers).size();
    }

    @Override // Vc.P
    public List<Vc.O> a(p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        Iterator<Vc.P> it = this.f11516a.iterator();
        while (it.hasNext()) {
            Vc.U.a(it.next(), fqName, arrayList);
        }
        return C3181o.P0(arrayList);
    }

    @Override // Vc.V
    public void b(p323ud.c fqName, Collection<Vc.O> packageFragments) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(packageFragments, "packageFragments");
        Iterator<Vc.P> it = this.f11516a.iterator();
        while (it.hasNext()) {
            Vc.U.a(it.next(), fqName, packageFragments);
        }
    }

    @Override // Vc.V
    public boolean c(p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        List<Vc.P> list = this.f11516a;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!Vc.U.b((Vc.P) it.next(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // Vc.P
    public Collection<p323ud.c> k(p323ud.c fqName, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        HashSet hashSet = new HashSet();
        Iterator<Vc.P> it = this.f11516a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().k(fqName, nameFilter));
        }
        return hashSet;
    }

    public String toString() {
        return this.f11517b;
    }
}
