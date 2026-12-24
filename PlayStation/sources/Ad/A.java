package Ad;

import Md.U;
import Vc.I;
import java.util.List;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class A extends C0655b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final U f551c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(List<? extends g<?>> value, U type) {
        super(value, new z(type));
        kotlin.jvm.internal.l.g(value, "value");
        kotlin.jvm.internal.l.g(type, "type");
        this.f551c = type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U c(U u10, I it) {
        kotlin.jvm.internal.l.g(it, "it");
        return u10;
    }

    public final U e() {
        return this.f551c;
    }
}
