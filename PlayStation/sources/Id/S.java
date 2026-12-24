package Id;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class S implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final X f3993q;

    public S(X x10) {
        this.f3993q = x10;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.f(this.f3993q, ((Number) obj).intValue());
    }
}
