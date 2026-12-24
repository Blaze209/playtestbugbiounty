package G2;

import android.util.Log;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f2941a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile i f2942b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f2943c = 20;

    /* JADX INFO: compiled from: Logger.java */
    public static class a extends i {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f2944d;

        public a(int i10) {
            super(i10);
            this.f2944d = i10;
        }

        @Override // G2.i
        public void a(String str, String str2) {
            if (this.f2944d <= 3) {
                Log.d(str, str2);
            }
        }

        @Override // G2.i
        public void b(String str, String str2, Throwable th) {
            if (this.f2944d <= 3) {
                Log.d(str, str2, th);
            }
        }

        @Override // G2.i
        public void c(String str, String str2) {
            if (this.f2944d <= 6) {
                Log.e(str, str2);
            }
        }

        @Override // G2.i
        public void d(String str, String str2, Throwable th) {
            if (this.f2944d <= 6) {
                Log.e(str, str2, th);
            }
        }

        @Override // G2.i
        public void f(String str, String str2) {
            if (this.f2944d <= 4) {
                Log.i(str, str2);
            }
        }

        @Override // G2.i
        public void g(String str, String str2, Throwable th) {
            if (this.f2944d <= 4) {
                Log.i(str, str2, th);
            }
        }

        @Override // G2.i
        public void j(String str, String str2) {
            if (this.f2944d <= 2) {
                Log.v(str, str2);
            }
        }

        @Override // G2.i
        public void k(String str, String str2) {
            if (this.f2944d <= 5) {
                Log.w(str, str2);
            }
        }

        @Override // G2.i
        public void l(String str, String str2, Throwable th) {
            if (this.f2944d <= 5) {
                Log.w(str, str2, th);
            }
        }
    }

    public i(int i10) {
    }

    public static i e() {
        i iVar;
        synchronized (f2941a) {
            try {
                if (f2942b == null) {
                    f2942b = new a(3);
                }
                iVar = f2942b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    public static void h(i iVar) {
        synchronized (f2941a) {
            f2942b = iVar;
        }
    }

    public static String i(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        int i10 = f2943c;
        if (length >= i10) {
            sb2.append(str.substring(0, i10));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }

    public abstract void a(String str, String str2);

    public abstract void b(String str, String str2, Throwable th);

    public abstract void c(String str, String str2);

    public abstract void d(String str, String str2, Throwable th);

    public abstract void f(String str, String str2);

    public abstract void g(String str, String str2, Throwable th);

    public abstract void j(String str, String str2);

    public abstract void k(String str, String str2);

    public abstract void l(String str, String str2, Throwable th);
}
