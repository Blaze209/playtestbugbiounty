package Ad;

import Vc.I;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class h implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Sc.m f556q;

    public h(Sc.m mVar) {
        this.f556q = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return i.d(this.f556q, (I) obj);
    }
}
