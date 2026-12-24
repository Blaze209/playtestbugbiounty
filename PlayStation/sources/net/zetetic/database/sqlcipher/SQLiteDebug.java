package net.zetetic.database.sqlcipher;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public final class SQLiteDebug {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f41231a = Log.isLoggable("SQLiteLog", 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f41232b = Log.isLoggable("SQLiteStatements", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f41233c = Log.isLoggable("SQLiteTime", 2);

    public static class DbStats {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f41234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f41235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f41236c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f41237d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f41238e;

        public DbStats(String str, long j10, long j11, int i10, int i11, int i12, int i13) {
            this.f41234a = str;
            this.f41235b = j11 / 1024;
            this.f41236c = (j10 * j11) / 1024;
            this.f41237d = i10;
            this.f41238e = i11 + "/" + i12 + "/" + i13;
        }
    }

    public static class PagerStats {
        public int largestMemAlloc;
        public int memoryUsed;
        public int pageCacheOverflow;
    }

    private SQLiteDebug() {
    }

    private static native void nativeGetPagerStats(PagerStats pagerStats);
}
