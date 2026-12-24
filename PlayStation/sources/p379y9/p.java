package p379y9;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: UnsafeAllocator.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f50049a = c();

    /* JADX INFO: compiled from: UnsafeAllocator.java */
    class a extends p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Method f50050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f50051c;

        a(Method method, Object obj) {
            this.f50050b = method;
            this.f50051c = obj;
        }

        @Override // p379y9.p
        public <T> T d(Class<T> cls) {
            p.b(cls);
            return (T) this.f50050b.invoke(this.f50051c, cls);
        }
    }

    /* JADX INFO: compiled from: UnsafeAllocator.java */
    class b extends p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Method f50052b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f50053c;

        b(Method method, int i10) {
            this.f50052b = method;
            this.f50053c = i10;
        }

        @Override // p379y9.p
        public <T> T d(Class<T> cls) {
            p.b(cls);
            return (T) this.f50052b.invoke(null, cls, Integer.valueOf(this.f50053c));
        }
    }

    /* JADX INFO: compiled from: UnsafeAllocator.java */
    class c extends p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Method f50054b;

        c(Method method) {
            this.f50054b = method;
        }

        @Override // p379y9.p
        public <T> T d(Class<T> cls) {
            p.b(cls);
            return (T) this.f50054b.invoke(null, cls, Object.class);
        }
    }

    /* JADX INFO: compiled from: UnsafeAllocator.java */
    class d extends p {
        d() {
        }

        @Override // p379y9.p
        public <T> T d(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Class<?> cls) {
        String strA = p379y9.c.a(cls);
        if (strA == null) {
            return;
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + strA);
    }

    private static p c() {
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
                } catch (Exception unused) {
                    return new d();
                }
            } catch (Exception unused2) {
                Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod.setAccessible(true);
                return new c(declaredMethod);
            }
        } catch (Exception unused3) {
            Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
            declaredMethod2.setAccessible(true);
            int iIntValue = ((Integer) declaredMethod2.invoke(null, Object.class)).intValue();
            Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
            declaredMethod3.setAccessible(true);
            return new b(declaredMethod3, iIntValue);
        }
    }

    public abstract <T> T d(Class<T> cls);
}
