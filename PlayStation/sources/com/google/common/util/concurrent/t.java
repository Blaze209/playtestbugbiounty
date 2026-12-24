package com.google.common.util.concurrent;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MoreExecutors.java */
/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: compiled from: MoreExecutors.java */
    class a implements Executor {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Executor f28547q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.a f28548u;

        a(Executor executor, com.google.common.util.concurrent.a aVar) {
            this.f28547q = executor;
            this.f28548u = aVar;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                this.f28547q.execute(runnable);
            } catch (RejectedExecutionException e10) {
                this.f28548u.F(e10);
            }
        }
    }

    /* JADX INFO: compiled from: MoreExecutors.java */
    private static class b extends com.google.common.util.concurrent.c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final ExecutorService f28549q;

        b(ExecutorService executorService) {
            this.f28549q = (ExecutorService) S8.n.j(executorService);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j10, TimeUnit timeUnit) {
            return this.f28549q.awaitTermination(j10, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f28549q.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.f28549q.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.f28549q.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.f28549q.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List<Runnable> shutdownNow() {
            return this.f28549q.shutdownNow();
        }

        public final String toString() {
            return super.toString() + "[" + this.f28549q + "]";
        }
    }

    /* JADX INFO: compiled from: MoreExecutors.java */
    private static final class c extends b implements ScheduledExecutorService, s {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final ScheduledExecutorService f28550u;

        /* JADX INFO: compiled from: MoreExecutors.java */
        private static final class a<V> extends i.a<V> implements r<V> {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private final ScheduledFuture<?> f28551u;

            public a(q<V> qVar, ScheduledFuture<?> scheduledFuture) {
                super(qVar);
                this.f28551u = scheduledFuture;
            }

            @Override // com.google.common.util.concurrent.h, java.util.concurrent.Future
            public boolean cancel(boolean z10) {
                boolean zCancel = super.cancel(z10);
                if (zCancel) {
                    this.f28551u.cancel(z10);
                }
                return zCancel;
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit timeUnit) {
                return this.f28551u.getDelay(timeUnit);
            }

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public int compareTo(Delayed delayed) {
                return this.f28551u.compareTo(delayed);
            }
        }

        /* JADX INFO: compiled from: MoreExecutors.java */
        private static final class b extends com.google.common.util.concurrent.a.j<Void> implements Runnable {

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            private final Runnable f28552A;

            public b(Runnable runnable) {
                this.f28552A = (Runnable) S8.n.j(runnable);
            }

            @Override // com.google.common.util.concurrent.a
            protected String B() {
                return "task=[" + this.f28552A + "]";
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f28552A.run();
                } catch (Throwable th) {
                    F(th);
                    throw th;
                }
            }
        }

        c(ScheduledExecutorService scheduledExecutorService) {
            super(scheduledExecutorService);
            this.f28550u = (ScheduledExecutorService) S8.n.j(scheduledExecutorService);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public <V> r<V> schedule(Callable<V> callable, long j10, TimeUnit timeUnit) {
            y yVarJ = y.J(callable);
            return new a(yVarJ, this.f28550u.schedule(yVarJ, j10, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public r<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            b bVar = new b(runnable);
            return new a(bVar, this.f28550u.scheduleAtFixedRate(bVar, j10, j11, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public r<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            b bVar = new b(runnable);
            return new a(bVar, this.f28550u.scheduleWithFixedDelay(bVar, j10, j11, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public r<?> schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
            y yVarI = y.I(runnable, null);
            return new a(yVarI, this.f28550u.schedule(yVarI, j10, timeUnit));
        }
    }

    public static Executor a() {
        return f.INSTANCE;
    }

    public static s b(ExecutorService executorService) {
        if (executorService instanceof s) {
            return (s) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new c((ScheduledExecutorService) executorService) : new b(executorService);
    }

    static Executor c(Executor executor, com.google.common.util.concurrent.a<?> aVar) {
        S8.n.j(executor);
        S8.n.j(aVar);
        return executor == a() ? executor : new a(executor, aVar);
    }
}
