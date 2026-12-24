package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import p037c1.C1774a;

/* JADX INFO: compiled from: StreamVolumeManager.java */
/* JADX INFO: loaded from: classes.dex */
final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f18190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f18191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f18192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AudioManager f18193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f18194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f18195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f18196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f18197h;

    /* JADX INFO: compiled from: StreamVolumeManager.java */
    public interface b {
        void G(int i10, boolean z10);

        void p(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: StreamVolumeManager.java */
    final class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = w0.this.f18191b;
            final w0 w0Var = w0.this;
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.x0
                @Override // java.lang.Runnable
                public final void run() {
                    w0.b(w0Var);
                }
            });
        }
    }

    public w0(Context context, Handler handler, b bVar) {
        Context applicationContext = context.getApplicationContext();
        this.f18190a = applicationContext;
        this.f18191b = handler;
        this.f18192c = bVar;
        AudioManager audioManager = (AudioManager) C1774a.j((AudioManager) applicationContext.getSystemService("audio"));
        this.f18193d = audioManager;
        this.f18195f = 3;
        this.f18196g = h(audioManager, 3);
        this.f18197h = f(audioManager, this.f18195f);
        c cVar = new c();
        try {
            applicationContext.registerReceiver(cVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f18194e = cVar;
        } catch (RuntimeException e10) {
            p037c1.r.j("StreamVolumeManager", "Error registering stream volume receiver", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void b(w0 w0Var) {
        w0Var.o();
    }

    private static boolean f(AudioManager audioManager, int i10) {
        if (p037c1.S.f22447a >= 23) {
            return audioManager.isStreamMute(i10);
        }
        return h(audioManager, i10) == 0;
    }

    private static int h(AudioManager audioManager, int i10) {
        try {
            return audioManager.getStreamVolume(i10);
        } catch (RuntimeException e10) {
            p037c1.r.j("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i10, e10);
            return audioManager.getStreamMaxVolume(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        int iH = h(this.f18193d, this.f18195f);
        boolean zF = f(this.f18193d, this.f18195f);
        if (this.f18196g == iH && this.f18197h == zF) {
            return;
        }
        this.f18196g = iH;
        this.f18197h = zF;
        this.f18192c.G(iH, zF);
    }

    public void c(int i10) {
        if (this.f18196g <= e()) {
            return;
        }
        this.f18193d.adjustStreamVolume(this.f18195f, -1, i10);
        o();
    }

    public int d() {
        return this.f18193d.getStreamMaxVolume(this.f18195f);
    }

    public int e() {
        if (p037c1.S.f22447a >= 28) {
            return this.f18193d.getStreamMinVolume(this.f18195f);
        }
        return 0;
    }

    public int g() {
        return this.f18196g;
    }

    public void i(int i10) {
        if (this.f18196g >= d()) {
            return;
        }
        this.f18193d.adjustStreamVolume(this.f18195f, 1, i10);
        o();
    }

    public boolean j() {
        return this.f18197h;
    }

    public void k() {
        c cVar = this.f18194e;
        if (cVar != null) {
            try {
                this.f18190a.unregisterReceiver(cVar);
            } catch (RuntimeException e10) {
                p037c1.r.j("StreamVolumeManager", "Error unregistering stream volume receiver", e10);
            }
            this.f18194e = null;
        }
    }

    public void l(boolean z10, int i10) {
        if (p037c1.S.f22447a >= 23) {
            this.f18193d.adjustStreamVolume(this.f18195f, z10 ? -100 : 100, i10);
        } else {
            this.f18193d.setStreamMute(this.f18195f, z10);
        }
        o();
    }

    public void m(int i10) {
        if (this.f18195f == i10) {
            return;
        }
        this.f18195f = i10;
        o();
        this.f18192c.p(i10);
    }

    public void n(int i10, int i11) {
        if (i10 < e() || i10 > d()) {
            return;
        }
        this.f18193d.setStreamVolume(this.f18195f, i10, i11);
        o();
    }
}
