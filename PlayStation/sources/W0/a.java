package W0;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.SystemClock;
import android.text.format.DateUtils;
import androidx.core.os.k;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AsyncTaskLoader.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<D> extends c<D> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Executor f10190i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile a<D>.RunnableC0147a f10191j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile a<D>.RunnableC0147a f10192k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f10193l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f10194m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Handler f10195n;

    /* JADX INFO: renamed from: W0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncTaskLoader.java */
    final class RunnableC0147a extends d<D> implements Runnable {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        boolean f10196y;

        RunnableC0147a() {
        }

        @Override // W0.d
        protected D b() {
            try {
                return (D) a.this.I();
            } catch (k e10) {
                if (f()) {
                    return null;
                }
                throw e10;
            }
        }

        @Override // W0.d
        protected void g(D d10) {
            a.this.B(this, d10);
        }

        @Override // W0.d
        protected void h(D d10) {
            a.this.C(this, d10);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10196y = false;
            a.this.D();
        }
    }

    public a(Context context) {
        super(context);
        this.f10194m = -10000L;
    }

    void B(a<D>.RunnableC0147a runnableC0147a, D d10) {
        H(d10);
        if (this.f10192k == runnableC0147a) {
            v();
            this.f10194m = SystemClock.uptimeMillis();
            this.f10192k = null;
            e();
            D();
        }
    }

    void C(a<D>.RunnableC0147a runnableC0147a, D d10) {
        if (this.f10191j != runnableC0147a) {
            B(runnableC0147a, d10);
            return;
        }
        if (j()) {
            H(d10);
            return;
        }
        c();
        this.f10194m = SystemClock.uptimeMillis();
        this.f10191j = null;
        f(d10);
    }

    void D() {
        if (this.f10192k != null || this.f10191j == null) {
            return;
        }
        if (this.f10191j.f10196y) {
            this.f10191j.f10196y = false;
            this.f10195n.removeCallbacks(this.f10191j);
        }
        if (this.f10193l > 0 && SystemClock.uptimeMillis() < this.f10194m + this.f10193l) {
            this.f10191j.f10196y = true;
            this.f10195n.postAtTime(this.f10191j, this.f10194m + this.f10193l);
        } else {
            if (this.f10190i == null) {
                this.f10190i = E();
            }
            this.f10191j.c(this.f10190i);
        }
    }

    protected Executor E() {
        return AsyncTask.THREAD_POOL_EXECUTOR;
    }

    public boolean F() {
        return this.f10192k != null;
    }

    public abstract D G();

    protected D I() {
        return G();
    }

    @Override // W0.c
    @Deprecated
    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        super.g(str, fileDescriptor, printWriter, strArr);
        if (this.f10191j != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f10191j);
            printWriter.print(" waiting=");
            printWriter.println(this.f10191j.f10196y);
        }
        if (this.f10192k != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f10192k);
            printWriter.print(" waiting=");
            printWriter.println(this.f10192k.f10196y);
        }
        if (this.f10193l != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            printWriter.print(DateUtils.formatElapsedTime(timeUnit.toSeconds(this.f10193l)));
            printWriter.print(" mLastLoadCompleteTime=");
            if (this.f10194m == -10000) {
                str2 = "--";
            } else {
                str2 = "-" + DateUtils.formatElapsedTime(timeUnit.toSeconds(SystemClock.uptimeMillis() - this.f10194m));
            }
            printWriter.print(str2);
            printWriter.println();
        }
    }

    @Override // W0.c
    protected boolean n() {
        if (this.f10191j == null) {
            return false;
        }
        if (!l()) {
            o();
        }
        if (this.f10192k != null) {
            if (this.f10191j.f10196y) {
                this.f10191j.f10196y = false;
                this.f10195n.removeCallbacks(this.f10191j);
            }
            this.f10191j = null;
            return false;
        }
        if (this.f10191j.f10196y) {
            this.f10191j.f10196y = false;
            this.f10195n.removeCallbacks(this.f10191j);
            this.f10191j = null;
            return false;
        }
        boolean zA = this.f10191j.a(false);
        if (zA) {
            this.f10192k = this.f10191j;
            A();
        }
        this.f10191j = null;
        return zA;
    }

    @Override // W0.c
    protected void p() {
        super.p();
        b();
        this.f10191j = new RunnableC0147a();
        D();
    }

    public void A() {
    }

    public void H(D d10) {
    }
}
