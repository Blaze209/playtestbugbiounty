package p213n8;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class F implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f40763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f40764b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC3018h f40765c;

    public F(Executor executor, InterfaceC3018h interfaceC3018h) {
        this.f40763a = executor;
        this.f40765c = interfaceC3018h;
    }

    @Override // p213n8.I
    public final void b(AbstractC3022l abstractC3022l) {
        if (abstractC3022l.o()) {
            synchronized (this.f40764b) {
                try {
                    if (this.f40765c == null) {
                        return;
                    }
                    this.f40763a.execute(new E(this, abstractC3022l));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
