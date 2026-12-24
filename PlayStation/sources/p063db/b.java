package p063db;

import android.util.Log;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static void c(String str, String str2) {
        Log.e("PMSM", "[" + str + "] " + str2);
    }

    public static void d(String str, String str2) {
        Log.w("PMSM", "[" + str + "] " + str2);
    }

    public static void e(String str, String str2, Throwable th) {
        Log.w("PMSM", "[" + str + "] " + str2, th);
    }

    public static void a(String str, String str2) {
    }

    public static void b(String str, String str2, Throwable th) {
    }
}
