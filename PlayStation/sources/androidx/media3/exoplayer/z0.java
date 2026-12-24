package androidx.media3.exoplayer;

import android.content.Context;
import android.net.wifi.WifiManager;

/* JADX INFO: compiled from: WifiLockManager.java */
/* JADX INFO: loaded from: classes.dex */
final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f18208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WifiManager.WifiLock f18209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f18210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18211d;

    public z0(Context context) {
        this.f18208a = context.getApplicationContext();
    }

    private void c() {
        WifiManager.WifiLock wifiLock = this.f18209b;
        if (wifiLock == null) {
            return;
        }
        if (this.f18210c && this.f18211d) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    public void a(boolean z10) {
        if (z10 && this.f18209b == null) {
            WifiManager wifiManager = (WifiManager) this.f18208a.getApplicationContext().getSystemService("wifi");
            if (wifiManager == null) {
                p037c1.r.i("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f18209b = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.f18210c = z10;
        c();
    }

    public void b(boolean z10) {
        this.f18211d = z10;
        c();
    }
}
