package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: renamed from: androidx.media3.exoplayer.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
/* JADX INFO: loaded from: classes.dex */
final class C1450a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f17548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RunnableC0231a f17549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17550c;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
    private final class RunnableC0231a extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final b f17551q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final Handler f17552u;

        public RunnableC0231a(Handler handler, b bVar) {
            this.f17552u = handler;
            this.f17551q = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f17552u.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C1450a.this.f17550c) {
                this.f17551q.s();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.a$b */
    /* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
    public interface b {
        void s();
    }

    public C1450a(Context context, Handler handler, b bVar) {
        this.f17548a = context.getApplicationContext();
        this.f17549b = new RunnableC0231a(handler, bVar);
    }

    public void b(boolean z10) {
        if (z10 && !this.f17550c) {
            this.f17548a.registerReceiver(this.f17549b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f17550c = true;
        } else {
            if (z10 || !this.f17550c) {
                return;
            }
            this.f17548a.unregisterReceiver(this.f17549b);
            this.f17550c = false;
        }
    }
}
