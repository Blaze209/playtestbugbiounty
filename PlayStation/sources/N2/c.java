package N2;

import M2.t;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: WorkManagerTaskExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f6274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Handler f6275b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f6276c = new a();

    /* JADX INFO: compiled from: WorkManagerTaskExecutor.java */
    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            c.this.f6275b.post(runnable);
        }
    }

    public c(Executor executor) {
        this.f6274a = new t(executor);
    }

    @Override // N2.b
    public Executor a() {
        return this.f6276c;
    }

    @Override // N2.b
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public t b() {
        return this.f6274a;
    }
}
