package p203md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: md.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2999n implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f40394q;

    public C2999n(String str) {
        this.f40394q = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.g(this.f40394q, (f0.a.C0453a) obj);
    }
}
