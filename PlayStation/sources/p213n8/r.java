package p213n8;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class r<T> implements s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f40789a = new CountDownLatch(1);

    /* synthetic */ r(q qVar) {
    }

    @Override // p213n8.InterfaceC3015e
    public final void a() {
        this.f40789a.countDown();
    }

    public final void b() throws InterruptedException {
        this.f40789a.await();
    }

    public final boolean c(long j10, TimeUnit timeUnit) {
        return this.f40789a.await(j10, timeUnit);
    }

    @Override // p213n8.InterfaceC3017g
    public final void onFailure(Exception exc) {
        this.f40789a.countDown();
    }

    @Override // p213n8.InterfaceC3018h
    public final void onSuccess(T t10) {
        this.f40789a.countDown();
    }
}
