package Md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Md.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C0897o implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC0901q f6167q;

    public C0897o(AbstractC0901q abstractC0901q) {
        this.f6167q = abstractC0901q;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractC0901q.H(this.f6167q, (U) obj);
    }
}
