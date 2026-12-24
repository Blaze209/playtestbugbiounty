package p081ed;

import Cd.e;
import Md.U;
import Rd.d;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.u0;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p113gd.c;
import p218nd.C;
import p218nd.s;
import p262qc.n;
import p277rc.C3181o;
import p323ud.f;
import p383yd.j;

/* JADX INFO: compiled from: JavaIncompatibilityRulesOverridabilityCondition.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class z implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f32274a = new a(null);

    /* JADX INFO: compiled from: JavaIncompatibilityRulesOverridabilityCondition.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean b(InterfaceC1186z interfaceC1186z) {
            if (interfaceC1186z.h().size() != 1) {
                return false;
            }
            InterfaceC1174m interfaceC1174mB = interfaceC1186z.b();
            InterfaceC1166e interfaceC1166e = interfaceC1174mB instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1174mB : null;
            if (interfaceC1166e == null) {
                return false;
            }
            List<u0> listH = interfaceC1186z.h();
            l.f(listH, "getValueParameters(...)");
            InterfaceC1169h interfaceC1169hT = ((u0) C3181o.D0(listH)).getType().N0().t();
            InterfaceC1166e interfaceC1166e2 = interfaceC1169hT instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hT : null;
            return interfaceC1166e2 != null && Sc.j.r0(interfaceC1166e) && l.c(e.o(interfaceC1166e), e.o(interfaceC1166e2));
        }

        private final s c(InterfaceC1186z interfaceC1186z, u0 u0Var) {
            if (C.e(interfaceC1186z) || b(interfaceC1186z)) {
                U type = u0Var.getType();
                l.f(type, "getType(...)");
                return C.g(d.B(type));
            }
            U type2 = u0Var.getType();
            l.f(type2, "getType(...)");
            return C.g(type2);
        }

        public final boolean a(InterfaceC1162a superDescriptor, InterfaceC1162a subDescriptor) {
            l.g(superDescriptor, "superDescriptor");
            l.g(subDescriptor, "subDescriptor");
            if ((subDescriptor instanceof p113gd.e) && (superDescriptor instanceof InterfaceC1186z)) {
                p113gd.e eVar = (p113gd.e) subDescriptor;
                eVar.h().size();
                InterfaceC1186z interfaceC1186z = (InterfaceC1186z) superDescriptor;
                interfaceC1186z.h().size();
                List<u0> listH = eVar.K0().h();
                l.f(listH, "getValueParameters(...)");
                List<u0> listH2 = interfaceC1186z.K0().h();
                l.f(listH2, "getValueParameters(...)");
                for (n nVar : C3181o.W0(listH, listH2)) {
                    u0 u0Var = (u0) nVar.a();
                    u0 u0Var2 = (u0) nVar.b();
                    l.d(u0Var);
                    boolean z10 = c((InterfaceC1186z) subDescriptor, u0Var) instanceof s.d;
                    l.d(u0Var2);
                    if (z10 != (c(interfaceC1186z, u0Var2) instanceof s.d)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private a() {
        }
    }

    private final boolean c(InterfaceC1162a interfaceC1162a, InterfaceC1162a interfaceC1162a2, InterfaceC1166e interfaceC1166e) {
        if ((interfaceC1162a instanceof InterfaceC1163b) && (interfaceC1162a2 instanceof InterfaceC1186z) && !Sc.j.g0(interfaceC1162a2)) {
            C2145i c2145i = C2145i.f32243o;
            InterfaceC1186z interfaceC1186z = (InterfaceC1186z) interfaceC1162a2;
            f name = interfaceC1186z.getName();
            l.f(name, "getName(...)");
            if (!c2145i.n(name)) {
                U.a aVar = U.f32192a;
                f name2 = interfaceC1186z.getName();
                l.f(name2, "getName(...)");
                if (!aVar.k(name2)) {
                    return false;
                }
            }
            InterfaceC1163b interfaceC1163bJ = T.j((InterfaceC1163b) interfaceC1162a);
            boolean z10 = interfaceC1162a instanceof InterfaceC1186z;
            InterfaceC1186z interfaceC1186z2 = z10 ? (InterfaceC1186z) interfaceC1162a : null;
            if (!(interfaceC1186z2 != null && interfaceC1186z.w0() == interfaceC1186z2.w0()) && (interfaceC1163bJ == null || !interfaceC1186z.w0())) {
                return true;
            }
            if ((interfaceC1166e instanceof c) && interfaceC1186z.a0() == null && interfaceC1163bJ != null && !T.l(interfaceC1166e, interfaceC1163bJ)) {
                if ((interfaceC1163bJ instanceof InterfaceC1186z) && z10 && C2145i.l((InterfaceC1186z) interfaceC1163bJ) != null) {
                    String strC = C.c(interfaceC1186z, false, false, 2, null);
                    InterfaceC1186z interfaceC1186zK0 = ((InterfaceC1186z) interfaceC1162a).K0();
                    l.f(interfaceC1186zK0, "getOriginal(...)");
                    if (l.c(strC, C.c(interfaceC1186zK0, false, false, 2, null))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // p383yd.j
    public j.b a(InterfaceC1162a superDescriptor, InterfaceC1162a subDescriptor, InterfaceC1166e interfaceC1166e) {
        l.g(superDescriptor, "superDescriptor");
        l.g(subDescriptor, "subDescriptor");
        if (c(superDescriptor, subDescriptor, interfaceC1166e)) {
            return j.b.INCOMPATIBLE;
        }
        return f32274a.a(superDescriptor, subDescriptor) ? j.b.INCOMPATIBLE : j.b.UNKNOWN;
    }

    @Override // p383yd.j
    public j.a b() {
        return j.a.CONFLICTS_ONLY;
    }
}
