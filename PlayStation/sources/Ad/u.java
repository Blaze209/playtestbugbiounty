package Ad;

import Md.AbstractC0880f0;
import Vc.I;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class u extends r<Long> {
    public u(long j10) {
        super(Long.valueOf(j10));
    }

    @Override // Ad.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC0880f0 a(I module) {
        kotlin.jvm.internal.l.g(module, "module");
        AbstractC0880f0 abstractC0880f0F = module.q().F();
        kotlin.jvm.internal.l.f(abstractC0880f0F, "getLongType(...)");
        return abstractC0880f0F;
    }

    @Override // Ad.g
    public String toString() {
        return b().longValue() + ".toLong()";
    }
}
