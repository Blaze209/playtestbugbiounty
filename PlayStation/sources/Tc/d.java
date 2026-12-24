package Tc;

import Ld.n;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1186z;
import java.util.List;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: FunctionClassScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends Fd.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(n storageManager, b containingClass) {
        super(storageManager, containingClass);
        l.g(storageManager, "storageManager");
        l.g(containingClass, "containingClass");
    }

    @Override // Fd.f
    protected List<InterfaceC1186z> j() {
        InterfaceC1166e interfaceC1166eM = m();
        l.e(interfaceC1166eM, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        f fVarU0 = ((b) interfaceC1166eM).U0();
        if (l.c(fVarU0, f.a.f8846e)) {
            return C3181o.e(e.f8841X.a((b) m(), false));
        }
        return l.c(fVarU0, f.d.f8849e) ? C3181o.e(e.f8841X.a((b) m(), true)) : C3181o.l();
    }
}
