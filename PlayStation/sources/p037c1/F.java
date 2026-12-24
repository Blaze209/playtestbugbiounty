package p037c1;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: compiled from: SystemClock.java */
/* JADX INFO: loaded from: classes.dex */
public class F implements InterfaceC1778e {
    protected F() {
    }

    @Override // p037c1.InterfaceC1778e
    public long a() {
        return System.currentTimeMillis();
    }

    @Override // p037c1.InterfaceC1778e
    public long b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // p037c1.InterfaceC1778e
    public long c() {
        return System.nanoTime();
    }

    @Override // p037c1.InterfaceC1778e
    public long d() {
        return SystemClock.uptimeMillis();
    }

    @Override // p037c1.InterfaceC1778e
    public InterfaceC1787n e(Looper looper, Handler.Callback callback) {
        return new G(new Handler(looper, callback));
    }

    @Override // p037c1.InterfaceC1778e
    public void f() {
    }
}
