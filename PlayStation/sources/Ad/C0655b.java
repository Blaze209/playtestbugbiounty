package Ad;

import Md.U;
import Vc.I;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Ad.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public class C0655b extends g<List<? extends g<?>>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1<I, U> f552b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0655b(List<? extends g<?>> value, Function1<? super I, ? extends U> computeType) {
        super(value);
        kotlin.jvm.internal.l.g(value, "value");
        kotlin.jvm.internal.l.g(computeType, "computeType");
        this.f552b = computeType;
    }

    @Override // Ad.g
    public U a(I module) {
        kotlin.jvm.internal.l.g(module, "module");
        U uInvoke = this.f552b.invoke(module);
        if (!Sc.j.c0(uInvoke) && !Sc.j.q0(uInvoke)) {
            Sc.j.D0(uInvoke);
        }
        return uInvoke;
    }
}
