package Ad;

import Md.AbstractC0880f0;
import Md.U;
import Vc.C1185y;
import Vc.I;
import Vc.InterfaceC1166e;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class D extends F<Long> {
    public D(long j10) {
        super(Long.valueOf(j10));
    }

    @Override // Ad.g
    public U a(I module) {
        AbstractC0880f0 abstractC0880f0T;
        kotlin.jvm.internal.l.g(module, "module");
        InterfaceC1166e interfaceC1166eB = C1185y.b(module, Sc.p.a.f8330G0);
        return (interfaceC1166eB == null || (abstractC0880f0T = interfaceC1166eB.t()) == null) ? Od.l.d(Od.k.f6769Q0, "ULong") : abstractC0880f0T;
    }

    @Override // Ad.g
    public String toString() {
        return b().longValue() + ".toULong()";
    }
}
