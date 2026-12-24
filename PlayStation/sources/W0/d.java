package W0;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ModernAsyncTask.java */
/* JADX INFO: loaded from: classes.dex */
abstract class d<Result> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static Handler f10215x;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile e f10217u = e.PENDING;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final AtomicBoolean f10218v = new AtomicBoolean();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final AtomicBoolean f10219w = new AtomicBoolean();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final FutureTask<Result> f10216q = new b(new a());

    /* JADX INFO: compiled from: ModernAsyncTask.java */
    class a implements Callable<Result> {
        a() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.util.concurrent.Callable
        public Result call() {
            d.this.f10219w.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = (Result) d.this.b();
                Binder.flushPendingCommands();
                d.this.i(result);
                return result;
            } catch (Throwable th) {
                try {
                    d.this.f10218v.set(true);
                    throw th;
                } catch (Throwable th2) {
                    d.this.i(result);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: ModernAsyncTask.java */
    class b extends FutureTask<Result> {
        b(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                d.this.j(get());
            } catch (InterruptedException e10) {
                Log.w("AsyncTask", e10);
            } catch (CancellationException unused) {
                d.this.j(null);
            } catch (ExecutionException e11) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e11.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    /* JADX INFO: compiled from: ModernAsyncTask.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Object f10222q;

        c(Object obj) {
            this.f10222q = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            d.this.d(this.f10222q);
        }
    }

    /* JADX INFO: renamed from: W0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ModernAsyncTask.java */
    static /* synthetic */ class C0148d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10224a;

        static {
            int[] iArr = new int[e.values().length];
            f10224a = iArr;
            try {
                iArr[e.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10224a[e.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: ModernAsyncTask.java */
    public enum e {
        PENDING,
        RUNNING,
        FINISHED
    }

    d() {
    }

    private static Handler e() {
        Handler handler;
        synchronized (d.class) {
            try {
                if (f10215x == null) {
                    f10215x = new Handler(Looper.getMainLooper());
                }
                handler = f10215x;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final boolean a(boolean z10) {
        this.f10218v.set(true);
        return this.f10216q.cancel(z10);
    }

    protected abstract Result b();

    public final void c(Executor executor) {
        if (this.f10217u == e.PENDING) {
            this.f10217u = e.RUNNING;
            executor.execute(this.f10216q);
            return;
        }
        int i10 = C0148d.f10224a[this.f10217u.ordinal()];
        if (i10 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i10 == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    void d(Result result) {
        if (f()) {
            g(result);
        } else {
            h(result);
        }
        this.f10217u = e.FINISHED;
    }

    public final boolean f() {
        return this.f10218v.get();
    }

    void i(Result result) {
        e().post(new c(result));
    }

    void j(Result result) {
        if (this.f10219w.get()) {
            return;
        }
        i(result);
    }

    protected void g(Result result) {
    }

    protected void h(Result result) {
    }
}
