package p213n8;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class v implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f40793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC3013c f40794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N f40795c;

    public v(Executor executor, InterfaceC3013c interfaceC3013c, N n10) {
        this.f40793a = executor;
        this.f40794b = interfaceC3013c;
        this.f40795c = n10;
    }

    @Override // p213n8.I
    public final void b(AbstractC3022l abstractC3022l) {
        this.f40793a.execute(new u(this, abstractC3022l));
    }
}
