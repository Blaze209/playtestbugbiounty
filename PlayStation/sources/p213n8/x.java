package p213n8;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class x<TResult, TContinuationResult> implements InterfaceC3018h<TContinuationResult>, InterfaceC3017g, InterfaceC3015e, I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f40798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC3013c f40799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N f40800c;

    public x(Executor executor, InterfaceC3013c interfaceC3013c, N n10) {
        this.f40798a = executor;
        this.f40799b = interfaceC3013c;
        this.f40800c = n10;
    }

    @Override // p213n8.InterfaceC3015e
    public final void a() {
        this.f40800c.t();
    }

    @Override // p213n8.I
    public final void b(AbstractC3022l abstractC3022l) {
        this.f40798a.execute(new w(this, abstractC3022l));
    }

    @Override // p213n8.InterfaceC3017g
    public final void onFailure(Exception exc) {
        this.f40800c.r(exc);
    }

    @Override // p213n8.InterfaceC3018h
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f40800c.s(tcontinuationresult);
    }
}
