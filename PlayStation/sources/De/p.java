package De;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: SubscriberMethodFinder.java */
/* JADX INFO: loaded from: classes3.dex */
class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<Class<?>, List<o>> f1741d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a[] f1742e = new a[4];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Fe.b> f1743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f1744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1745c;

    /* JADX INFO: compiled from: SubscriberMethodFinder.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<o> f1746a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map<Class, Object> f1747b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Map<String, Class> f1748c = new HashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final StringBuilder f1749d = new StringBuilder(128);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Class<?> f1750e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Class<?> f1751f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f1752g;

        a() {
        }

        private boolean b(Method method, Class<?> cls) {
            this.f1749d.setLength(0);
            this.f1749d.append(method.getName());
            StringBuilder sb2 = this.f1749d;
            sb2.append('>');
            sb2.append(cls.getName());
            String string = this.f1749d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class clsPut = this.f1748c.put(string, declaringClass);
            if (clsPut == null || clsPut.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f1748c.put(string, clsPut);
            return false;
        }

        boolean a(Method method, Class<?> cls) {
            Object objPut = this.f1747b.put(cls, method);
            if (objPut == null) {
                return true;
            }
            if (objPut instanceof Method) {
                if (!b((Method) objPut, cls)) {
                    throw new IllegalStateException();
                }
                this.f1747b.put(cls, this);
            }
            return b(method, cls);
        }

        void c(Class<?> cls) {
            this.f1751f = cls;
            this.f1750e = cls;
            this.f1752g = false;
        }

        void d() {
            if (this.f1752g) {
                this.f1751f = null;
                return;
            }
            Class<? super Object> superclass = this.f1751f.getSuperclass();
            this.f1751f = superclass;
            String name = superclass.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                this.f1751f = null;
            }
        }

        void e() {
            this.f1746a.clear();
            this.f1747b.clear();
            this.f1748c.clear();
            this.f1749d.setLength(0);
            this.f1750e = null;
            this.f1751f = null;
            this.f1752g = false;
        }
    }

    p(List<Fe.b> list, boolean z10, boolean z11) {
        this.f1743a = list;
        this.f1744b = z10;
        this.f1745c = z11;
    }

    private List<o> b(Class<?> cls) {
        a aVarG = g();
        aVarG.c(cls);
        while (aVarG.f1751f != null) {
            f(aVarG);
            d(aVarG);
            aVarG.d();
        }
        return e(aVarG);
    }

    private List<o> c(Class<?> cls) {
        a aVarG = g();
        aVarG.c(cls);
        while (aVarG.f1751f != null) {
            d(aVarG);
            aVarG.d();
        }
        return e(aVarG);
    }

    private void d(a aVar) {
        Method[] methods;
        try {
            try {
                methods = aVar.f1751f.getDeclaredMethods();
            } catch (Throwable unused) {
                methods = aVar.f1751f.getMethods();
                aVar.f1752g = true;
            }
            for (Method method : methods) {
                int modifiers = method.getModifiers();
                if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length == 1) {
                        m mVar = (m) method.getAnnotation(m.class);
                        if (mVar != null) {
                            Class<?> cls = parameterTypes[0];
                            if (aVar.a(method, cls)) {
                                aVar.f1746a.add(new o(method, cls, mVar.threadMode(), mVar.priority(), mVar.sticky()));
                            }
                        }
                    } else if (this.f1744b && method.isAnnotationPresent(m.class)) {
                        throw new e("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                    }
                } else if (this.f1744b && method.isAnnotationPresent(m.class)) {
                    throw new e((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
                }
            }
        } catch (LinkageError e10) {
            String str = "Could not inspect methods of " + aVar.f1751f.getName();
            throw new e(this.f1745c ? str + ". Please consider using EventBus annotation processor to avoid reflection." : str + ". Please make this class visible to EventBus annotation processor to avoid reflection.", e10);
        }
    }

    private List<o> e(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f1746a);
        aVar.e();
        synchronized (f1742e) {
            for (int i10 = 0; i10 < 4; i10++) {
                try {
                    a[] aVarArr = f1742e;
                    if (aVarArr[i10] == null) {
                        aVarArr[i10] = aVar;
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return arrayList;
    }

    private Fe.a f(a aVar) {
        aVar.getClass();
        List<Fe.b> list = this.f1743a;
        if (list == null) {
            return null;
        }
        Iterator<Fe.b> it = list.iterator();
        while (it.hasNext()) {
            it.next().a(aVar.f1751f);
        }
        return null;
    }

    private a g() {
        synchronized (f1742e) {
            for (int i10 = 0; i10 < 4; i10++) {
                try {
                    a[] aVarArr = f1742e;
                    a aVar = aVarArr[i10];
                    if (aVar != null) {
                        aVarArr[i10] = null;
                        return aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new a();
        }
    }

    List<o> a(Class<?> cls) {
        Map<Class<?>, List<o>> map = f1741d;
        List<o> list = map.get(cls);
        if (list != null) {
            return list;
        }
        List<o> listC = this.f1745c ? c(cls) : b(cls);
        if (!listC.isEmpty()) {
            map.put(cls, listC);
            return listC;
        }
        throw new e("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }
}
