package M2;

import androidx.work.WorkerParameters;
import androidx.work.impl.E;

/* JADX INFO: compiled from: StartWorkRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class u implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private E f5855q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private androidx.work.impl.v f5856u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private WorkerParameters.a f5857v;

    public u(E e10, androidx.work.impl.v vVar, WorkerParameters.a aVar) {
        this.f5855q = e10;
        this.f5856u = vVar;
        this.f5857v = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f5855q.s().q(this.f5856u, this.f5857v);
    }
}
