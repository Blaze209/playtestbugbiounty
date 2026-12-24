package p213n8;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import p153j8.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class M implements Executor {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Handler f40775q = new a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f40775q.post(runnable);
    }
}
