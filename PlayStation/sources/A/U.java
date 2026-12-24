package A;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraThreadConfig.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class U {
    public static U a(Executor executor, Handler handler) {
        return new C0607c(executor, handler);
    }

    public abstract Executor b();

    public abstract Handler c();
}
