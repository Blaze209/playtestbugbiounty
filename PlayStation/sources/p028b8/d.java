package p028b8;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class d extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Looper f21955a;

    public d(Looper looper) {
        super(looper);
        this.f21955a = Looper.getMainLooper();
    }

    public d(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f21955a = Looper.getMainLooper();
    }
}
