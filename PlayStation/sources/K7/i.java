package K7;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class i extends p011a8.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0797c f5032b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(C0797c c0797c, Looper looper) {
        super(looper);
        this.f5032b = c0797c;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        C0797c.g(this.f5032b, message);
    }
}
