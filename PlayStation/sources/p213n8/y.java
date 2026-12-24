package p213n8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class y implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ z f40801q;

    y(z zVar) {
        this.f40801q = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f40801q.f40803b) {
            try {
                z zVar = this.f40801q;
                if (zVar.f40804c != null) {
                    zVar.f40804c.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
