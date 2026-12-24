package p213n8;

import M7.C0860j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ AbstractC3022l f40756q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ D f40757u;

    C(D d10, AbstractC3022l abstractC3022l) {
        this.f40757u = d10;
        this.f40756q = abstractC3022l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f40757u.f40759b) {
            try {
                D d10 = this.f40757u;
                if (d10.f40760c != null) {
                    d10.f40760c.onFailure((Exception) C0860j.l(this.f40756q.j()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
