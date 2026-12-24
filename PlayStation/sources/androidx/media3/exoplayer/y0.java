package androidx.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: compiled from: WakeLockManager.java */
/* JADX INFO: loaded from: classes.dex */
final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f18203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PowerManager.WakeLock f18204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f18205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18206d;

    public y0(Context context) {
        this.f18203a = context.getApplicationContext();
    }

    @SuppressLint({"WakelockTimeout"})
    private void c() {
        PowerManager.WakeLock wakeLock = this.f18204b;
        if (wakeLock == null) {
            return;
        }
        if (this.f18205c && this.f18206d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public void a(boolean z10) {
        if (z10 && this.f18204b == null) {
            PowerManager powerManager = (PowerManager) this.f18203a.getSystemService("power");
            if (powerManager == null) {
                p037c1.r.i("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f18204b = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.f18205c = z10;
        c();
    }

    public void b(boolean z10) {
        this.f18206d = z10;
        c();
    }
}
