package p203md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: md.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C3010z implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f40408q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f40409u;

    public C3010z(String str, String str2) {
        this.f40408q = str;
        this.f40409u = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.r(this.f40408q, this.f40409u, (f0.a.C0453a) obj);
    }
}
