package p203md;

import Qd.o;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: md.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2988c implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC2989d f40337q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final o f40338u;

    public C2988c(AbstractC2989d abstractC2989d, o oVar) {
        this.f40337q = abstractC2989d;
        this.f40338u = oVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractC2989d.I(this.f40337q, this.f40338u, (AbstractC2989d.a) obj);
    }
}
