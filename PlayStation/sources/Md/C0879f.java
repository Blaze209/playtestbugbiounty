package Md;

import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Md.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C0879f implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Collection f6136q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final x0 f6137u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Qd.o f6138v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Qd.j f6139w;

    public C0879f(Collection collection, x0 x0Var, Qd.o oVar, Qd.j jVar) {
        this.f6136q = collection;
        this.f6137u = x0Var;
        this.f6138v = oVar;
        this.f6139w = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return C0883h.x(this.f6136q, this.f6137u, this.f6138v, this.f6139w, (x0.a) obj);
    }
}
