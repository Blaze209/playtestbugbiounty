package p213n8;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class w implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ AbstractC3022l f40796q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ x f40797u;

    w(x xVar, AbstractC3022l abstractC3022l) {
        this.f40797u = xVar;
        this.f40796q = abstractC3022l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC3022l abstractC3022l = (AbstractC3022l) this.f40797u.f40799b.a(this.f40796q);
            if (abstractC3022l == null) {
                this.f40797u.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            x xVar = this.f40797u;
            Executor executor = C3024n.f40787b;
            abstractC3022l.f(executor, xVar);
            abstractC3022l.d(executor, this.f40797u);
            abstractC3022l.a(executor, this.f40797u);
        } catch (C3020j e10) {
            if (e10.getCause() instanceof Exception) {
                this.f40797u.f40800c.r((Exception) e10.getCause());
            } else {
                this.f40797u.f40800c.r(e10);
            }
        } catch (Exception e11) {
            this.f40797u.f40800c.r(e11);
        }
    }
}
