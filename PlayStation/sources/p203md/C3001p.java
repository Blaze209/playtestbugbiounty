package p203md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: md.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C3001p implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f40396q;

    public C3001p(String str) {
        this.f40396q = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.i(this.f40396q, (f0.a.C0453a) obj);
    }
}
