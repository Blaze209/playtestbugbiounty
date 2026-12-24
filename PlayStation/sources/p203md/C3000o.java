package p203md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: md.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C3000o implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f40395q;

    public C3000o(String str) {
        this.f40395q = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return X.h(this.f40395q, (f0.a.C0453a) obj);
    }
}
