package p037c1;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: Log.java */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f22523b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f22524c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f22522a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f22525d = a.f22526a;

    /* JADX INFO: compiled from: Log.java */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f22526a = new C0279a();

        /* JADX INFO: renamed from: c1.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Log.java */
        class C0279a implements a {
            C0279a() {
            }

            @Override // c1.r.a
            public void a(String str, String str2, Throwable th) {
                Log.w(str, r.a(str2, th));
            }

            @Override // c1.r.a
            public void b(String str, String str2, Throwable th) {
                Log.e(str, r.a(str2, th));
            }

            @Override // c1.r.a
            public void c(String str, String str2, Throwable th) {
                Log.d(str, r.a(str2, th));
            }

            @Override // c1.r.a
            public void d(String str, String str2, Throwable th) {
                Log.i(str, r.a(str2, th));
            }
        }

        void a(String str, String str2, Throwable th);

        void b(String str, String str2, Throwable th);

        void c(String str, String str2, Throwable th);

        void d(String str, String str2, Throwable th);
    }

    public static String a(String str, Throwable th) {
        String strF = f(th);
        if (TextUtils.isEmpty(strF)) {
            return str;
        }
        return str + "\n  " + strF.replace("\n", "\n  ") + '\n';
    }

    public static void b(String str, String str2) {
        synchronized (f22522a) {
            try {
                if (f22523b == 0) {
                    f22525d.c(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void c(String str, String str2, Throwable th) {
        synchronized (f22522a) {
            try {
                if (f22523b == 0) {
                    f22525d.c(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void d(String str, String str2) {
        synchronized (f22522a) {
            try {
                if (f22523b <= 3) {
                    f22525d.b(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void e(String str, String str2, Throwable th) {
        synchronized (f22522a) {
            try {
                if (f22523b <= 3) {
                    f22525d.b(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static String f(Throwable th) {
        if (th == null) {
            return null;
        }
        synchronized (f22522a) {
            try {
                if (h(th)) {
                    return "UnknownHostException (no network)";
                }
                if (f22524c) {
                    return Log.getStackTraceString(th).trim().replace("\t", "    ");
                }
                return th.getMessage();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void g(String str, String str2) {
        synchronized (f22522a) {
            try {
                if (f22523b <= 1) {
                    f22525d.d(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean h(Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static void i(String str, String str2) {
        synchronized (f22522a) {
            try {
                if (f22523b <= 2) {
                    f22525d.a(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void j(String str, String str2, Throwable th) {
        synchronized (f22522a) {
            try {
                if (f22523b <= 2) {
                    f22525d.a(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
