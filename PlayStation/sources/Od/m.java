package Od;

import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.a0;
import Vc.h0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ThrowingScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(h kind, String... formatParams) {
        super(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
    }

    @Override // Od.g, Fd.k
    public Set<p323ud.f> b() {
        throw new IllegalStateException();
    }

    @Override // Od.g, Fd.k
    public Set<p323ud.f> d() {
        throw new IllegalStateException();
    }

    @Override // Od.g, Fd.n
    public Collection<InterfaceC1174m> e(Fd.d kindFilter, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        throw new IllegalStateException(j());
    }

    @Override // Od.g, Fd.k
    public Set<p323ud.f> f() {
        throw new IllegalStateException();
    }

    @Override // Od.g, Fd.n
    public InterfaceC1169h g(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        throw new IllegalStateException(j() + ", required name: " + name);
    }

    @Override // Od.g, Fd.k
    /* JADX INFO: renamed from: h */
    public Set<h0> a(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        throw new IllegalStateException(j() + ", required name: " + name);
    }

    @Override // Od.g, Fd.k
    /* JADX INFO: renamed from: i */
    public Set<a0> c(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        throw new IllegalStateException(j() + ", required name: " + name);
    }

    @Override // Od.g
    public String toString() {
        return "ThrowingScope{" + j() + '}';
    }
}
