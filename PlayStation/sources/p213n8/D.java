package p213n8;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class D implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f40758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f40759b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC3017g f40760c;

    public D(Executor executor, InterfaceC3017g interfaceC3017g) {
        this.f40758a = executor;
        this.f40760c = interfaceC3017g;
    }

    @Override // p213n8.I
    public final void b(AbstractC3022l abstractC3022l) {
        if (abstractC3022l.o() || abstractC3022l.m()) {
            return;
        }
        synchronized (this.f40759b) {
            try {
                if (this.f40760c == null) {
                    return;
                }
                this.f40758a.execute(new C(this, abstractC3022l));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
