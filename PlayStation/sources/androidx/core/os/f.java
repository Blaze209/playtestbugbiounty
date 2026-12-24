package androidx.core.os;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: ExecutorCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: compiled from: ExecutorCompat.java */
    private static class a implements Executor {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Handler f16253q;

        a(Handler handler) {
            this.f16253q = (Handler) p340w0.f.g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f16253q.post((Runnable) p340w0.f.g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f16253q + " is shutting down");
        }
    }

    public static Executor a(Handler handler) {
        return new a(handler);
    }
}
