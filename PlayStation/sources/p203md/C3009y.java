package p203md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: md.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C3009y implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f40406q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f40407u;

    public C3009y(String str, String str2) {
        this.f40406q = str;
        this.f40407u = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.q(this.f40406q, this.f40407u, (f0.a.C0453a) obj);
    }
}
