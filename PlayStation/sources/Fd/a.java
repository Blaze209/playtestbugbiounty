package Fd;

import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.a0;
import Vc.h0;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AbstractScopeAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements k {
    @Override // Fd.k
    public Collection<h0> a(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return i().a(name, location);
    }

    @Override // Fd.k
    public Set<p323ud.f> b() {
        return i().b();
    }

    @Override // Fd.k
    public Collection<a0> c(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return i().c(name, location);
    }

    @Override // Fd.k
    public Set<p323ud.f> d() {
        return i().d();
    }

    @Override // Fd.n
    public Collection<InterfaceC1174m> e(d kindFilter, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        return i().e(kindFilter, nameFilter);
    }

    @Override // Fd.k
    public Set<p323ud.f> f() {
        return i().f();
    }

    @Override // Fd.n
    public InterfaceC1169h g(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return i().g(name, location);
    }

    public final k h() {
        if (!(i() instanceof a)) {
            return i();
        }
        k kVarI = i();
        kotlin.jvm.internal.l.e(kVarI, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((a) kVarI).h();
    }

    protected abstract k i();
}
