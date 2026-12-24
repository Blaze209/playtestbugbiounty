package Va;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: SharedExecutor.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c f10022b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f10023a = Executors.newSingleThreadExecutor();

    private c() {
    }

    public static synchronized c a() {
        try {
            if (f10022b == null) {
                f10022b = new c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f10022b;
    }

    public ExecutorService b() {
        return this.f10023a;
    }
}
