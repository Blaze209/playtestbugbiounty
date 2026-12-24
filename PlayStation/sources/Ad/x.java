package Ad;

import Md.AbstractC0880f0;
import Vc.I;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class x extends r<Short> {
    public x(short s10) {
        super(Short.valueOf(s10));
    }

    @Override // Ad.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC0880f0 a(I module) {
        kotlin.jvm.internal.l.g(module, "module");
        AbstractC0880f0 abstractC0880f0T = module.q().T();
        kotlin.jvm.internal.l.f(abstractC0880f0T, "getShortType(...)");
        return abstractC0880f0T;
    }

    @Override // Ad.g
    public String toString() {
        return b().intValue() + ".toShort()";
    }
}
