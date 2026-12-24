package Td;

import Md.AbstractC0880f0;
import Md.U;
import Vc.C1179s;
import Vc.C1185y;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.d0;
import Vc.m0;
import Vc.u0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class s extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f8896a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<h> f8897b;

    static {
        p323ud.f fVar = t.f8944k;
        k.b bVar = k.b.f8885b;
        h hVar = new h(fVar, new f[]{bVar, new A.a(1)}, (Function1) null, 4, (DefaultConstructorMarker) null);
        h hVar2 = new h(t.f8945l, new f[]{bVar, new A.a(2)}, p.f8893q);
        p323ud.f fVar2 = t.f8926b;
        m mVar = m.f8887a;
        A.a aVar = new A.a(2);
        j jVar = j.f8881a;
        h hVar3 = new h(fVar2, new f[]{bVar, mVar, aVar, jVar}, (Function1) null, 4, (DefaultConstructorMarker) null);
        h hVar4 = new h(t.f8928c, new f[]{bVar, mVar, new A.a(3), jVar}, (Function1) null, 4, (DefaultConstructorMarker) null);
        h hVar5 = new h(t.f8930d, new f[]{bVar, mVar, new A.b(2), jVar}, (Function1) null, 4, (DefaultConstructorMarker) null);
        h hVar6 = new h(t.f8940i, new f[]{bVar}, (Function1) null, 4, (DefaultConstructorMarker) null);
        p323ud.f fVar3 = t.f8938h;
        A.d dVar = A.d.f8860b;
        v.a aVar2 = v.a.f8964d;
        h hVar7 = new h(fVar3, new f[]{bVar, dVar, mVar, aVar2}, (Function1) null, 4, (DefaultConstructorMarker) null);
        p323ud.f fVar4 = t.f8942j;
        A.c cVar = A.c.f8859b;
        f8897b = C3181o.o(hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, new h(fVar4, new f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(t.f8946m, new f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(t.f8947n, new f[]{bVar, cVar, aVar2}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(t.f8906I, new f[]{bVar, dVar, mVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(t.f8907J, new f[]{bVar, dVar, mVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(t.f8932e, new f[]{k.a.f8884b}, q.f8894q), new h(t.f8936g, new f[]{bVar, v.b.f8965d, dVar, mVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(t.f8923Z, new f[]{bVar, dVar, mVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(t.f8922Y, new f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(C3181o.o(t.f8957x, t.f8958y), new f[]{bVar}, r.f8895q), new h(t.f8933e0, new f[]{bVar, v.c.f8966d, dVar, mVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(t.f8949p, new f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null));
    }

    private s() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(InterfaceC1186z Checks) {
        kotlin.jvm.internal.l.g(Checks, "$this$Checks");
        List<u0> listH = Checks.h();
        kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
        u0 u0Var = (u0) C3181o.t0(listH);
        boolean z10 = false;
        if (u0Var != null && !Cd.e.f(u0Var) && u0Var.i0() == null) {
            z10 = true;
        }
        if (z10) {
            return null;
        }
        return "last parameter should not have a default value or be a vararg";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    public static final String g(InterfaceC1186z Checks) {
        boolean z10;
        kotlin.jvm.internal.l.g(Checks, "$this$Checks");
        InterfaceC1174m interfaceC1174mB = Checks.b();
        kotlin.jvm.internal.l.f(interfaceC1174mB, "getContainingDeclaration(...)");
        if (h(interfaceC1174mB)) {
            z10 = true;
        } else {
            Collection<? extends InterfaceC1186z> collectionE = Checks.e();
            kotlin.jvm.internal.l.f(collectionE, "getOverriddenDescriptors(...)");
            if (!collectionE.isEmpty()) {
                Iterator<T> it = collectionE.iterator();
                while (true) {
                    if (it.hasNext()) {
                        InterfaceC1174m interfaceC1174mB2 = ((InterfaceC1186z) it.next()).b();
                        kotlin.jvm.internal.l.f(interfaceC1174mB2, "getContainingDeclaration(...)");
                        if (h(interfaceC1174mB2)) {
                        }
                    } else if (C1179s.c(Checks)) {
                        z10 = false;
                    }
                    z10 = true;
                }
            } else if (C1179s.c(Checks)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        if (z10) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("must override ''equals()'' in Any");
        InterfaceC1174m interfaceC1174mB3 = Checks.b();
        kotlin.jvm.internal.l.f(interfaceC1174mB3, "getContainingDeclaration(...)");
        if (p383yd.k.g(interfaceC1174mB3)) {
            p368xd.n nVar = p368xd.n.f49719j;
            InterfaceC1174m interfaceC1174mB4 = Checks.b();
            kotlin.jvm.internal.l.e(interfaceC1174mB4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            AbstractC0880f0 abstractC0880f0T = ((InterfaceC1166e) interfaceC1174mB4).t();
            kotlin.jvm.internal.l.f(abstractC0880f0T, "getDefaultType(...)");
            sb2.append(" or define ''equals(other: " + nVar.U(Rd.d.D(abstractC0880f0T)) + "): Boolean''");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    private static final boolean h(InterfaceC1174m interfaceC1174m) {
        return (interfaceC1174m instanceof InterfaceC1166e) && Sc.j.a0((InterfaceC1166e) interfaceC1174m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i(InterfaceC1186z Checks) {
        boolean zW;
        kotlin.jvm.internal.l.g(Checks, "$this$Checks");
        d0 d0VarC0 = Checks.c0();
        if (d0VarC0 == null) {
            d0VarC0 = Checks.j0();
        }
        s sVar = f8896a;
        boolean z10 = false;
        if (d0VarC0 != null) {
            U returnType = Checks.getReturnType();
            if (returnType != null) {
                U type = d0VarC0.getType();
                kotlin.jvm.internal.l.f(type, "getType(...)");
                zW = Rd.d.w(returnType, type);
            } else {
                zW = false;
            }
            if (zW || sVar.j(Checks, d0VarC0)) {
                z10 = true;
            }
        }
        if (z10) {
            return null;
        }
        return "receiver must be a supertype of the return type";
    }

    private final boolean j(InterfaceC1186z interfaceC1186z, d0 d0Var) {
        p323ud.b bVarN;
        U returnType;
        Gd.g value = d0Var.getValue();
        kotlin.jvm.internal.l.f(value, "getValue(...)");
        if (!(value instanceof Gd.e)) {
            return false;
        }
        InterfaceC1166e interfaceC1166eS = ((Gd.e) value).s();
        if (!interfaceC1166eS.J() || (bVarN = Cd.e.n(interfaceC1166eS)) == null) {
            return false;
        }
        InterfaceC1169h interfaceC1169hC = C1185y.c(Cd.e.s(interfaceC1166eS), bVarN);
        m0 m0Var = interfaceC1169hC instanceof m0 ? (m0) interfaceC1169hC : null;
        if (m0Var == null || (returnType = interfaceC1186z.getReturnType()) == null) {
            return false;
        }
        return Rd.d.w(returnType, m0Var.S());
    }

    @Override // Td.b
    public List<h> b() {
        return f8897b;
    }
}
