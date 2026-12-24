package P8;

import p213n8.C3023m;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C3023m f7159q;

    f() {
        this.f7159q = null;
    }

    protected abstract void a();

    final C3023m b() {
        return this.f7159q;
    }

    public final void c(Exception exc) {
        C3023m c3023m = this.f7159q;
        if (c3023m != null) {
            c3023m.d(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e10) {
            c(e10);
        }
    }

    public f(C3023m c3023m) {
        this.f7159q = c3023m;
    }
}
