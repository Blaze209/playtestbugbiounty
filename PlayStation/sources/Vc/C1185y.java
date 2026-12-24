package Vc;

import java.util.List;
import p277rc.C3181o;

/* JADX INFO: renamed from: Vc.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: findClassInModule.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1185y {
    public static final InterfaceC1166e b(I i10, p323ud.b classId) {
        kotlin.jvm.internal.l.g(i10, "<this>");
        kotlin.jvm.internal.l.g(classId, "classId");
        InterfaceC1169h interfaceC1169hC = c(i10, classId);
        if (interfaceC1169hC instanceof InterfaceC1166e) {
            return (InterfaceC1166e) interfaceC1169hC;
        }
        return null;
    }

    public static final InterfaceC1169h c(I i10, p323ud.b classId) {
        InterfaceC1169h interfaceC1169hG;
        kotlin.jvm.internal.l.g(i10, "<this>");
        kotlin.jvm.internal.l.g(classId, "classId");
        I iA = p383yd.t.a(i10);
        if (iA == null) {
            W W10 = i10.W(classId.f());
            List<p323ud.f> listF = classId.g().f();
            kotlin.jvm.internal.l.f(listF, "pathSegments(...)");
            Fd.k kVarR = W10.r();
            Object objG0 = C3181o.g0(listF);
            kotlin.jvm.internal.l.f(objG0, "first(...)");
            interfaceC1169hG = kVarR.g((p323ud.f) objG0, p065dd.d.FROM_DESERIALIZATION);
            if (interfaceC1169hG == null) {
                return null;
            }
            for (p323ud.f fVar : listF.subList(1, listF.size())) {
                if (!(interfaceC1169hG instanceof InterfaceC1166e)) {
                    return null;
                }
                Fd.k kVarY0 = ((InterfaceC1166e) interfaceC1169hG).y0();
                kotlin.jvm.internal.l.d(fVar);
                InterfaceC1169h interfaceC1169hG2 = kVarY0.g(fVar, p065dd.d.FROM_DESERIALIZATION);
                interfaceC1169hG = interfaceC1169hG2 instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hG2 : null;
                if (interfaceC1169hG == null) {
                    return null;
                }
            }
        } else {
            W W11 = iA.W(classId.f());
            List<p323ud.f> listF2 = classId.g().f();
            kotlin.jvm.internal.l.f(listF2, "pathSegments(...)");
            Fd.k kVarR2 = W11.r();
            Object objG1 = C3181o.g0(listF2);
            kotlin.jvm.internal.l.f(objG1, "first(...)");
            InterfaceC1169h interfaceC1169hG3 = kVarR2.g((p323ud.f) objG1, p065dd.d.FROM_DESERIALIZATION);
            if (interfaceC1169hG3 == null) {
                interfaceC1169hG3 = null;
                break;
            }
            for (p323ud.f fVar2 : listF2.subList(1, listF2.size())) {
                if (interfaceC1169hG3 instanceof InterfaceC1166e) {
                    Fd.k kVarY1 = ((InterfaceC1166e) interfaceC1169hG3).y0();
                    kotlin.jvm.internal.l.d(fVar2);
                    InterfaceC1169h interfaceC1169hG4 = kVarY1.g(fVar2, p065dd.d.FROM_DESERIALIZATION);
                    interfaceC1169hG3 = interfaceC1169hG4 instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hG4 : null;
                    if (interfaceC1169hG3 != null) {
                    }
                }
                interfaceC1169hG3 = null;
            }
            if (interfaceC1169hG3 != null) {
                return interfaceC1169hG3;
            }
            W W12 = i10.W(classId.f());
            List<p323ud.f> listF3 = classId.g().f();
            kotlin.jvm.internal.l.f(listF3, "pathSegments(...)");
            Fd.k kVarR3 = W12.r();
            Object objG2 = C3181o.g0(listF3);
            kotlin.jvm.internal.l.f(objG2, "first(...)");
            interfaceC1169hG = kVarR3.g((p323ud.f) objG2, p065dd.d.FROM_DESERIALIZATION);
            if (interfaceC1169hG == null) {
                return null;
            }
            for (p323ud.f fVar3 : listF3.subList(1, listF3.size())) {
                if (!(interfaceC1169hG instanceof InterfaceC1166e)) {
                    return null;
                }
                Fd.k kVarY2 = ((InterfaceC1166e) interfaceC1169hG).y0();
                kotlin.jvm.internal.l.d(fVar3);
                InterfaceC1169h interfaceC1169hG5 = kVarY2.g(fVar3, p065dd.d.FROM_DESERIALIZATION);
                interfaceC1169hG = interfaceC1169hG5 instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hG5 : null;
                if (interfaceC1169hG == null) {
                    return null;
                }
            }
        }
        return interfaceC1169hG;
    }

    public static final InterfaceC1166e d(I i10, p323ud.b classId, N notFoundClasses) {
        kotlin.jvm.internal.l.g(i10, "<this>");
        kotlin.jvm.internal.l.g(classId, "classId");
        kotlin.jvm.internal.l.g(notFoundClasses, "notFoundClasses");
        InterfaceC1166e interfaceC1166eB = b(i10, classId);
        return interfaceC1166eB != null ? interfaceC1166eB : notFoundClasses.d(classId, Yd.l.I(Yd.l.A(Yd.l.i(classId, new kotlin.jvm.internal.w() { // from class: Vc.y.a
            @Override // Mc.n
            public Object get(Object obj) {
                return ((p323ud.b) obj).e();
            }

            @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
            public String getName() {
                return "outerClassId";
            }

            @Override // kotlin.jvm.internal.AbstractC2919c
            public Mc.f getOwner() {
                return kotlin.jvm.internal.D.b(p323ud.b.class);
            }

            @Override // kotlin.jvm.internal.AbstractC2919c
            public String getSignature() {
                return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
            }
        }), C1184x.f10150q)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(p323ud.b it) {
        kotlin.jvm.internal.l.g(it, "it");
        return 0;
    }

    public static final m0 f(I i10, p323ud.b classId) {
        kotlin.jvm.internal.l.g(i10, "<this>");
        kotlin.jvm.internal.l.g(classId, "classId");
        InterfaceC1169h interfaceC1169hC = c(i10, classId);
        if (interfaceC1169hC instanceof m0) {
            return (m0) interfaceC1169hC;
        }
        return null;
    }
}
