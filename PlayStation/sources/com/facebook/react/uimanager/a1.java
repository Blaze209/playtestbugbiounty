package com.facebook.react.uimanager;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ViewManagersPropertyCache.java */
/* JADX INFO: loaded from: classes2.dex */
class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Class, Map<String, m>> f25302a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, m> f25303b = new HashMap();

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    class a extends ThreadLocal<Object[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f25304a;

        a(int i10) {
            this.f25304a = i10;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object[] initialValue() {
            return new Object[this.f25304a];
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class b extends m {
        public b(F6.a aVar, Method method) {
            super(aVar, "Array", method);
        }

        @Override // com.facebook.react.uimanager.a1.m
        protected Object c(Object obj, Context context) {
            return (ReadableArray) obj;
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class c extends m {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f25305i;

        public c(F6.a aVar, Method method, boolean z10) {
            super(aVar, "boolean", method);
            this.f25305i = z10;
        }

        @Override // com.facebook.react.uimanager.a1.m
        protected Object c(Object obj, Context context) {
            return obj == null ? this.f25305i : ((Boolean) obj).booleanValue() ? Boolean.TRUE : Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class d extends m {
        public d(F6.a aVar, Method method) {
            super(aVar, "boolean", method);
        }

        @Override // com.facebook.react.uimanager.a1.m
        protected Object c(Object obj, Context context) {
            if (obj != null) {
                return ((Boolean) obj).booleanValue() ? Boolean.TRUE : Boolean.FALSE;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class e extends m {
        public e(F6.a aVar, Method method) {
            super(aVar, "mixed", method);
        }

        @Override // com.facebook.react.uimanager.a1.m
        protected Object c(Object obj, Context context) {
            if (obj != null) {
                return ColorPropConverter.getColor(obj, context);
            }
            return null;
        }

        public e(F6.b bVar, Method method, int i10) {
            super(bVar, "mixed", method, i10);
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class f extends m {
        public f(F6.a aVar, Method method) {
            super(aVar, "number", method);
        }

        @Override // com.facebook.react.uimanager.a1.m
        protected Object c(Object obj, Context context) {
            if (obj != null) {
                return obj instanceof Double ? Integer.valueOf(((Double) obj).intValue()) : (Integer) obj;
            }
            return null;
        }

        public f(F6.b bVar, Method method, int i10) {
            super(bVar, "number", method, i10);
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class i extends m {
        public i(F6.a aVar, Method method) {
            super(aVar, "mixed", method);
        }

        @Override // com.facebook.react.uimanager.a1.m
        protected Object c(Object obj, Context context) {
            return obj instanceof Dynamic ? obj : new DynamicFromObject(obj);
        }

        public i(F6.b bVar, Method method, int i10) {
            super(bVar, "mixed", method, i10);
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class l extends m {
        public l(F6.a aVar, Method method) {
            super(aVar, "Map", method);
        }

        @Override // com.facebook.react.uimanager.a1.m
        protected Object c(Object obj, Context context) {
            return (ReadableMap) obj;
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class n extends m {
        public n(F6.a aVar, Method method) {
            super(aVar, "String", method);
        }

        @Override // com.facebook.react.uimanager.a1.m
        protected Object c(Object obj, Context context) {
            return (String) obj;
        }
    }

    public static void b() {
        f25302a.clear();
        f25303b.clear();
    }

    private static m c(F6.a aVar, Method method, Class<?> cls) {
        if (cls == Dynamic.class) {
            return new i(aVar, method);
        }
        if (cls == Boolean.TYPE) {
            return new c(aVar, method, aVar.defaultBoolean());
        }
        if (cls == Integer.TYPE) {
            return "Color".equals(aVar.customType()) ? new g(aVar, method, aVar.defaultInt()) : new k(aVar, method, aVar.defaultInt());
        }
        if (cls == Float.TYPE) {
            return new j(aVar, method, aVar.defaultFloat());
        }
        if (cls == Double.TYPE) {
            return new h(aVar, method, aVar.defaultDouble());
        }
        if (cls == String.class) {
            return new n(aVar, method);
        }
        if (cls == Boolean.class) {
            return new d(aVar, method);
        }
        if (cls == Integer.class) {
            return "Color".equals(aVar.customType()) ? new e(aVar, method) : new f(aVar, method);
        }
        if (cls == ReadableArray.class) {
            return new b(aVar, method);
        }
        if (cls == ReadableMap.class) {
            return new l(aVar, method);
        }
        throw new RuntimeException("Unrecognized type: " + cls + " for method: " + method.getDeclaringClass().getName() + "#" + method.getName());
    }

    private static void d(F6.b bVar, Method method, Class<?> cls, Map<String, m> map) {
        String[] strArrNames = bVar.names();
        int i10 = 0;
        if (cls == Dynamic.class) {
            while (i10 < strArrNames.length) {
                map.put(strArrNames[i10], new i(bVar, method, i10));
                i10++;
            }
            return;
        }
        if (cls == Integer.TYPE) {
            while (i10 < strArrNames.length) {
                if ("Color".equals(bVar.customType())) {
                    map.put(strArrNames[i10], new g(bVar, method, i10, bVar.defaultInt()));
                } else {
                    map.put(strArrNames[i10], new k(bVar, method, i10, bVar.defaultInt()));
                }
                i10++;
            }
            return;
        }
        if (cls == Float.TYPE) {
            while (i10 < strArrNames.length) {
                map.put(strArrNames[i10], new j(bVar, method, i10, bVar.defaultFloat()));
                i10++;
            }
            return;
        }
        if (cls == Double.TYPE) {
            while (i10 < strArrNames.length) {
                map.put(strArrNames[i10], new h(bVar, method, i10, bVar.defaultDouble()));
                i10++;
            }
            return;
        }
        if (cls == Integer.class) {
            while (i10 < strArrNames.length) {
                if ("Color".equals(bVar.customType())) {
                    map.put(strArrNames[i10], new e(bVar, method, i10));
                } else {
                    map.put(strArrNames[i10], new f(bVar, method, i10));
                }
                i10++;
            }
            return;
        }
        throw new RuntimeException("Unrecognized type: " + cls + " for method: " + method.getDeclaringClass().getName() + "#" + method.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ThreadLocal<Object[]> e(int i10) {
        if (i10 <= 0) {
            return null;
        }
        return new a(i10);
    }

    private static void f(Class<? extends InterfaceC1975r0> cls, Map<String, m> map) {
        for (Method method : cls.getDeclaredMethods()) {
            F6.a aVar = (F6.a) method.getAnnotation(F6.a.class);
            if (aVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 1) {
                    throw new RuntimeException("Wrong number of args for prop setter: " + cls.getName() + "#" + method.getName());
                }
                map.put(aVar.name(), c(aVar, method, parameterTypes[0]));
            }
            F6.b bVar = (F6.b) method.getAnnotation(F6.b.class);
            if (bVar != null) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                if (parameterTypes2.length != 2) {
                    throw new RuntimeException("Wrong number of args for group prop setter: " + cls.getName() + "#" + method.getName());
                }
                if (parameterTypes2[0] != Integer.TYPE) {
                    throw new RuntimeException("Second argument should be property index: " + cls.getName() + "#" + method.getName());
                }
                d(bVar, method, parameterTypes2[1], map);
            }
        }
    }

    private static void g(Class<? extends ViewManager> cls, Map<String, m> map) {
        for (Method method : cls.getDeclaredMethods()) {
            F6.a aVar = (F6.a) method.getAnnotation(F6.a.class);
            if (aVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 2) {
                    throw new RuntimeException("Wrong number of args for prop setter: " + cls.getName() + "#" + method.getName());
                }
                if (!View.class.isAssignableFrom(parameterTypes[0])) {
                    throw new RuntimeException("First param should be a view subclass to be updated: " + cls.getName() + "#" + method.getName());
                }
                map.put(aVar.name(), c(aVar, method, parameterTypes[1]));
            }
            F6.b bVar = (F6.b) method.getAnnotation(F6.b.class);
            if (bVar != null) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                if (parameterTypes2.length != 3) {
                    throw new RuntimeException("Wrong number of args for group prop setter: " + cls.getName() + "#" + method.getName());
                }
                if (!View.class.isAssignableFrom(parameterTypes2[0])) {
                    throw new RuntimeException("First param should be a view subclass to be updated: " + cls.getName() + "#" + method.getName());
                }
                if (parameterTypes2[1] != Integer.TYPE) {
                    throw new RuntimeException("Second argument should be property index: " + cls.getName() + "#" + method.getName());
                }
                d(bVar, method, parameterTypes2[2], map);
            }
        }
    }

    static Map<String, m> h(Class<? extends InterfaceC1975r0> cls) {
        if (cls == null) {
            return f25303b;
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            if (cls2 == InterfaceC1975r0.class) {
                return f25303b;
            }
        }
        Map<Class, Map<String, m>> map = f25302a;
        Map<String, m> map2 = map.get(cls);
        if (map2 != null) {
            return map2;
        }
        HashMap map3 = new HashMap(h(cls.getSuperclass()));
        f(cls, map3);
        map.put(cls, map3);
        return map3;
    }

    static Map<String, m> i(Class<? extends ViewManager> cls) {
        if (cls == ViewManager.class) {
            return f25303b;
        }
        Map<Class, Map<String, m>> map = f25302a;
        Map<String, m> map2 = map.get(cls);
        if (map2 != null) {
            return map2;
        }
        HashMap map3 = new HashMap(i(cls.getSuperclass()));
        g(cls, map3);
        map.put(cls, map3);
        return map3;
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class g extends m {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f25306i;

        public g(F6.a aVar, Method method, int i10) {
            super(aVar, "mixed", method);
            this.f25306i = i10;
        }

        @Override // com.facebook.react.uimanager.a1.m
        protected Object c(Object obj, Context context) {
            return obj == null ? Integer.valueOf(this.f25306i) : ColorPropConverter.getColor(obj, context);
        }

        public g(F6.b bVar, Method method, int i10, int i11) {
            super(bVar, "mixed", method, i10);
            this.f25306i = i11;
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class h extends m {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final double f25307i;

        public h(F6.a aVar, Method method, double d10) {
            super(aVar, "number", method);
            this.f25307i = d10;
        }

        @Override // com.facebook.react.uimanager.a1.m
        protected Object c(Object obj, Context context) {
            return Double.valueOf(obj == null ? this.f25307i : ((Double) obj).doubleValue());
        }

        public h(F6.b bVar, Method method, int i10, double d10) {
            super(bVar, "number", method, i10);
            this.f25307i = d10;
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class j extends m {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float f25308i;

        public j(F6.a aVar, Method method, float f10) {
            super(aVar, "number", method);
            this.f25308i = f10;
        }

        @Override // com.facebook.react.uimanager.a1.m
        protected Object c(Object obj, Context context) {
            return Float.valueOf(obj == null ? this.f25308i : ((Double) obj).floatValue());
        }

        public j(F6.b bVar, Method method, int i10, float f10) {
            super(bVar, "number", method, i10);
            this.f25308i = f10;
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class k extends m {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f25309i;

        public k(F6.a aVar, Method method, int i10) {
            super(aVar, "number", method);
            this.f25309i = i10;
        }

        @Override // com.facebook.react.uimanager.a1.m
        protected Object c(Object obj, Context context) {
            return Integer.valueOf(obj == null ? this.f25309i : ((Double) obj).intValue());
        }

        public k(F6.b bVar, Method method, int i10, int i11) {
            super(bVar, "number", method, i10);
            this.f25309i = i11;
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    static abstract class m {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ThreadLocal<Object[]> f25310e = a1.e(2);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final ThreadLocal<Object[]> f25311f = a1.e(3);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final ThreadLocal<Object[]> f25312g = a1.e(1);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final ThreadLocal<Object[]> f25313h = a1.e(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final String f25314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final String f25315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final Method f25316c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final Integer f25317d;

        public String a() {
            return this.f25314a;
        }

        public String b() {
            return this.f25315b;
        }

        protected abstract Object c(Object obj, Context context);

        public void d(InterfaceC1975r0 interfaceC1975r0, Object obj) {
            Object[] objArr;
            try {
                if (this.f25317d == null) {
                    objArr = f25312g.get();
                    objArr[0] = c(obj, interfaceC1975r0.getThemedContext());
                } else {
                    objArr = f25313h.get();
                    objArr[0] = this.f25317d;
                    objArr[1] = c(obj, interfaceC1975r0.getThemedContext());
                }
                this.f25316c.invoke(interfaceC1975r0, objArr);
                Arrays.fill(objArr, (Object) null);
            } catch (Throwable th) {
                M4.a.j(ViewManager.class, "Error while updating prop " + this.f25314a, th);
                throw new JSApplicationIllegalArgumentException("Error while updating property '" + this.f25314a + "' in shadow node of type: " + interfaceC1975r0.getViewClass(), th);
            }
        }

        public void e(ViewManager viewManager, View view, Object obj) {
            Object[] objArr;
            try {
                if (this.f25317d == null) {
                    objArr = f25310e.get();
                    objArr[0] = view;
                    objArr[1] = c(obj, view.getContext());
                } else {
                    objArr = f25311f.get();
                    objArr[0] = view;
                    objArr[1] = this.f25317d;
                    objArr[2] = c(obj, view.getContext());
                }
                this.f25316c.invoke(viewManager, objArr);
                Arrays.fill(objArr, (Object) null);
            } catch (Throwable th) {
                M4.a.j(ViewManager.class, "Error while updating prop " + this.f25314a, th);
                throw new JSApplicationIllegalArgumentException("Error while updating property '" + this.f25314a + "' of a view managed by: " + viewManager.getName(), th);
            }
        }

        private m(F6.a aVar, String str, Method method) {
            this.f25314a = aVar.name();
            this.f25315b = "__default_type__".equals(aVar.customType()) ? str : aVar.customType();
            this.f25316c = method;
            this.f25317d = null;
        }

        private m(F6.b bVar, String str, Method method, int i10) {
            this.f25314a = bVar.names()[i10];
            this.f25315b = "__default_type__".equals(bVar.customType()) ? str : bVar.customType();
            this.f25316c = method;
            this.f25317d = Integer.valueOf(i10);
        }
    }
}
