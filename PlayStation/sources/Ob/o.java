package Ob;

/* JADX INFO: compiled from: NpLog.java */
/* JADX INFO: loaded from: classes2.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f6684a = new a() { // from class: Ob.j
        @Override // Ob.o.a
        public final void a(String str, String str2) {
            o.f(str, str2);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f6685b = new a() { // from class: Ob.k
        @Override // Ob.o.a
        public final void a(String str, String str2) {
            o.j(str, str2);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f6686c = new a() { // from class: Ob.l
        @Override // Ob.o.a
        public final void a(String str, String str2) {
            o.m(str, str2);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f6687d = new a() { // from class: Ob.m
        @Override // Ob.o.a
        public final void a(String str, String str2) {
            o.p(str, str2);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f6688e = new a() { // from class: Ob.n
        @Override // Ob.o.a
        public final void a(String str, String str2) {
            o.q(str, str2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: NpLog.java */
    interface a {
        void a(String str, String str2);
    }

    private o() {
    }

    private static StackTraceElement a() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace == null) {
            return null;
        }
        String name = o.class.getName();
        boolean z10 = false;
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            if (z10) {
                if (!name.equals(className)) {
                    return stackTraceElement;
                }
            } else if (name.equals(className)) {
                z10 = true;
            }
        }
        return null;
    }

    private static String b(Object obj, StackTraceElement stackTraceElement) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Class) {
            return ((Class) obj).getSimpleName();
        }
        if (obj != null) {
            return obj.getClass().getSimpleName();
        }
        return stackTraceElement == null ? "" : d(stackTraceElement.getClassName());
    }

    private static String c(StackTraceElement stackTraceElement) {
        if (stackTraceElement == null) {
            return "";
        }
        return "[L" + stackTraceElement.getLineNumber() + "] " + stackTraceElement.getMethodName() + ": ";
    }

    private static String d(String str) {
        if (str == null) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(".");
        return str.substring(iLastIndexOf < 0 ? 0 : iLastIndexOf + 1);
    }

    private static void e(a aVar, Object obj, StackTraceElement stackTraceElement, String str, Object... objArr) {
        String strB = b(obj, stackTraceElement);
        if (str == null) {
            aVar.a(strB, c(stackTraceElement));
            return;
        }
        if (objArr == null) {
            aVar.a(strB, c(stackTraceElement) + str);
            return;
        }
        aVar.a(strB, c(stackTraceElement) + String.format(str, objArr));
    }

    public static void h(Object obj, String str, Object... objArr) {
        e(f6684a, obj, a(), str, objArr);
    }

    public static void i(String str, String str2, Object... objArr) {
        e(f6684a, str, a(), str2, objArr);
    }

    public static void k(String str, String str2, Object... objArr) {
        e(f6685b, str, a(), str2, objArr);
    }

    public static String l(String str, Object... objArr) {
        return String.format(str, objArr);
    }

    public static void o(String str, String str2, Object... objArr) {
        e(f6687d, str, a(), str2, objArr);
    }

    public static void n(Fb.a aVar) {
    }

    public static void f(String str, String str2) {
    }

    public static void j(String str, String str2) {
    }

    public static void m(String str, String str2) {
    }

    public static void p(String str, String str2) {
    }

    public static void q(String str, String str2) {
    }

    public static void g(String str, String str2, Throwable th) {
    }

    public static void r(String str, String str2, Throwable th) {
    }
}
