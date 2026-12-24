package p379y9;

import com.google.gson.u;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ReflectionAccessFilterHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: compiled from: ReflectionAccessFilterHelper.java */
    private static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f50043a;

        /* JADX INFO: compiled from: ReflectionAccessFilterHelper.java */
        class a extends b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Method f50044b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Method method) {
                super();
                this.f50044b = method;
            }

            @Override // y9.m.b
            public boolean a(AccessibleObject accessibleObject, Object obj) {
                try {
                    return ((Boolean) this.f50044b.invoke(accessibleObject, obj)).booleanValue();
                } catch (Exception e10) {
                    throw new RuntimeException("Failed invoking canAccess", e10);
                }
            }
        }

        /* JADX INFO: renamed from: y9.m$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ReflectionAccessFilterHelper.java */
        class C0595b extends b {
            C0595b() {
                super();
            }

            @Override // y9.m.b
            public boolean a(AccessibleObject accessibleObject, Object obj) {
                return true;
            }
        }

        static {
            b aVar;
            if (e.c()) {
                try {
                    aVar = new a(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
                } catch (NoSuchMethodException unused) {
                    aVar = null;
                }
            } else {
                aVar = null;
            }
            if (aVar == null) {
                aVar = new C0595b();
            }
            f50043a = aVar;
        }

        private b() {
        }

        public abstract boolean a(AccessibleObject accessibleObject, Object obj);
    }

    public static boolean a(AccessibleObject accessibleObject, Object obj) {
        return b.f50043a.a(accessibleObject, obj);
    }

    public static u.a b(List<u> list, Class<?> cls) {
        Iterator<u> it = list.iterator();
        while (it.hasNext()) {
            u.a aVarA = it.next().a(cls);
            if (aVarA != u.a.INDECISIVE) {
                return aVarA;
            }
        }
        return u.a.ALLOW;
    }
}
