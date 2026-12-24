package p259q9;

import com.google.firebase.installations.i;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: RequestLimiter.java */
/* JADX INFO: loaded from: classes2.dex */
class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f45221d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f45222e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f45223a = i.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f45224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45225c;

    e() {
    }

    private synchronized long a(int i10) {
        if (c(i10)) {
            return (long) Math.min(Math.pow(2.0d, this.f45225c) + this.f45223a.e(), f45222e);
        }
        return f45221d;
    }

    private static boolean c(int i10) {
        return i10 == 429 || (i10 >= 500 && i10 < 600);
    }

    private static boolean d(int i10) {
        return (i10 >= 200 && i10 < 300) || i10 == 401 || i10 == 404;
    }

    private synchronized void e() {
        this.f45225c = 0;
    }

    public synchronized boolean b() {
        return this.f45225c == 0 || this.f45223a.a() > this.f45224b;
    }

    public synchronized void f(int i10) {
        if (d(i10)) {
            e();
            return;
        }
        this.f45225c++;
        this.f45224b = this.f45223a.a() + a(i10);
    }
}
