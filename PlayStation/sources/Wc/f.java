package Wc;

import Vc.I;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class f implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Sc.j f10347q;

    public f(Sc.j jVar) {
        this.f10347q = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return g.d(this.f10347q, (I) obj);
    }
}
