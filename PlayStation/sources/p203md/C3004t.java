package p203md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: md.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C3004t implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f40400q;

    public C3004t(String str) {
        this.f40400q = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.m(this.f40400q, (f0.a.C0453a) obj);
    }
}
