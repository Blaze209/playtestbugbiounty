package Fd;

import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1170i;
import Vc.InterfaceC1174m;
import Vc.m0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: compiled from: InnerClassesScopeWrapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f2593b;

    public g(k workerScope) {
        kotlin.jvm.internal.l.g(workerScope, "workerScope");
        this.f2593b = workerScope;
    }

    @Override // Fd.l, Fd.k
    public Set<p323ud.f> b() {
        return this.f2593b.b();
    }

    @Override // Fd.l, Fd.k
    public Set<p323ud.f> d() {
        return this.f2593b.d();
    }

    @Override // Fd.l, Fd.k
    public Set<p323ud.f> f() {
        return this.f2593b.f();
    }

    @Override // Fd.l, Fd.n
    public InterfaceC1169h g(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        InterfaceC1169h interfaceC1169hG = this.f2593b.g(name, location);
        if (interfaceC1169hG == null) {
            return null;
        }
        InterfaceC1166e interfaceC1166e = interfaceC1169hG instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hG : null;
        if (interfaceC1166e != null) {
            return interfaceC1166e;
        }
        if (interfaceC1169hG instanceof m0) {
            return (m0) interfaceC1169hG;
        }
        return null;
    }

    @Override // Fd.l, Fd.n
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public List<InterfaceC1169h> e(d kindFilter, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        d dVarN = kindFilter.n(d.f2559c.c());
        if (dVarN == null) {
            return C3181o.l();
        }
        Collection<InterfaceC1174m> collectionE = this.f2593b.e(dVarN, nameFilter);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionE) {
            if (obj instanceof InterfaceC1170i) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public String toString() {
        return "Classes from " + this.f2593b;
    }
}
