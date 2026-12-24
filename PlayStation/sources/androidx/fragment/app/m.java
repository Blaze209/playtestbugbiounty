package androidx.fragment.app;

/* JADX INFO: compiled from: FragmentFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p145j0.k<ClassLoader, p145j0.k<String, Class<?>>> f16957a = new p145j0.k<>();

    static boolean b(ClassLoader classLoader, String str) {
        try {
            return i.class.isAssignableFrom(c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static Class<?> c(ClassLoader classLoader, String str) throws ClassNotFoundException {
        p145j0.k<ClassLoader, p145j0.k<String, Class<?>>> kVar = f16957a;
        p145j0.k<String, Class<?>> kVar2 = kVar.get(classLoader);
        if (kVar2 == null) {
            kVar2 = new p145j0.k<>();
            kVar.put(classLoader, kVar2);
        }
        Class<?> cls = kVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        kVar2.put(str, cls2);
        return cls2;
    }

    public static Class<? extends i> d(ClassLoader classLoader, String str) {
        try {
            return c(classLoader, str);
        } catch (ClassCastException e10) {
            throw new i.C0224i("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e10);
        } catch (ClassNotFoundException e11) {
            throw new i.C0224i("Unable to instantiate fragment " + str + ": make sure class name exists", e11);
        }
    }

    public i a(ClassLoader classLoader, String str) {
        throw null;
    }
}
