package p033bd;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: bd.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReflectJavaRecordComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
final class C1766a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1766a f22320a = new C1766a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C0276a f22321b;

    /* JADX INFO: renamed from: bd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ReflectJavaRecordComponent.kt */
    public static final class C0276a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f22322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f22323b;

        public C0276a(Method method, Method method2) {
            this.f22322a = method;
            this.f22323b = method2;
        }

        public final Method a() {
            return this.f22323b;
        }

        public final Method b() {
            return this.f22322a;
        }
    }

    private C1766a() {
    }

    private final C0276a a(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new C0276a(cls.getMethod("getType", new Class[0]), cls.getMethod("getAccessor", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return new C0276a(null, null);
        }
    }

    private final C0276a b(Object obj) {
        C0276a c0276a = f22321b;
        if (c0276a != null) {
            return c0276a;
        }
        C0276a c0276aA = a(obj);
        f22321b = c0276aA;
        return c0276aA;
    }

    public final Method c(Object recordComponent) throws IllegalAccessException, InvocationTargetException {
        l.g(recordComponent, "recordComponent");
        Method methodA = b(recordComponent).a();
        if (methodA == null) {
            return null;
        }
        Object objInvoke = methodA.invoke(recordComponent, new Object[0]);
        l.e(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
        return (Method) objInvoke;
    }

    public final Class<?> d(Object recordComponent) throws IllegalAccessException, InvocationTargetException {
        l.g(recordComponent, "recordComponent");
        Method methodB = b(recordComponent).b();
        if (methodB == null) {
            return null;
        }
        Object objInvoke = methodB.invoke(recordComponent, new Object[0]);
        l.e(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
        return (Class) objInvoke;
    }
}
