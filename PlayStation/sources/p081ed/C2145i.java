package p081ed;

import Cd.e;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1186z;
import kotlin.jvm.internal.l;
import p218nd.C;
import p277rc.C3181o;
import p323ud.f;

/* JADX INFO: renamed from: ed.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: specialBuiltinMembers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2145i extends U {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C2145i f32243o = new C2145i();

    private C2145i() {
    }

    private final boolean k(InterfaceC1163b interfaceC1163b) {
        return C3181o.Y(U.f32192a.e(), C.d(interfaceC1163b));
    }

    public static final InterfaceC1186z l(InterfaceC1186z functionDescriptor) {
        l.g(functionDescriptor, "functionDescriptor");
        C2145i c2145i = f32243o;
        f name = functionDescriptor.getName();
        l.f(name, "getName(...)");
        if (c2145i.n(name)) {
            return (InterfaceC1186z) e.i(functionDescriptor, false, C2143g.f32241q, 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(InterfaceC1163b it) {
        l.g(it, "it");
        return f32243o.k(it);
    }

    public static final U.b o(InterfaceC1163b interfaceC1163b) {
        InterfaceC1163b interfaceC1163bI;
        String strD;
        l.g(interfaceC1163b, "<this>");
        U.a aVar = U.f32192a;
        if (!aVar.d().contains(interfaceC1163b.getName()) || (interfaceC1163bI = e.i(interfaceC1163b, false, C2144h.f32242q, 1, null)) == null || (strD = C.d(interfaceC1163bI)) == null) {
            return null;
        }
        return aVar.l(strD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(InterfaceC1163b it) {
        l.g(it, "it");
        return (it instanceof InterfaceC1186z) && f32243o.k(it);
    }

    public final boolean n(f fVar) {
        l.g(fVar, "<this>");
        return U.f32192a.d().contains(fVar);
    }
}
