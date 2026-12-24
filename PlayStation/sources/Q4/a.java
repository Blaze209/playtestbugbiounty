package Q4;

import L4.p;
import android.annotation.SuppressLint;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: StatFsHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f7509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f7510i = TimeUnit.MINUTES.toMillis(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile File f7512b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile File f7514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f7515e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile StatFs f7511a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile StatFs f7513c = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile boolean f7517g = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Lock f7516f = new ReentrantLock();

    /* JADX INFO: renamed from: Q4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: StatFsHelper.java */
    public enum EnumC0103a {
        INTERNAL,
        EXTERNAL
    }

    protected a() {
    }

    protected static StatFs a(String str) {
        return new StatFs(str);
    }

    private void b() {
        if (this.f7517g) {
            return;
        }
        this.f7516f.lock();
        try {
            if (!this.f7517g) {
                this.f7512b = Environment.getDataDirectory();
                this.f7514d = Environment.getExternalStorageDirectory();
                g();
                this.f7517g = true;
            }
        } finally {
            this.f7516f.unlock();
        }
    }

    public static synchronized a d() {
        try {
            if (f7509h == null) {
                f7509h = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7509h;
    }

    private void e() {
        if (this.f7516f.tryLock()) {
            try {
                if (SystemClock.uptimeMillis() - this.f7515e > f7510i) {
                    g();
                }
            } finally {
                this.f7516f.unlock();
            }
        }
    }

    private void g() {
        this.f7511a = h(this.f7511a, this.f7512b);
        this.f7513c = h(this.f7513c, this.f7514d);
        this.f7515e = SystemClock.uptimeMillis();
    }

    private StatFs h(StatFs statFs, File file) {
        StatFs statFs2 = null;
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            if (statFs == null) {
                statFs = a(file.getAbsolutePath());
            } else {
                statFs.restat(file.getAbsolutePath());
            }
            statFs2 = statFs;
            return statFs2;
        } catch (IllegalArgumentException unused) {
            return statFs2;
        } catch (Throwable th) {
            throw p.a(th);
        }
    }

    @SuppressLint({"DeprecatedMethod"})
    public long c(EnumC0103a enumC0103a) {
        b();
        e();
        StatFs statFs = enumC0103a == EnumC0103a.INTERNAL ? this.f7511a : this.f7513c;
        if (statFs != null) {
            return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        }
        return 0L;
    }

    public boolean f(EnumC0103a enumC0103a, long j10) {
        b();
        long jC = c(enumC0103a);
        return jC <= 0 || jC < j10;
    }
}
