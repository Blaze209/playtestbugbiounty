package Od;

import Vc.H;
import Vc.I;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1176o;
import Vc.W;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;
import p277rc.Q;

/* JADX INFO: compiled from: ErrorModuleDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements I {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final e f6704q = new e();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final p323ud.f f6705u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final List<I> f6706v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final List<I> f6707w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Set<I> f6708x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Lazy f6709y;

    static {
        p323ud.f fVarM = p323ud.f.m(b.ERROR_MODULE.d());
        kotlin.jvm.internal.l.f(fVarM, "special(...)");
        f6705u = fVarM;
        f6706v = C3181o.l();
        f6707w = C3181o.l();
        f6708x = Q.d();
        f6709y = p262qc.h.a(d.f6703q);
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Sc.g Y() {
        return Sc.g.f8234h.a();
    }

    public p323ud.f A0() {
        return f6705u;
    }

    @Override // Vc.I
    public W W(p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    @Override // Vc.InterfaceC1174m
    public InterfaceC1174m b() {
        return null;
    }

    @Override // Vc.InterfaceC1174m
    public <R, D> R b0(InterfaceC1176o<R, D> visitor, D d10) {
        kotlin.jvm.internal.l.g(visitor, "visitor");
        return null;
    }

    @Override // Wc.a
    public Wc.h getAnnotations() {
        return Wc.h.f10353d.b();
    }

    @Override // Vc.K
    public p323ud.f getName() {
        return A0();
    }

    @Override // Vc.I
    public Collection<p323ud.c> k(p323ud.c fqName, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        return C3181o.l();
    }

    @Override // Vc.I
    public Sc.j q() {
        return (Sc.j) f6709y.getValue();
    }

    @Override // Vc.I
    public List<I> q0() {
        return f6707w;
    }

    @Override // Vc.I
    public <T> T r0(H<T> capability) {
        kotlin.jvm.internal.l.g(capability, "capability");
        return null;
    }

    @Override // Vc.I
    public boolean z(I targetModule) {
        kotlin.jvm.internal.l.g(targetModule, "targetModule");
        return false;
    }

    @Override // Vc.InterfaceC1174m
    public InterfaceC1174m a() {
        return this;
    }
}
