package Vc;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class S implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p323ud.c f10093q;

    public S(p323ud.c cVar) {
        this.f10093q = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(T.g(this.f10093q, (p323ud.c) obj));
    }
}
