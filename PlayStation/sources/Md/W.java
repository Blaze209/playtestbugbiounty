package Md;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class W implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final y0 f6113q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final List f6114u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final u0 f6115v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f6116w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Fd.k f6117x;

    public W(y0 y0Var, List list, u0 u0Var, boolean z10, Fd.k kVar) {
        this.f6113q = y0Var;
        this.f6114u = list;
        this.f6115v = u0Var;
        this.f6116w = z10;
        this.f6117x = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.o(this.f6113q, this.f6114u, this.f6115v, this.f6116w, this.f6117x, (Nd.g) obj);
    }
}
