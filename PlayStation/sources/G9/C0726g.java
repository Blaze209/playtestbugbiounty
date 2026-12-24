package G9;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p060d8.HandlerC2108a;
import p213n8.AbstractC3022l;
import p213n8.C3023m;

/* JADX INFO: renamed from: G9.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C0726g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f3352b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C0726g f3353c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f3354a;

    private C0726g(Looper looper) {
        this.f3354a = new HandlerC2108a(looper);
    }

    public static C0726g a() {
        C0726g c0726g;
        synchronized (f3352b) {
            try {
                if (f3353c == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    f3353c = new C0726g(handlerThread.getLooper());
                }
                c0726g = f3353c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0726g;
    }

    public static Executor d() {
        return u.f3413q;
    }

    public <ResultT> AbstractC3022l<ResultT> b(final Callable<ResultT> callable) {
        final C3023m c3023m = new C3023m();
        c(new Runnable() { // from class: G9.t
            @Override // java.lang.Runnable
            public final void run() {
                Callable callable2 = callable;
                C3023m c3023m2 = c3023m;
                try {
                    c3023m2.c(callable2.call());
                } catch (C9.a e10) {
                    c3023m2.b(e10);
                } catch (Exception e11) {
                    c3023m2.b(new C9.a("Internal error has occurred when executing ML Kit tasks", 13, e11));
                }
            }
        });
        return c3023m.a();
    }

    public void c(Runnable runnable) {
        d().execute(runnable);
    }
}
