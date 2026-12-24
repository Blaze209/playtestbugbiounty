package Td;

import Vc.InterfaceC1186z;
import Vc.u0;
import java.util.List;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
final class m implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f8887a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8888b = "should not have varargs or parameters with default values";

    private m() {
    }

    @Override // Td.f
    public boolean a(InterfaceC1186z functionDescriptor) {
        kotlin.jvm.internal.l.g(functionDescriptor, "functionDescriptor");
        List<u0> listH = functionDescriptor.h();
        kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
        if (listH != null && listH.isEmpty()) {
            return true;
        }
        for (u0 u0Var : listH) {
            kotlin.jvm.internal.l.d(u0Var);
            if (Cd.e.f(u0Var) || u0Var.i0() != null) {
                return false;
            }
        }
        return true;
    }

    @Override // Td.f
    public String b(InterfaceC1186z interfaceC1186z) {
        return f.a.a(this, interfaceC1186z);
    }

    @Override // Td.f
    public String getDescription() {
        return f8888b;
    }
}
