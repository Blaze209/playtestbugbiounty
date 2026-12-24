package C1;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import p037c1.C1774a;
import p037c1.J;
import p037c1.S;
import p037c1.r;

/* JADX INFO: compiled from: Loader.java */
/* JADX INFO: loaded from: classes.dex */
public final class l implements m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f1224d = h(false, -9223372036854775807L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f1225e = h(true, -9223372036854775807L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f1226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f1227g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f1228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d<? extends e> f1229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOException f1230c;

    /* JADX INFO: compiled from: Loader.java */
    public interface b<T extends e> {
        void j(T t10, long j10, long j11, boolean z10);

        c p(T t10, long j10, long j11, IOException iOException, int i10);

        void q(T t10, long j10, long j11);
    }

    /* JADX INFO: compiled from: Loader.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f1231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f1232b;

        public boolean c() {
            int i10 = this.f1231a;
            return i10 == 0 || i10 == 1;
        }

        private c(int i10, long j10) {
            this.f1231a = i10;
            this.f1232b = j10;
        }
    }

    /* JADX INFO: compiled from: Loader.java */
    @SuppressLint({"HandlerLeak"})
    private final class d<T extends e> extends Handler implements Runnable {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private boolean f1233A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private volatile boolean f1234B;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f1236q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final T f1237u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final long f1238v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private b<T> f1239w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private IOException f1240x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f1241y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private Thread f1242z;

        public d(Looper looper, T t10, b<T> bVar, int i10, long j10) {
            super(looper);
            this.f1237u = t10;
            this.f1239w = bVar;
            this.f1236q = i10;
            this.f1238v = j10;
        }

        private void b() {
            this.f1240x = null;
            l.this.f1228a.execute((Runnable) C1774a.f(l.this.f1229b));
        }

        private void c() {
            l.this.f1229b = null;
        }

        private long d() {
            return Math.min((this.f1241y - 1) * 1000, 5000);
        }

        public void a(boolean z10) {
            this.f1234B = z10;
            this.f1240x = null;
            if (hasMessages(1)) {
                this.f1233A = true;
                removeMessages(1);
                if (!z10) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f1233A = true;
                        this.f1237u.c();
                        Thread thread = this.f1242z;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z10) {
                c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) C1774a.f(this.f1239w)).j(this.f1237u, jElapsedRealtime, jElapsedRealtime - this.f1238v, true);
                this.f1239w = null;
            }
        }

        public void e(int i10) throws IOException {
            IOException iOException = this.f1240x;
            if (iOException != null && this.f1241y > i10) {
                throw iOException;
            }
        }

        public void f(long j10) {
            C1774a.h(l.this.f1229b == null);
            l.this.f1229b = this;
            if (j10 > 0) {
                sendEmptyMessageDelayed(1, j10);
            } else {
                b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f1234B) {
                return;
            }
            int i10 = message.what;
            if (i10 == 1) {
                b();
                return;
            }
            if (i10 == 4) {
                throw ((Error) message.obj);
            }
            c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = jElapsedRealtime - this.f1238v;
            b bVar = (b) C1774a.f(this.f1239w);
            if (this.f1233A) {
                bVar.j(this.f1237u, jElapsedRealtime, j10, false);
                return;
            }
            int i11 = message.what;
            if (i11 == 2) {
                try {
                    bVar.q(this.f1237u, jElapsedRealtime, j10);
                    return;
                } catch (RuntimeException e10) {
                    r.e("LoadTask", "Unexpected exception handling load completed", e10);
                    l.this.f1230c = new h(e10);
                    return;
                }
            }
            if (i11 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f1240x = iOException;
            int i12 = this.f1241y + 1;
            this.f1241y = i12;
            c cVarP = bVar.p(this.f1237u, jElapsedRealtime, j10, iOException, i12);
            if (cVarP.f1231a == 3) {
                l.this.f1230c = this.f1240x;
            } else if (cVarP.f1231a != 2) {
                if (cVarP.f1231a == 1) {
                    this.f1241y = 1;
                }
                f(cVarP.f1232b != -9223372036854775807L ? cVarP.f1232b : d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            try {
                synchronized (this) {
                    z10 = this.f1233A;
                    this.f1242z = Thread.currentThread();
                }
                if (!z10) {
                    J.a("load:" + this.f1237u.getClass().getSimpleName());
                    try {
                        this.f1237u.b();
                        J.b();
                    } catch (Throwable th) {
                        J.b();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f1242z = null;
                    Thread.interrupted();
                }
                if (this.f1234B) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e10) {
                if (this.f1234B) {
                    return;
                }
                obtainMessage(3, e10).sendToTarget();
            } catch (Error e11) {
                if (!this.f1234B) {
                    r.e("LoadTask", "Unexpected error loading stream", e11);
                    obtainMessage(4, e11).sendToTarget();
                }
                throw e11;
            } catch (Exception e12) {
                if (this.f1234B) {
                    return;
                }
                r.e("LoadTask", "Unexpected exception loading stream", e12);
                obtainMessage(3, new h(e12)).sendToTarget();
            } catch (OutOfMemoryError e13) {
                if (this.f1234B) {
                    return;
                }
                r.e("LoadTask", "OutOfMemory error loading stream", e13);
                obtainMessage(3, new h(e13)).sendToTarget();
            }
        }
    }

    /* JADX INFO: compiled from: Loader.java */
    public interface e {
        void b();

        void c();
    }

    /* JADX INFO: compiled from: Loader.java */
    public interface f {
        void i();
    }

    /* JADX INFO: compiled from: Loader.java */
    private static final class g implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final f f1243q;

        public g(f fVar) {
            this.f1243q = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1243q.i();
        }
    }

    /* JADX INFO: compiled from: Loader.java */
    public static final class h extends IOException {
        public h(Throwable th) {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Unexpected ");
            sb2.append(th.getClass().getSimpleName());
            if (th.getMessage() != null) {
                str = ": " + th.getMessage();
            } else {
                str = "";
            }
            sb2.append(str);
            super(sb2.toString(), th);
        }
    }

    static {
        long j10 = -9223372036854775807L;
        f1226f = new c(2, j10);
        f1227g = new c(3, j10);
    }

    public l(String str) {
        this.f1228a = S.d1("ExoPlayer:Loader:" + str);
    }

    public static c h(boolean z10, long j10) {
        return new c(z10 ? 1 : 0, j10);
    }

    @Override // C1.m
    public void a() throws IOException {
        k(Integer.MIN_VALUE);
    }

    public void f() {
        ((d) C1774a.j(this.f1229b)).a(false);
    }

    public void g() {
        this.f1230c = null;
    }

    public boolean i() {
        return this.f1230c != null;
    }

    public boolean j() {
        return this.f1229b != null;
    }

    public void k(int i10) throws IOException {
        IOException iOException = this.f1230c;
        if (iOException != null) {
            throw iOException;
        }
        d<? extends e> dVar = this.f1229b;
        if (dVar != null) {
            if (i10 == Integer.MIN_VALUE) {
                i10 = dVar.f1236q;
            }
            dVar.e(i10);
        }
    }

    public void l() {
        m(null);
    }

    public void m(f fVar) {
        d<? extends e> dVar = this.f1229b;
        if (dVar != null) {
            dVar.a(true);
        }
        if (fVar != null) {
            this.f1228a.execute(new g(fVar));
        }
        this.f1228a.shutdown();
    }

    public <T extends e> long n(T t10, b<T> bVar, int i10) {
        Looper looper = (Looper) C1774a.j(Looper.myLooper());
        this.f1230c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, t10, bVar, i10, jElapsedRealtime).f(0L);
        return jElapsedRealtime;
    }
}
