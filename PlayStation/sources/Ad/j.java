package Ad;

import Md.AbstractC0880f0;
import Vc.I;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends g<Double> {
    public j(double d10) {
        super(Double.valueOf(d10));
    }

    @Override // Ad.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC0880f0 a(I module) {
        kotlin.jvm.internal.l.g(module, "module");
        AbstractC0880f0 abstractC0880f0Z = module.q().z();
        kotlin.jvm.internal.l.f(abstractC0880f0Z, "getDoubleType(...)");
        return abstractC0880f0Z;
    }

    @Override // Ad.g
    public String toString() {
        return b().doubleValue() + ".toDouble()";
    }
}
