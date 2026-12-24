package E1;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import p037c1.C1774a;
import p037c1.C1786m;
import p037c1.RunnableC1784k;

/* JADX INFO: compiled from: PlaceholderSurface.java */
/* JADX INFO: loaded from: classes.dex */
public final class l extends Surface {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static int f1922w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static boolean f1923x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f1924q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final b f1925u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1926v;

    /* JADX INFO: compiled from: PlaceholderSurface.java */
    private static class b extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private RunnableC1784k f1927q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private Handler f1928u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private Error f1929v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private RuntimeException f1930w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private l f1931x;

        public b() {
            super("ExoPlayer:PlaceholderSurface");
        }

        private void b(int i10) throws C1786m.a {
            C1774a.f(this.f1927q);
            this.f1927q.h(i10);
            this.f1931x = new l(this, this.f1927q.g(), i10 != 0);
        }

        private void d() {
            C1774a.f(this.f1927q);
            this.f1927q.i();
        }

        public l a(int i10) {
            boolean z10;
            start();
            this.f1928u = new Handler(getLooper(), this);
            this.f1927q = new RunnableC1784k(this.f1928u);
            synchronized (this) {
                z10 = false;
                this.f1928u.obtainMessage(1, i10, 0).sendToTarget();
                while (this.f1931x == null && this.f1930w == null && this.f1929v == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z10 = true;
                    }
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f1930w;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f1929v;
            if (error == null) {
                return (l) C1774a.f(this.f1931x);
            }
            throw error;
        }

        public void c() {
            C1774a.f(this.f1928u);
            this.f1928u.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            try {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return true;
                    }
                    try {
                        d();
                    } catch (Throwable th) {
                        try {
                            p037c1.r.e("PlaceholderSurface", "Failed to release placeholder surface", th);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
                try {
                    b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (C1786m.a e10) {
                    p037c1.r.e("PlaceholderSurface", "Failed to initialize placeholder surface", e10);
                    this.f1930w = new IllegalStateException(e10);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e11) {
                    p037c1.r.e("PlaceholderSurface", "Failed to initialize placeholder surface", e11);
                    this.f1929v = e11;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e12) {
                    p037c1.r.e("PlaceholderSurface", "Failed to initialize placeholder surface", e12);
                    this.f1930w = e12;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th2) {
                synchronized (this) {
                    notify();
                    throw th2;
                }
            }
        }
    }

    private static int a(Context context) {
        if (C1786m.i(context)) {
            return C1786m.j() ? 1 : 2;
        }
        return 0;
    }

    public static synchronized boolean b(Context context) {
        try {
            if (!f1923x) {
                f1922w = a(context);
                f1923x = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1922w != 0;
    }

    public static l c(Context context, boolean z10) {
        C1774a.h(!z10 || b(context));
        return new b().a(z10 ? f1922w : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f1925u) {
            try {
                if (!this.f1926v) {
                    this.f1925u.c();
                    this.f1926v = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private l(b bVar, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.f1925u = bVar;
        this.f1924q = z10;
    }
}
