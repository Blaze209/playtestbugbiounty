package Ad;

import Md.U;
import Vc.I;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class z implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final U f581q;

    public z(U u10) {
        this.f581q = u10;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return A.c(this.f581q, (I) obj);
    }
}
