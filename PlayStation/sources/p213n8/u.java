package p213n8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class u implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ AbstractC3022l f40791q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ v f40792u;

    u(v vVar, AbstractC3022l abstractC3022l) {
        this.f40792u = vVar;
        this.f40791q = abstractC3022l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f40791q.m()) {
            this.f40792u.f40795c.t();
            return;
        }
        try {
            this.f40792u.f40795c.s(this.f40792u.f40794b.a(this.f40791q));
        } catch (C3020j e10) {
            if (e10.getCause() instanceof Exception) {
                this.f40792u.f40795c.r((Exception) e10.getCause());
            } else {
                this.f40792u.f40795c.r(e10);
            }
        } catch (Exception e11) {
            this.f40792u.f40795c.r(e11);
        }
    }
}
