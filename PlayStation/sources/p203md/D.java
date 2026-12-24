package p203md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class D implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f40302q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f40303u;

    public D(String str, String str2) {
        this.f40302q = str;
        this.f40303u = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.w(this.f40302q, this.f40303u, (f0.a.C0453a) obj);
    }
}
