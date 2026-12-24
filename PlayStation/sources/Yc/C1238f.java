package Yc;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Yc.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C1238f implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC1239g f11484q;

    public C1238f(AbstractC1239g abstractC1239g) {
        this.f11484q = abstractC1239g;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractC1239g.N0(this.f11484q, (Nd.g) obj);
    }
}
