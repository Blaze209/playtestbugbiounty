package p213n8;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class O implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ N f40782q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ Callable f40783u;

    O(N n10, Callable callable) {
        this.f40782q = n10;
        this.f40783u = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f40782q.s(this.f40783u.call());
        } catch (Exception e10) {
            this.f40782q.r(e10);
        } catch (Throwable th) {
            this.f40782q.r(new RuntimeException(th));
        }
    }
}
