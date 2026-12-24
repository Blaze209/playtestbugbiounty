package Pc;

import Vc.C1180t;
import Vc.InterfaceC1174m;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Metadata;

/* JADX INFO: compiled from: KPropertyImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0001*\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\"\u0010\f\u001a\u0004\u0018\u00010\t*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"LPc/K0$a;", "", "isGetter", "LQc/h;", "b", "(LPc/K0$a;Z)LQc/h;", "LVc/a0;", "g", "(LVc/a0;)Z", "", "f", "(LPc/K0$a;)Ljava/lang/Object;", "boundReceiver", "kotlin-reflection"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class P0 {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    public static final Qc.h<?> b(K0.a<?, ?> aVar, boolean z10) {
        AbstractC1035n.e eVarC;
        Method methodC;
        Qc.h aVar2;
        sd.a.c cVarE;
        Qc.h cVar;
        Method methodM;
        if (AbstractC1016d0.INSTANCE.a().b(aVar.h().getSignature())) {
            return Qc.l.f7599a;
        }
        AbstractC1039p abstractC1039pF = f1.f7348a.f(aVar.h().Y());
        if (abstractC1039pF instanceof AbstractC1039p.c) {
            AbstractC1039p.c cVar2 = (AbstractC1039p.c) abstractC1039pF;
            sd.a.d dVarF = cVar2.getSignature();
            if (z10) {
                if (dVarF.I()) {
                    cVarE = dVarF.D();
                } else {
                    cVarE = null;
                }
            } else if (dVarF.J()) {
                cVarE = dVarF.E();
            } else {
                cVarE = null;
            }
            Method methodA = cVarE != null ? aVar.h().getContainer().A(cVar2.getNameResolver().getString(cVarE.z()), cVar2.getNameResolver().getString(cVarE.y())) : null;
            if (methodA != null) {
                if (!Modifier.isStatic(methodA.getModifiers())) {
                    cVar = aVar.W() ? new Qc.i.h.a(methodA, f(aVar)) : new Qc.i.h.e(methodA);
                } else if (d(aVar)) {
                    cVar = aVar.W() ? new Qc.i.h.b(methodA) : new Qc.i.h.f(methodA);
                } else {
                    cVar = aVar.W() ? new Qc.i.h.c(methodA, f(aVar)) : new Qc.i.h.g(methodA);
                }
                aVar2 = cVar;
            } else if (p383yd.k.e(aVar.h().Y()) && kotlin.jvm.internal.l.c(aVar.h().Y().getVisibility(), C1180t.f10135d)) {
                Class<?> clsT = Qc.o.t(aVar.h().Y().b());
                if (clsT == null || (methodM = Qc.o.m(clsT, aVar.h().Y())) == null) {
                    throw new Y0("Underlying property of inline class " + aVar.h() + " should have a field");
                }
                aVar2 = aVar.W() ? new Qc.k.a(methodM, f(aVar)) : new Qc.k.b(methodM);
            } else {
                Field fieldH0 = aVar.h().h0();
                if (fieldH0 == null) {
                    throw new Y0("No accessors or field is found for property " + aVar.h());
                }
                aVar2 = c(aVar, z10, fieldH0);
            }
        } else if (abstractC1039pF instanceof AbstractC1039p.a) {
            aVar2 = c(aVar, z10, ((AbstractC1039p.a) abstractC1039pF).getField());
        } else {
            if (!(abstractC1039pF instanceof AbstractC1039p.b)) {
                if (!(abstractC1039pF instanceof AbstractC1039p.d)) {
                    throw new p262qc.l();
                }
                if (z10) {
                    eVarC = ((AbstractC1039p.d) abstractC1039pF).getGetterSignature();
                } else {
                    eVarC = ((AbstractC1039p.d) abstractC1039pF).getSetterSignature();
                    if (eVarC == null) {
                        throw new Y0("No setter found for property " + aVar.h());
                    }
                }
                Method methodA2 = aVar.h().getContainer().A(eVarC.c(), eVarC.b());
                if (methodA2 != null) {
                    Modifier.isStatic(methodA2.getModifiers());
                    return aVar.W() ? new Qc.i.h.a(methodA2, f(aVar)) : new Qc.i.h.e(methodA2);
                }
                throw new Y0("No accessor found for property " + aVar.h());
            }
            if (z10) {
                methodC = ((AbstractC1039p.b) abstractC1039pF).getGetterMethod();
            } else {
                AbstractC1039p.b bVar = (AbstractC1039p.b) abstractC1039pF;
                methodC = bVar.getSetterMethod();
                if (methodC == null) {
                    throw new Y0("No source found for setter of Java method property: " + bVar.getGetterMethod());
                }
            }
            aVar2 = aVar.W() ? new Qc.i.h.a(methodC, f(aVar)) : new Qc.i.h.e(methodC);
        }
        return Qc.o.j(aVar2, aVar.Y(), false, 2, null);
    }

    private static final Qc.i<Field> c(K0.a<?, ?> aVar, boolean z10, Field field) {
        Qc.i<Field> aVar2;
        if (g(aVar.h().Y()) || !Modifier.isStatic(field.getModifiers())) {
            if (!z10) {
                aVar2 = aVar.W() ? new Qc.i.g.a(field, e(aVar), f(aVar)) : new Qc.i.g.c(field, e(aVar));
            } else {
                if (!aVar.W()) {
                    return new Qc.i.f.c(field);
                }
                aVar2 = new Qc.i.f.a(field, f(aVar));
            }
        } else if (d(aVar)) {
            if (z10) {
                return aVar.W() ? new Qc.i.f.b(field) : new Qc.i.f.d(field);
            }
            aVar2 = aVar.W() ? new Qc.i.g.b(field, e(aVar)) : new Qc.i.g.d(field, e(aVar));
        } else {
            if (z10) {
                return new Qc.i.f.e(field);
            }
            aVar2 = new Qc.i.g.e(field, e(aVar));
        }
        return aVar2;
    }

    private static final boolean d(K0.a<?, ?> aVar) {
        return aVar.h().Y().getAnnotations().j(j1.j());
    }

    private static final boolean e(K0.a<?, ?> aVar) {
        return !Md.M0.l(aVar.h().Y().getType());
    }

    public static final Object f(K0.a<?, ?> aVar) {
        kotlin.jvm.internal.l.g(aVar, "<this>");
        return aVar.h().d0();
    }

    private static final boolean g(Vc.a0 a0Var) {
        InterfaceC1174m interfaceC1174mB = a0Var.b();
        kotlin.jvm.internal.l.f(interfaceC1174mB, "getContainingDeclaration(...)");
        if (!p383yd.i.x(interfaceC1174mB)) {
            return false;
        }
        InterfaceC1174m interfaceC1174mB2 = interfaceC1174mB.b();
        return !(p383yd.i.C(interfaceC1174mB2) || p383yd.i.t(interfaceC1174mB2)) || ((a0Var instanceof Kd.N) && p308td.i.f(((Kd.N) a0Var).D()));
    }
}
