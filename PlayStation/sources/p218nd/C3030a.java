package p218nd;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: nd.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C3030a implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC3033d f40943q;

    public C3030a(AbstractC3033d abstractC3033d) {
        this.f40943q = abstractC3033d;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractC3033d.L(this.f40943q, (x) obj);
    }
}
