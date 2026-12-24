package Kd;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Kd.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C0815o implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C0813m.c f5174q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C0813m f5175u;

    public C0815o(C0813m.c cVar, C0813m c0813m) {
        this.f5174q = cVar;
        this.f5175u = c0813m;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return C0813m.c.f(this.f5174q, this.f5175u, (p323ud.f) obj);
    }
}
