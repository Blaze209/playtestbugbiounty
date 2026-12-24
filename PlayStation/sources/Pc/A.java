package Pc;

import Vc.AbstractC1181u;
import Vc.InterfaceC1163b;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: KCallableImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00028\u00002\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001a\u001a\u00028\u00002\u0016\u0010\u0010\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001c\u001a\u00028\u00002\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u0012J3\u0010\u001f\u001a\u00028\u00002\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000f2\f\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 R.\u0010'\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020# $*\n\u0012\u0004\u0012\u00020#\u0018\u00010\"0\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R.\u0010*\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\n $*\n\u0012\u0004\u0012\u00020\n\u0018\u00010(0(0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010&R\"\u0010-\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010+0+0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010&R.\u00100\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020. $*\n\u0012\u0004\u0012\u00020.\u0018\u00010\"0\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010&R2\u00102\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0007 $*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010&R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0006\u0012\u0002\b\u0003088&X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u001a\u0010=\u001a\b\u0012\u0002\b\u0003\u0018\u0001088&X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010:R\u0014\u0010@\u001a\u00020>8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0001\u0010?R\u0014\u0010C\u001a\u0002048&X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020#0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\n0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010ER\u0014\u0010K\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020L0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010ER\u0016\u0010R\u001a\u0004\u0018\u00010O8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0014\u0010S\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010BR\u0014\u0010T\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010BR\u0014\u0010U\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010BR\u0014\u0010W\u001a\u0002048DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bV\u0010BR\u0014\u0010[\u001a\u00020X8&X¦\u0004¢\u0006\u0006\u001a\u0004\bY\u0010Z¨\u0006\\"}, d2 = {"LPc/A;", "R", "LMc/c;", "LPc/X0;", "<init>", "()V", "", "", "P", "()[Ljava/lang/Object;", "LMc/k;", "parameter", "", "U", "(LMc/k;)I", "", "args", "L", "(Ljava/util/Map;)Ljava/lang/Object;", "LMc/o;", "type", "N", "(LMc/o;)Ljava/lang/Object;", "Ljava/lang/reflect/Type;", "O", "()Ljava/lang/reflect/Type;", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", "callBy", "Lwc/d;", "continuationArgument", "M", "(Ljava/util/Map;Lwc/d;)Ljava/lang/Object;", "LPc/a1$a;", "", "", "kotlin.jvm.PlatformType", "q", "LPc/a1$a;", "_annotations", "Ljava/util/ArrayList;", "u", "_parameters", "LPc/U0;", "v", "_returnType", "LPc/W0;", "w", "_typeParameters", "x", "_absentArguments", "Lkotlin/Lazy;", "", "y", "Lkotlin/Lazy;", "parametersNeedMFVCFlattening", "LQc/h;", "Q", "()LQc/h;", "caller", "S", "defaultCaller", "LPc/d0;", "()LPc/d0;", "container", "W", "()Z", "isBound", "getAnnotations", "()Ljava/util/List;", "annotations", "getParameters", "parameters", "getReturnType", "()LMc/o;", "returnType", "LMc/p;", "getTypeParameters", "typeParameters", "LMc/s;", "getVisibility", "()LMc/s;", "visibility", "isFinal", "isOpen", "isAbstract", "V", "isAnnotationConstructor", "LVc/b;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;", "descriptor", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class A<R> implements Mc.c<R>, X0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final a1.a<List<Annotation>> _annotations;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final a1.a<ArrayList<Mc.k>> _parameters;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final a1.a<U0> _returnType;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final a1.a<List<W0>> _typeParameters;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final a1.a<Object[]> _absentArguments;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final Lazy<Boolean> parametersNeedMFVCFlattening;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return p322uc.a.d(((Mc.k) t10).getName(), ((Mc.k) t11).getName());
        }
    }

    public A() {
        a1.a<List<Annotation>> aVarB = a1.b(new C1041q(this));
        kotlin.jvm.internal.l.f(aVarB, "lazySoft(...)");
        this._annotations = aVarB;
        a1.a<ArrayList<Mc.k>> aVarB2 = a1.b(new r(this));
        kotlin.jvm.internal.l.f(aVarB2, "lazySoft(...)");
        this._parameters = aVarB2;
        a1.a<U0> aVarB3 = a1.b(new C1044s(this));
        kotlin.jvm.internal.l.f(aVarB3, "lazySoft(...)");
        this._returnType = aVarB3;
        a1.a<List<W0>> aVarB4 = a1.b(new C1046t(this));
        kotlin.jvm.internal.l.f(aVarB4, "lazySoft(...)");
        this._typeParameters = aVarB4;
        a1.a<Object[]> aVarB5 = a1.b(new C1048u(this));
        kotlin.jvm.internal.l.f(aVarB5, "lazySoft(...)");
        this._absentArguments = aVarB5;
        this.parametersNeedMFVCFlattening = p262qc.h.b(p262qc.k.PUBLICATION, new C1050v(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List A(A a10) {
        List<Vc.n0> typeParameters = a10.Y().getTypeParameters();
        kotlin.jvm.internal.l.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(C3181o.w(typeParameters, 10));
        for (Vc.n0 n0Var : typeParameters) {
            kotlin.jvm.internal.l.d(n0Var);
            arrayList.add(new W0(a10, n0Var));
        }
        return arrayList;
    }

    private final R L(Map<Mc.k, ? extends Object> args) throws Nc.a {
        Object objN;
        List<Mc.k> parameters = getParameters();
        ArrayList arrayList = new ArrayList(C3181o.w(parameters, 10));
        for (Mc.k kVar : parameters) {
            if (args.containsKey(kVar)) {
                objN = args.get(kVar);
                if (objN == null) {
                    throw new IllegalArgumentException("Annotation argument value cannot be null (" + kVar + ')');
                }
            } else if (kVar.m()) {
                objN = null;
            } else {
                if (!kVar.a()) {
                    throw new IllegalArgumentException("No argument provided for a required parameter: " + kVar);
                }
                objN = N(kVar.getType());
            }
            arrayList.add(objN);
        }
        Qc.h<?> hVarS = S();
        if (hVarS != null) {
            try {
                return (R) hVarS.call(arrayList.toArray(new Object[0]));
            } catch (IllegalAccessException e10) {
                throw new Nc.a(e10);
            }
        }
        throw new Y0("This callable does not support a default call: " + Y());
    }

    private final Object N(Mc.o type) {
        Class clsB = Ec.a.b(Oc.b.b(type));
        if (clsB.isArray()) {
            Object objNewInstance = Array.newInstance(clsB.getComponentType(), 0);
            kotlin.jvm.internal.l.f(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new Y0("Cannot instantiate the default empty array of type " + clsB.getSimpleName() + ", because it is not an array type");
    }

    private final Type O() {
        Type[] lowerBounds;
        if (!isSuspend()) {
            return null;
        }
        Object objT0 = C3181o.t0(Q().a());
        ParameterizedType parameterizedType = objT0 instanceof ParameterizedType ? (ParameterizedType) objT0 : null;
        if (!kotlin.jvm.internal.l.c(parameterizedType != null ? parameterizedType.getRawType() : null, p352wc.d.class)) {
            return null;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        kotlin.jvm.internal.l.f(actualTypeArguments, "getActualTypeArguments(...)");
        Object objD0 = C3175i.d0(actualTypeArguments);
        WildcardType wildcardType = objD0 instanceof WildcardType ? (WildcardType) objD0 : null;
        if (wildcardType == null || (lowerBounds = wildcardType.getLowerBounds()) == null) {
            return null;
        }
        return (Type) C3175i.D(lowerBounds);
    }

    private final Object[] P() {
        return (Object[]) this._absentArguments.invoke().clone();
    }

    private final int U(Mc.k parameter) {
        if (!this.parametersNeedMFVCFlattening.getValue().booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before");
        }
        if (!j1.k(parameter.getType())) {
            return 1;
        }
        Mc.o type = parameter.getType();
        kotlin.jvm.internal.l.e(type, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
        List<Method> listN = Qc.o.n(Md.I0.a(((U0) type).getType()));
        kotlin.jvm.internal.l.d(listN);
        return listN.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X(A a10) {
        List<Mc.k> parameters = a10.getParameters();
        if (parameters != null && parameters.isEmpty()) {
            return false;
        }
        Iterator<T> it = parameters.iterator();
        while (it.hasNext()) {
            if (j1.k(((Mc.k) it.next()).getType())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] p(A a10) {
        int iU;
        List<Mc.k> parameters = a10.getParameters();
        int size = parameters.size() + (a10.isSuspend() ? 1 : 0);
        if (a10.parametersNeedMFVCFlattening.getValue().booleanValue()) {
            iU = 0;
            for (Mc.k kVar : parameters) {
                iU += kVar.getKind() == Mc.k.a.VALUE ? a10.U(kVar) : 0;
            }
        } else if (parameters.isEmpty()) {
            iU = 0;
        } else {
            Iterator<T> it = parameters.iterator();
            iU = 0;
            while (it.hasNext()) {
                if (((Mc.k) it.next()).getKind() == Mc.k.a.VALUE && (iU = iU + 1) < 0) {
                    C3181o.u();
                }
            }
        }
        int i10 = (iU + 31) / 32;
        Object[] objArr = new Object[size + i10 + 1];
        for (Mc.k kVar2 : parameters) {
            if (kVar2.m() && !j1.l(kVar2.getType())) {
                objArr[kVar2.getIndex()] = j1.g(Oc.c.f(kVar2.getType()));
            } else if (kVar2.a()) {
                objArr[kVar2.getIndex()] = a10.N(kVar2.getType());
            }
        }
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[size + i11] = 0;
        }
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List t(A a10) {
        return j1.e(a10.Y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList u(A a10) {
        int i10;
        InterfaceC1163b interfaceC1163bT = a10.Y();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        if (a10.W()) {
            i10 = 0;
        } else {
            Vc.d0 d0VarI = j1.i(interfaceC1163bT);
            if (d0VarI != null) {
                arrayList.add(new C1057y0(a10, 0, Mc.k.a.INSTANCE, new C1052w(d0VarI)));
                i10 = 1;
            } else {
                i10 = 0;
            }
            Vc.d0 d0VarJ0 = interfaceC1163bT.j0();
            if (d0VarJ0 != null) {
                arrayList.add(new C1057y0(a10, i10, Mc.k.a.EXTENSION_RECEIVER, new C1054x(d0VarJ0)));
                i10++;
            }
        }
        int size = interfaceC1163bT.h().size();
        while (i11 < size) {
            arrayList.add(new C1057y0(a10, i10, Mc.k.a.VALUE, new C1056y(interfaceC1163bT, i11)));
            i11++;
            i10++;
        }
        if (a10.V() && (interfaceC1163bT instanceof p113gd.a) && arrayList.size() > 1) {
            C3181o.A(arrayList, new a());
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Vc.X x(InterfaceC1163b interfaceC1163b, int i10) {
        Vc.u0 u0Var = interfaceC1163b.h().get(i10);
        kotlin.jvm.internal.l.f(u0Var, "get(...)");
        return u0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U0 y(A a10) {
        Md.U returnType = a10.Y().getReturnType();
        kotlin.jvm.internal.l.d(returnType);
        return new U0(returnType, new C1058z(a10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type z(A a10) {
        Type typeO = a10.O();
        return typeO == null ? a10.Q().getReturnType() : typeO;
    }

    public final R M(Map<Mc.k, ? extends Object> args, p352wc.d<?> continuationArgument) throws Nc.a {
        kotlin.jvm.internal.l.g(args, "args");
        List<Mc.k> parameters = getParameters();
        boolean z10 = false;
        if (parameters.isEmpty()) {
            try {
                return (R) Q().call(isSuspend() ? new p352wc.d[]{continuationArgument} : new p352wc.d[0]);
            } catch (IllegalAccessException e10) {
                throw new Nc.a(e10);
            }
        }
        int size = parameters.size() + (isSuspend() ? 1 : 0);
        Object[] objArrP = P();
        if (isSuspend()) {
            objArrP[parameters.size()] = continuationArgument;
        }
        boolean zBooleanValue = this.parametersNeedMFVCFlattening.getValue().booleanValue();
        int i10 = 0;
        for (Mc.k kVar : parameters) {
            int iU = zBooleanValue ? U(kVar) : 1;
            if (args.containsKey(kVar)) {
                objArrP[kVar.getIndex()] = args.get(kVar);
            } else if (kVar.m()) {
                if (zBooleanValue) {
                    int i11 = i10 + iU;
                    for (int i12 = i10; i12 < i11; i12++) {
                        int i13 = (i12 / 32) + size;
                        Object obj = objArrP[i13];
                        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Int");
                        objArrP[i13] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i12 % 32)));
                    }
                } else {
                    int i14 = (i10 / 32) + size;
                    Object obj2 = objArrP[i14];
                    kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                    objArrP[i14] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i10 % 32)));
                }
                z10 = true;
            } else if (!kVar.a()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + kVar);
            }
            if (kVar.getKind() == Mc.k.a.VALUE) {
                i10 += iU;
            }
        }
        if (!z10) {
            try {
                Qc.h<?> hVarQ = Q();
                Object[] objArrCopyOf = Arrays.copyOf(objArrP, size);
                kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
                return (R) hVarQ.call(objArrCopyOf);
            } catch (IllegalAccessException e11) {
                throw new Nc.a(e11);
            }
        }
        Qc.h<?> hVarS = S();
        if (hVarS != null) {
            try {
                return (R) hVarS.call(objArrP);
            } catch (IllegalAccessException e12) {
                throw new Nc.a(e12);
            }
        }
        throw new Y0("This callable does not support a default call: " + Y());
    }

    public abstract Qc.h<?> Q();

    /* JADX INFO: renamed from: R */
    public abstract AbstractC1016d0 getContainer();

    public abstract Qc.h<?> S();

    /* JADX INFO: renamed from: T */
    public abstract InterfaceC1163b Y();

    protected final boolean V() {
        return kotlin.jvm.internal.l.c(getName(), "<init>") && getContainer().e().isAnnotation();
    }

    public abstract boolean W();

    @Override // Mc.c
    public R call(Object... args) throws Nc.a {
        kotlin.jvm.internal.l.g(args, "args");
        try {
            return (R) Q().call(args);
        } catch (IllegalAccessException e10) {
            throw new Nc.a(e10);
        }
    }

    @Override // Mc.c
    public R callBy(Map<Mc.k, ? extends Object> args) {
        kotlin.jvm.internal.l.g(args, "args");
        return V() ? L(args) : M(args, null);
    }

    @Override // Mc.b
    public List<Annotation> getAnnotations() {
        List<Annotation> listInvoke = this._annotations.invoke();
        kotlin.jvm.internal.l.f(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // Mc.c
    public List<Mc.k> getParameters() {
        ArrayList<Mc.k> arrayListInvoke = this._parameters.invoke();
        kotlin.jvm.internal.l.f(arrayListInvoke, "invoke(...)");
        return arrayListInvoke;
    }

    @Override // Mc.c
    public Mc.o getReturnType() {
        U0 u0Invoke = this._returnType.invoke();
        kotlin.jvm.internal.l.f(u0Invoke, "invoke(...)");
        return u0Invoke;
    }

    @Override // Mc.c
    public List<Mc.p> getTypeParameters() {
        List<W0> listInvoke = this._typeParameters.invoke();
        kotlin.jvm.internal.l.f(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // Mc.c
    public Mc.s getVisibility() {
        AbstractC1181u visibility = Y().getVisibility();
        kotlin.jvm.internal.l.f(visibility, "getVisibility(...)");
        return j1.r(visibility);
    }

    @Override // Mc.c
    public boolean isAbstract() {
        return Y().m() == Vc.F.ABSTRACT;
    }

    @Override // Mc.c
    public boolean isFinal() {
        return Y().m() == Vc.F.FINAL;
    }

    @Override // Mc.c
    public boolean isOpen() {
        return Y().m() == Vc.F.OPEN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Vc.X v(Vc.d0 d0Var) {
        return d0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Vc.X w(Vc.d0 d0Var) {
        return d0Var;
    }
}
