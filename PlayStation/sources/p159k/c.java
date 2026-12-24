package p159k;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ArchTaskExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile c f37771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Executor f37772d = new Executor() { // from class: k.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.h(runnable);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Executor f37773e = new Executor() { // from class: k.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.i(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f37774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f37775b;

    private c() {
        d dVar = new d();
        this.f37775b = dVar;
        this.f37774a = dVar;
    }

    public static Executor f() {
        return f37773e;
    }

    public static c g() {
        if (f37771c != null) {
            return f37771c;
        }
        synchronized (c.class) {
            try {
                if (f37771c == null) {
                    f37771c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f37771c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(Runnable runnable) {
        g().c(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(Runnable runnable) {
        g().a(runnable);
    }

    @Override // p159k.e
    public void a(Runnable runnable) {
        this.f37774a.a(runnable);
    }

    @Override // p159k.e
    public boolean b() {
        return this.f37774a.b();
    }

    @Override // p159k.e
    public void c(Runnable runnable) {
        this.f37774a.c(runnable);
    }
}
