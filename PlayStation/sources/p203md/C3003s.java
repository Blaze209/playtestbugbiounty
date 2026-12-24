package p203md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: md.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C3003s implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f40399q;

    public C3003s(String str) {
        this.f40399q = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.l(this.f40399q, (f0.a.C0453a) obj);
    }
}
