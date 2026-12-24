package E;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: MainThreadExecutor.java */
/* JADX INFO: loaded from: classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ScheduledExecutorService f1781a;

    private h() {
    }

    static ScheduledExecutorService a() {
        if (f1781a != null) {
            return f1781a;
        }
        synchronized (h.class) {
            try {
                if (f1781a == null) {
                    f1781a = new e(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f1781a;
    }
}
