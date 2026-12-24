package p033bd;

import Ec.a;
import Fc.b;
import Fc.c;
import Fc.e;
import Fc.f;
import Fc.g;
import Fc.h;
import Fc.i;
import Fc.j;
import Fc.k;
import Fc.l;
import Fc.m;
import Fc.n;
import Fc.o;
import Fc.p;
import Fc.q;
import Fc.r;
import Fc.s;
import Fc.u;
import Fc.v;
import Mc.d;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.D;
import p262qc.InterfaceC3140c;
import p262qc.t;
import p277rc.C3175i;
import p277rc.C3181o;
import p277rc.I;

/* JADX INFO: renamed from: bd.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: reflectClassUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1771f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<d<? extends Object>> f22336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Class<? extends Object>, Class<? extends Object>> f22337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<Class<? extends Object>, Class<? extends Object>> f22338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<Class<? extends InterfaceC3140c<?>>, Integer> f22339d;

    static {
        int i10 = 0;
        List<d<? extends Object>> listO = C3181o.o(D.b(Boolean.TYPE), D.b(Byte.TYPE), D.b(Character.TYPE), D.b(Double.TYPE), D.b(Float.TYPE), D.b(Integer.TYPE), D.b(Long.TYPE), D.b(Short.TYPE));
        f22336a = listO;
        ArrayList arrayList = new ArrayList(C3181o.w(listO, 10));
        Iterator<T> it = listO.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            arrayList.add(t.a(a.c(dVar), a.d(dVar)));
        }
        f22337b = I.s(arrayList);
        List<d<? extends Object>> list = f22336a;
        ArrayList arrayList2 = new ArrayList(C3181o.w(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            d dVar2 = (d) it2.next();
            arrayList2.add(t.a(a.d(dVar2), a.c(dVar2)));
        }
        f22338c = I.s(arrayList2);
        List listO2 = C3181o.o(Fc.a.class, Function1.class, o.class, p.class, q.class, r.class, s.class, Fc.t.class, u.class, v.class, b.class, c.class, Fc.d.class, e.class, f.class, g.class, h.class, i.class, j.class, k.class, l.class, m.class, n.class);
        ArrayList arrayList3 = new ArrayList(C3181o.w(listO2, 10));
        for (Object obj : listO2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C3181o.v();
            }
            arrayList3.add(t.a((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        f22339d = I.s(arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParameterizedType a(ParameterizedType it) {
        kotlin.jvm.internal.l.g(it, "it");
        Type ownerType = it.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            return (ParameterizedType) ownerType;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Yd.i b(ParameterizedType it) {
        kotlin.jvm.internal.l.g(it, "it");
        Type[] actualTypeArguments = it.getActualTypeArguments();
        kotlin.jvm.internal.l.f(actualTypeArguments, "getActualTypeArguments(...)");
        return C3175i.u(actualTypeArguments);
    }

    public static final p323ud.b e(Class<?> cls) {
        p323ud.b bVarE;
        kotlin.jvm.internal.l.g(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + cls);
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + cls);
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null) {
            String simpleName = cls.getSimpleName();
            kotlin.jvm.internal.l.f(simpleName, "getSimpleName(...)");
            if (simpleName.length() != 0) {
                Class<?> declaringClass = cls.getDeclaringClass();
                if (declaringClass != null && (bVarE = e(declaringClass)) != null) {
                    p323ud.f fVarJ = p323ud.f.j(cls.getSimpleName());
                    kotlin.jvm.internal.l.f(fVarJ, "identifier(...)");
                    p323ud.b bVarD = bVarE.d(fVarJ);
                    if (bVarD != null) {
                        return bVarD;
                    }
                }
                return p323ud.b.f47541d.c(new p323ud.c(cls.getName()));
            }
        }
        p323ud.c cVar = new p323ud.c(cls.getName());
        p323ud.c cVarE = cVar.e();
        kotlin.jvm.internal.l.f(cVarE, "parent(...)");
        p323ud.c cVarK = p323ud.c.k(cVar.g());
        kotlin.jvm.internal.l.f(cVarK, "topLevel(...)");
        return new p323ud.b(cVarE, cVarK, true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String f(Class<?> cls) {
        kotlin.jvm.internal.l.g(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String name = cls.getName();
                kotlin.jvm.internal.l.f(name, "getName(...)");
                return Zd.l.A(name, '.', '/', false, 4, null);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append('L');
            String name2 = cls.getName();
            kotlin.jvm.internal.l.f(name2, "getName(...)");
            sb2.append(Zd.l.A(name2, '.', '/', false, 4, null));
            sb2.append(';');
            return sb2.toString();
        }
        String name3 = cls.getName();
        switch (name3.hashCode()) {
            case -1325958191:
                if (name3.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name3.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name3.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name3.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name3.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name3.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name3.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name3.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name3.equals("short")) {
                    return "S";
                }
                break;
        }
        throw new IllegalArgumentException("Unsupported primitive type: " + cls);
    }

    public static final Integer g(Class<?> cls) {
        kotlin.jvm.internal.l.g(cls, "<this>");
        return f22339d.get(cls);
    }

    public static final List<Type> h(Type type) {
        kotlin.jvm.internal.l.g(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return C3181o.l();
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return Yd.l.I(Yd.l.u(Yd.l.i(type, C1769d.f22334q), C1770e.f22335q));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        kotlin.jvm.internal.l.f(actualTypeArguments, "getActualTypeArguments(...)");
        return C3175i.q0(actualTypeArguments);
    }

    public static final Class<?> i(Class<?> cls) {
        kotlin.jvm.internal.l.g(cls, "<this>");
        return f22337b.get(cls);
    }

    public static final ClassLoader j(Class<?> cls) {
        kotlin.jvm.internal.l.g(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        kotlin.jvm.internal.l.f(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }

    public static final Class<?> k(Class<?> cls) {
        kotlin.jvm.internal.l.g(cls, "<this>");
        return f22338c.get(cls);
    }

    public static final boolean l(Class<?> cls) {
        kotlin.jvm.internal.l.g(cls, "<this>");
        return Enum.class.isAssignableFrom(cls);
    }
}
