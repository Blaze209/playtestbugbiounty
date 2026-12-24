package p081ed;

import Cd.e;
import Md.AbstractC0880f0;
import Nd.y;
import Sc.j;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;
import Vc.Z;
import Vc.a0;
import Vc.h0;
import kotlin.jvm.internal.l;
import p113gd.c;
import p323ud.f;
import p383yd.i;

/* JADX INFO: compiled from: specialBuiltinMembers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class T {
    public static final boolean d(InterfaceC1163b interfaceC1163b) {
        l.g(interfaceC1163b, "<this>");
        return g(interfaceC1163b) != null;
    }

    public static final String e(InterfaceC1163b callableMemberDescriptor) {
        InterfaceC1163b interfaceC1163bW;
        f fVarJ;
        l.g(callableMemberDescriptor, "callableMemberDescriptor");
        InterfaceC1163b interfaceC1163bF = f(callableMemberDescriptor);
        if (interfaceC1163bF == null || (interfaceC1163bW = e.w(interfaceC1163bF)) == null) {
            return null;
        }
        if (interfaceC1163bW instanceof a0) {
            return C2149m.f32251a.b(interfaceC1163bW);
        }
        if (!(interfaceC1163bW instanceof h0) || (fVarJ = C2142f.f32240o.j((h0) interfaceC1163bW)) == null) {
            return null;
        }
        return fVarJ.d();
    }

    private static final InterfaceC1163b f(InterfaceC1163b interfaceC1163b) {
        if (j.g0(interfaceC1163b)) {
            return g(interfaceC1163b);
        }
        return null;
    }

    public static final <T extends InterfaceC1163b> T g(T t10) {
        l.g(t10, "<this>");
        if (!U.f32192a.g().contains(t10.getName()) && !C2146j.f32244a.d().contains(e.w(t10).getName())) {
            return null;
        }
        if ((t10 instanceof a0) || (t10 instanceof Z)) {
            return (T) e.i(t10, false, P.f32189q, 1, null);
        }
        if (t10 instanceof h0) {
            return (T) e.i(t10, false, Q.f32190q, 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(InterfaceC1163b it) {
        l.g(it, "it");
        return C2149m.f32251a.d(e.w(it));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(InterfaceC1163b it) {
        l.g(it, "it");
        return C2142f.f32240o.k((h0) it);
    }

    public static final <T extends InterfaceC1163b> T j(T t10) {
        l.g(t10, "<this>");
        T t11 = (T) g(t10);
        if (t11 != null) {
            return t11;
        }
        C2145i c2145i = C2145i.f32243o;
        f name = t10.getName();
        l.f(name, "getName(...)");
        if (c2145i.n(name)) {
            return (T) e.i(t10, false, S.f32191q, 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(InterfaceC1163b it) {
        l.g(it, "it");
        return j.g0(it) && C2145i.o(it) != null;
    }

    public static final boolean l(InterfaceC1166e interfaceC1166e, InterfaceC1162a specialCallableDescriptor) {
        l.g(interfaceC1166e, "<this>");
        l.g(specialCallableDescriptor, "specialCallableDescriptor");
        InterfaceC1174m interfaceC1174mB = specialCallableDescriptor.b();
        l.e(interfaceC1174mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        AbstractC0880f0 abstractC0880f0T = ((InterfaceC1166e) interfaceC1174mB).t();
        l.f(abstractC0880f0T, "getDefaultType(...)");
        for (InterfaceC1166e interfaceC1166eS = i.s(interfaceC1166e); interfaceC1166eS != null; interfaceC1166eS = i.s(interfaceC1166eS)) {
            if (!(interfaceC1166eS instanceof c) && y.b(interfaceC1166eS.t(), abstractC0880f0T) != null) {
                return !j.g0(interfaceC1166eS);
            }
        }
        return false;
    }

    public static final boolean m(InterfaceC1163b interfaceC1163b) {
        l.g(interfaceC1163b, "<this>");
        return e.w(interfaceC1163b).b() instanceof c;
    }

    public static final boolean n(InterfaceC1163b interfaceC1163b) {
        l.g(interfaceC1163b, "<this>");
        return m(interfaceC1163b) || j.g0(interfaceC1163b);
    }
}
