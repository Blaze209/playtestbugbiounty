package Z7;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public class i extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Looper f12800a;

    public i(Looper looper) {
        super(looper);
        this.f12800a = Looper.getMainLooper();
    }

    public i(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f12800a = Looper.getMainLooper();
    }
}
