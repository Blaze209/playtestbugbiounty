package p143id;

import Md.U;
import Vc.a0;
import Vc.d0;
import Vc.n0;
import Vc.u0;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import p128hd.k;
import p188ld.r;
import p277rc.C3181o;
import p323ud.f;

/* JADX INFO: compiled from: LazyJavaStaticScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b0 extends U {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b0(k c10) {
        super(c10, null, 2, 0 == true ? 1 : 0);
        l.g(c10, "c");
    }

    @Override // p143id.U
    protected void C(f name, Collection<a0> result) {
        l.g(name, "name");
        l.g(result, "result");
    }

    @Override // p143id.U
    protected d0 O() {
        return null;
    }

    @Override // p143id.U
    protected U.a Y(r method, List<? extends n0> methodTypeParameters, U returnType, List<? extends u0> valueParameters) {
        l.g(method, "method");
        l.g(methodTypeParameters, "methodTypeParameters");
        l.g(returnType, "returnType");
        l.g(valueParameters, "valueParameters");
        return new U.a(returnType, null, valueParameters, methodTypeParameters, false, C3181o.l());
    }
}
