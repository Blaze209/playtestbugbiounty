package p203md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class C implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f40300q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f40301u;

    public C(String str, String str2) {
        this.f40300q = str;
        this.f40301u = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.v(this.f40300q, this.f40301u, (f0.a.C0453a) obj);
    }
}
