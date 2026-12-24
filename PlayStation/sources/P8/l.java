package P8;

import android.os.IBinder;
import com.google.android.play.core.review.internal.zze;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class l extends f {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ IBinder f7166u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ o f7167v;

    l(o oVar, IBinder iBinder) {
        this.f7167v = oVar;
        this.f7166u = iBinder;
    }

    @Override // P8.f
    public final void a() {
        this.f7167v.f7169q.f7183m = zze.h0(this.f7166u);
        p.n(this.f7167v.f7169q);
        this.f7167v.f7169q.f7177g = false;
        Iterator it = this.f7167v.f7169q.f7174d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f7167v.f7169q.f7174d.clear();
    }
}
