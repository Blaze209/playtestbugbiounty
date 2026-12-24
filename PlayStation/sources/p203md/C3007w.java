package p203md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: md.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C3007w implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f40403q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f40404u;

    public C3007w(String str, String str2) {
        this.f40403q = str;
        this.f40404u = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.p(this.f40403q, this.f40404u, (f0.a.C0453a) obj);
    }
}
