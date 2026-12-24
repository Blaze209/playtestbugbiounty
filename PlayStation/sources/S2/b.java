package S2;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: BoltsExecutors.java */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b f7885d = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f7886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f7887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f7888c;

    /* JADX INFO: renamed from: S2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BoltsExecutors.java */
    private static class ExecutorC0114b implements Executor {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private ThreadLocal<Integer> f7889q;

        private ExecutorC0114b() {
            this.f7889q = new ThreadLocal<>();
        }

        private int a() {
            Integer num = this.f7889q.get();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() - 1;
            if (iIntValue == 0) {
                this.f7889q.remove();
            } else {
                this.f7889q.set(Integer.valueOf(iIntValue));
            }
            return iIntValue;
        }

        private int b() {
            Integer num = this.f7889q.get();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() + 1;
            this.f7889q.set(Integer.valueOf(iIntValue));
            return iIntValue;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                if (b() <= 15) {
                    runnable.run();
                } else {
                    b.a().execute(runnable);
                }
                a();
            } catch (Throwable th) {
                a();
                throw th;
            }
        }
    }

    private b() {
        this.f7886a = !c() ? Executors.newCachedThreadPool() : S2.a.b();
        this.f7887b = Executors.newSingleThreadScheduledExecutor();
        this.f7888c = new ExecutorC0114b();
    }

    public static ExecutorService a() {
        return f7885d.f7886a;
    }

    static Executor b() {
        return f7885d.f7888c;
    }

    private static boolean c() {
        String property = System.getProperty("java.runtime.name");
        if (property == null) {
            return false;
        }
        return property.toLowerCase(Locale.US).contains("android");
    }
}
