package com.google.gson.internal.bind;

import com.google.gson.o;
import com.google.gson.s;
import com.google.gson.u;
import com.google.gson.y;
import com.google.gson.z;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ReflectiveTypeAdapterFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements z {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p379y9.c f28968q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.gson.d f28969u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p379y9.d f28970v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.google.gson.internal.bind.d f28971w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final List<u> f28972x;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ReflectiveTypeAdapterFactory.java */
    class a<T> extends y<T> {
        a() {
        }

        @Override // com.google.gson.y
        public T b(B9.a aVar) throws IOException {
            aVar.T1();
            return null;
        }

        @Override // com.google.gson.y
        public void d(B9.c cVar, T t10) throws IOException {
            cVar.v0();
        }

        public String toString() {
            return "AnonymousOrNonStaticLocalClassAdapter";
        }
    }

    /* JADX INFO: compiled from: ReflectiveTypeAdapterFactory.java */
    class b extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f28974d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Method f28975e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ y f28976f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ y f28977g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f28978h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f28979i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Field field, boolean z10, Method method, y yVar, y yVar2, boolean z11, boolean z12) {
            super(str, field);
            this.f28974d = z10;
            this.f28975e = method;
            this.f28976f = yVar;
            this.f28977g = yVar2;
            this.f28978h = z11;
            this.f28979i = z12;
        }

        @Override // com.google.gson.internal.bind.j.d
        void a(B9.a aVar, int i10, Object[] objArr) {
            Object objB = this.f28977g.b(aVar);
            if (objB != null || !this.f28978h) {
                objArr[i10] = objB;
                return;
            }
            throw new o("null is not allowed as value for record component '" + this.f28984c + "' of primitive type; at path " + aVar.m());
        }

        @Override // com.google.gson.internal.bind.j.d
        void b(B9.a aVar, Object obj) throws IllegalAccessException {
            Object objB = this.f28977g.b(aVar);
            if (objB == null && this.f28978h) {
                return;
            }
            if (this.f28974d) {
                j.c(obj, this.f28983b);
            } else if (this.f28979i) {
                throw new com.google.gson.l("Cannot set value of 'static final' " + A9.a.g(this.f28983b, false));
            }
            this.f28983b.set(obj, objB);
        }

        @Override // com.google.gson.internal.bind.j.d
        void c(B9.c cVar, Object obj) throws IllegalAccessException {
            Object objInvoke;
            if (this.f28974d) {
                Method method = this.f28975e;
                if (method == null) {
                    j.c(obj, this.f28983b);
                } else {
                    j.c(obj, method);
                }
            }
            Method method2 = this.f28975e;
            if (method2 != null) {
                try {
                    objInvoke = method2.invoke(obj, new Object[0]);
                } catch (InvocationTargetException e10) {
                    throw new com.google.gson.l("Accessor " + A9.a.g(this.f28975e, false) + " threw exception", e10.getCause());
                }
            } else {
                objInvoke = this.f28983b.get(obj);
            }
            if (objInvoke == obj) {
                return;
            }
            cVar.j0(this.f28982a);
            this.f28976f.d(cVar, objInvoke);
        }
    }

    /* JADX INFO: compiled from: ReflectiveTypeAdapterFactory.java */
    public static abstract class c<T, A> extends y<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f28981a;

        c(f fVar) {
            this.f28981a = fVar;
        }

        @Override // com.google.gson.y
        public T b(B9.a aVar) throws IOException {
            if (aVar.J1() == B9.b.NULL) {
                aVar.n1();
                return null;
            }
            A aE = e();
            Map<String, d> map = this.f28981a.f28987a;
            try {
                aVar.p();
                while (aVar.j0()) {
                    d dVar = map.get(aVar.b1());
                    if (dVar == null) {
                        aVar.T1();
                    } else {
                        g(aE, aVar, dVar);
                    }
                }
                aVar.S();
                return f(aE);
            } catch (IllegalAccessException e10) {
                throw A9.a.e(e10);
            } catch (IllegalStateException e11) {
                throw new s(e11);
            }
        }

        @Override // com.google.gson.y
        public void d(B9.c cVar, T t10) throws IOException {
            if (t10 == null) {
                cVar.v0();
                return;
            }
            cVar.t();
            try {
                Iterator<d> it = this.f28981a.f28988b.iterator();
                while (it.hasNext()) {
                    it.next().c(cVar, t10);
                }
                cVar.I();
            } catch (IllegalAccessException e10) {
                throw A9.a.e(e10);
            }
        }

        abstract A e();

        abstract T f(A a10);

        abstract void g(A a10, B9.a aVar, d dVar);
    }

    /* JADX INFO: compiled from: ReflectiveTypeAdapterFactory.java */
    static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f28982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Field f28983b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f28984c;

        protected d(String str, Field field) {
            this.f28982a = str;
            this.f28983b = field;
            this.f28984c = field.getName();
        }

        abstract void a(B9.a aVar, int i10, Object[] objArr);

        abstract void b(B9.a aVar, Object obj);

        abstract void c(B9.c cVar, Object obj);
    }

    /* JADX INFO: compiled from: ReflectiveTypeAdapterFactory.java */
    private static class f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f f28986c = new f(Collections.emptyMap(), Collections.emptyList());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<String, d> f28987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<d> f28988b;

        public f(Map<String, d> map, List<d> list) {
            this.f28987a = map;
            this.f28988b = list;
        }
    }

    /* JADX INFO: compiled from: ReflectiveTypeAdapterFactory.java */
    private static final class g<T> extends c<T, Object[]> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final Map<Class<?>, Object> f28989e = j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Constructor<T> f28990b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object[] f28991c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map<String, Integer> f28992d;

        g(Class<T> cls, f fVar, boolean z10) {
            super(fVar);
            this.f28992d = new HashMap();
            Constructor<T> constructorI = A9.a.i(cls);
            this.f28990b = constructorI;
            if (z10) {
                j.c(null, constructorI);
            } else {
                A9.a.o(constructorI);
            }
            String[] strArrK = A9.a.k(cls);
            for (int i10 = 0; i10 < strArrK.length; i10++) {
                this.f28992d.put(strArrK[i10], Integer.valueOf(i10));
            }
            Class<?>[] parameterTypes = this.f28990b.getParameterTypes();
            this.f28991c = new Object[parameterTypes.length];
            for (int i11 = 0; i11 < parameterTypes.length; i11++) {
                this.f28991c[i11] = f28989e.get(parameterTypes[i11]);
            }
        }

        private static Map<Class<?>, Object> j() {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            return map;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.j.c
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Object[] e() {
            return (Object[]) this.f28991c.clone();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.j.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public T f(Object[] objArr) {
            try {
                return this.f28990b.newInstance(objArr);
            } catch (IllegalAccessException e10) {
                throw A9.a.e(e10);
            } catch (IllegalArgumentException e11) {
                e = e11;
                throw new RuntimeException("Failed to invoke constructor '" + A9.a.c(this.f28990b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e12) {
                e = e12;
                throw new RuntimeException("Failed to invoke constructor '" + A9.a.c(this.f28990b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Failed to invoke constructor '" + A9.a.c(this.f28990b) + "' with args " + Arrays.toString(objArr), e13.getCause());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.j.c
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void g(Object[] objArr, B9.a aVar, d dVar) {
            Integer num = this.f28992d.get(dVar.f28984c);
            if (num != null) {
                dVar.a(aVar, num.intValue(), objArr);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + A9.a.c(this.f28990b) + "' for field with name '" + dVar.f28984c + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
    }

    public j(p379y9.c cVar, com.google.gson.d dVar, p379y9.d dVar2, com.google.gson.internal.bind.d dVar3, List<u> list) {
        this.f28968q = cVar;
        this.f28969u = dVar;
        this.f28970v = dVar2;
        this.f28971w = dVar3;
        this.f28972x = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <M extends AccessibleObject & Member> void c(Object obj, M m10) {
        if (Modifier.isStatic(m10.getModifiers())) {
            obj = null;
        }
        if (p379y9.m.a(m10, obj)) {
            return;
        }
        throw new com.google.gson.l(A9.a.g(m10, true) + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    private d d(com.google.gson.f fVar, Field field, Method method, String str, com.google.gson.reflect.a<?> aVar, boolean z10, boolean z11) {
        y<?> mVar;
        boolean zA = p379y9.l.a(aVar.getRawType());
        int modifiers = field.getModifiers();
        boolean z12 = Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers);
        p364x9.b bVar = (p364x9.b) field.getAnnotation(p364x9.b.class);
        y<?> yVarD = bVar != null ? this.f28971w.d(this.f28968q, fVar, aVar, bVar, false) : null;
        boolean z13 = yVarD != null;
        if (yVarD == null) {
            yVarD = fVar.l(aVar);
        }
        y<?> yVar = yVarD;
        if (z10) {
            mVar = z13 ? yVar : new m<>(fVar, yVar, aVar.getType());
        } else {
            mVar = yVar;
        }
        return new b(str, field, z11, method, mVar, yVar, zA, z12);
    }

    private static IllegalArgumentException e(Class<?> cls, String str, Field field, Field field2) {
        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + str + "'; conflict is caused by fields " + A9.a.f(field) + " and " + A9.a.f(field2) + "\nSee " + p379y9.o.a("duplicate-fields"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.google.gson.internal.bind.j] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    private f f(com.google.gson.f fVar, com.google.gson.reflect.a<?> aVar, Class<?> cls, boolean z10, boolean z11) {
        ?? r18;
        Method method;
        int i10;
        int i11;
        ?? r22;
        d dVar;
        if (cls.isInterface()) {
            return f.f28986c;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        com.google.gson.reflect.a<?> aVar2 = aVar;
        boolean z12 = z10;
        Class<?> rawType = cls;
        while (rawType != Object.class) {
            Field[] declaredFields = rawType.getDeclaredFields();
            boolean z13 = true;
            ?? r10 = 0;
            if (rawType != cls && declaredFields.length > 0) {
                u.a aVarB = p379y9.m.b(this.f28972x, rawType);
                if (aVarB == u.a.BLOCK_ALL) {
                    throw new com.google.gson.l("ReflectionAccessFilter does not permit using reflection for " + rawType + " (supertype of " + cls + "). Register a TypeAdapter for this type or adjust the access filter.");
                }
                z12 = aVarB == u.a.BLOCK_INACCESSIBLE;
            }
            boolean z14 = z12;
            int length = declaredFields.length;
            int i12 = 0;
            while (i12 < length) {
                Field field = declaredFields[i12];
                boolean zH = h(field, z13);
                boolean zH2 = h(field, r10);
                if (zH || zH2) {
                    Method methodH = null;
                    if (!z11) {
                        r18 = zH2;
                        method = methodH;
                    } else if (Modifier.isStatic(field.getModifiers())) {
                        method = null;
                        r18 = r10;
                    } else {
                        methodH = A9.a.h(rawType, field);
                        if (!z14) {
                            A9.a.o(methodH);
                        }
                        if (methodH.getAnnotation(p364x9.c.class) != null && field.getAnnotation(p364x9.c.class) == null) {
                            throw new com.google.gson.l("@SerializedName on " + A9.a.g(methodH, r10) + " is not supported");
                        }
                        r18 = zH2;
                        method = methodH;
                    }
                    if (!z14 && method == null) {
                        A9.a.o(field);
                    }
                    Type typeP = p379y9.b.p(aVar2.getType(), rawType, field.getGenericType());
                    List<String> listG = g(field);
                    String str = listG.get(r10);
                    i10 = i12;
                    i11 = length;
                    r22 = r10;
                    d dVarD = d(fVar, field, method, str, com.google.gson.reflect.a.get(typeP), zH, z14);
                    if (r18 != 0) {
                        for (String str2 : listG) {
                            d dVar2 = (d) linkedHashMap.put(str2, dVarD);
                            if (dVar2 != null) {
                                throw e(cls, str2, dVar2.f28983b, field);
                            }
                        }
                    }
                    if (zH && (dVar = (d) linkedHashMap2.put(str, dVarD)) != null) {
                        throw e(cls, str, dVar.f28983b, field);
                    }
                } else {
                    i10 = i12;
                    i11 = length;
                    r22 = r10;
                }
                i12 = i10 + 1;
                length = i11;
                r10 = r22;
                z13 = true;
            }
            aVar2 = com.google.gson.reflect.a.get(p379y9.b.p(aVar2.getType(), rawType, rawType.getGenericSuperclass()));
            rawType = aVar2.getRawType();
            z12 = z14;
        }
        return new f(linkedHashMap, new ArrayList(linkedHashMap2.values()));
    }

    private List<String> g(Field field) {
        p364x9.c cVar = (p364x9.c) field.getAnnotation(p364x9.c.class);
        if (cVar == null) {
            return Collections.singletonList(this.f28969u.b(field));
        }
        String strValue = cVar.value();
        String[] strArrAlternate = cVar.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        Collections.addAll(arrayList, strArrAlternate);
        return arrayList;
    }

    private boolean h(Field field, boolean z10) {
        return !this.f28970v.f(field, z10);
    }

    @Override // com.google.gson.z
    public <T> y<T> a(com.google.gson.f fVar, com.google.gson.reflect.a<T> aVar) {
        Class<? super T> rawType = aVar.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        if (A9.a.l(rawType)) {
            return new a();
        }
        u.a aVarB = p379y9.m.b(this.f28972x, rawType);
        if (aVarB != u.a.BLOCK_ALL) {
            boolean z10 = aVarB == u.a.BLOCK_INACCESSIBLE;
            return A9.a.m(rawType) ? new g(rawType, f(fVar, aVar, rawType, z10, true), z10) : new e(this.f28968q.b(aVar), f(fVar, aVar, rawType, z10, false));
        }
        throw new com.google.gson.l("ReflectionAccessFilter does not permit using reflection for " + rawType + ". Register a TypeAdapter for this type or adjust the access filter.");
    }

    /* JADX INFO: compiled from: ReflectiveTypeAdapterFactory.java */
    private static final class e<T> extends c<T, T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p379y9.j<T> f28985b;

        e(p379y9.j<T> jVar, f fVar) {
            super(fVar);
            this.f28985b = jVar;
        }

        @Override // com.google.gson.internal.bind.j.c
        T e() {
            return this.f28985b.a();
        }

        @Override // com.google.gson.internal.bind.j.c
        void g(T t10, B9.a aVar, d dVar) {
            dVar.b(aVar, t10);
        }

        @Override // com.google.gson.internal.bind.j.c
        T f(T t10) {
            return t10;
        }
    }
}
