package Pc;

import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1173l;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC2919c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC2924h;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: renamed from: Pc.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KFunctionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00032\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u00020\u0005B7\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fB\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u0011B+\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ5\u0010#\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030 0\"2\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030 2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\r\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001b\u0010\u0010\u001a\u00020\u000b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001f\u0010>\u001a\u0006\u0012\u0002\b\u0003098VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R!\u0010A\u001a\b\u0012\u0002\b\u0003\u0018\u0001098VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010=R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0014\u0010\t\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010,R\u0014\u0010I\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010*R\u0014\u0010J\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010ER\u0014\u0010K\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010ER\u0014\u0010L\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010ER\u0014\u0010M\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010ER\u0014\u0010N\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010E¨\u0006O"}, d2 = {"LPc/i0;", "LPc/A;", "", "LMc/g;", "Lkotlin/jvm/internal/h;", "LPc/l;", "LPc/d0;", "container", "", "name", "signature", "LVc/z;", "descriptorInitialValue", "rawBoundReceiver", "<init>", "(LPc/d0;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Ljava/lang/Object;)V", "descriptor", "(LPc/d0;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;)V", "boundReceiver", "(LPc/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "k0", "(LVc/z;)LVc/z;", "Ljava/lang/reflect/Method;", "member", "", "l0", "(Ljava/lang/reflect/Method;)Z", "LQc/i$h;", "f0", "(Ljava/lang/reflect/Method;)LQc/i$h;", "e0", "d0", "Ljava/lang/reflect/Constructor;", "isDefault", "LQc/i;", "c0", "(Ljava/lang/reflect/Constructor;LVc/z;Z)LQc/i;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "z", "LPc/d0;", "R", "()LPc/d0;", "A", "Ljava/lang/String;", "B", "Ljava/lang/Object;", "C", "LPc/a1$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", "LQc/h;", "D", "Lkotlin/Lazy;", "Q", "()LQc/h;", "caller", "E", "S", "defaultCaller", "i0", "()Ljava/lang/Object;", "W", "()Z", "isBound", "getName", "getArity", "arity", "isInline", "isExternal", "isOperator", "isInfix", "isSuspend", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1026i0 extends A<Object> implements InterfaceC2924h<Object>, Mc.g<Object>, InterfaceC1031l {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f7361F = {kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(C1026i0.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"))};

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final String signature;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final Object rawBoundReceiver;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final a1.a descriptor;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final Lazy caller;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final Lazy defaultCaller;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final AbstractC1016d0 container;

    /* synthetic */ C1026i0(AbstractC1016d0 abstractC1016d0, String str, String str2, InterfaceC1186z interfaceC1186z, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC1016d0, str, str2, interfaceC1186z, (i10 & 16) != 0 ? AbstractC2919c.NO_RECEIVER : obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Qc.h b0(C1026i0 c1026i0) {
        Object objD;
        Qc.i<Constructor<?>> iVarE0;
        AbstractC1035n abstractC1035nG = f1.f7348a.g(c1026i0.Y());
        if (abstractC1035nG instanceof AbstractC1035n.d) {
            if (c1026i0.V()) {
                Class<?> clsE = c1026i0.getContainer().e();
                List<Mc.k> parameters = c1026i0.getParameters();
                ArrayList arrayList = new ArrayList(C3181o.w(parameters, 10));
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    String name = ((Mc.k) it.next()).getName();
                    kotlin.jvm.internal.l.d(name);
                    arrayList.add(name);
                }
                return new Qc.a(clsE, arrayList, Qc.a.EnumC0105a.POSITIONAL_CALL, Qc.a.b.KOTLIN, null, 16, null);
            }
            objD = c1026i0.getContainer().v(((AbstractC1035n.d) abstractC1035nG).b());
        } else if (abstractC1035nG instanceof AbstractC1035n.e) {
            InterfaceC1186z interfaceC1186zY = c1026i0.Y();
            InterfaceC1174m interfaceC1174mB = interfaceC1186zY.b();
            kotlin.jvm.internal.l.f(interfaceC1174mB, "getContainingDeclaration(...)");
            if (p383yd.k.d(interfaceC1174mB) && (interfaceC1186zY instanceof InterfaceC1173l) && ((InterfaceC1173l) interfaceC1186zY).A()) {
                InterfaceC1186z interfaceC1186zY2 = c1026i0.Y();
                AbstractC1016d0 container = c1026i0.getContainer();
                String strB = ((AbstractC1035n.e) abstractC1035nG).b();
                List<Vc.u0> listH = c1026i0.Y().h();
                kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
                return new Qc.n.b(interfaceC1186zY2, container, strB, listH);
            }
            AbstractC1035n.e eVar = (AbstractC1035n.e) abstractC1035nG;
            objD = c1026i0.getContainer().A(eVar.c(), eVar.b());
        } else if (abstractC1035nG instanceof AbstractC1035n.c) {
            objD = ((AbstractC1035n.c) abstractC1035nG).getMethod();
            kotlin.jvm.internal.l.e(objD, "null cannot be cast to non-null type java.lang.reflect.Member");
        } else {
            if (!(abstractC1035nG instanceof AbstractC1035n.b)) {
                if (!(abstractC1035nG instanceof AbstractC1035n.a)) {
                    throw new p262qc.l();
                }
                List<Method> listD = ((AbstractC1035n.a) abstractC1035nG).d();
                Class<?> clsE2 = c1026i0.getContainer().e();
                ArrayList arrayList2 = new ArrayList(C3181o.w(listD, 10));
                Iterator<T> it2 = listD.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new Qc.a(clsE2, arrayList2, Qc.a.EnumC0105a.POSITIONAL_CALL, Qc.a.b.JAVA, listD);
            }
            objD = ((AbstractC1035n.b) abstractC1035nG).d();
            kotlin.jvm.internal.l.e(objD, "null cannot be cast to non-null type java.lang.reflect.Member");
        }
        if (objD instanceof Constructor) {
            iVarE0 = c1026i0.c0((Constructor) objD, c1026i0.Y(), false);
        } else {
            if (!(objD instanceof Method)) {
                throw new Y0("Could not compute caller for function: " + c1026i0.Y() + " (member = " + objD + ')');
            }
            Method method = (Method) objD;
            if (Modifier.isStatic(method.getModifiers())) {
                iVarE0 = c1026i0.Y().getAnnotations().e(j1.j()) != null ? c1026i0.e0(method) : c1026i0.f0(method);
            } else {
                iVarE0 = c1026i0.d0(method);
            }
        }
        return Qc.o.j(iVarE0, c1026i0.Y(), false, 2, null);
    }

    private final Qc.i<Constructor<?>> c0(Constructor<?> member, InterfaceC1186z descriptor, boolean isDefault) {
        if (isDefault || !Dd.b.f(descriptor)) {
            return W() ? new Qc.i.c(member, i0()) : new Qc.i.e(member);
        }
        return W() ? new Qc.i.a(member, i0()) : new Qc.i.b(member);
    }

    private final Qc.i.h d0(Method member) {
        return W() ? new Qc.i.h.a(member, i0()) : new Qc.i.h.e(member);
    }

    private final Qc.i.h e0(Method member) {
        return W() ? new Qc.i.h.b(member) : new Qc.i.h.f(member);
    }

    private final Qc.i.h f0(Method member) {
        if (W()) {
            return new Qc.i.h.c(member, l0(member) ? this.rawBoundReceiver : i0());
        }
        return new Qc.i.h.g(member);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x0178  */
    public static final Qc.h g0(C1026i0 c1026i0) {
        GenericDeclaration genericDeclarationW;
        Qc.i<Constructor<?>> iVarF0;
        f1 f1Var = f1.f7348a;
        AbstractC1035n abstractC1035nG = f1Var.g(c1026i0.Y());
        if (abstractC1035nG instanceof AbstractC1035n.e) {
            InterfaceC1186z interfaceC1186zY = c1026i0.Y();
            InterfaceC1174m interfaceC1174mB = interfaceC1186zY.b();
            kotlin.jvm.internal.l.f(interfaceC1174mB, "getContainingDeclaration(...)");
            if (p383yd.k.d(interfaceC1174mB) && (interfaceC1186zY instanceof InterfaceC1173l) && ((InterfaceC1173l) interfaceC1186zY).A()) {
                throw new Y0(c1026i0.Y().b() + " cannot have default arguments");
            }
            InterfaceC1186z interfaceC1186zK0 = c1026i0.k0(c1026i0.Y());
            if (interfaceC1186zK0 != null) {
                AbstractC1035n abstractC1035nG2 = f1Var.g(interfaceC1186zK0);
                kotlin.jvm.internal.l.e(abstractC1035nG2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.JvmFunctionSignature.KotlinFunction");
                AbstractC1035n.e eVar = (AbstractC1035n.e) abstractC1035nG2;
                genericDeclarationW = c1026i0.getContainer().x(eVar.c(), eVar.b(), true);
            } else {
                AbstractC1016d0 container = c1026i0.getContainer();
                AbstractC1035n.e eVar2 = (AbstractC1035n.e) abstractC1035nG;
                String strC = eVar2.c();
                String strB = eVar2.b();
                Member memberB = c1026i0.Q().b();
                kotlin.jvm.internal.l.d(memberB);
                genericDeclarationW = container.x(strC, strB, !Modifier.isStatic(memberB.getModifiers()));
            }
        } else if (abstractC1035nG instanceof AbstractC1035n.d) {
            if (c1026i0.V()) {
                Class<?> clsE = c1026i0.getContainer().e();
                List<Mc.k> parameters = c1026i0.getParameters();
                ArrayList arrayList = new ArrayList(C3181o.w(parameters, 10));
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    String name = ((Mc.k) it.next()).getName();
                    kotlin.jvm.internal.l.d(name);
                    arrayList.add(name);
                }
                return new Qc.a(clsE, arrayList, Qc.a.EnumC0105a.CALL_BY_NAME, Qc.a.b.KOTLIN, null, 16, null);
            }
            genericDeclarationW = c1026i0.getContainer().w(((AbstractC1035n.d) abstractC1035nG).b());
        } else {
            if (abstractC1035nG instanceof AbstractC1035n.a) {
                List<Method> listD = ((AbstractC1035n.a) abstractC1035nG).d();
                Class<?> clsE2 = c1026i0.getContainer().e();
                ArrayList arrayList2 = new ArrayList(C3181o.w(listD, 10));
                Iterator<T> it2 = listD.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new Qc.a(clsE2, arrayList2, Qc.a.EnumC0105a.CALL_BY_NAME, Qc.a.b.JAVA, listD);
            }
            genericDeclarationW = null;
        }
        if (genericDeclarationW instanceof Constructor) {
            iVarF0 = c1026i0.c0((Constructor) genericDeclarationW, c1026i0.Y(), true);
        } else if (!(genericDeclarationW instanceof Method)) {
            iVarF0 = null;
        } else if (c1026i0.Y().getAnnotations().e(j1.j()) != null) {
            InterfaceC1174m interfaceC1174mB2 = c1026i0.Y().b();
            kotlin.jvm.internal.l.e(interfaceC1174mB2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            if (((InterfaceC1166e) interfaceC1174mB2).x()) {
                iVarF0 = c1026i0.f0((Method) genericDeclarationW);
            } else {
                iVarF0 = c1026i0.e0((Method) genericDeclarationW);
            }
        } else {
            iVarF0 = c1026i0.f0((Method) genericDeclarationW);
        }
        if (iVarF0 != null) {
            return Qc.o.i(iVarF0, c1026i0.Y(), true);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1186z h0(C1026i0 c1026i0, String str) {
        return c1026i0.getContainer().y(str, c1026i0.signature);
    }

    private final Object i0() {
        return Qc.o.h(this.rawBoundReceiver, Y());
    }

    private final InterfaceC1186z k0(InterfaceC1186z descriptor) {
        InterfaceC1163b next;
        List<Vc.u0> listH = descriptor.h();
        kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
        if (listH == null || !listH.isEmpty()) {
            Iterator<T> it = listH.iterator();
            while (it.hasNext()) {
                if (((Vc.u0) it.next()).s0()) {
                    return null;
                }
            }
        }
        InterfaceC1174m interfaceC1174mB = descriptor.b();
        kotlin.jvm.internal.l.f(interfaceC1174mB, "getContainingDeclaration(...)");
        if (!p383yd.k.g(interfaceC1174mB)) {
            return null;
        }
        Member memberB = Q().b();
        kotlin.jvm.internal.l.d(memberB);
        if (!Modifier.isStatic(memberB.getModifiers())) {
            return null;
        }
        Iterator<InterfaceC1163b> it2 = Cd.e.z(descriptor, false).iterator();
        loop0: while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            List<Vc.u0> listH2 = next.h();
            kotlin.jvm.internal.l.f(listH2, "getValueParameters(...)");
            if (listH2 == null || !listH2.isEmpty()) {
                Iterator<T> it3 = listH2.iterator();
                while (it3.hasNext()) {
                    if (((Vc.u0) it3.next()).s0()) {
                        break loop0;
                    }
                }
            }
        }
        if (next instanceof InterfaceC1186z) {
            return (InterfaceC1186z) next;
        }
        return null;
    }

    private final boolean l0(Method member) {
        Md.U type;
        Vc.d0 d0VarC0 = Y().c0();
        if (d0VarC0 != null && (type = d0VarC0.getType()) != null && p383yd.k.c(type)) {
            Class<?>[] parameterTypes = member.getParameterTypes();
            kotlin.jvm.internal.l.f(parameterTypes, "getParameterTypes(...)");
            Class cls = (Class) C3175i.E(parameterTypes);
            if (cls != null && cls.isInterface()) {
                return true;
            }
        }
        return false;
    }

    @Override // Pc.A
    public Qc.h<?> Q() {
        return (Qc.h) this.caller.getValue();
    }

    @Override // Pc.A
    /* JADX INFO: renamed from: R, reason: from getter */
    public AbstractC1016d0 getContainer() {
        return this.container;
    }

    @Override // Pc.A
    public Qc.h<?> S() {
        return (Qc.h) this.defaultCaller.getValue();
    }

    @Override // Pc.A
    public boolean W() {
        return this.rawBoundReceiver != AbstractC2919c.NO_RECEIVER;
    }

    public boolean equals(Object other) {
        C1026i0 c1026i0C = j1.c(other);
        return c1026i0C != null && kotlin.jvm.internal.l.c(getContainer(), c1026i0C.getContainer()) && kotlin.jvm.internal.l.c(getName(), c1026i0C.getName()) && kotlin.jvm.internal.l.c(this.signature, c1026i0C.signature) && kotlin.jvm.internal.l.c(this.rawBoundReceiver, c1026i0C.rawBoundReceiver);
    }

    @Override // kotlin.jvm.internal.InterfaceC2924h
    public int getArity() {
        return Qc.j.a(Q());
    }

    @Override // Mc.c
    public String getName() {
        String strD = Y().getName().d();
        kotlin.jvm.internal.l.f(strD, "asString(...)");
        return strD;
    }

    public int hashCode() {
        return (((getContainer().hashCode() * 31) + getName().hashCode()) * 31) + this.signature.hashCode();
    }

    @Override // Fc.a
    public Object invoke() {
        return InterfaceC1031l.a.a(this);
    }

    @Override // Mc.g
    public boolean isExternal() {
        return Y().isExternal();
    }

    @Override // Mc.g
    public boolean isInfix() {
        return Y().isInfix();
    }

    @Override // Mc.g
    public boolean isInline() {
        return Y().isInline();
    }

    @Override // Mc.g
    public boolean isOperator() {
        return Y().isOperator();
    }

    @Override // Mc.c
    public boolean isSuspend() {
        return Y().isSuspend();
    }

    @Override // Fc.p
    public Object j(Object obj, Object obj2, Object obj3) {
        return InterfaceC1031l.a.d(this, obj, obj2, obj3);
    }

    @Override // Pc.A
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1186z Y() {
        T tB = this.descriptor.b(this, f7361F[0]);
        kotlin.jvm.internal.l.f(tB, "getValue(...)");
        return (InterfaceC1186z) tB;
    }

    @Override // Fc.q
    public Object k(Object obj, Object obj2, Object obj3, Object obj4) {
        return InterfaceC1031l.a.e(this, obj, obj2, obj3, obj4);
    }

    @Override // Fc.u
    public Object l(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        return InterfaceC1031l.a.f(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8);
    }

    public String toString() {
        return e1.f7342a.f(Y());
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return InterfaceC1031l.a.b(this, obj);
    }

    private C1026i0(AbstractC1016d0 abstractC1016d0, String str, String str2, InterfaceC1186z interfaceC1186z, Object obj) {
        this.container = abstractC1016d0;
        this.signature = str2;
        this.rawBoundReceiver = obj;
        this.descriptor = a1.c(interfaceC1186z, new C1020f0(this, str));
        p262qc.k kVar = p262qc.k.PUBLICATION;
        this.caller = p262qc.h.b(kVar, new C1022g0(this));
        this.defaultCaller = p262qc.h.b(kVar, new C1024h0(this));
    }

    @Override // Fc.o
    public Object invoke(Object obj, Object obj2) {
        return InterfaceC1031l.a.c(this, obj, obj2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1026i0(AbstractC1016d0 container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1026i0(AbstractC1016d0 container, InterfaceC1186z descriptor) {
        kotlin.jvm.internal.l.g(container, "container");
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        String strD = descriptor.getName().d();
        kotlin.jvm.internal.l.f(strD, "asString(...)");
        this(container, strD, f1.f7348a.g(descriptor).get_signature(), descriptor, null, 16, null);
    }
}
