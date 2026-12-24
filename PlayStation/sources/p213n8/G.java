package p213n8;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class G implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ AbstractC3022l f40766q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ H f40767u;

    G(H h10, AbstractC3022l abstractC3022l) {
        this.f40767u = h10;
        this.f40766q = abstractC3022l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC3022l abstractC3022lA = this.f40767u.f40769b.a(this.f40766q.k());
            if (abstractC3022lA == null) {
                this.f40767u.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            H h10 = this.f40767u;
            Executor executor = C3024n.f40787b;
            abstractC3022lA.f(executor, h10);
            abstractC3022lA.d(executor, this.f40767u);
            abstractC3022lA.a(executor, this.f40767u);
        } catch (CancellationException unused) {
            this.f40767u.a();
        } catch (C3020j e10) {
            if (e10.getCause() instanceof Exception) {
                this.f40767u.onFailure((Exception) e10.getCause());
            } else {
                this.f40767u.onFailure(e10);
            }
        } catch (Exception e11) {
            this.f40767u.onFailure(e11);
        }
    }
}
