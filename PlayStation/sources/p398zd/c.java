package p398zd;

import Md.E0;
import Md.Q0;
import Md.U;
import Nd.g;
import Nd.n;
import Sc.j;
import Vc.InterfaceC1169h;
import Vc.n0;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: CapturedTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E0 f50780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n f50781b;

    public c(E0 projection) {
        l.g(projection, "projection");
        this.f50780a = projection;
        b().a();
        Q0 q10 = Q0.INVARIANT;
    }

    @Override // p398zd.b
    public E0 b() {
        return this.f50780a;
    }

    public Void c() {
        return null;
    }

    public final n d() {
        return this.f50781b;
    }

    @Override // Md.y0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public c s(g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        E0 e0S = b().s(kotlinTypeRefiner);
        l.f(e0S, "refine(...)");
        return new c(e0S);
    }

    public final void f(n nVar) {
        this.f50781b = nVar;
    }

    @Override // Md.y0
    public List<n0> getParameters() {
        return C3181o.l();
    }

    @Override // Md.y0
    public j q() {
        j jVarQ = b().getType().N0().q();
        l.f(jVarQ, "getBuiltIns(...)");
        return jVarQ;
    }

    @Override // Md.y0
    public Collection<U> r() {
        U type = b().a() == Q0.OUT_VARIANCE ? b().getType() : q().I();
        l.d(type);
        return C3181o.e(type);
    }

    @Override // Md.y0
    public /* bridge */ /* synthetic */ InterfaceC1169h t() {
        return (InterfaceC1169h) c();
    }

    public String toString() {
        return "CapturedTypeConstructor(" + b() + ')';
    }

    @Override // Md.y0
    public boolean u() {
        return false;
    }
}
