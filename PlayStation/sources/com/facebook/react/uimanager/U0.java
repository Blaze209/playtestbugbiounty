package com.facebook.react.uimanager;

import android.view.View;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: ViewManagerPropertyUpdater.java */
/* JADX INFO: loaded from: classes2.dex */
public class U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Class<?>, e<?, ?>> f25255a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Class<?>, d<?>> f25256b = new HashMap();

    /* JADX INFO: compiled from: ViewManagerPropertyUpdater.java */
    private static class a<T extends InterfaceC1975r0> implements d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, a1.m> f25257a;

        @Override // com.facebook.react.uimanager.U0.c
        public void a(Map<String, String> map) {
            for (a1.m mVar : this.f25257a.values()) {
                map.put(mVar.a(), mVar.b());
            }
        }

        @Override // com.facebook.react.uimanager.U0.d
        public void c(InterfaceC1975r0 interfaceC1975r0, String str, Object obj) {
            a1.m mVar = this.f25257a.get(str);
            if (mVar != null) {
                mVar.d(interfaceC1975r0, obj);
            }
        }

        private a(Class<? extends InterfaceC1975r0> cls) {
            this.f25257a = a1.h(cls);
        }
    }

    /* JADX INFO: compiled from: ViewManagerPropertyUpdater.java */
    private static class b<T extends ViewManager, V extends View> implements e<T, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, a1.m> f25258a;

        @Override // com.facebook.react.uimanager.U0.c
        public void a(Map<String, String> map) {
            for (a1.m mVar : this.f25258a.values()) {
                map.put(mVar.a(), mVar.b());
            }
        }

        @Override // com.facebook.react.uimanager.U0.e
        public void b(T t10, V v10, String str, Object obj) {
            a1.m mVar = this.f25258a.get(str);
            if (mVar != null) {
                mVar.e(t10, v10, obj);
            }
        }

        private b(Class<? extends ViewManager> cls) {
            this.f25258a = a1.i(cls);
        }
    }

    /* JADX INFO: compiled from: ViewManagerPropertyUpdater.java */
    public interface c {
        void a(Map<String, String> map);
    }

    /* JADX INFO: compiled from: ViewManagerPropertyUpdater.java */
    public interface d<T extends InterfaceC1975r0> extends c {
        void c(T t10, String str, Object obj);
    }

    /* JADX INFO: compiled from: ViewManagerPropertyUpdater.java */
    public interface e<T extends ViewManager, V extends View> extends c {
        void b(T t10, V v10, String str, Object obj);
    }

    public static void a() {
        a1.b();
        f25255a.clear();
        f25256b.clear();
    }

    private static <T> T b(Class<?> cls) {
        String name = cls.getName();
        try {
            return (T) Class.forName(name + "$$PropsSetter").newInstance();
        } catch (ClassNotFoundException unused) {
            M4.a.J("ViewManagerPropertyUpdater", "Could not find generated setter for " + cls);
            return null;
        } catch (IllegalAccessException e10) {
            e = e10;
            throw new RuntimeException("Unable to instantiate methods getter for " + name, e);
        } catch (InstantiationException e11) {
            e = e11;
            throw new RuntimeException("Unable to instantiate methods getter for " + name, e);
        }
    }

    private static <T extends ViewManager, V extends View> e<T, V> c(Class<? extends ViewManager> cls) {
        Map<Class<?>, e<?, ?>> map = f25255a;
        e<T, V> bVar = (e) map.get(cls);
        if (bVar == null) {
            bVar = (e) b(cls);
            if (bVar == null) {
                bVar = new b<>(cls);
            }
            map.put(cls, (e<?, ?>) bVar);
        }
        return bVar;
    }

    private static <T extends InterfaceC1975r0> d<T> d(Class<? extends InterfaceC1975r0> cls) {
        Map<Class<?>, d<?>> map = f25256b;
        d<T> aVar = (d) map.get(cls);
        if (aVar == null) {
            aVar = (d) b(cls);
            if (aVar == null) {
                aVar = new a<>(cls);
            }
            map.put(cls, (d<?>) aVar);
        }
        return aVar;
    }

    public static Map<String, String> e(Class<? extends ViewManager> cls, Class<? extends InterfaceC1975r0> cls2) {
        HashMap map = new HashMap();
        c(cls).a(map);
        d(cls2).a(map);
        return map;
    }

    public static <T extends InterfaceC1975r0> void f(T t10, C1979t0 c1979t0) {
        d dVarD = d(t10.getClass());
        Iterator<Map.Entry<String, Object>> entryIterator = c1979t0.f25571a.getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            dVarD.c(t10, next.getKey(), next.getValue());
        }
    }

    public static <T extends ViewManager, V extends View> void g(T t10, V v10, C1979t0 c1979t0) {
        e eVarC = c(t10.getClass());
        Iterator<Map.Entry<String, Object>> entryIterator = c1979t0.f25571a.getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            eVarC.b(t10, v10, next.getKey(), next.getValue());
        }
    }

    public static <T extends T0<V>, V extends View> void h(T t10, V v10, C1979t0 c1979t0) {
        Iterator<Map.Entry<String, Object>> entryIterator = c1979t0.f25571a.getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            t10.b(v10, next.getKey(), next.getValue());
        }
    }
}
