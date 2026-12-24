package M2;

import androidx.work.impl.E;

/* JADX INFO: compiled from: StopWorkRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class v implements Runnable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f5858w = G2.i.i("StopWorkRunnable");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final E f5859q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final androidx.work.impl.v f5860u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f5861v;

    public v(E e10, androidx.work.impl.v vVar, boolean z10) {
        this.f5859q = e10;
        this.f5860u = vVar;
        this.f5861v = z10;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zT = this.f5861v ? this.f5859q.s().t(this.f5860u) : this.f5859q.s().u(this.f5860u);
        G2.i.e().a(f5858w, "StopWorkRunnable for " + this.f5860u.getId().getWorkSpecId() + "; Processor.stopWork = " + zT);
    }
}
