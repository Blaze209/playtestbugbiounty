package U7;

import android.os.Process;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class c implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Runnable f9527q;

    public c(Runnable runnable, int i10) {
        this.f9527q = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(0);
        this.f9527q.run();
    }
}
