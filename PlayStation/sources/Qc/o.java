package Qc;

import Md.AbstractC0880f0;
import Md.I0;
import Md.M0;
import Md.U;
import Pc.Y0;
import Pc.j1;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1173l;
import Vc.InterfaceC1174m;
import Vc.J;
import Vc.a0;
import Vc.d0;
import Vc.u0;
import Vc.v0;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: compiled from: ValueClassAwareCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u0014\u001a\u00020\u0013*\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00110\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001e\u001a\u00020\u0011*\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a=\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\n\b\u0000\u0010 *\u0004\u0018\u00010\u0016*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010#\u001a\u00020\u0011*\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010&\u001a\u00020\t*\u0006\u0012\u0002\b\u00030%2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010(\u001a\u00020\t*\u0006\u0012\u0002\b\u00030%2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010'\u001a\u0019\u0010)\u001a\b\u0012\u0002\b\u0003\u0018\u00010%*\u00020\u001bH\u0002¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010%*\u0004\u0018\u00010+H\u0000¢\u0006\u0004\b,\u0010-\u001a\u001f\u0010/\u001a\u0004\u0018\u00010.*\u0004\u0018\u00010.2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b/\u00100\"\u001a\u00103\u001a\u0004\u0018\u00010\u001b*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"LVc/h;", "", "u", "(LVc/h;)Ljava/lang/String;", "LMd/f0;", "type", "LVc/b;", "descriptor", "", "Ljava/lang/reflect/Method;", "p", "(LMd/f0;LVc/b;)Ljava/util/List;", "n", "(LMd/f0;)Ljava/util/List;", "LQc/h;", "", "expectedArgsSize", "", "isDefault", "Lqc/E;", "g", "(LQc/h;ILVc/b;Z)V", "Ljava/lang/reflect/Member;", "member", "Lkotlin/Function1;", "LVc/e;", "isSpecificClass", "LMd/U;", "r", "(LVc/b;Ljava/lang/reflect/Member;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "a", "(Ljava/lang/reflect/Member;)Z", "M", "i", "(LQc/h;LVc/b;Z)LQc/h;", "q", "(LVc/b;)Z", "Ljava/lang/Class;", "m", "(Ljava/lang/Class;LVc/b;)Ljava/lang/reflect/Method;", "k", "s", "(LMd/U;)Ljava/lang/Class;", "LVc/m;", "t", "(LVc/m;)Ljava/lang/Class;", "", "h", "(Ljava/lang/Object;LVc/b;)Ljava/lang/Object;", "getExpectedReceiverType", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;)Lorg/jetbrains/kotlin/types/KotlinType;", "expectedReceiverType", "kotlin-reflection"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class o {
    private static final boolean a(Member member) {
        Class<?> declaringClass = member.getDeclaringClass();
        if (declaringClass == null) {
            return false;
        }
        return !Ec.a.e(declaringClass).o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(h<?> hVar, int i10, InterfaceC1163b interfaceC1163b, boolean z10) {
        if (j.a(hVar) == i10) {
            return;
        }
        throw new Y0("Inconsistent number of parameters in the descriptor and Java reflection object: " + j.a(hVar) + " != " + i10 + "\nCalling: " + interfaceC1163b + "\nParameter types: " + hVar.a() + ")\nDefault: " + z10);
    }

    public static final Object h(Object obj, InterfaceC1163b descriptor) {
        U uL;
        Class<?> clsS;
        Method methodM;
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return (((descriptor instanceof a0) && p383yd.k.e((v0) descriptor)) || (uL = l(descriptor)) == null || (clsS = s(uL)) == null || (methodM = m(clsS, descriptor)) == null) ? obj : methodM.invoke(obj, new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:36:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:? A[LOOP:0: B:21:0x0058->B:37:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <M extends Member> h<M> i(h<? extends M> hVar, InterfaceC1163b descriptor, boolean z10) {
        List<u0> listH;
        Iterator<T> it;
        U type;
        U returnType;
        kotlin.jvm.internal.l.g(hVar, "<this>");
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        if (!p383yd.k.a(descriptor)) {
            List<d0> listO0 = descriptor.o0();
            kotlin.jvm.internal.l.f(listO0, "getContextReceiverParameters(...)");
            if (listO0 != null && listO0.isEmpty()) {
                listH = descriptor.h();
                kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
                if (listH == null) {
                    it = listH.iterator();
                    while (it.hasNext()) {
                        type = ((u0) it.next()).getType();
                        kotlin.jvm.internal.l.f(type, "getType(...)");
                        if (p383yd.k.h(type)) {
                        }
                    }
                    returnType = descriptor.getReturnType();
                    if (returnType != null) {
                    }
                }
                it = listH.iterator();
                while (it.hasNext()) {
                    type = ((u0) it.next()).getType();
                    kotlin.jvm.internal.l.f(type, "getType(...)");
                    if (p383yd.k.h(type)) {
                    }
                }
                returnType = descriptor.getReturnType();
                if (returnType != null) {
                }
            }
            Iterator<T> it2 = listO0.iterator();
            while (it2.hasNext()) {
                U type2 = ((d0) it2.next()).getType();
                kotlin.jvm.internal.l.f(type2, "getType(...)");
                if (p383yd.k.h(type2)) {
                }
            }
            listH = descriptor.h();
            kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
            if (listH == null && listH.isEmpty()) {
                returnType = descriptor.getReturnType();
                return returnType != null ? hVar : hVar;
            }
            it = listH.iterator();
            while (it.hasNext()) {
                type = ((u0) it.next()).getType();
                kotlin.jvm.internal.l.f(type, "getType(...)");
                if (p383yd.k.h(type)) {
                }
            }
            returnType = descriptor.getReturnType();
            if ((returnType != null || !p383yd.k.c(returnType)) && !q(descriptor)) {
            }
        }
        return new n(descriptor, hVar, z10);
    }

    public static /* synthetic */ h j(h hVar, InterfaceC1163b interfaceC1163b, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return i(hVar, interfaceC1163b, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method k(Class<?> cls, InterfaceC1163b interfaceC1163b) {
        try {
            return cls.getDeclaredMethod("box-impl", m(cls, interfaceC1163b).getReturnType());
        } catch (NoSuchMethodException unused) {
            throw new Y0("No box method found in inline class: " + cls + " (calling " + interfaceC1163b + ')');
        }
    }

    private static final U l(InterfaceC1163b interfaceC1163b) {
        d0 d0VarJ0 = interfaceC1163b.j0();
        d0 d0VarC0 = interfaceC1163b.c0();
        if (d0VarJ0 != null) {
            return d0VarJ0.getType();
        }
        if (d0VarC0 != null) {
            if (interfaceC1163b instanceof InterfaceC1173l) {
                return d0VarC0.getType();
            }
            InterfaceC1174m interfaceC1174mB = interfaceC1163b.b();
            InterfaceC1166e interfaceC1166e = interfaceC1174mB instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1174mB : null;
            if (interfaceC1166e != null) {
                return interfaceC1166e.t();
            }
        }
        return null;
    }

    public static final Method m(Class<?> cls, InterfaceC1163b descriptor) {
        kotlin.jvm.internal.l.g(cls, "<this>");
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        try {
            return cls.getDeclaredMethod("unbox-impl", new Class[0]);
        } catch (NoSuchMethodException unused) {
            throw new Y0("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    public static final List<Method> n(AbstractC0880f0 type) {
        kotlin.jvm.internal.l.g(type, "type");
        List<String> listO = o(I0.a(type));
        if (listO == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(C3181o.w(listO, 10));
        Iterator<T> it = listO.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        InterfaceC1169h interfaceC1169hT = type.N0().t();
        kotlin.jvm.internal.l.e(interfaceC1169hT, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class<?> clsQ = j1.q((InterfaceC1166e) interfaceC1169hT);
        kotlin.jvm.internal.l.d(clsQ);
        ArrayList arrayList2 = new ArrayList(C3181o.w(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsQ.getDeclaredMethod((String) it2.next(), new Class[0]));
        }
        return arrayList2;
    }

    private static final List<String> o(AbstractC0880f0 abstractC0880f0) {
        Collection collectionE;
        if (!p383yd.k.i(abstractC0880f0)) {
            return null;
        }
        InterfaceC1169h interfaceC1169hT = abstractC0880f0.N0().t();
        kotlin.jvm.internal.l.e(interfaceC1169hT, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        J<AbstractC0880f0> jT = Cd.e.t((InterfaceC1166e) interfaceC1169hT);
        kotlin.jvm.internal.l.d(jT);
        Collection<p262qc.n> collectionC = jT.c();
        ArrayList arrayList = new ArrayList();
        for (p262qc.n nVar : collectionC) {
            p323ud.f fVar = (p323ud.f) nVar.a();
            List<String> listO = o((AbstractC0880f0) nVar.b());
            if (listO != null) {
                collectionE = new ArrayList(C3181o.w(listO, 10));
                Iterator<T> it = listO.iterator();
                while (it.hasNext()) {
                    collectionE.add(fVar.f() + '-' + ((String) it.next()));
                }
            } else {
                collectionE = C3181o.e(fVar.f());
            }
            C3181o.C(arrayList, collectionE);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Method> p(AbstractC0880f0 abstractC0880f0, InterfaceC1163b interfaceC1163b) {
        Method methodM;
        List<Method> listN = n(abstractC0880f0);
        if (listN != null) {
            return listN;
        }
        Class<?> clsS = s(abstractC0880f0);
        if (clsS == null || (methodM = m(clsS, interfaceC1163b)) == null) {
            return null;
        }
        return C3181o.e(methodM);
    }

    private static final boolean q(InterfaceC1163b interfaceC1163b) {
        U uL = l(interfaceC1163b);
        return uL != null && p383yd.k.h(uL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<U> r(InterfaceC1163b interfaceC1163b, Member member, Function1<? super InterfaceC1166e, Boolean> function1) {
        ArrayList arrayList = new ArrayList();
        d0 d0VarJ0 = interfaceC1163b.j0();
        U type = d0VarJ0 != null ? d0VarJ0.getType() : null;
        if (type != null) {
            arrayList.add(type);
        } else if (interfaceC1163b instanceof InterfaceC1173l) {
            InterfaceC1166e interfaceC1166eB = ((InterfaceC1173l) interfaceC1163b).B();
            kotlin.jvm.internal.l.f(interfaceC1166eB, "getConstructedClass(...)");
            if (interfaceC1166eB.K()) {
                InterfaceC1174m interfaceC1174mB = interfaceC1166eB.b();
                kotlin.jvm.internal.l.e(interfaceC1174mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                arrayList.add(((InterfaceC1166e) interfaceC1174mB).t());
            }
        } else {
            InterfaceC1174m interfaceC1174mB2 = interfaceC1163b.b();
            kotlin.jvm.internal.l.f(interfaceC1174mB2, "getContainingDeclaration(...)");
            if ((interfaceC1174mB2 instanceof InterfaceC1166e) && function1.invoke(interfaceC1174mB2).booleanValue()) {
                if (member == null || !a(member)) {
                    arrayList.add(((InterfaceC1166e) interfaceC1174mB2).t());
                } else {
                    AbstractC0880f0 abstractC0880f0T = ((InterfaceC1166e) interfaceC1174mB2).t();
                    kotlin.jvm.internal.l.f(abstractC0880f0T, "getDefaultType(...)");
                    arrayList.add(Rd.d.B(abstractC0880f0T));
                }
            }
        }
        List<u0> listH = interfaceC1163b.h();
        kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
        Iterator<T> it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(((u0) it.next()).getType());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class<?> s(U u10) {
        Class<?> clsT = t(u10.N0().t());
        if (clsT == null) {
            return null;
        }
        if (!M0.l(u10)) {
            return clsT;
        }
        U uK = p383yd.k.k(u10);
        if (uK == null || M0.l(uK) || Sc.j.s0(uK)) {
            return null;
        }
        return clsT;
    }

    public static final Class<?> t(InterfaceC1174m interfaceC1174m) {
        if (!(interfaceC1174m instanceof InterfaceC1166e) || !p383yd.k.b(interfaceC1174m)) {
            return null;
        }
        InterfaceC1166e interfaceC1166e = (InterfaceC1166e) interfaceC1174m;
        Class<?> clsQ = j1.q(interfaceC1166e);
        if (clsQ != null) {
            return clsQ;
        }
        throw new Y0("Class object for the class " + interfaceC1166e.getName() + " cannot be found (classId=" + Cd.e.n((InterfaceC1169h) interfaceC1174m) + ')');
    }

    public static final String u(InterfaceC1169h interfaceC1169h) {
        kotlin.jvm.internal.l.g(interfaceC1169h, "<this>");
        p323ud.b bVarN = Cd.e.n(interfaceC1169h);
        kotlin.jvm.internal.l.d(bVarN);
        return p308td.b.b(bVarN.b());
    }
}
