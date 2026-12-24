package p203md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class A implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f40297q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f40298u;

    public A(String str, String str2) {
        this.f40297q = str;
        this.f40298u = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.s(this.f40297q, this.f40298u, (f0.a.C0453a) obj);
    }
}
