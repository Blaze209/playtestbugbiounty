package p383yd;

import Fc.o;
import Md.y0;
import Vc.E;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.O;
import Vc.i0;
import Vc.n0;
import java.util.Collection;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: DescriptorEquivalenceForOverrides.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f50075a = new g();

    private g() {
    }

    public static /* synthetic */ boolean f(g gVar, InterfaceC1162a interfaceC1162a, InterfaceC1162a interfaceC1162a2, boolean z10, boolean z11, boolean z12, Nd.g gVar2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        boolean z13 = z11;
        if ((i10 & 16) != 0) {
            z12 = false;
        }
        return gVar.e(interfaceC1162a, interfaceC1162a2, z10, z13, z12, gVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(InterfaceC1174m interfaceC1174m, InterfaceC1174m interfaceC1174m2) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(boolean z10, InterfaceC1162a interfaceC1162a, InterfaceC1162a interfaceC1162a2, y0 c10, y0 c11) {
        l.g(c10, "c1");
        l.g(c11, "c2");
        if (l.c(c10, c11)) {
            return true;
        }
        InterfaceC1169h interfaceC1169hT = c10.t();
        InterfaceC1169h interfaceC1169hT2 = c11.t();
        if ((interfaceC1169hT instanceof n0) && (interfaceC1169hT2 instanceof n0)) {
            return f50075a.n((n0) interfaceC1169hT, (n0) interfaceC1169hT2, z10, new f(interfaceC1162a, interfaceC1162a2));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(InterfaceC1162a interfaceC1162a, InterfaceC1162a interfaceC1162a2, InterfaceC1174m interfaceC1174m, InterfaceC1174m interfaceC1174m2) {
        return l.c(interfaceC1174m, interfaceC1162a) && l.c(interfaceC1174m2, interfaceC1162a2);
    }

    private final boolean j(InterfaceC1166e interfaceC1166e, InterfaceC1166e interfaceC1166e2) {
        return l.c(interfaceC1166e.l(), interfaceC1166e2.l());
    }

    public static /* synthetic */ boolean l(g gVar, InterfaceC1174m interfaceC1174m, InterfaceC1174m interfaceC1174m2, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        return gVar.k(interfaceC1174m, interfaceC1174m2, z10, z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean o(g gVar, n0 n0Var, n0 n0Var2, boolean z10, o oVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            oVar = c.f50068q;
        }
        return gVar.n(n0Var, n0Var2, z10, oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(InterfaceC1174m interfaceC1174m, InterfaceC1174m interfaceC1174m2) {
        return false;
    }

    private final boolean q(InterfaceC1174m interfaceC1174m, InterfaceC1174m interfaceC1174m2, o<? super InterfaceC1174m, ? super InterfaceC1174m, Boolean> oVar, boolean z10) {
        InterfaceC1174m interfaceC1174mB = interfaceC1174m.b();
        InterfaceC1174m interfaceC1174mB2 = interfaceC1174m2.b();
        return ((interfaceC1174mB instanceof InterfaceC1163b) || (interfaceC1174mB2 instanceof InterfaceC1163b)) ? oVar.invoke(interfaceC1174mB, interfaceC1174mB2).booleanValue() : l(this, interfaceC1174mB, interfaceC1174mB2, z10, false, 8, null);
    }

    private final i0 r(InterfaceC1162a interfaceC1162a) {
        while (interfaceC1162a instanceof InterfaceC1163b) {
            InterfaceC1163b interfaceC1163b = (InterfaceC1163b) interfaceC1162a;
            if (interfaceC1163b.i() != InterfaceC1163b.a.FAKE_OVERRIDE) {
                break;
            }
            Collection<? extends InterfaceC1163b> collectionE = interfaceC1163b.e();
            l.f(collectionE, "getOverriddenDescriptors(...)");
            interfaceC1162a = (InterfaceC1163b) C3181o.E0(collectionE);
            if (interfaceC1162a == null) {
                return null;
            }
        }
        return interfaceC1162a.j();
    }

    public final boolean e(InterfaceC1162a a10, InterfaceC1162a b10, boolean z10, boolean z11, boolean z12, Nd.g kotlinTypeRefiner) {
        l.g(a10, "a");
        l.g(b10, "b");
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (l.c(a10, b10)) {
            return true;
        }
        if (!l.c(a10.getName(), b10.getName())) {
            return false;
        }
        if (z11 && (a10 instanceof E) && (b10 instanceof E) && ((E) a10).J() != ((E) b10).J()) {
            return false;
        }
        if ((l.c(a10.b(), b10.b()) && (!z10 || !l.c(r(a10), r(b10)))) || i.E(a10) || i.E(b10) || !q(a10, b10, d.f50069q, z10)) {
            return false;
        }
        o oVarI = o.i(kotlinTypeRefiner, new e(z10, a10, b10));
        l.f(oVarI, "create(...)");
        o.i.a aVarC = oVarI.E(a10, b10, null, !z12).c();
        o.i.a aVar = o.i.a.OVERRIDABLE;
        return aVarC == aVar && oVarI.E(b10, a10, null, z12 ^ true).c() == aVar;
    }

    public final boolean k(InterfaceC1174m interfaceC1174m, InterfaceC1174m interfaceC1174m2, boolean z10, boolean z11) {
        if ((interfaceC1174m instanceof InterfaceC1166e) && (interfaceC1174m2 instanceof InterfaceC1166e)) {
            return j((InterfaceC1166e) interfaceC1174m, (InterfaceC1166e) interfaceC1174m2);
        }
        if ((interfaceC1174m instanceof n0) && (interfaceC1174m2 instanceof n0)) {
            return o(this, (n0) interfaceC1174m, (n0) interfaceC1174m2, z10, null, 8, null);
        }
        if ((interfaceC1174m instanceof InterfaceC1162a) && (interfaceC1174m2 instanceof InterfaceC1162a)) {
            return f(this, (InterfaceC1162a) interfaceC1174m, (InterfaceC1162a) interfaceC1174m2, z10, z11, false, Nd.g.a.f6348a, 16, null);
        }
        return ((interfaceC1174m instanceof O) && (interfaceC1174m2 instanceof O)) ? l.c(((O) interfaceC1174m).d(), ((O) interfaceC1174m2).d()) : l.c(interfaceC1174m, interfaceC1174m2);
    }

    public final boolean m(n0 a10, n0 b10, boolean z10) {
        l.g(a10, "a");
        l.g(b10, "b");
        return o(this, a10, b10, z10, null, 8, null);
    }

    public final boolean n(n0 a10, n0 b10, boolean z10, o<? super InterfaceC1174m, ? super InterfaceC1174m, Boolean> equivalentCallables) {
        l.g(a10, "a");
        l.g(b10, "b");
        l.g(equivalentCallables, "equivalentCallables");
        if (l.c(a10, b10)) {
            return true;
        }
        return !l.c(a10.b(), b10.b()) && q(a10, b10, equivalentCallables, z10) && a10.getIndex() == b10.getIndex();
    }
}
