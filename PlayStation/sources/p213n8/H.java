package p213n8;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class H<TResult, TContinuationResult> implements InterfaceC3018h<TContinuationResult>, InterfaceC3017g, InterfaceC3015e, I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f40768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC3021k f40769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N f40770c;

    public H(Executor executor, InterfaceC3021k interfaceC3021k, N n10) {
        this.f40768a = executor;
        this.f40769b = interfaceC3021k;
        this.f40770c = n10;
    }

    @Override // p213n8.InterfaceC3015e
    public final void a() {
        this.f40770c.t();
    }

    @Override // p213n8.I
    public final void b(AbstractC3022l abstractC3022l) {
        this.f40768a.execute(new G(this, abstractC3022l));
    }

    @Override // p213n8.InterfaceC3017g
    public final void onFailure(Exception exc) {
        this.f40770c.r(exc);
    }

    @Override // p213n8.InterfaceC3018h
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f40770c.s(tcontinuationresult);
    }
}
