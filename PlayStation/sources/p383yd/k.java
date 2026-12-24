package p383yd;

import Cd.e;
import Md.AbstractC0880f0;
import Md.J0;
import Md.Q0;
import Md.U;
import Nd.u;
import Vc.A;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.J;
import Vc.a0;
import Vc.b0;
import Vc.s0;
import Vc.v0;
import kotlin.jvm.internal.l;
import p323ud.b;
import p323ud.c;
import p323ud.f;

/* JADX INFO: compiled from: inlineClassesUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f50085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f50086b;

    static {
        c cVar = new c("kotlin.jvm.JvmInline");
        f50085a = cVar;
        f50086b = b.f47541d.c(cVar);
    }

    public static final boolean a(InterfaceC1162a interfaceC1162a) {
        l.g(interfaceC1162a, "<this>");
        if (interfaceC1162a instanceof b0) {
            a0 a0VarB0 = ((b0) interfaceC1162a).B0();
            l.f(a0VarB0, "getCorrespondingProperty(...)");
            if (f(a0VarB0)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean b(InterfaceC1174m interfaceC1174m) {
        l.g(interfaceC1174m, "<this>");
        return (interfaceC1174m instanceof InterfaceC1166e) && (((InterfaceC1166e) interfaceC1174m).z0() instanceof A);
    }

    public static final boolean c(U u10) {
        l.g(u10, "<this>");
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        if (interfaceC1169hT != null) {
            return b(interfaceC1169hT);
        }
        return false;
    }

    public static final boolean d(InterfaceC1174m interfaceC1174m) {
        l.g(interfaceC1174m, "<this>");
        return (interfaceC1174m instanceof InterfaceC1166e) && (((InterfaceC1166e) interfaceC1174m).z0() instanceof J);
    }

    public static final boolean e(v0 v0Var) {
        A<AbstractC0880f0> aQ;
        l.g(v0Var, "<this>");
        if (v0Var.j0() == null) {
            InterfaceC1174m interfaceC1174mB = v0Var.b();
            f fVarC = null;
            InterfaceC1166e interfaceC1166e = interfaceC1174mB instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1174mB : null;
            if (interfaceC1166e != null && (aQ = e.q(interfaceC1166e)) != null) {
                fVarC = aQ.c();
            }
            if (l.c(fVarC, v0Var.getName())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean f(v0 v0Var) {
        s0<AbstractC0880f0> s0VarZ0;
        l.g(v0Var, "<this>");
        if (v0Var.j0() == null) {
            InterfaceC1174m interfaceC1174mB = v0Var.b();
            InterfaceC1166e interfaceC1166e = interfaceC1174mB instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1174mB : null;
            if (interfaceC1166e != null && (s0VarZ0 = interfaceC1166e.z0()) != null) {
                f name = v0Var.getName();
                l.f(name, "getName(...)");
                if (s0VarZ0.a(name)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean g(InterfaceC1174m interfaceC1174m) {
        l.g(interfaceC1174m, "<this>");
        return b(interfaceC1174m) || d(interfaceC1174m);
    }

    public static final boolean h(U u10) {
        l.g(u10, "<this>");
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        if (interfaceC1169hT != null) {
            return g(interfaceC1169hT);
        }
        return false;
    }

    public static final boolean i(U u10) {
        l.g(u10, "<this>");
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        return (interfaceC1169hT == null || !d(interfaceC1169hT) || u.f6374a.A0(u10)) ? false : true;
    }

    public static final U j(U u10) {
        l.g(u10, "<this>");
        U uK = k(u10);
        if (uK != null) {
            return J0.f(u10).p(uK, Q0.INVARIANT);
        }
        return null;
    }

    public static final U k(U u10) {
        A<AbstractC0880f0> aQ;
        l.g(u10, "<this>");
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        InterfaceC1166e interfaceC1166e = interfaceC1169hT instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hT : null;
        if (interfaceC1166e == null || (aQ = e.q(interfaceC1166e)) == null) {
            return null;
        }
        return (AbstractC0880f0) aQ.d();
    }
}
