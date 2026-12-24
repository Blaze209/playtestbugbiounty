package p213n8;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class z implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f40802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f40803b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC3015e f40804c;

    public z(Executor executor, InterfaceC3015e interfaceC3015e) {
        this.f40802a = executor;
        this.f40804c = interfaceC3015e;
    }

    @Override // p213n8.I
    public final void b(AbstractC3022l abstractC3022l) {
        if (abstractC3022l.m()) {
            synchronized (this.f40803b) {
                try {
                    if (this.f40804c == null) {
                        return;
                    }
                    this.f40802a.execute(new y(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
