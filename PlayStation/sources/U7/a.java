package U7;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import p028b8.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a implements Executor {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Handler f9524q;

    public a(Looper looper) {
        this.f9524q = new d(looper);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f9524q.post(runnable);
    }
}
