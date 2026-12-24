package D;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: MainThreadAsyncHandler.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile Handler f1510a;

    private n() {
    }

    public static Handler a() {
        if (f1510a != null) {
            return f1510a;
        }
        synchronized (n.class) {
            try {
                if (f1510a == null) {
                    f1510a = androidx.core.os.g.a(Looper.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f1510a;
    }
}
