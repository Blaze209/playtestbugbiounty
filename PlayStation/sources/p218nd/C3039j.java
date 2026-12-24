package p218nd;

import Fc.p;
import Md.E0;
import Md.J;
import Md.M0;
import Md.Q0;
import Md.T;
import Md.U;
import Md.y0;
import Nd.u;
import Rd.d;
import Sc.i;
import Sc.j;
import Sc.q;
import Vc.EnumC1167f;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1173l;
import Vc.InterfaceC1174m;
import Vc.O;
import Vc.b0;
import Vc.m0;
import Vc.n0;
import kotlin.jvm.internal.l;
import p262qc.E;
import p323ud.c;
import p323ud.h;
import p383yd.k;

/* JADX INFO: renamed from: nd.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: descriptorBasedTypeSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3039j {
    public static final String a(InterfaceC1166e klass, G<?> typeMappingConfiguration) {
        l.g(klass, "klass");
        l.g(typeMappingConfiguration, "typeMappingConfiguration");
        String strA = typeMappingConfiguration.a(klass);
        if (strA != null) {
            return strA;
        }
        InterfaceC1174m interfaceC1174mB = klass.b();
        l.f(interfaceC1174mB, "getContainingDeclaration(...)");
        String strF = h.b(klass.getName()).f();
        l.f(strF, "getIdentifier(...)");
        if (interfaceC1174mB instanceof O) {
            c cVarD = ((O) interfaceC1174mB).d();
            if (cVarD.d()) {
                return strF;
            }
            StringBuilder sb2 = new StringBuilder();
            String strB = cVarD.b();
            l.f(strB, "asString(...)");
            sb2.append(Zd.l.A(strB, '.', '/', false, 4, null));
            sb2.append('/');
            sb2.append(strF);
            return sb2.toString();
        }
        InterfaceC1166e interfaceC1166e = interfaceC1174mB instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1174mB : null;
        if (interfaceC1166e == null) {
            throw new IllegalArgumentException("Unexpected container: " + interfaceC1174mB + " for " + klass);
        }
        String strE = typeMappingConfiguration.e(interfaceC1166e);
        if (strE == null) {
            strE = a(interfaceC1166e, typeMappingConfiguration);
        }
        return strE + '$' + strF;
    }

    public static /* synthetic */ String b(InterfaceC1166e interfaceC1166e, G g10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            g10 = H.f40921a;
        }
        return a(interfaceC1166e, g10);
    }

    public static final boolean c(InterfaceC1162a descriptor) {
        l.g(descriptor, "descriptor");
        if (descriptor instanceof InterfaceC1173l) {
            return true;
        }
        U returnType = descriptor.getReturnType();
        l.d(returnType);
        if (j.C0(returnType)) {
            U returnType2 = descriptor.getReturnType();
            l.d(returnType2);
            if (!M0.l(returnType2) && !(descriptor instanceof b0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v9, types: [T, java.lang.Object] */
    public static final <T> T d(U kotlinType, t<T> factory, I mode, G<? extends T> typeMappingConfiguration, q<T> qVar, p<? super U, ? super T, ? super I, E> writeGenericType) {
        T t10;
        U u10;
        Object objD;
        l.g(kotlinType, "kotlinType");
        l.g(factory, "factory");
        l.g(mode, "mode");
        l.g(typeMappingConfiguration, "typeMappingConfiguration");
        l.g(writeGenericType, "writeGenericType");
        U uD = typeMappingConfiguration.d(kotlinType);
        if (uD != null) {
            return (T) d(uD, factory, mode, typeMappingConfiguration, qVar, writeGenericType);
        }
        if (i.r(kotlinType)) {
            return (T) d(q.a(kotlinType), factory, mode, typeMappingConfiguration, qVar, writeGenericType);
        }
        u uVar = u.f6374a;
        Object objB = J.b(uVar, kotlinType, factory, mode);
        if (objB != null) {
            ?? r10 = (Object) J.a(factory, objB, mode.d());
            writeGenericType.j(kotlinType, r10, mode);
            return r10;
        }
        y0 y0VarN0 = kotlinType.N0();
        if (y0VarN0 instanceof T) {
            T t11 = (T) y0VarN0;
            U uI = t11.i();
            if (uI == null) {
                uI = typeMappingConfiguration.b(t11.r());
            }
            return (T) d(d.D(uI), factory, mode, typeMappingConfiguration, qVar, writeGenericType);
        }
        InterfaceC1169h interfaceC1169hT = y0VarN0.t();
        if (interfaceC1169hT == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (Od.l.m(interfaceC1169hT)) {
            T t12 = (T) factory.d("error/NonExistentClass");
            typeMappingConfiguration.f(kotlinType, (InterfaceC1166e) interfaceC1169hT);
            return t12;
        }
        boolean z10 = interfaceC1169hT instanceof InterfaceC1166e;
        if (z10 && j.c0(kotlinType)) {
            if (kotlinType.L0().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            E0 e10 = kotlinType.L0().get(0);
            U type = e10.getType();
            l.f(type, "getType(...)");
            if (e10.a() == Q0.IN_VARIANCE) {
                objD = factory.d("java/lang/Object");
            } else {
                Q0 q0A = e10.a();
                l.f(q0A, "getProjectionKind(...)");
                objD = d(type, factory, mode.f(q0A, true), typeMappingConfiguration, qVar, writeGenericType);
            }
            return (T) factory.c('[' + factory.b(objD));
        }
        if (!z10) {
            if (interfaceC1169hT instanceof n0) {
                U uO = d.o((n0) interfaceC1169hT);
                if (kotlinType.O0()) {
                    uO = d.B(uO);
                }
                return (T) d(uO, factory, mode, typeMappingConfiguration, null, Wd.j.l());
            }
            if ((interfaceC1169hT instanceof m0) && mode.b()) {
                return (T) d(((m0) interfaceC1169hT).S(), factory, mode, typeMappingConfiguration, qVar, writeGenericType);
            }
            throw new UnsupportedOperationException("Unknown type " + kotlinType);
        }
        if (k.b(interfaceC1169hT) && !mode.c() && (u10 = (U) J.a(uVar, kotlinType)) != null) {
            return (T) d(u10, factory, mode.g(), typeMappingConfiguration, qVar, writeGenericType);
        }
        if (mode.e() && j.l0((InterfaceC1166e) interfaceC1169hT)) {
            t10 = (Object) factory.f();
        } else {
            InterfaceC1166e interfaceC1166e = (InterfaceC1166e) interfaceC1169hT;
            InterfaceC1166e interfaceC1166eA = interfaceC1166e.K0();
            l.f(interfaceC1166eA, "getOriginal(...)");
            T tC = typeMappingConfiguration.c(interfaceC1166eA);
            if (tC == null) {
                if (interfaceC1166e.i() == EnumC1167f.ENUM_ENTRY) {
                    InterfaceC1174m interfaceC1174mB = interfaceC1166e.b();
                    l.e(interfaceC1174mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    interfaceC1166e = (InterfaceC1166e) interfaceC1174mB;
                }
                InterfaceC1166e interfaceC1166eA2 = interfaceC1166e.K0();
                l.f(interfaceC1166eA2, "getOriginal(...)");
                t10 = (Object) factory.d(a(interfaceC1166eA2, typeMappingConfiguration));
            } else {
                t10 = (Object) tC;
            }
        }
        writeGenericType.j(kotlinType, t10, mode);
        return t10;
    }

    public static /* synthetic */ Object e(U u10, t tVar, I i10, G g10, q qVar, p pVar, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            pVar = Wd.j.l();
        }
        return d(u10, tVar, i10, g10, qVar, pVar);
    }
}
