package Md;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class V implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final y0 f6109q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final List f6110u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final u0 f6111v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f6112w;

    public V(y0 y0Var, List list, u0 u0Var, boolean z10) {
        this.f6109q = y0Var;
        this.f6110u = list;
        this.f6111v = u0Var;
        this.f6112w = z10;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.l(this.f6109q, this.f6110u, this.f6111v, this.f6112w, (Nd.g) obj);
    }
}
