package p230oa;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: AudioManagerFacade.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u000bJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u000bJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u000bR\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001c¨\u0006\u001e"}, d2 = {"Loa/i;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/media/AudioManager;", "c", "(Landroid/content/Context;)Landroid/media/AudioManager;", "Lqc/E;", "i", "()V", "", "enable", "b", "(Z)V", "f", "a", "", "flags", "", "Landroid/media/AudioDeviceInfo;", "d", "(I)[Landroid/media/AudioDeviceInfo;", "e", "()Z", "g", "h", "Landroid/media/AudioManager;", "audioManager", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AudioManager audioManager;

    public i(Context context) {
        l.g(context, "context");
        this.audioManager = c(context);
    }

    private final AudioManager c(Context context) {
        Object systemService = context.getSystemService("audio");
        l.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return (AudioManager) systemService;
    }

    public final void a() {
        this.audioManager.setSpeakerphoneOn(false);
        this.audioManager.setMode(0);
    }

    public final void b(boolean enable) {
        this.audioManager.setSpeakerphoneOn(enable);
    }

    public final AudioDeviceInfo[] d(int flags) {
        AudioDeviceInfo[] devices = this.audioManager.getDevices(flags);
        l.f(devices, "getDevices(...)");
        return devices;
    }

    public final boolean e() {
        return this.audioManager.isSpeakerphoneOn();
    }

    public final void f() {
        this.audioManager.setMode(3);
    }

    public final void g() {
        if (this.audioManager.isBluetoothScoOn()) {
            return;
        }
        this.audioManager.startBluetoothSco();
    }

    public final void h() {
        if (this.audioManager.isBluetoothScoOn()) {
            this.audioManager.stopBluetoothSco();
        }
    }

    public final void i() {
        AudioManager audioManager = this.audioManager;
        audioManager.setSpeakerphoneOn(!audioManager.isSpeakerphoneOn());
    }
}
