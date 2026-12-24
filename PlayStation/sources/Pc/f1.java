package Pc;

import Kd.InterfaceC0802b;
import Kd.InterfaceC0819t;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1173l;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import java.lang.reflect.Method;
import kotlin.Metadata;
import p033bd.C1771f;

/* JADX INFO: compiled from: RuntimeTypeMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001c\u001a\u00020\u001b2\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0019¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u001e\u0010#\u001a\u0004\u0018\u00010 *\u0006\u0012\u0002\b\u00030\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"LPc/f1;", "", "<init>", "()V", "LVc/z;", "descriptor", "", "b", "(LVc/z;)Z", "LPc/n$e;", "d", "(LVc/z;)LPc/n$e;", "LVc/b;", "", "e", "(LVc/b;)Ljava/lang/String;", "possiblySubstitutedFunction", "LPc/n;", "g", "(LVc/z;)LPc/n;", "LVc/a0;", "possiblyOverriddenProperty", "LPc/p;", "f", "(LVc/a0;)LPc/p;", "Ljava/lang/Class;", "klass", "Lud/b;", "c", "(Ljava/lang/Class;)Lud/b;", "Lud/b;", "JAVA_LANG_VOID", "LSc/m;", "getPrimitiveType", "(Ljava/lang/Class;)Lorg/jetbrains/kotlin/builtins/PrimitiveType;", "primitiveType", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f7348a = new f1();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final p323ud.b JAVA_LANG_VOID = p323ud.b.f47541d.c(new p323ud.c("java.lang.Void"));

    private f1() {
    }

    private final Sc.m a(Class<?> cls) {
        if (cls.isPrimitive()) {
            return Dd.e.e(cls.getSimpleName()).j();
        }
        return null;
    }

    private final boolean b(InterfaceC1186z descriptor) {
        if (p383yd.h.p(descriptor) || p383yd.h.q(descriptor)) {
            return true;
        }
        return kotlin.jvm.internal.l.c(descriptor.getName(), Uc.a.f9567e.a()) && descriptor.h().isEmpty();
    }

    private final AbstractC1035n.e d(InterfaceC1186z descriptor) {
        return new AbstractC1035n.e(new td.d.b(e(descriptor), p218nd.C.c(descriptor, false, false, 1, null)));
    }

    private final String e(InterfaceC1163b descriptor) {
        String strE = p081ed.T.e(descriptor);
        if (strE != null) {
            return strE;
        }
        if (descriptor instanceof Vc.b0) {
            String strD = Cd.e.w(descriptor).getName().d();
            kotlin.jvm.internal.l.f(strD, "asString(...)");
            return p081ed.H.b(strD);
        }
        if (descriptor instanceof Vc.c0) {
            String strD2 = Cd.e.w(descriptor).getName().d();
            kotlin.jvm.internal.l.f(strD2, "asString(...)");
            return p081ed.H.e(strD2);
        }
        String strD3 = descriptor.getName().d();
        kotlin.jvm.internal.l.f(strD3, "asString(...)");
        return strD3;
    }

    public final p323ud.b c(Class<?> klass) {
        p323ud.b bVarM;
        kotlin.jvm.internal.l.g(klass, "klass");
        if (!klass.isArray()) {
            if (kotlin.jvm.internal.l.c(klass, Void.TYPE)) {
                return JAVA_LANG_VOID;
            }
            Sc.m mVarA = a(klass);
            if (mVarA != null) {
                return new p323ud.b(Sc.p.f8283A, mVarA.l());
            }
            p323ud.b bVarE = C1771f.e(klass);
            return (bVarE.i() || (bVarM = Uc.c.f9571a.m(bVarE.a())) == null) ? bVarE : bVarM;
        }
        Class<?> componentType = klass.getComponentType();
        kotlin.jvm.internal.l.f(componentType, "getComponentType(...)");
        Sc.m mVarA2 = a(componentType);
        if (mVarA2 != null) {
            return new p323ud.b(Sc.p.f8283A, mVarA2.j());
        }
        ud.b.a aVar = p323ud.b.f47541d;
        p323ud.c cVarL = Sc.p.a.f8374i.l();
        kotlin.jvm.internal.l.f(cVarL, "toSafe(...)");
        return aVar.c(cVarL);
    }

    public final AbstractC1039p f(Vc.a0 possiblyOverriddenProperty) {
        kotlin.jvm.internal.l.g(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        Vc.a0 a0VarA = ((Vc.a0) p383yd.i.L(possiblyOverriddenProperty)).K0();
        kotlin.jvm.internal.l.f(a0VarA, "getOriginal(...)");
        if (a0VarA instanceof Kd.N) {
            Kd.N n10 = (Kd.N) a0VarA;
            p248pd.n nVarF1 = n10.D();
            wd.i.f<p248pd.n, sd.a.d> propertySignature = p293sd.a.f46287d;
            kotlin.jvm.internal.l.f(propertySignature, "propertySignature");
            sd.a.d dVar = (sd.a.d) p278rd.e.a(nVarF1, propertySignature);
            if (dVar != null) {
                return new AbstractC1039p.c(a0VarA, nVarF1, dVar, n10.V(), n10.P());
            }
        } else if (a0VarA instanceof p113gd.f) {
            p113gd.f fVar = (p113gd.f) a0VarA;
            Vc.i0 i0VarJ = fVar.j();
            p173kd.a aVar = i0VarJ instanceof p173kd.a ? (p173kd.a) i0VarJ : null;
            p188ld.l lVarB = aVar != null ? aVar.b() : null;
            if (lVarB instanceof p033bd.w) {
                return new AbstractC1039p.a(((p033bd.w) lVarB).S());
            }
            if (lVarB instanceof p033bd.z) {
                Method methodS = ((p033bd.z) lVarB).S();
                Vc.c0 c0VarG = fVar.g();
                Vc.i0 i0VarJ2 = c0VarG != null ? c0VarG.j() : null;
                p173kd.a aVar2 = i0VarJ2 instanceof p173kd.a ? (p173kd.a) i0VarJ2 : null;
                p188ld.l lVarB2 = aVar2 != null ? aVar2.b() : null;
                p033bd.z zVar = lVarB2 instanceof p033bd.z ? (p033bd.z) lVarB2 : null;
                return new AbstractC1039p.b(methodS, zVar != null ? zVar.S() : null);
            }
            throw new Y0("Incorrect resolution sequence for Java field " + a0VarA + " (source = " + lVarB + ')');
        }
        Vc.b0 b0VarF = a0VarA.f();
        kotlin.jvm.internal.l.d(b0VarF);
        AbstractC1035n.e eVarD = d(b0VarF);
        Vc.c0 c0VarG2 = a0VarA.g();
        return new AbstractC1039p.d(eVarD, c0VarG2 != null ? d(c0VarG2) : null);
    }

    public final AbstractC1035n g(InterfaceC1186z possiblySubstitutedFunction) {
        Method methodS;
        td.d.b bVarB;
        td.d.b bVarE;
        kotlin.jvm.internal.l.g(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        InterfaceC1186z interfaceC1186zA = ((InterfaceC1186z) p383yd.i.L(possiblySubstitutedFunction)).K0();
        kotlin.jvm.internal.l.f(interfaceC1186zA, "getOriginal(...)");
        if (!(interfaceC1186zA instanceof InterfaceC0802b)) {
            if (interfaceC1186zA instanceof p113gd.e) {
                Vc.i0 i0VarJ = ((p113gd.e) interfaceC1186zA).j();
                p173kd.a aVar = i0VarJ instanceof p173kd.a ? (p173kd.a) i0VarJ : null;
                p188ld.l lVarB = aVar != null ? aVar.b() : null;
                p033bd.z zVar = lVarB instanceof p033bd.z ? (p033bd.z) lVarB : null;
                if (zVar != null && (methodS = zVar.S()) != null) {
                    return new AbstractC1035n.c(methodS);
                }
                throw new Y0("Incorrect resolution sequence for Java method " + interfaceC1186zA);
            }
            if (!(interfaceC1186zA instanceof p113gd.b)) {
                if (b(interfaceC1186zA)) {
                    return d(interfaceC1186zA);
                }
                throw new Y0("Unknown origin of " + interfaceC1186zA + " (" + interfaceC1186zA.getClass() + ')');
            }
            Vc.i0 i0VarJ2 = ((p113gd.b) interfaceC1186zA).j();
            p173kd.a aVar2 = i0VarJ2 instanceof p173kd.a ? (p173kd.a) i0VarJ2 : null;
            p188ld.l lVarB2 = aVar2 != null ? aVar2.b() : null;
            if (lVarB2 instanceof p033bd.t) {
                return new AbstractC1035n.b(((p033bd.t) lVarB2).S());
            }
            if (lVarB2 instanceof p033bd.q) {
                p033bd.q qVar = (p033bd.q) lVarB2;
                if (qVar.q()) {
                    return new AbstractC1035n.a(qVar.w());
                }
            }
            throw new Y0("Incorrect resolution sequence for Java constructor " + interfaceC1186zA + " (" + lVarB2 + ')');
        }
        InterfaceC0819t interfaceC0819t = (InterfaceC0819t) interfaceC1186zA;
        p353wd.q qVarD = interfaceC0819t.D();
        if ((qVarD instanceof p248pd.i) && (bVarE = p308td.i.f46878a.e((p248pd.i) qVarD, interfaceC0819t.V(), interfaceC0819t.P())) != null) {
            return new AbstractC1035n.e(bVarE);
        }
        if (!(qVarD instanceof p248pd.d) || (bVarB = p308td.i.f46878a.b((p248pd.d) qVarD, interfaceC0819t.V(), interfaceC0819t.P())) == null) {
            return d(interfaceC1186zA);
        }
        InterfaceC1174m interfaceC1174mB = possiblySubstitutedFunction.b();
        kotlin.jvm.internal.l.f(interfaceC1174mB, "getContainingDeclaration(...)");
        if (p383yd.k.b(interfaceC1174mB)) {
            return new AbstractC1035n.e(bVarB);
        }
        InterfaceC1174m interfaceC1174mB2 = possiblySubstitutedFunction.b();
        kotlin.jvm.internal.l.f(interfaceC1174mB2, "getContainingDeclaration(...)");
        if (!p383yd.k.d(interfaceC1174mB2)) {
            return new AbstractC1035n.d(bVarB);
        }
        InterfaceC1173l interfaceC1173l = (InterfaceC1173l) possiblySubstitutedFunction;
        if (interfaceC1173l.A()) {
            if (!kotlin.jvm.internal.l.c(bVarB.e(), "constructor-impl") || !Zd.l.s(bVarB.d(), ")V", false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarB).toString());
            }
        } else {
            if (!kotlin.jvm.internal.l.c(bVarB.e(), "constructor-impl")) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarB).toString());
            }
            InterfaceC1166e interfaceC1166eB = interfaceC1173l.B();
            kotlin.jvm.internal.l.f(interfaceC1166eB, "getConstructedClass(...)");
            String strU = Qc.o.u(interfaceC1166eB);
            if (Zd.l.s(bVarB.d(), ")V", false, 2, null)) {
                bVarB = td.d.b.c(bVarB, null, Zd.l.r0(bVarB.d(), "V") + strU, 1, null);
            } else if (!Zd.l.s(bVarB.d(), strU, false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarB).toString());
            }
        }
        return new AbstractC1035n.e(bVarB);
    }
}
