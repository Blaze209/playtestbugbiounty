package Md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Md.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C0889k implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC0901q f6158q;

    public C0889k(AbstractC0901q abstractC0901q) {
        this.f6158q = abstractC0901q;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractC0901q.D(this.f6158q, (AbstractC0901q.b) obj);
    }
}
