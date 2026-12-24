package J4;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: UiThreadImmediateExecutorService.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends e {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static i f4196u;

    private i() {
        super(new Handler(Looper.getMainLooper()));
    }

    public static i S() {
        if (f4196u == null) {
            f4196u = new i();
        }
        return f4196u;
    }

    @Override // J4.e, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (b()) {
            runnable.run();
        } else {
            super.execute(runnable);
        }
    }
}
