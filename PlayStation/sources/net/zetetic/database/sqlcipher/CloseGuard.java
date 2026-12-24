package net.zetetic.database.sqlcipher;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public final class CloseGuard {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CloseGuard f41127b = new CloseGuard();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f41128c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile Reporter f41129d = new DefaultReporter();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f41130a;

    private static final class DefaultReporter implements Reporter {
        private DefaultReporter() {
        }

        @Override // net.zetetic.database.sqlcipher.CloseGuard.Reporter
        public void a(String str, Throwable th) {
            Log.w(str, th);
        }
    }

    public interface Reporter {
        void a(String str, Throwable th);
    }

    private CloseGuard() {
    }

    public static CloseGuard b() {
        return !f41128c ? f41127b : new CloseGuard();
    }

    public void a() {
        this.f41130a = null;
    }

    public void c(String str) {
        if (str == null) {
            throw new NullPointerException("closer == null");
        }
        if (this == f41127b || !f41128c) {
            return;
        }
        this.f41130a = new Throwable("Explicit termination method '" + str + "' not called");
    }

    public void d() {
        if (this.f41130a == null || !f41128c) {
            return;
        }
        f41129d.a("A resource was acquired at attached stack trace but never released. See java.io.Closeable for information on avoiding resource leaks.", this.f41130a);
    }
}
