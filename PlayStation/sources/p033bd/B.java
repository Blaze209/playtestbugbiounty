package p033bd;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p188ld.InterfaceC2969a;
import p188ld.g;
import p188ld.u;
import p277rc.C3181o;
import p323ud.c;
import p323ud.f;

/* JADX INFO: compiled from: ReflectJavaPackage.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class B extends u implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f22306a;

    public B(c fqName) {
        l.g(fqName, "fqName");
        this.f22306a = fqName;
    }

    @Override // p188ld.u
    public Collection<u> A() {
        return C3181o.l();
    }

    @Override // p188ld.u
    public c d() {
        return this.f22306a;
    }

    @Override // p188ld.InterfaceC2972d
    public InterfaceC2969a e(c fqName) {
        l.g(fqName, "fqName");
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof B) && l.c(d(), ((B) obj).d());
    }

    public int hashCode() {
        return d().hashCode();
    }

    @Override // p188ld.InterfaceC2972d
    public boolean l() {
        return false;
    }

    @Override // p188ld.u
    public Collection<g> p(Function1<? super f, Boolean> nameFilter) {
        l.g(nameFilter, "nameFilter");
        return C3181o.l();
    }

    public String toString() {
        return B.class.getName() + ": " + d();
    }

    @Override // p188ld.InterfaceC2972d
    public List<InterfaceC2969a> getAnnotations() {
        return C3181o.l();
    }
}
