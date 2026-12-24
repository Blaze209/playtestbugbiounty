package p203md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: md.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C3002q implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f40397q;

    public C3002q(String str) {
        this.f40397q = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.j(this.f40397q, (f0.a.C0453a) obj);
    }
}
