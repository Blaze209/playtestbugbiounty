package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: JobScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f23821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f23822b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f23825e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f23823c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f23824d = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    O5.j f23826f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f23827g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    f f23828h = f.IDLE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    long f23829i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    long f23830j = 0;

    /* JADX INFO: compiled from: JobScheduler.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            H.this.d();
        }
    }

    /* JADX INFO: compiled from: JobScheduler.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            H.this.j();
        }
    }

    /* JADX INFO: compiled from: JobScheduler.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23833a;

        static {
            int[] iArr = new int[f.values().length];
            f23833a = iArr;
            try {
                iArr[f.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23833a[f.QUEUED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23833a[f.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23833a[f.RUNNING_AND_PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: JobScheduler.java */
    public interface d {
        void a(O5.j jVar, int i10);
    }

    /* JADX INFO: compiled from: JobScheduler.java */
    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static ScheduledExecutorService f23834a;

        static ScheduledExecutorService a() {
            if (f23834a == null) {
                f23834a = Executors.newSingleThreadScheduledExecutor();
            }
            return f23834a;
        }
    }

    /* JADX INFO: compiled from: JobScheduler.java */
    enum f {
        IDLE,
        QUEUED,
        RUNNING,
        RUNNING_AND_PENDING
    }

    public H(Executor executor, d dVar, int i10) {
        this.f23821a = executor;
        this.f23822b = dVar;
        this.f23825e = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        O5.j jVar;
        int i10;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            jVar = this.f23826f;
            i10 = this.f23827g;
            this.f23826f = null;
            this.f23827g = 0;
            this.f23828h = f.RUNNING;
            this.f23830j = jUptimeMillis;
        }
        try {
            if (i(jVar, i10)) {
                this.f23822b.a(jVar, i10);
            }
        } finally {
            O5.j.p(jVar);
            g();
        }
    }

    private void e(long j10) {
        Runnable runnableA = P5.a.a(this.f23824d, "JobScheduler_enqueueJob");
        if (j10 > 0) {
            e.a().schedule(runnableA, j10, TimeUnit.MILLISECONDS);
        } else {
            runnableA.run();
        }
    }

    private void g() {
        long jMax;
        boolean z10;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                if (this.f23828h == f.RUNNING_AND_PENDING) {
                    jMax = Math.max(this.f23830j + ((long) this.f23825e), jUptimeMillis);
                    this.f23829i = jUptimeMillis;
                    this.f23828h = f.QUEUED;
                    z10 = true;
                } else {
                    this.f23828h = f.IDLE;
                    jMax = 0;
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            e(jMax - jUptimeMillis);
        }
    }

    private static boolean i(O5.j jVar, int i10) {
        return AbstractC1871c.e(i10) || AbstractC1871c.n(i10, 4) || O5.j.Y0(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.f23821a.execute(P5.a.a(this.f23823c, "JobScheduler_submitJob"));
    }

    public void c() {
        O5.j jVar;
        synchronized (this) {
            jVar = this.f23826f;
            this.f23826f = null;
            this.f23827g = 0;
        }
        O5.j.p(jVar);
    }

    public synchronized long f() {
        return this.f23830j - this.f23829i;
    }

    public boolean h() {
        long jMax;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                boolean z10 = false;
                if (!i(this.f23826f, this.f23827g)) {
                    return false;
                }
                int i10 = c.f23833a[this.f23828h.ordinal()];
                if (i10 != 1) {
                    if (i10 == 3) {
                        this.f23828h = f.RUNNING_AND_PENDING;
                    }
                    jMax = 0;
                } else {
                    jMax = Math.max(this.f23830j + ((long) this.f23825e), jUptimeMillis);
                    this.f23829i = jUptimeMillis;
                    this.f23828h = f.QUEUED;
                    z10 = true;
                }
                if (z10) {
                    e(jMax - jUptimeMillis);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean k(O5.j jVar, int i10) {
        O5.j jVar2;
        if (!i(jVar, i10)) {
            return false;
        }
        synchronized (this) {
            jVar2 = this.f23826f;
            this.f23826f = O5.j.c(jVar);
            this.f23827g = i10;
        }
        O5.j.p(jVar2);
        return true;
    }
}
