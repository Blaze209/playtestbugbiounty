package androidx.p018lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassesInfoCache.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
final class C1432b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static C1432b f17185c = new C1432b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, a> f17186a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, Boolean> f17187b = new HashMap();

    /* JADX INFO: renamed from: androidx.lifecycle.b$a */
    /* JADX INFO: compiled from: ClassesInfoCache.java */
    @Deprecated
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<AbstractC1440j.a, List<C0226b>> f17188a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map<C0226b, AbstractC1440j.a> f17189b;

        a(Map<C0226b, AbstractC1440j.a> map) {
            this.f17189b = map;
            for (Map.Entry<C0226b, AbstractC1440j.a> entry : map.entrySet()) {
                AbstractC1440j.a value = entry.getValue();
                List<C0226b> arrayList = this.f17188a.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f17188a.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        private static void b(List<C0226b> list, InterfaceC1444n interfaceC1444n, AbstractC1440j.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).a(interfaceC1444n, aVar, obj);
                }
            }
        }

        void a(InterfaceC1444n interfaceC1444n, AbstractC1440j.a aVar, Object obj) {
            b(this.f17188a.get(aVar), interfaceC1444n, aVar, obj);
            b(this.f17188a.get(AbstractC1440j.a.ON_ANY), interfaceC1444n, aVar, obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClassesInfoCache.java */
    @Deprecated
    static final class C0226b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f17190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Method f17191b;

        C0226b(int i10, Method method) {
            this.f17190a = i10;
            this.f17191b = method;
            method.setAccessible(true);
        }

        void a(InterfaceC1444n interfaceC1444n, AbstractC1440j.a aVar, Object obj) {
            try {
                int i10 = this.f17190a;
                if (i10 == 0) {
                    this.f17191b.invoke(obj, new Object[0]);
                } else if (i10 == 1) {
                    this.f17191b.invoke(obj, interfaceC1444n);
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    this.f17191b.invoke(obj, interfaceC1444n, aVar);
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to call observer method", e11.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0226b)) {
                return false;
            }
            C0226b c0226b = (C0226b) obj;
            return this.f17190a == c0226b.f17190a && this.f17191b.getName().equals(c0226b.f17191b.getName());
        }

        public int hashCode() {
            return (this.f17190a * 31) + this.f17191b.getName().hashCode();
        }
    }

    C1432b() {
    }

    private a a(Class<?> cls, Method[] methodArr) {
        int i10;
        a aVarC;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarC = c(superclass)) != null) {
            map.putAll(aVarC.f17189b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0226b, AbstractC1440j.a> entry : c(cls2).f17189b.entrySet()) {
                e(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            y yVar = (y) method.getAnnotation(y.class);
            if (yVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else {
                    if (!InterfaceC1444n.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i10 = 1;
                }
                AbstractC1440j.a aVarValue = yVar.value();
                if (parameterTypes.length > 1) {
                    if (!AbstractC1440j.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != AbstractC1440j.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i10 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(map, new C0226b(i10, method), aVarValue, cls);
                z10 = true;
            }
        }
        a aVar = new a(map);
        this.f17186a.put(cls, aVar);
        this.f17187b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }

    private Method[] b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }

    private void e(Map<C0226b, AbstractC1440j.a> map, C0226b c0226b, AbstractC1440j.a aVar, Class<?> cls) {
        AbstractC1440j.a aVar2 = map.get(c0226b);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(c0226b, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0226b.f17191b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    a c(Class<?> cls) {
        a aVar = this.f17186a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    boolean d(Class<?> cls) {
        Boolean bool = this.f17187b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrB = b(cls);
        for (Method method : methodArrB) {
            if (((y) method.getAnnotation(y.class)) != null) {
                a(cls, methodArrB);
                return true;
            }
        }
        this.f17187b.put(cls, Boolean.FALSE);
        return false;
    }
}
