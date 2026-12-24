package p213n8;

import M7.C0860j;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: n8.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3025o {
    public static <TResult> TResult a(AbstractC3022l<TResult> abstractC3022l) throws InterruptedException {
        C0860j.j();
        C0860j.h();
        C0860j.m(abstractC3022l, "Task must not be null");
        if (abstractC3022l.n()) {
            return (TResult) g(abstractC3022l);
        }
        r rVar = new r(null);
        h(abstractC3022l, rVar);
        rVar.b();
        return (TResult) g(abstractC3022l);
    }

    public static <TResult> TResult b(AbstractC3022l<TResult> abstractC3022l, long j10, TimeUnit timeUnit) throws TimeoutException {
        C0860j.j();
        C0860j.h();
        C0860j.m(abstractC3022l, "Task must not be null");
        C0860j.m(timeUnit, "TimeUnit must not be null");
        if (abstractC3022l.n()) {
            return (TResult) g(abstractC3022l);
        }
        r rVar = new r(null);
        h(abstractC3022l, rVar);
        if (rVar.c(j10, timeUnit)) {
            return (TResult) g(abstractC3022l);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    @Deprecated
    public static <TResult> AbstractC3022l<TResult> c(Executor executor, Callable<TResult> callable) {
        C0860j.m(executor, "Executor must not be null");
        C0860j.m(callable, "Callback must not be null");
        N n10 = new N();
        executor.execute(new O(n10, callable));
        return n10;
    }

    public static <TResult> AbstractC3022l<TResult> d() {
        N n10 = new N();
        n10.t();
        return n10;
    }

    public static <TResult> AbstractC3022l<TResult> e(Exception exc) {
        N n10 = new N();
        n10.r(exc);
        return n10;
    }

    public static <TResult> AbstractC3022l<TResult> f(TResult tresult) {
        N n10 = new N();
        n10.s(tresult);
        return n10;
    }

    private static Object g(AbstractC3022l abstractC3022l) throws ExecutionException {
        if (abstractC3022l.o()) {
            return abstractC3022l.k();
        }
        if (abstractC3022l.m()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(abstractC3022l.j());
    }

    private static void h(AbstractC3022l abstractC3022l, s sVar) {
        Executor executor = C3024n.f40787b;
        abstractC3022l.f(executor, sVar);
        abstractC3022l.d(executor, sVar);
        abstractC3022l.a(executor, sVar);
    }
}
