package Fd;

import Md.H0;
import Md.J0;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.a0;
import Vc.h0;
import Vc.k0;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SubstitutingScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f2610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f2611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final J0 f2612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<InterfaceC1174m, InterfaceC1174m> f2613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Lazy f2614f;

    public t(k workerScope, J0 givenSubstitutor) {
        kotlin.jvm.internal.l.g(workerScope, "workerScope");
        kotlin.jvm.internal.l.g(givenSubstitutor, "givenSubstitutor");
        this.f2610b = workerScope;
        this.f2611c = p262qc.h.a(new r(givenSubstitutor));
        H0 h0J = givenSubstitutor.j();
        kotlin.jvm.internal.l.f(h0J, "getSubstitution(...)");
        this.f2612d = p398zd.e.h(h0J, false, 1, null).c();
        this.f2614f = p262qc.h.a(new s(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection h(t tVar) {
        return tVar.m(n.a.a(tVar.f2610b, null, null, 3, null));
    }

    private final Collection<InterfaceC1174m> k() {
        return (Collection) this.f2614f.getValue();
    }

    private final <D extends InterfaceC1174m> D l(D d10) {
        if (this.f2612d.k()) {
            return d10;
        }
        if (this.f2613e == null) {
            this.f2613e = new HashMap();
        }
        Map<InterfaceC1174m, InterfaceC1174m> map = this.f2613e;
        kotlin.jvm.internal.l.d(map);
        InterfaceC1174m interfaceC1174mC = map.get(d10);
        if (interfaceC1174mC == null) {
            if (!(d10 instanceof k0)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + d10).toString());
            }
            interfaceC1174mC = ((k0) d10).c(this.f2612d);
            if (interfaceC1174mC == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + d10 + " substitution fails");
            }
            map.put(d10, interfaceC1174mC);
        }
        D d11 = (D) interfaceC1174mC;
        kotlin.jvm.internal.l.e(d11, "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute");
        return d11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <D extends InterfaceC1174m> Collection<D> m(Collection<? extends D> collection) {
        if (this.f2612d.k() || collection.isEmpty()) {
            return collection;
        }
        LinkedHashSet linkedHashSetG = Wd.a.g(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSetG.add(l((InterfaceC1174m) it.next()));
        }
        return linkedHashSetG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final J0 n(J0 j10) {
        return j10.j().c();
    }

    @Override // Fd.k
    public Collection<? extends h0> a(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return m(this.f2610b.a(name, location));
    }

    @Override // Fd.k
    public Set<p323ud.f> b() {
        return this.f2610b.b();
    }

    @Override // Fd.k
    public Collection<? extends a0> c(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return m(this.f2610b.c(name, location));
    }

    @Override // Fd.k
    public Set<p323ud.f> d() {
        return this.f2610b.d();
    }

    @Override // Fd.n
    public Collection<InterfaceC1174m> e(d kindFilter, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        return k();
    }

    @Override // Fd.k
    public Set<p323ud.f> f() {
        return this.f2610b.f();
    }

    @Override // Fd.n
    public InterfaceC1169h g(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        InterfaceC1169h interfaceC1169hG = this.f2610b.g(name, location);
        if (interfaceC1169hG != null) {
            return (InterfaceC1169h) l(interfaceC1169hG);
        }
        return null;
    }
}
