package Ad;

import Md.AbstractC0880f0;
import Vc.I;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends g<Float> {
    public m(float f10) {
        super(Float.valueOf(f10));
    }

    @Override // Ad.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC0880f0 a(I module) {
        kotlin.jvm.internal.l.g(module, "module");
        AbstractC0880f0 abstractC0880f0B = module.q().B();
        kotlin.jvm.internal.l.f(abstractC0880f0B, "getFloatType(...)");
        return abstractC0880f0B;
    }

    @Override // Ad.g
    public String toString() {
        return b().floatValue() + ".toFloat()";
    }
}
