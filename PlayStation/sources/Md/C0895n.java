package Md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Md.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C0895n implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC0901q f6165q;

    public C0895n(AbstractC0901q abstractC0901q) {
        this.f6165q = abstractC0901q;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractC0901q.G(this.f6165q, (y0) obj);
    }
}
