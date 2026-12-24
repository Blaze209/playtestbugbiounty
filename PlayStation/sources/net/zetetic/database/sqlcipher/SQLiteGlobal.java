package net.zetetic.database.sqlcipher;

import android.os.StatFs;

/* JADX INFO: loaded from: classes3.dex */
public final class SQLiteGlobal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f41244a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f41245b = 4096;

    private SQLiteGlobal() {
    }

    public static String a() {
        return "delete";
    }

    public static int b() {
        synchronized (f41244a) {
            try {
                if (f41245b == 0) {
                    f41245b = new StatFs("/data").getBlockSize();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return 4096;
    }

    public static String c() {
        return "normal";
    }

    public static int d() {
        return 10000;
    }

    public static int e() {
        return Math.max(1, 1000);
    }

    public static int f() {
        return Math.max(2, 10);
    }

    public static String g() {
        return "normal";
    }

    private static native int nativeReleaseMemory();
}
