package P8;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class o implements ServiceConnection {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ p f7169q;

    /* synthetic */ o(p pVar, n nVar) {
        this.f7169q = pVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f7169q.f7172b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        p pVar = this.f7169q;
        pVar.c().post(new l(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f7169q.f7172b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        p pVar = this.f7169q;
        pVar.c().post(new m(this));
    }
}
