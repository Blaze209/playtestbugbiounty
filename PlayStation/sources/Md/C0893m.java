package Md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Md.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C0893m implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC0901q f6162q;

    public C0893m(AbstractC0901q abstractC0901q) {
        this.f6162q = abstractC0901q;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractC0901q.F(this.f6162q, (U) obj);
    }
}
