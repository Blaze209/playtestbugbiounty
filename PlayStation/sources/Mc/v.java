package Mc;

import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C2926j;
import p277rc.C3181o;

/* JADX INFO: compiled from: TypesJVM.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\u000b\u001a\u00020\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"\u001e\u0010\u0015\u001a\u00020\u0003*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\"\u001e\u0010\u0015\u001a\u00020\u0003*\u00020\t8BX\u0083\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"LMc/o;", "", "forceWrapper", "Ljava/lang/reflect/Type;", "c", "(LMc/o;Z)Ljava/lang/reflect/Type;", "Ljava/lang/Class;", "jClass", "", "LMc/q;", "arguments", "e", "(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Type;", "type", "", "h", "(Ljava/lang/reflect/Type;)Ljava/lang/String;", "f", "(LMc/o;)Ljava/lang/reflect/Type;", "getJavaType$annotations", "(LMc/o;)V", "javaType", "g", "(LMc/q;)Ljava/lang/reflect/Type;", "(LMc/q;)V", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class v {

    /* JADX INFO: compiled from: TypesJVM.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6034a;

        static {
            int[] iArr = new int[r.values().length];
            try {
                iArr[r.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f6034a = iArr;
        }
    }

    /* JADX INFO: compiled from: TypesJVM.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* synthetic */ class b extends C2926j implements Function1<Class<?>, Class<?>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f6035q = new b();

        b() {
            super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final Class<?> invoke(Class<?> p10) {
            kotlin.jvm.internal.l.g(p10, "p0");
            return p10.getComponentType();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type c(o oVar, boolean z10) {
        e eVarC = oVar.c();
        if (eVarC instanceof p) {
            return new u((p) eVarC);
        }
        if (!(eVarC instanceof d)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + oVar);
        }
        d dVar = (d) eVarC;
        Class clsC = z10 ? Ec.a.c(dVar) : Ec.a.b(dVar);
        List<q> listB = oVar.b();
        if (listB.isEmpty()) {
            return clsC;
        }
        if (!clsC.isArray()) {
            return e(clsC, listB);
        }
        if (clsC.getComponentType().isPrimitive()) {
            return clsC;
        }
        q qVar = (q) C3181o.F0(listB);
        if (qVar == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + oVar);
        }
        r variance = qVar.getVariance();
        o type = qVar.getType();
        int i10 = variance == null ? -1 : a.f6034a[variance.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return clsC;
        }
        if (i10 != 2 && i10 != 3) {
            throw new p262qc.l();
        }
        kotlin.jvm.internal.l.d(type);
        Type typeD = d(type, false, 1, null);
        return typeD instanceof Class ? clsC : new Mc.a(typeD);
    }

    static /* synthetic */ Type d(o oVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return c(oVar, z10);
    }

    private static final Type e(Class<?> cls, List<q> list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(C3181o.w(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(g((q) it.next()));
            }
            return new t(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(C3181o.w(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(g((q) it2.next()));
            }
            return new t(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        Type typeE = e(declaringClass, list.subList(length, list.size()));
        List<q> listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(C3181o.w(listSubList, 10));
        Iterator<T> it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(g((q) it3.next()));
        }
        return new t(cls, typeE, arrayList3);
    }

    public static final Type f(o oVar) {
        Type typeD;
        kotlin.jvm.internal.l.g(oVar, "<this>");
        return (!(oVar instanceof kotlin.jvm.internal.m) || (typeD = ((kotlin.jvm.internal.m) oVar).d()) == null) ? d(oVar, false, 1, null) : typeD;
    }

    private static final Type g(q qVar) {
        r rVarD = qVar.d();
        if (rVarD == null) {
            return w.f6036v.a();
        }
        o oVarC = qVar.c();
        kotlin.jvm.internal.l.d(oVarC);
        int i10 = a.f6034a[rVarD.ordinal()];
        if (i10 == 1) {
            return new w(null, c(oVarC, true));
        }
        if (i10 == 2) {
            return c(oVarC, true);
        }
        if (i10 == 3) {
            return new w(c(oVarC, true), null);
        }
        throw new p262qc.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h(Type type) {
        String name;
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            Yd.i iVarI = Yd.l.i(type, b.f6035q);
            name = ((Class) Yd.l.z(iVarI)).getName() + Zd.l.x("[]", Yd.l.n(iVarI));
        } else {
            name = cls.getName();
        }
        kotlin.jvm.internal.l.d(name);
        return name;
    }
}
