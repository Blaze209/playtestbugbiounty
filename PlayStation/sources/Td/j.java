package Td;

import Md.U;
import Vc.InterfaceC1186z;
import Vc.u0;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
final class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f8881a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8882b = "second parameter must be of type KProperty<*> or its supertype";

    private j() {
    }

    @Override // Td.f
    public boolean a(InterfaceC1186z functionDescriptor) {
        kotlin.jvm.internal.l.g(functionDescriptor, "functionDescriptor");
        u0 u0Var = functionDescriptor.h().get(1);
        Sc.o.b bVar = Sc.o.f8270k;
        kotlin.jvm.internal.l.d(u0Var);
        U uA = bVar.a(Cd.e.s(u0Var));
        if (uA == null) {
            return false;
        }
        U type = u0Var.getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        return Rd.d.w(uA, Rd.d.A(type));
    }

    @Override // Td.f
    public String b(InterfaceC1186z interfaceC1186z) {
        return f.a.a(this, interfaceC1186z);
    }

    @Override // Td.f
    public String getDescription() {
        return f8882b;
    }
}
