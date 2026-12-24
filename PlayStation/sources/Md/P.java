package Md;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class P implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Function1 f6092q;

    public P(Function1 function1) {
        this.f6092q = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return T.m(this.f6092q, (U) obj);
    }
}
