package androidx.core.os;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: CancellationSignal.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f16249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f16250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f16251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16252d;

    /* JADX INFO: compiled from: CancellationSignal.java */
    public interface a {
        void onCancel();
    }

    private void d() {
        while (this.f16252d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f16249a) {
                    return;
                }
                this.f16249a = true;
                this.f16252d = true;
                a aVar = this.f16250b;
                Object obj = this.f16251c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f16252d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f16252d = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Object b() {
        Object obj;
        synchronized (this) {
            try {
                if (this.f16251c == null) {
                    CancellationSignal cancellationSignal = new CancellationSignal();
                    this.f16251c = cancellationSignal;
                    if (this.f16249a) {
                        cancellationSignal.cancel();
                    }
                }
                obj = this.f16251c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public void c(a aVar) {
        synchronized (this) {
            try {
                d();
                if (this.f16250b == aVar) {
                    return;
                }
                this.f16250b = aVar;
                if (this.f16249a && aVar != null) {
                    aVar.onCancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
