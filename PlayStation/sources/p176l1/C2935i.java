package p176l1;

import Z0.C1259c;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: renamed from: l1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2935i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f38905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f38906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f38907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f38908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BroadcastReceiver f38909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f38910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C2931e f38911g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C2936j f38912h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C1259c f38913i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f38914j;

    /* JADX INFO: renamed from: l1.i$b */
    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    private static final class b {
        public static void a(Context context, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            ((AudioManager) C1774a.f((AudioManager) context.getSystemService("audio"))).registerAudioDeviceCallback(audioDeviceCallback, handler);
        }

        public static void b(Context context, AudioDeviceCallback audioDeviceCallback) {
            ((AudioManager) C1774a.f((AudioManager) context.getSystemService("audio"))).unregisterAudioDeviceCallback(audioDeviceCallback);
        }
    }

    /* JADX INFO: renamed from: l1.i$c */
    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    private final class c extends AudioDeviceCallback {
        private c() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            C2935i c2935i = C2935i.this;
            c2935i.f(C2931e.f(c2935i.f38905a, C2935i.this.f38913i, C2935i.this.f38912h));
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (S.v(audioDeviceInfoArr, C2935i.this.f38912h)) {
                C2935i.this.f38912h = null;
            }
            C2935i c2935i = C2935i.this;
            c2935i.f(C2931e.f(c2935i.f38905a, C2935i.this.f38913i, C2935i.this.f38912h));
        }
    }

    /* JADX INFO: renamed from: l1.i$d */
    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    private final class d extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f38916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f38917b;

        public d(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.f38916a = contentResolver;
            this.f38917b = uri;
        }

        public void a() {
            this.f38916a.registerContentObserver(this.f38917b, false, this);
        }

        public void b() {
            this.f38916a.unregisterContentObserver(this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            C2935i c2935i = C2935i.this;
            c2935i.f(C2931e.f(c2935i.f38905a, C2935i.this.f38913i, C2935i.this.f38912h));
        }
    }

    /* JADX INFO: renamed from: l1.i$e */
    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    private final class e extends BroadcastReceiver {
        private e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            C2935i c2935i = C2935i.this;
            c2935i.f(C2931e.g(context, intent, c2935i.f38913i, C2935i.this.f38912h));
        }
    }

    /* JADX INFO: renamed from: l1.i$f */
    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    public interface f {
        void a(C2931e c2931e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    C2935i(Context context, f fVar, C1259c c1259c, C2936j c2936j) {
        Context applicationContext = context.getApplicationContext();
        this.f38905a = applicationContext;
        this.f38906b = (f) C1774a.f(fVar);
        this.f38913i = c1259c;
        this.f38912h = c2936j;
        Handler handlerF = S.F();
        this.f38907c = handlerF;
        int i10 = S.f22447a;
        Object[] objArr = 0;
        this.f38908d = i10 >= 23 ? new c() : null;
        this.f38909e = i10 >= 21 ? new e() : null;
        Uri uriJ = C2931e.j();
        this.f38910f = uriJ != null ? new d(handlerF, applicationContext.getContentResolver(), uriJ) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(C2931e c2931e) {
        if (!this.f38914j || c2931e.equals(this.f38911g)) {
            return;
        }
        this.f38911g = c2931e;
        this.f38906b.a(c2931e);
    }

    public C2931e g() {
        c cVar;
        if (this.f38914j) {
            return (C2931e) C1774a.f(this.f38911g);
        }
        this.f38914j = true;
        d dVar = this.f38910f;
        if (dVar != null) {
            dVar.a();
        }
        if (S.f22447a >= 23 && (cVar = this.f38908d) != null) {
            b.a(this.f38905a, cVar, this.f38907c);
        }
        C2931e c2931eG = C2931e.g(this.f38905a, this.f38909e != null ? this.f38905a.registerReceiver(this.f38909e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.f38907c) : null, this.f38913i, this.f38912h);
        this.f38911g = c2931eG;
        return c2931eG;
    }

    public void h(C1259c c1259c) {
        this.f38913i = c1259c;
        f(C2931e.f(this.f38905a, c1259c, this.f38912h));
    }

    public void i(AudioDeviceInfo audioDeviceInfo) {
        C2936j c2936j = this.f38912h;
        if (S.f(audioDeviceInfo, c2936j == null ? null : c2936j.f38920a)) {
            return;
        }
        C2936j c2936j2 = audioDeviceInfo != null ? new C2936j(audioDeviceInfo) : null;
        this.f38912h = c2936j2;
        f(C2931e.f(this.f38905a, this.f38913i, c2936j2));
    }

    public void j() {
        c cVar;
        if (this.f38914j) {
            this.f38911g = null;
            if (S.f22447a >= 23 && (cVar = this.f38908d) != null) {
                b.b(this.f38905a, cVar);
            }
            BroadcastReceiver broadcastReceiver = this.f38909e;
            if (broadcastReceiver != null) {
                this.f38905a.unregisterReceiver(broadcastReceiver);
            }
            d dVar = this.f38910f;
            if (dVar != null) {
                dVar.b();
            }
            this.f38914j = false;
        }
    }
}
