package p213n8;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class B implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f40753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f40754b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC3016f f40755c;

    public B(Executor executor, InterfaceC3016f interfaceC3016f) {
        this.f40753a = executor;
        this.f40755c = interfaceC3016f;
    }

    @Override // p213n8.I
    public final void b(AbstractC3022l abstractC3022l) {
        synchronized (this.f40754b) {
            try {
                if (this.f40755c == null) {
                    return;
                }
                this.f40753a.execute(new A(this, abstractC3022l));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
