package Fd;

import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.a0;
import Vc.h0;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: compiled from: MemberScopeImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l implements k {
    @Override // Fd.k
    public Collection<? extends h0> a(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return C3181o.l();
    }

    @Override // Fd.k
    public Set<p323ud.f> b() {
        Collection<InterfaceC1174m> collectionE = e(d.f2578v, Wd.j.k());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionE) {
            if (obj instanceof h0) {
                p323ud.f name = ((h0) obj).getName();
                kotlin.jvm.internal.l.f(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // Fd.k
    public Collection<? extends a0> c(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return C3181o.l();
    }

    @Override // Fd.k
    public Set<p323ud.f> d() {
        Collection<InterfaceC1174m> collectionE = e(d.f2579w, Wd.j.k());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionE) {
            if (obj instanceof h0) {
                p323ud.f name = ((h0) obj).getName();
                kotlin.jvm.internal.l.f(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // Fd.n
    public Collection<InterfaceC1174m> e(d kindFilter, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        return C3181o.l();
    }

    @Override // Fd.k
    public Set<p323ud.f> f() {
        return null;
    }

    @Override // Fd.n
    public InterfaceC1169h g(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return null;
    }
}
