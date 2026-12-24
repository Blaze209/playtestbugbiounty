package Uc;

import Vc.InterfaceC1163b;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class s implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final u f9629q;

    public s(u uVar) {
        this.f9629q = uVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return u.G(this.f9629q, (InterfaceC1163b) obj);
    }
}
