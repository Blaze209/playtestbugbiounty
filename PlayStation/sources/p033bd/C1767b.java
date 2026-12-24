package p033bd;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: bd.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: classes3.dex */
final class C1767b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1767b f22324a = new C1767b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f22325b;

    /* JADX INFO: renamed from: bd.b$a */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f22326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f22327b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Method f22328c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Method f22329d;

        public a(Method method, Method method2, Method method3, Method method4) {
            this.f22326a = method;
            this.f22327b = method2;
            this.f22328c = method3;
            this.f22329d = method4;
        }

        public final Method a() {
            return this.f22327b;
        }

        public final Method b() {
            return this.f22329d;
        }

        public final Method c() {
            return this.f22328c;
        }

        public final Method d() {
            return this.f22326a;
        }
    }

    private C1767b() {
    }

    private final a a() {
        try {
            return new a(Class.class.getMethod("isSealed", new Class[0]), Class.class.getMethod("getPermittedSubclasses", new Class[0]), Class.class.getMethod("isRecord", new Class[0]), Class.class.getMethod("getRecordComponents", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return new a(null, null, null, null);
        }
    }

    private final a b() {
        a aVar = f22325b;
        if (aVar != null) {
            return aVar;
        }
        a aVarA = a();
        f22325b = aVarA;
        return aVarA;
    }

    public final Class<?>[] c(Class<?> clazz) throws IllegalAccessException, InvocationTargetException {
        l.g(clazz, "clazz");
        Method methodA = b().a();
        if (methodA == null) {
            return null;
        }
        Object objInvoke = methodA.invoke(clazz, new Object[0]);
        l.e(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
        return (Class[]) objInvoke;
    }

    public final Object[] d(Class<?> clazz) {
        l.g(clazz, "clazz");
        Method methodB = b().b();
        if (methodB == null) {
            return null;
        }
        return (Object[]) methodB.invoke(clazz, new Object[0]);
    }

    public final Boolean e(Class<?> clazz) throws IllegalAccessException, InvocationTargetException {
        l.g(clazz, "clazz");
        Method methodC = b().c();
        if (methodC == null) {
            return null;
        }
        Object objInvoke = methodC.invoke(clazz, new Object[0]);
        l.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }

    public final Boolean f(Class<?> clazz) throws IllegalAccessException, InvocationTargetException {
        l.g(clazz, "clazz");
        Method methodD = b().d();
        if (methodD == null) {
            return null;
        }
        Object objInvoke = methodD.invoke(clazz, new Object[0]);
        l.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }
}
