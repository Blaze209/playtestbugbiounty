package M4;

/* JADX INFO: compiled from: FLog.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f5875a = b.l();

    public static void A(Class<?> cls, String str, Object obj, Object obj2, Object obj3) {
        if (w(2)) {
            x(cls, q(str, obj, obj2, obj3));
        }
    }

    public static void B(Class<?> cls, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (f5875a.j(2)) {
            f5875a.g(r(cls), q(str, obj, obj2, obj3, obj4));
        }
    }

    public static void C(Class<?> cls, String str, Object... objArr) {
        if (f5875a.j(2)) {
            f5875a.g(r(cls), q(str, objArr));
        }
    }

    public static void D(String str, String str2) {
        if (f5875a.j(2)) {
            f5875a.g(str, str2);
        }
    }

    public static void E(String str, String str2, Object... objArr) {
        if (f5875a.j(2)) {
            f5875a.g(str, q(str2, objArr));
        }
    }

    public static void F(Class<?> cls, String str) {
        if (f5875a.j(5)) {
            f5875a.e(r(cls), str);
        }
    }

    public static void G(Class<?> cls, String str, Throwable th) {
        if (f5875a.j(5)) {
            f5875a.a(r(cls), str, th);
        }
    }

    public static void H(Class<?> cls, String str, Object... objArr) {
        if (f5875a.j(5)) {
            f5875a.e(r(cls), q(str, objArr));
        }
    }

    public static void I(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (w(5)) {
            G(cls, q(str, objArr), th);
        }
    }

    public static void J(String str, String str2) {
        if (f5875a.j(5)) {
            f5875a.e(str, str2);
        }
    }

    public static void K(String str, String str2, Throwable th) {
        if (f5875a.j(5)) {
            f5875a.a(str, str2, th);
        }
    }

    public static void L(String str, String str2, Object... objArr) {
        if (f5875a.j(5)) {
            f5875a.e(str, q(str2, objArr));
        }
    }

    public static void M(String str, Throwable th, String str2, Object... objArr) {
        if (f5875a.j(5)) {
            f5875a.a(str, q(str2, objArr), th);
        }
    }

    public static void N(Class<?> cls, String str, Throwable th) {
        if (f5875a.j(6)) {
            f5875a.d(r(cls), str, th);
        }
    }

    public static void O(String str, String str2, Throwable th) {
        if (f5875a.j(6)) {
            f5875a.d(str, str2, th);
        }
    }

    public static void P(String str, String str2, Object... objArr) {
        if (f5875a.j(6)) {
            f5875a.h(str, q(str2, objArr));
        }
    }

    public static void a(Class<?> cls, String str, Object obj) {
        if (f5875a.j(3)) {
            f5875a.i(r(cls), q(str, obj));
        }
    }

    public static void b(String str, String str2) {
        if (f5875a.j(3)) {
            f5875a.i(str, str2);
        }
    }

    public static void c(String str, String str2, Object obj) {
        if (f5875a.j(3)) {
            f5875a.i(str, q(str2, obj));
        }
    }

    public static void d(String str, String str2, Object obj, Object obj2) {
        if (f5875a.j(3)) {
            f5875a.i(str, q(str2, obj, obj2));
        }
    }

    public static void e(String str, String str2, Object obj, Object obj2, Object obj3) {
        if (f5875a.j(3)) {
            f5875a.i(str, q(str2, obj, obj2, obj3));
        }
    }

    public static void f(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4) {
        if (f5875a.j(3)) {
            f5875a.i(str, q(str2, obj, obj2, obj3, obj4));
        }
    }

    public static void g(String str, String str2, Throwable th) {
        if (f5875a.j(3)) {
            f5875a.c(str, str2, th);
        }
    }

    public static void h(String str, String str2, Object... objArr) {
        if (f5875a.j(3)) {
            b(str, q(str2, objArr));
        }
    }

    public static void i(Class<?> cls, String str) {
        if (f5875a.j(6)) {
            f5875a.f(r(cls), str);
        }
    }

    public static void j(Class<?> cls, String str, Throwable th) {
        if (f5875a.j(6)) {
            f5875a.b(r(cls), str, th);
        }
    }

    public static void k(Class<?> cls, String str, Object... objArr) {
        if (f5875a.j(6)) {
            f5875a.f(r(cls), q(str, objArr));
        }
    }

    public static void l(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (f5875a.j(6)) {
            f5875a.b(r(cls), q(str, objArr), th);
        }
    }

    public static void m(String str, String str2) {
        if (f5875a.j(6)) {
            f5875a.f(str, str2);
        }
    }

    public static void n(String str, String str2, Throwable th) {
        if (f5875a.j(6)) {
            f5875a.b(str, str2, th);
        }
    }

    public static void o(String str, String str2, Object... objArr) {
        if (f5875a.j(6)) {
            f5875a.f(str, q(str2, objArr));
        }
    }

    public static void p(String str, Throwable th, String str2, Object... objArr) {
        if (f5875a.j(6)) {
            f5875a.b(str, q(str2, objArr), th);
        }
    }

    private static String q(String str, Object... objArr) {
        return String.format(null, str, objArr);
    }

    private static String r(Class<?> cls) {
        return cls.getSimpleName();
    }

    public static void s(String str, String str2) {
        if (f5875a.j(4)) {
            f5875a.k(str, str2);
        }
    }

    public static void t(String str, String str2, Object obj, Object obj2) {
        if (f5875a.j(4)) {
            f5875a.k(str, q(str2, obj, obj2));
        }
    }

    public static void u(String str, String str2, Object obj, Object obj2, Object obj3) {
        if (f5875a.j(4)) {
            f5875a.k(str, q(str2, obj, obj2, obj3));
        }
    }

    public static void v(String str, String str2, Object... objArr) {
        if (f5875a.j(4)) {
            f5875a.k(str, q(str2, objArr));
        }
    }

    public static boolean w(int i10) {
        return f5875a.j(i10);
    }

    public static void x(Class<?> cls, String str) {
        if (f5875a.j(2)) {
            f5875a.g(r(cls), str);
        }
    }

    public static void y(Class<?> cls, String str, Object obj) {
        if (f5875a.j(2)) {
            f5875a.g(r(cls), q(str, obj));
        }
    }

    public static void z(Class<?> cls, String str, Object obj, Object obj2) {
        if (f5875a.j(2)) {
            f5875a.g(r(cls), q(str, obj, obj2));
        }
    }
}
