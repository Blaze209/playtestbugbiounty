package Z3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: ResourceRecycler.java */
/* JADX INFO: loaded from: classes.dex */
class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f12708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f12709b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: compiled from: ResourceRecycler.java */
    private static final class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((v) message.obj).recycle();
            return true;
        }
    }

    y() {
    }

    synchronized void a(v<?> vVar, boolean z10) {
        try {
            if (this.f12708a || z10) {
                this.f12709b.obtainMessage(1, vVar).sendToTarget();
            } else {
                this.f12708a = true;
                vVar.recycle();
                this.f12708a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
