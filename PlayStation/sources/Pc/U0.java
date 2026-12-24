package Pc;

import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p033bd.C1771f;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: KTypeImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010 \u001a\u0004\u0018\u00010\t8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR!\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0!8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010%R\u0016\u0010)\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006+²\u0006\u0012\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050!8\nX\u008a\u0084\u0002"}, d2 = {"LPc/U0;", "Lkotlin/jvm/internal/m;", "LMd/U;", "type", "Lkotlin/Function0;", "Ljava/lang/reflect/Type;", "computeJavaType", "<init>", "(Lorg/jetbrains/kotlin/types/KotlinType;LFc/a;)V", "LMc/e;", "v", "(LMd/U;)LMc/e;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "q", "LMd/U;", "getType", "()Lorg/jetbrains/kotlin/types/KotlinType;", "LPc/a1$a;", "u", "LPc/a1$a;", "c", "()LMc/e;", "classifier", "", "LMc/q;", "w", "b", "()Ljava/util/List;", "arguments", "d", "()Ljava/lang/reflect/Type;", "javaType", "parameterizedTypeArguments", "kotlin-reflection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class U0 implements kotlin.jvm.internal.m {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f7277x = {kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(U0.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(U0.class), "arguments", "getArguments()Ljava/util/List;"))};

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Md.U type;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final a1.a<Type> computeJavaType;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final a1.a classifier;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final a1.a arguments;

    /* JADX INFO: compiled from: KTypeImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7282a;

        static {
            int[] iArr = new int[Md.Q0.values().length];
            try {
                iArr[Md.Q0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Md.Q0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Md.Q0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7282a = iArr;
        }
    }

    public U0(Md.U type, Fc.a<? extends Type> aVar) {
        kotlin.jvm.internal.l.g(type, "type");
        this.type = type;
        a1.a<Type> aVarB = null;
        a1.a<Type> aVar2 = aVar instanceof a1.a ? (a1.a) aVar : null;
        if (aVar2 != null) {
            aVarB = aVar2;
        } else if (aVar != null) {
            aVarB = a1.b(aVar);
        }
        this.computeJavaType = aVarB;
        this.classifier = a1.b(new Q0(this));
        this.arguments = a1.b(new R0(this, aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List l(U0 u10, Fc.a aVar) {
        Mc.q qVarD;
        List<Md.E0> listL0 = u10.type.L0();
        if (listL0.isEmpty()) {
            return C3181o.l();
        }
        Lazy lazyB = p262qc.h.b(p262qc.k.PUBLICATION, new S0(u10));
        ArrayList arrayList = new ArrayList(C3181o.w(listL0, 10));
        int i10 = 0;
        for (Object obj : listL0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C3181o.v();
            }
            Md.E0 e10 = (Md.E0) obj;
            if (e10.b()) {
                qVarD = Mc.q.INSTANCE.c();
            } else {
                Md.U type = e10.getType();
                kotlin.jvm.internal.l.f(type, "getType(...)");
                U0 u11 = new U0(type, aVar == null ? null : new T0(u10, i10, lazyB));
                int i12 = a.f7282a[e10.a().ordinal()];
                if (i12 == 1) {
                    qVarD = Mc.q.INSTANCE.d(u11);
                } else if (i12 == 2) {
                    qVarD = Mc.q.INSTANCE.a(u11);
                } else {
                    if (i12 != 3) {
                        throw new p262qc.l();
                    }
                    qVarD = Mc.q.INSTANCE.b(u11);
                }
            }
            arrayList.add(qVarD);
            i10 = i11;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List n(U0 u10) {
        Type typeD = u10.d();
        kotlin.jvm.internal.l.d(typeD);
        return C1771f.h(typeD);
    }

    private static final List<Type> p(Lazy<? extends List<? extends Type>> lazy) {
        return (List) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type t(U0 u10, int i10, Lazy<? extends List<? extends Type>> lazy) {
        Type type;
        Type typeD = u10.d();
        if (typeD instanceof Class) {
            Class cls = (Class) typeD;
            Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
            kotlin.jvm.internal.l.d(componentType);
            return componentType;
        }
        if (typeD instanceof GenericArrayType) {
            if (i10 == 0) {
                Type genericComponentType = ((GenericArrayType) typeD).getGenericComponentType();
                kotlin.jvm.internal.l.d(genericComponentType);
                return genericComponentType;
            }
            throw new Y0("Array type has been queried for a non-0th argument: " + u10);
        }
        if (!(typeD instanceof ParameterizedType)) {
            throw new Y0("Non-generic type has been queried for arguments: " + u10);
        }
        Type type2 = p(lazy).get(i10);
        if (!(type2 instanceof WildcardType)) {
            return type2;
        }
        WildcardType wildcardType = (WildcardType) type2;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        kotlin.jvm.internal.l.f(lowerBounds, "getLowerBounds(...)");
        Type type3 = (Type) C3175i.E(lowerBounds);
        if (type3 == null) {
            Type[] upperBounds = wildcardType.getUpperBounds();
            kotlin.jvm.internal.l.f(upperBounds, "getUpperBounds(...)");
            type = (Type) C3175i.D(upperBounds);
        } else {
            type = type3;
        }
        kotlin.jvm.internal.l.d(type);
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mc.e u(U0 u10) {
        return u10.v(u10.type);
    }

    private final Mc.e v(Md.U type) {
        Md.U type2;
        InterfaceC1169h interfaceC1169hT = type.N0().t();
        if (!(interfaceC1169hT instanceof InterfaceC1166e)) {
            if (interfaceC1169hT instanceof Vc.n0) {
                return new W0(null, (Vc.n0) interfaceC1169hT);
            }
            if (!(interfaceC1169hT instanceof Vc.m0)) {
                return null;
            }
            throw new p262qc.m("An operation is not implemented: Type alias classifiers are not yet supported");
        }
        Class<?> clsQ = j1.q((InterfaceC1166e) interfaceC1169hT);
        if (clsQ == null) {
            return null;
        }
        if (!clsQ.isArray()) {
            if (Md.M0.l(type)) {
                return new X(clsQ);
            }
            Class<?> clsI = C1771f.i(clsQ);
            if (clsI != null) {
                clsQ = clsI;
            }
            return new X(clsQ);
        }
        Md.E0 e10 = (Md.E0) C3181o.F0(type.L0());
        if (e10 == null || (type2 = e10.getType()) == null) {
            return new X(clsQ);
        }
        Mc.e eVarV = v(type2);
        if (eVarV != null) {
            return new X(j1.f(Ec.a.b(Oc.b.a(eVarV))));
        }
        throw new Y0("Cannot determine classifier for array element type: " + this);
    }

    @Override // Mc.o
    public List<Mc.q> b() {
        T tB = this.arguments.b(this, f7277x[1]);
        kotlin.jvm.internal.l.f(tB, "getValue(...)");
        return (List) tB;
    }

    @Override // Mc.o
    public Mc.e c() {
        return (Mc.e) this.classifier.b(this, f7277x[0]);
    }

    @Override // kotlin.jvm.internal.m
    public Type d() {
        a1.a<Type> aVar = this.computeJavaType;
        if (aVar != null) {
            return aVar.invoke();
        }
        return null;
    }

    public boolean equals(Object other) {
        if (other instanceof U0) {
            U0 u10 = (U0) other;
            if (kotlin.jvm.internal.l.c(this.type, u10.type) && kotlin.jvm.internal.l.c(c(), u10.c()) && kotlin.jvm.internal.l.c(b(), u10.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        Mc.e eVarC = c();
        return ((iHashCode + (eVarC != null ? eVarC.hashCode() : 0)) * 31) + b().hashCode();
    }

    public String toString() {
        return e1.f7342a.l(this.type);
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final Md.U getType() {
        return this.type;
    }

    public /* synthetic */ U0(Md.U u10, Fc.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(u10, (i10 & 2) != 0 ? null : aVar);
    }
}
