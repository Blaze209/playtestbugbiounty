package Qc;

import Md.I0;
import Md.U;
import Pc.AbstractC1016d0;
import Pc.j1;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1173l;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.X;
import Vc.d0;
import Vc.u0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p033bd.C1771f;
import p277rc.C3175i;
import p277rc.C3181o;
import p277rc.G;

/* JADX INFO: compiled from: ValueClassAwareCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0002 \u0001*\u0004\u0018\u00010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0002\u0015\u0017B%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0014\u0010)\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020&0*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010+¨\u0006-"}, d2 = {"LQc/n;", "Ljava/lang/reflect/Member;", "M", "LQc/h;", "LVc/b;", "descriptor", "oldCaller", "", "isDefault", "<init>", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;LQc/h;Z)V", "", "index", "LLc/f;", "f", "(I)LLc/f;", "", "args", "", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", "a", "Z", "b", "LQc/h;", "caller", "c", "Ljava/lang/reflect/Member;", "()Ljava/lang/reflect/Member;", "member", "LQc/n$a;", "d", "LQc/n$a;", "data", "e", "[LLc/f;", "slices", "hasMfvcParameters", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "returnType", "", "()Ljava/util/List;", "parameterTypes", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class n<M extends Member> implements h<M> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean isDefault;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h<M> caller;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final M member;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final a data;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Lc.f[] slices;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean hasMfvcParameters;

    /* JADX INFO: compiled from: ValueClassAwareCaller.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u0014"}, d2 = {"LQc/n$a;", "", "LLc/f;", "argumentRange", "", "", "Ljava/lang/reflect/Method;", "unboxParameters", "box", "<init>", "(LLc/f;[Ljava/util/List;Ljava/lang/reflect/Method;)V", "a", "LLc/f;", "()LLc/f;", "b", "[Ljava/util/List;", "c", "()[Ljava/util/List;", "Ljava/lang/reflect/Method;", "()Ljava/lang/reflect/Method;", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Lc.f argumentRange;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final List<Method>[] unboxParameters;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Method box;

        public a(Lc.f argumentRange, List<Method>[] unboxParameters, Method method) {
            kotlin.jvm.internal.l.g(argumentRange, "argumentRange");
            kotlin.jvm.internal.l.g(unboxParameters, "unboxParameters");
            this.argumentRange = argumentRange;
            this.unboxParameters = unboxParameters;
            this.box = method;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Lc.f getArgumentRange() {
            return this.argumentRange;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Method getBox() {
            return this.box;
        }

        public final List<Method>[] c() {
            return this.unboxParameters;
        }
    }

    /* JADX INFO: compiled from: ValueClassAwareCaller.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\"\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR'\u0010\u001f\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c0\t0\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001eR \u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\u0014\u0010\u001eR\u0016\u0010$\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010#R\u0014\u0010'\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"LQc/n$b;", "LQc/h;", "", "LVc/z;", "descriptor", "LPc/d0;", "container", "", "constructorDesc", "", "LVc/X;", "originalParameters", "<init>", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;LPc/d0;Ljava/lang/String;Ljava/util/List;)V", "", "args", "", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/lang/reflect/Method;", "a", "Ljava/lang/reflect/Method;", "constructorImpl", "b", "boxMethod", "c", "Ljava/util/List;", "parameterUnboxMethods", "Ljava/lang/Class;", "d", "()Ljava/util/List;", "originalParametersGroups", "Ljava/lang/reflect/Type;", "e", "parameterTypes", "()Ljava/lang/Void;", "member", "getReturnType", "()Ljava/lang/reflect/Type;", "returnType", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Method constructorImpl;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Method boxMethod;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final List<List<Method>> parameterUnboxMethods;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final List<List<Class<?>>> originalParametersGroups;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final List<Type> parameterTypes;

        public b(InterfaceC1186z descriptor, AbstractC1016d0 container, String constructorDesc, List<? extends X> originalParameters) {
            Collection collectionE;
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
            kotlin.jvm.internal.l.g(container, "container");
            kotlin.jvm.internal.l.g(constructorDesc, "constructorDesc");
            kotlin.jvm.internal.l.g(originalParameters, "originalParameters");
            Method methodA = container.A("constructor-impl", constructorDesc);
            kotlin.jvm.internal.l.d(methodA);
            this.constructorImpl = methodA;
            Method methodA2 = container.A("box-impl", Zd.l.r0(constructorDesc, "V") + C1771f.f(container.e()));
            kotlin.jvm.internal.l.d(methodA2);
            this.boxMethod = methodA2;
            ArrayList arrayList = new ArrayList(C3181o.w(originalParameters, 10));
            Iterator<T> it = originalParameters.iterator();
            while (it.hasNext()) {
                U type = ((X) it.next()).getType();
                kotlin.jvm.internal.l.f(type, "getType(...)");
                arrayList.add(o.p(I0.a(type), descriptor));
            }
            this.parameterUnboxMethods = arrayList;
            ArrayList arrayList2 = new ArrayList(C3181o.w(originalParameters, 10));
            int i10 = 0;
            for (Object obj : originalParameters) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C3181o.v();
                }
                InterfaceC1169h interfaceC1169hT = ((X) obj).getType().N0().t();
                kotlin.jvm.internal.l.e(interfaceC1169hT, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                InterfaceC1166e interfaceC1166e = (InterfaceC1166e) interfaceC1169hT;
                List<Method> list = this.parameterUnboxMethods.get(i10);
                if (list != null) {
                    collectionE = new ArrayList(C3181o.w(list, 10));
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        collectionE.add(((Method) it2.next()).getReturnType());
                    }
                } else {
                    Class<?> clsQ = j1.q(interfaceC1166e);
                    kotlin.jvm.internal.l.d(clsQ);
                    collectionE = C3181o.e(clsQ);
                }
                arrayList2.add(collectionE);
                i10 = i11;
            }
            this.originalParametersGroups = arrayList2;
            this.parameterTypes = C3181o.y(arrayList2);
        }

        @Override // Qc.h
        public List<Type> a() {
            return this.parameterTypes;
        }

        @Override // Qc.h
        public /* bridge */ /* synthetic */ Member b() {
            return (Member) c();
        }

        public Void c() {
            return null;
        }

        @Override // Qc.h
        public Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
            Collection collectionE;
            kotlin.jvm.internal.l.g(args, "args");
            List<p262qc.n> listE0 = C3175i.E0(args, this.parameterUnboxMethods);
            ArrayList arrayList = new ArrayList();
            for (p262qc.n nVar : listE0) {
                Object objA = nVar.a();
                List list = (List) nVar.b();
                if (list != null) {
                    collectionE = new ArrayList(C3181o.w(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        collectionE.add(((Method) it.next()).invoke(objA, new Object[0]));
                    }
                } else {
                    collectionE = C3181o.e(objA);
                }
                C3181o.C(arrayList, collectionE);
            }
            Object[] array = arrayList.toArray(new Object[0]);
            this.constructorImpl.invoke(null, Arrays.copyOf(array, array.length));
            return this.boxMethod.invoke(null, Arrays.copyOf(array, array.length));
        }

        public final List<List<Class<?>>> d() {
            return this.originalParametersGroups;
        }

        @Override // Qc.h
        public Type getReturnType() {
            Class<?> returnType = this.boxMethod.getReturnType();
            kotlin.jvm.internal.l.f(returnType, "getReturnType(...)");
            return returnType;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0079 A[LOOP:1: B:25:0x0073->B:27:0x0079, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0101  */
    public n(InterfaceC1163b descriptor, h<? extends M> oldCaller, boolean z10) {
        Class clsS;
        int i10;
        a aVar;
        U uJ;
        ArrayList arrayList;
        Iterator<T> it;
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        kotlin.jvm.internal.l.g(oldCaller, "oldCaller");
        this.isDefault = z10;
        boolean z11 = false;
        if (oldCaller instanceof i.h.c) {
            d0 d0VarJ0 = descriptor.j0();
            d0VarJ0 = d0VarJ0 == null ? descriptor.c0() : d0VarJ0;
            U type = d0VarJ0 != null ? d0VarJ0.getType() : null;
            if (type != null && p383yd.k.i(type)) {
                if (z10) {
                    List<u0> listH = descriptor.h();
                    kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
                    if (listH == null || !listH.isEmpty()) {
                        Iterator<T> it2 = listH.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((u0) it2.next()).s0()) {
                                    List<Method> listN = o.n(I0.a(type));
                                    kotlin.jvm.internal.l.d(listN);
                                    arrayList = new ArrayList(C3181o.w(listN, 10));
                                    it = listN.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((Method) it.next()).invoke(((i.h.c) oldCaller).getBoundReceiver(), new Object[0]));
                                    }
                                    oldCaller = new i.h.d(((i.h) oldCaller).b(), arrayList.toArray(new Object[0]));
                                }
                            }
                        }
                    }
                } else {
                    List<Method> listN2 = o.n(I0.a(type));
                    kotlin.jvm.internal.l.d(listN2);
                    arrayList = new ArrayList(C3181o.w(listN2, 10));
                    it = listN2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Method) it.next()).invoke(((i.h.c) oldCaller).getBoundReceiver(), new Object[0]));
                    }
                    oldCaller = new i.h.d(((i.h) oldCaller).b(), arrayList.toArray(new Object[0]));
                }
            }
        }
        this.caller = (h<M>) oldCaller;
        this.member = (M) oldCaller.b();
        U returnType = descriptor.getReturnType();
        kotlin.jvm.internal.l.d(returnType);
        boolean z12 = descriptor instanceof InterfaceC1186z;
        Method methodK = ((z12 && ((InterfaceC1186z) descriptor).isSuspend() && (uJ = p383yd.k.j(returnType)) != null && Sc.j.s0(uJ)) || (clsS = o.s(returnType)) == null) ? null : o.k(clsS, descriptor);
        if (p383yd.k.a(descriptor)) {
            aVar = new a(Lc.f.INSTANCE.a(), new List[0], methodK);
        } else {
            int i11 = -1;
            if (!(oldCaller instanceof i.h.c) && !(oldCaller instanceof i.h.d)) {
                if (descriptor instanceof InterfaceC1173l) {
                    if (!(oldCaller instanceof g)) {
                        i11 = 0;
                    }
                } else if (descriptor.c0() == null || (oldCaller instanceof g)) {
                    i11 = 0;
                } else {
                    InterfaceC1174m interfaceC1174mB = descriptor.b();
                    kotlin.jvm.internal.l.f(interfaceC1174mB, "getContainingDeclaration(...)");
                    if (p383yd.k.g(interfaceC1174mB)) {
                        i11 = 0;
                    } else {
                        i11 = 1;
                    }
                }
            }
            int i12 = oldCaller instanceof i.h.d ? -oldCaller.h() : i11;
            List listR = o.r(descriptor, oldCaller.b(), m.f7600q);
            if (this.isDefault) {
                Iterator it3 = listR.iterator();
                int iE = 0;
                while (it3.hasNext()) {
                    iE += e((U) it3.next());
                }
                i10 = ((iE + 31) / 32) + 1;
            } else {
                i10 = 0;
            }
            int i13 = i10 + ((z12 && ((InterfaceC1186z) descriptor).isSuspend()) ? 1 : 0);
            Iterator it4 = listR.iterator();
            int iE2 = 0;
            while (it4.hasNext()) {
                iE2 += e((U) it4.next());
            }
            int i14 = iE2 + i12 + i13;
            o.g(this, i14, descriptor, this.isDefault);
            Lc.f fVarP = Lc.g.p(Math.max(i11, 0), listR.size() + i11);
            List[] listArr = new List[i14];
            int i15 = 0;
            while (i15 < i14) {
                listArr[i15] = (i15 > fVarP.getLast() || fVarP.getFirst() > i15) ? null : o.p(I0.a((U) listR.get(i15 - i11)), descriptor);
                i15++;
            }
            aVar = new a(fVarP, listArr, methodK);
        }
        this.data = aVar;
        List listC = C3181o.c();
        h<M> hVar = this.caller;
        int length = hVar instanceof i.h.d ? ((i.h.d) hVar).getBoundReceiverComponents().length : hVar instanceof i.h.c ? 1 : 0;
        if (length > 0) {
            listC.add(Lc.g.p(0, length));
        }
        List<Method>[] listArrC = aVar.c();
        int length2 = listArrC.length;
        int i16 = 0;
        while (i16 < length2) {
            List<Method> list = listArrC[i16];
            int size = (list != null ? list.size() : 1) + length;
            listC.add(Lc.g.p(length, size));
            i16++;
            length = size;
        }
        this.slices = (Lc.f[]) C3181o.a(listC).toArray(new Lc.f[0]);
        Iterable argumentRange = this.data.getArgumentRange();
        if (!(argumentRange instanceof Collection) || !((Collection) argumentRange).isEmpty()) {
            Iterator it5 = argumentRange.iterator();
            while (it5.hasNext()) {
                List<Method> list2 = this.data.c()[((G) it5).c()];
                if (list2 != null && list2.size() > 1) {
                    z11 = true;
                    break;
                }
            }
        }
        this.hasMfvcParameters = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(InterfaceC1166e makeKotlinParameterTypes) {
        kotlin.jvm.internal.l.g(makeKotlinParameterTypes, "$this$makeKotlinParameterTypes");
        return p383yd.k.g(makeKotlinParameterTypes);
    }

    private static final int e(U u10) {
        List<Method> listN = o.n(I0.a(u10));
        if (listN != null) {
            return listN.size();
        }
        return 1;
    }

    @Override // Qc.h
    public List<Type> a() {
        return this.caller.a();
    }

    @Override // Qc.h
    public M b() {
        return this.member;
    }

    @Override // Qc.h
    public Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke;
        Object objG;
        Object objG2;
        kotlin.jvm.internal.l.g(args, "args");
        Lc.f argumentRange = this.data.getArgumentRange();
        List<Method>[] listArrC = this.data.c();
        Method box = this.data.getBox();
        if (!argumentRange.isEmpty()) {
            if (this.hasMfvcParameters) {
                List listD = C3181o.d(args.length);
                int first = argumentRange.getFirst();
                for (int i10 = 0; i10 < first; i10++) {
                    listD.add(args[i10]);
                }
                int first2 = argumentRange.getFirst();
                int last = argumentRange.getLast();
                if (first2 <= last) {
                    while (true) {
                        List<Method> list = listArrC[first2];
                        Object obj = args[first2];
                        if (list != null) {
                            for (Method method : list) {
                                if (obj != null) {
                                    objG2 = method.invoke(obj, new Object[0]);
                                } else {
                                    Class<?> returnType = method.getReturnType();
                                    kotlin.jvm.internal.l.f(returnType, "getReturnType(...)");
                                    objG2 = j1.g(returnType);
                                }
                                listD.add(objG2);
                            }
                        } else {
                            listD.add(obj);
                        }
                        if (first2 == last) {
                            break;
                        }
                        first2++;
                    }
                }
                int last2 = argumentRange.getLast() + 1;
                int I10 = C3175i.I(args);
                if (last2 <= I10) {
                    while (true) {
                        listD.add(args[last2]);
                        if (last2 == I10) {
                            break;
                        }
                        last2++;
                    }
                }
                args = C3181o.a(listD).toArray(new Object[0]);
            } else {
                int length = args.length;
                Object[] objArr = new Object[length];
                for (int i11 = 0; i11 < length; i11++) {
                    int first3 = argumentRange.getFirst();
                    if (i11 > argumentRange.getLast() || first3 > i11) {
                        objG = args[i11];
                    } else {
                        List<Method> list2 = listArrC[i11];
                        Method method2 = list2 != null ? (Method) C3181o.D0(list2) : null;
                        objG = args[i11];
                        if (method2 != null) {
                            if (objG != null) {
                                objG = method2.invoke(objG, new Object[0]);
                            } else {
                                Class<?> returnType2 = method2.getReturnType();
                                kotlin.jvm.internal.l.f(returnType2, "getReturnType(...)");
                                objG = j1.g(returnType2);
                            }
                        }
                    }
                    objArr[i11] = objG;
                }
                args = objArr;
            }
        }
        Object objCall = this.caller.call(args);
        return (objCall == p367xc.b.e() || box == null || (objInvoke = box.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    public final Lc.f f(int index) {
        Lc.f fVar;
        if (index >= 0) {
            Lc.f[] fVarArr = this.slices;
            if (index < fVarArr.length) {
                return fVarArr[index];
            }
        }
        Lc.f[] fVarArr2 = this.slices;
        if (fVarArr2.length == 0) {
            fVar = new Lc.f(index, index);
        } else {
            int length = (index - fVarArr2.length) + ((Lc.f) C3175i.X(fVarArr2)).getLast() + 1;
            fVar = new Lc.f(length, length);
        }
        return fVar;
    }

    @Override // Qc.h
    public Type getReturnType() {
        return this.caller.getReturnType();
    }
}
