package Id;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class T implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final X f3994q;

    public T(X x10) {
        this.f3994q = x10;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.v(this.f3994q, ((Number) obj).intValue());
    }
}
