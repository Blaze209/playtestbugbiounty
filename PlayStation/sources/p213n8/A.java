package p213n8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class A implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ AbstractC3022l f40751q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ B f40752u;

    A(B b10, AbstractC3022l abstractC3022l) {
        this.f40752u = b10;
        this.f40751q = abstractC3022l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f40752u.f40754b) {
            try {
                B b10 = this.f40752u;
                if (b10.f40755c != null) {
                    b10.f40755c.a(this.f40751q);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
