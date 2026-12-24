package Od;

import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.a0;
import Vc.h0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;
import p277rc.Q;

/* JADX INFO: compiled from: ErrorScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public class g implements Fd.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f6711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6712c;

    public g(h kind, String... formatParams) {
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        this.f6711b = kind;
        String strD = kind.d();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(strD, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        kotlin.jvm.internal.l.f(str, "format(...)");
        this.f6712c = str;
    }

    @Override // Fd.k
    public Set<p323ud.f> b() {
        return Q.d();
    }

    @Override // Fd.k
    public Set<p323ud.f> d() {
        return Q.d();
    }

    @Override // Fd.n
    public Collection<InterfaceC1174m> e(Fd.d kindFilter, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        return C3181o.l();
    }

    @Override // Fd.k
    public Set<p323ud.f> f() {
        return Q.d();
    }

    @Override // Fd.n
    public InterfaceC1169h g(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        String str = String.format(b.ERROR_CLASS.d(), Arrays.copyOf(new Object[]{name}, 1));
        kotlin.jvm.internal.l.f(str, "format(...)");
        p323ud.f fVarM = p323ud.f.m(str);
        kotlin.jvm.internal.l.f(fVarM, "special(...)");
        return new a(fVarM);
    }

    @Override // Fd.k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set<h0> a(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return Q.c(new c(l.f6824a.h()));
    }

    @Override // Fd.k
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set<a0> c(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return l.f6824a.j();
    }

    protected final String j() {
        return this.f6712c;
    }

    public String toString() {
        return "ErrorScope{" + this.f6712c + '}';
    }
}
