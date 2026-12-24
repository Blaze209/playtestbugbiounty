package Ad;

import Md.AbstractC0880f0;
import Vc.I;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class y extends g<String> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(String value) {
        super(value);
        kotlin.jvm.internal.l.g(value, "value");
    }

    @Override // Ad.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC0880f0 a(I module) {
        kotlin.jvm.internal.l.g(module, "module");
        AbstractC0880f0 abstractC0880f0W = module.q().W();
        kotlin.jvm.internal.l.f(abstractC0880f0W, "getStringType(...)");
        return abstractC0880f0W;
    }

    @Override // Ad.g
    public String toString() {
        return '\"' + b() + '\"';
    }
}
