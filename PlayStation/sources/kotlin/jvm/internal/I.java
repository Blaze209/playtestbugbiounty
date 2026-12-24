package kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p262qc.InterfaceC3140c;

/* JADX INFO: compiled from: TypeIntrinsics.java */
/* JADX INFO: loaded from: classes2.dex */
public class I {
    public static Collection a(Object obj) {
        if ((obj instanceof Gc.a) && !(obj instanceof Gc.b)) {
            q(obj, "kotlin.collections.MutableCollection");
        }
        return g(obj);
    }

    public static Iterable b(Object obj) {
        if ((obj instanceof Gc.a) && !(obj instanceof Gc.c)) {
            q(obj, "kotlin.collections.MutableIterable");
        }
        return h(obj);
    }

    public static List c(Object obj) {
        if ((obj instanceof Gc.a) && !(obj instanceof Gc.d)) {
            q(obj, "kotlin.collections.MutableList");
        }
        return i(obj);
    }

    public static Map d(Object obj) {
        if ((obj instanceof Gc.a) && !(obj instanceof Gc.e)) {
            q(obj, "kotlin.collections.MutableMap");
        }
        return j(obj);
    }

    public static Set e(Object obj) {
        if ((obj instanceof Gc.a) && !(obj instanceof Gc.f)) {
            q(obj, "kotlin.collections.MutableSet");
        }
        return k(obj);
    }

    public static Object f(Object obj, int i10) {
        if (obj != null && !m(obj, i10)) {
            q(obj, "kotlin.jvm.functions.Function" + i10);
        }
        return obj;
    }

    public static Collection g(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e10) {
            throw p(e10);
        }
    }

    public static Iterable h(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e10) {
            throw p(e10);
        }
    }

    public static List i(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e10) {
            throw p(e10);
        }
    }

    public static Map j(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            throw p(e10);
        }
    }

    public static Set k(Object obj) {
        try {
            return (Set) obj;
        } catch (ClassCastException e10) {
            throw p(e10);
        }
    }

    public static int l(Object obj) {
        if (obj instanceof InterfaceC2924h) {
            return ((InterfaceC2924h) obj).getArity();
        }
        if (obj instanceof Fc.a) {
            return 0;
        }
        if (obj instanceof Function1) {
            return 1;
        }
        if (obj instanceof Fc.o) {
            return 2;
        }
        if (obj instanceof Fc.p) {
            return 3;
        }
        if (obj instanceof Fc.q) {
            return 4;
        }
        if (obj instanceof Fc.r) {
            return 5;
        }
        if (obj instanceof Fc.s) {
            return 6;
        }
        if (obj instanceof Fc.t) {
            return 7;
        }
        if (obj instanceof Fc.u) {
            return 8;
        }
        if (obj instanceof Fc.v) {
            return 9;
        }
        if (obj instanceof Fc.b) {
            return 10;
        }
        if (obj instanceof Fc.c) {
            return 11;
        }
        if (obj instanceof Fc.d) {
            return 12;
        }
        if (obj instanceof Fc.e) {
            return 13;
        }
        if (obj instanceof Fc.f) {
            return 14;
        }
        if (obj instanceof Fc.g) {
            return 15;
        }
        if (obj instanceof Fc.h) {
            return 16;
        }
        if (obj instanceof Fc.i) {
            return 17;
        }
        if (obj instanceof Fc.j) {
            return 18;
        }
        if (obj instanceof Fc.k) {
            return 19;
        }
        if (obj instanceof Fc.l) {
            return 20;
        }
        if (obj instanceof Fc.m) {
            return 21;
        }
        return obj instanceof Fc.n ? 22 : -1;
    }

    public static boolean m(Object obj, int i10) {
        return (obj instanceof InterfaceC3140c) && l(obj) == i10;
    }

    public static boolean n(Object obj) {
        return (obj instanceof Map) && (!(obj instanceof Gc.a) || (obj instanceof Gc.e));
    }

    private static <T extends Throwable> T o(T t10) {
        return (T) l.m(t10, I.class.getName());
    }

    public static ClassCastException p(ClassCastException classCastException) {
        throw ((ClassCastException) o(classCastException));
    }

    public static void q(Object obj, String str) {
        r((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void r(String str) {
        throw p(new ClassCastException(str));
    }
}
