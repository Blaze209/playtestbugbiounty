package p143id;

import kotlin.jvm.functions.Function1;
import p128hd.k;

/* JADX INFO: loaded from: classes3.dex */
class F implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final G f37126q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final k f37127u;

    public F(G g10, k kVar) {
        this.f37126q = g10;
        this.f37127u = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return G.i0(this.f37126q, this.f37127u, (G.a) obj);
    }
}
