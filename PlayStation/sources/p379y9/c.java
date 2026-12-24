package p379y9;

import com.google.gson.u;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: compiled from: ConstructorConstructor.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Type, com.google.gson.g<?>> f49979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f49980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<u> f49981c;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class a<T> implements p379y9.j<T> {
        a() {
        }

        @Override // p379y9.j
        public T a() {
            return (T) new TreeSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class b<T> implements p379y9.j<T> {
        b() {
        }

        @Override // p379y9.j
        public T a() {
            return (T) new LinkedHashSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: y9.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class C0594c<T> implements p379y9.j<T> {
        C0594c() {
        }

        @Override // p379y9.j
        public T a() {
            return (T) new ArrayDeque();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class d<T> implements p379y9.j<T> {
        d() {
        }

        @Override // p379y9.j
        public T a() {
            return (T) new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class e<T> implements p379y9.j<T> {
        e() {
        }

        @Override // p379y9.j
        public T a() {
            return (T) new ConcurrentSkipListMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class f<T> implements p379y9.j<T> {
        f() {
        }

        @Override // p379y9.j
        public T a() {
            return (T) new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class g<T> implements p379y9.j<T> {
        g() {
        }

        @Override // p379y9.j
        public T a() {
            return (T) new TreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class h<T> implements p379y9.j<T> {
        h() {
        }

        @Override // p379y9.j
        public T a() {
            return (T) new LinkedHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class i<T> implements p379y9.j<T> {
        i() {
        }

        @Override // p379y9.j
        public T a() {
            return (T) new p379y9.h();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class j<T> implements p379y9.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f49982a;

        j(Class cls) {
            this.f49982a = cls;
        }

        @Override // p379y9.j
        public T a() {
            try {
                return (T) p379y9.p.f50049a.d(this.f49982a);
            } catch (Exception e10) {
                throw new RuntimeException("Unable to create instance of " + this.f49982a + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e10);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class k<T> implements p379y9.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.g f49984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Type f49985b;

        k(com.google.gson.g gVar, Type type) {
            this.f49984a = gVar;
            this.f49985b = type;
        }

        @Override // p379y9.j
        public T a() {
            return (T) this.f49984a.a(this.f49985b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class l<T> implements p379y9.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f49987a;

        l(String str) {
            this.f49987a = str;
        }

        @Override // p379y9.j
        public T a() {
            throw new com.google.gson.l(this.f49987a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class m<T> implements p379y9.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.g f49989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Type f49990b;

        m(com.google.gson.g gVar, Type type) {
            this.f49989a = gVar;
            this.f49990b = type;
        }

        @Override // p379y9.j
        public T a() {
            return (T) this.f49989a.a(this.f49990b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class n<T> implements p379y9.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f49992a;

        n(String str) {
            this.f49992a = str;
        }

        @Override // p379y9.j
        public T a() {
            throw new com.google.gson.l(this.f49992a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class o<T> implements p379y9.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f49994a;

        o(String str) {
            this.f49994a = str;
        }

        @Override // p379y9.j
        public T a() {
            throw new com.google.gson.l(this.f49994a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class p<T> implements p379y9.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f49996a;

        p(Type type) {
            this.f49996a = type;
        }

        @Override // p379y9.j
        public T a() {
            Type type = this.f49996a;
            if (!(type instanceof ParameterizedType)) {
                throw new com.google.gson.l("Invalid EnumSet type: " + this.f49996a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) EnumSet.noneOf((Class) type2);
            }
            throw new com.google.gson.l("Invalid EnumSet type: " + this.f49996a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class q<T> implements p379y9.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f49997a;

        q(Type type) {
            this.f49997a = type;
        }

        @Override // p379y9.j
        public T a() {
            Type type = this.f49997a;
            if (!(type instanceof ParameterizedType)) {
                throw new com.google.gson.l("Invalid EnumMap type: " + this.f49997a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) new EnumMap((Class) type2);
            }
            throw new com.google.gson.l("Invalid EnumMap type: " + this.f49997a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class r<T> implements p379y9.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f49998a;

        r(String str) {
            this.f49998a = str;
        }

        @Override // p379y9.j
        public T a() {
            throw new com.google.gson.l(this.f49998a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class s<T> implements p379y9.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f49999a;

        s(String str) {
            this.f49999a = str;
        }

        @Override // p379y9.j
        public T a() {
            throw new com.google.gson.l(this.f49999a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ConstructorConstructor.java */
    class t<T> implements p379y9.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Constructor f50000a;

        t(Constructor constructor) {
            this.f50000a = constructor;
        }

        @Override // p379y9.j
        public T a() {
            try {
                return (T) this.f50000a.newInstance(new Object[0]);
            } catch (IllegalAccessException e10) {
                throw A9.a.e(e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Failed to invoke constructor '" + A9.a.c(this.f50000a) + "' with no args", e11);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException("Failed to invoke constructor '" + A9.a.c(this.f50000a) + "' with no args", e12.getCause());
            }
        }
    }

    public c(Map<Type, com.google.gson.g<?>> map, boolean z10, List<u> list) {
        this.f49979a = map;
        this.f49980b = z10;
        this.f49981c = list;
    }

    static String a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee " + p379y9.o.a("r8-abstract-class");
    }

    private static <T> p379y9.j<T> c(Class<? super T> cls, u.a aVar) {
        String strP;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            u.a aVar2 = u.a.ALLOW;
            if (aVar == aVar2 || (p379y9.m.a(declaredConstructor, null) && (aVar != u.a.BLOCK_ALL || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return (aVar != aVar2 || (strP = A9.a.p(declaredConstructor)) == null) ? new t(declaredConstructor) : new s(strP);
            }
            return new r("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private static <T> p379y9.j<T> d(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new a();
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new b();
            }
            return Queue.class.isAssignableFrom(cls) ? new C0594c() : new d();
        }
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
            return new e();
        }
        if (ConcurrentMap.class.isAssignableFrom(cls)) {
            return new f();
        }
        if (SortedMap.class.isAssignableFrom(cls)) {
            return new g();
        }
        return (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(com.google.gson.reflect.a.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) ? new i() : new h();
    }

    private static <T> p379y9.j<T> e(Type type, Class<? super T> cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new p(type);
        }
        if (cls == EnumMap.class) {
            return new q(type);
        }
        return null;
    }

    private <T> p379y9.j<T> f(Class<? super T> cls) {
        if (this.f49980b) {
            return new j(cls);
        }
        String str = "Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.";
        if (cls.getDeclaredConstructors().length == 0) {
            str = str + " Or adjust your R8 configuration to keep the no-args constructor of the class.";
        }
        return new l(str);
    }

    public <T> p379y9.j<T> b(com.google.gson.reflect.a<T> aVar) {
        Type type = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        com.google.gson.g<?> gVar = this.f49979a.get(type);
        if (gVar != null) {
            return new k(gVar, type);
        }
        com.google.gson.g<?> gVar2 = this.f49979a.get(rawType);
        if (gVar2 != null) {
            return new m(gVar2, type);
        }
        p379y9.j<T> jVarE = e(type, rawType);
        if (jVarE != null) {
            return jVarE;
        }
        u.a aVarB = p379y9.m.b(this.f49981c, rawType);
        p379y9.j<T> jVarC = c(rawType, aVarB);
        if (jVarC != null) {
            return jVarC;
        }
        p379y9.j<T> jVarD = d(type, rawType);
        if (jVarD != null) {
            return jVarD;
        }
        String strA = a(rawType);
        if (strA != null) {
            return new n(strA);
        }
        if (aVarB == u.a.ALLOW) {
            return f(rawType);
        }
        return new o("Unable to create instance of " + rawType + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }

    public String toString() {
        return this.f49979a.toString();
    }
}
