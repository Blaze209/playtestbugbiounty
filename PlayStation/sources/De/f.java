package De;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: compiled from: HandlerPoster.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends Handler implements l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final k f1719q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f1720u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final c f1721v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1722w;

    public f(c cVar, Looper looper, int i10) {
        super(looper);
        this.f1721v = cVar;
        this.f1720u = i10;
        this.f1719q = new k();
    }

    @Override // De.l
    public void a(q qVar, Object obj) {
        j jVarA = j.a(qVar, obj);
        synchronized (this) {
            try {
                this.f1719q.a(jVarA);
                if (!this.f1722w) {
                    this.f1722w = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new e("Could not send handler message");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                j jVarB = this.f1719q.b();
                if (jVarB == null) {
                    synchronized (this) {
                        jVarB = this.f1719q.b();
                        if (jVarB == null) {
                            this.f1722w = false;
                            return;
                        }
                    }
                }
                this.f1721v.g(jVarB);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f1720u);
            if (!sendMessage(obtainMessage())) {
                throw new e("Could not send handler message");
            }
            this.f1722w = true;
        } catch (Throwable th) {
            this.f1722w = false;
            throw th;
        }
    }
}
