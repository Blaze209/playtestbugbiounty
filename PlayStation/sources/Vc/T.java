package Vc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: compiled from: PackageFragmentProviderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class T implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Collection<O> f10094a;

    /* JADX WARN: Multi-variable type inference failed */
    public T(Collection<? extends O> packageFragments) {
        kotlin.jvm.internal.l.g(packageFragments, "packageFragments");
        this.f10094a = packageFragments;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p323ud.c f(O it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(p323ud.c cVar, p323ud.c it) {
        kotlin.jvm.internal.l.g(it, "it");
        return !it.d() && kotlin.jvm.internal.l.c(it.e(), cVar);
    }

    @Override // Vc.P
    public List<O> a(p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        Collection<O> collection = this.f10094a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (kotlin.jvm.internal.l.c(((O) obj).d(), fqName)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Vc.V
    public void b(p323ud.c fqName, Collection<O> packageFragments) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(packageFragments, "packageFragments");
        for (Object obj : this.f10094a) {
            if (kotlin.jvm.internal.l.c(((O) obj).d(), fqName)) {
                packageFragments.add(obj);
            }
        }
    }

    @Override // Vc.V
    public boolean c(p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        Collection<O> collection = this.f10094a;
        if (collection != null && collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.l.c(((O) it.next()).d(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // Vc.P
    public Collection<p323ud.c> k(p323ud.c fqName, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        return Yd.l.I(Yd.l.q(Yd.l.A(C3181o.W(this.f10094a), Q.f10092q), new S(fqName)));
    }
}
