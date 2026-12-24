package p123h8;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: h8.k5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2714k5 implements Closeable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Map f36257A = new HashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f36258q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f36259u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private double f36260v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f36261w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f36262x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f36263y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f36264z;

    private C2714k5(String str) {
        this.f36263y = 2147483647L;
        this.f36264z = -2147483648L;
        this.f36258q = str;
    }

    public static C2714k5 A(String str) {
        K5.a();
        if (!K5.b()) {
            return C2700i5.f36226B;
        }
        Map map = f36257A;
        if (map.get("detectorTaskWithResource#run") == null) {
            map.put("detectorTaskWithResource#run", new C2714k5("detectorTaskWithResource#run"));
        }
        return (C2714k5) map.get("detectorTaskWithResource#run");
    }

    private final void b() {
        this.f36259u = 0;
        this.f36260v = 0.0d;
        this.f36261w = 0L;
        this.f36263y = 2147483647L;
        this.f36264z = -2147483648L;
    }

    public C2714k5 c() {
        this.f36261w = SystemClock.elapsedRealtimeNanos() / 1000;
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j10 = this.f36261w;
        if (j10 == 0) {
            throw new IllegalStateException("Did you forget to call start()?");
        }
        t(j10);
    }

    public void p(long j10) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j11 = this.f36262x;
        if (j11 != 0 && jElapsedRealtimeNanos - j11 >= 1000000) {
            b();
        }
        this.f36262x = jElapsedRealtimeNanos;
        this.f36259u++;
        this.f36260v += j10;
        this.f36263y = Math.min(this.f36263y, j10);
        this.f36264z = Math.max(this.f36264z, j10);
        if (this.f36259u % 50 == 0) {
            String.format(Locale.US, "[%s] cur=%dus, counts=%d, min=%dus, max=%dus, avg=%dus", this.f36258q, Long.valueOf(j10), Integer.valueOf(this.f36259u), Long.valueOf(this.f36263y), Long.valueOf(this.f36264z), Integer.valueOf((int) (this.f36260v / ((double) this.f36259u))));
            K5.a();
        }
        if (this.f36259u % 500 == 0) {
            b();
        }
    }

    public void t(long j10) {
        p((SystemClock.elapsedRealtimeNanos() / 1000) - j10);
    }
}
