package Vc;

import Md.AbstractC0880f0;

/* JADX INFO: renamed from: Vc.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: descriptorUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1179s {
    public static final InterfaceC1169h a(InterfaceC1174m interfaceC1174m) {
        kotlin.jvm.internal.l.g(interfaceC1174m, "<this>");
        InterfaceC1174m interfaceC1174mB = interfaceC1174m.b();
        if (interfaceC1174mB == null || (interfaceC1174m instanceof O)) {
            return null;
        }
        if (!b(interfaceC1174mB)) {
            return a(interfaceC1174mB);
        }
        if (interfaceC1174mB instanceof InterfaceC1169h) {
            return (InterfaceC1169h) interfaceC1174mB;
        }
        return null;
    }

    public static final boolean b(InterfaceC1174m interfaceC1174m) {
        kotlin.jvm.internal.l.g(interfaceC1174m, "<this>");
        return interfaceC1174m.b() instanceof O;
    }

    public static final boolean c(InterfaceC1186z interfaceC1186z) {
        AbstractC0880f0 abstractC0880f0T;
        Md.U uD;
        Md.U returnType;
        kotlin.jvm.internal.l.g(interfaceC1186z, "<this>");
        InterfaceC1174m interfaceC1174mB = interfaceC1186z.b();
        InterfaceC1166e interfaceC1166e = interfaceC1174mB instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1174mB : null;
        if (interfaceC1166e == null) {
            return false;
        }
        InterfaceC1166e interfaceC1166e2 = p383yd.k.g(interfaceC1166e) ? interfaceC1166e : null;
        if (interfaceC1166e2 == null || (abstractC0880f0T = interfaceC1166e2.t()) == null || (uD = Rd.d.D(abstractC0880f0T)) == null || (returnType = interfaceC1186z.getReturnType()) == null || !kotlin.jvm.internal.l.c(interfaceC1186z.getName(), Td.t.f8932e)) {
            return false;
        }
        if ((!Rd.d.s(returnType) && !Rd.d.t(returnType)) || interfaceC1186z.h().size() != 1) {
            return false;
        }
        Md.U type = interfaceC1186z.h().get(0).getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        return kotlin.jvm.internal.l.c(Rd.d.D(type), uD) && interfaceC1186z.o0().isEmpty() && interfaceC1186z.j0() == null;
    }

    public static final InterfaceC1166e d(I i10, p323ud.c fqName, p065dd.b lookupLocation) {
        InterfaceC1169h interfaceC1169hG;
        Fd.k kVarY0;
        kotlin.jvm.internal.l.g(i10, "<this>");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(lookupLocation, "lookupLocation");
        if (fqName.d()) {
            return null;
        }
        p323ud.c cVarE = fqName.e();
        kotlin.jvm.internal.l.f(cVarE, "parent(...)");
        Fd.k kVarR = i10.W(cVarE).r();
        p323ud.f fVarG = fqName.g();
        kotlin.jvm.internal.l.f(fVarG, "shortName(...)");
        InterfaceC1169h interfaceC1169hG2 = kVarR.g(fVarG, lookupLocation);
        InterfaceC1166e interfaceC1166e = interfaceC1169hG2 instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hG2 : null;
        if (interfaceC1166e != null) {
            return interfaceC1166e;
        }
        p323ud.c cVarE2 = fqName.e();
        kotlin.jvm.internal.l.f(cVarE2, "parent(...)");
        InterfaceC1166e interfaceC1166eD = d(i10, cVarE2, lookupLocation);
        if (interfaceC1166eD == null || (kVarY0 = interfaceC1166eD.y0()) == null) {
            interfaceC1169hG = null;
        } else {
            p323ud.f fVarG2 = fqName.g();
            kotlin.jvm.internal.l.f(fVarG2, "shortName(...)");
            interfaceC1169hG = kVarY0.g(fVarG2, lookupLocation);
        }
        if (interfaceC1169hG instanceof InterfaceC1166e) {
            return (InterfaceC1166e) interfaceC1169hG;
        }
        return null;
    }
}
