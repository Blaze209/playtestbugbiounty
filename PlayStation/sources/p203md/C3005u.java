package p203md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: md.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C3005u implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f40401q;

    public C3005u(String str) {
        this.f40401q = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.n(this.f40401q, (f0.a.C0453a) obj);
    }
}
