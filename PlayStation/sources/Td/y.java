package Td;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class y implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final z f8969q;

    public y(z zVar) {
        this.f8969q = zVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Integer.valueOf(z.f(this.f8969q, (String) obj));
    }
}
