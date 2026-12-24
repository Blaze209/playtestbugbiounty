package kotlin.jvm.internal;

import Pc.b1;

/* JADX INFO: compiled from: Reflection.java */
/* JADX INFO: loaded from: classes2.dex */
public class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final E f38642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Mc.d[] f38643b;

    static {
        E e10 = null;
        try {
            e10 = (E) b1.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (e10 == null) {
            e10 = new E();
        }
        f38642a = e10;
        f38643b = new Mc.d[0];
    }

    public static Mc.g a(C2925i c2925i) {
        return f38642a.a(c2925i);
    }

    public static Mc.d b(Class cls) {
        return f38642a.b(cls);
    }

    public static Mc.f c(Class cls) {
        return f38642a.c(cls, "");
    }

    public static Mc.f d(Class cls, String str) {
        return f38642a.c(cls, str);
    }

    public static Mc.i e(o oVar) {
        return f38642a.d(oVar);
    }

    public static Mc.j f(q qVar) {
        return f38642a.e(qVar);
    }

    public static Mc.m g(u uVar) {
        return f38642a.f(uVar);
    }

    public static Mc.n h(w wVar) {
        return f38642a.g(wVar);
    }

    public static String i(InterfaceC2924h interfaceC2924h) {
        return f38642a.h(interfaceC2924h);
    }

    public static String j(n nVar) {
        return f38642a.i(nVar);
    }
}
