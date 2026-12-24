package p230oa;

import Fc.a;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p215na.C3028c;
import p262qc.E;

/* JADX INFO: compiled from: AudioFocusRequester.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Loa/h;", "", "Lkotlin/Function0;", "Lqc/E;", "audioFocusLostCallback", "<init>", "(LFc/a;)V", "Landroid/content/Context;", "context", "Landroid/media/AudioManager;", "e", "(Landroid/content/Context;)Landroid/media/AudioManager;", "", "focusChange", "d", "(I)V", "b", "(Landroid/content/Context;)V", "f", "a", "LFc/a;", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "audioFocusChangedListener", "Landroid/media/AudioFocusRequest;", "c", "Landroid/media/AudioFocusRequest;", "audioFocusRequest", "sie_ps-mobile-rn-party-core_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a<E> audioFocusLostCallback;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AudioManager.OnAudioFocusChangeListener audioFocusChangedListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final AudioFocusRequest audioFocusRequest;

    public h(a<E> audioFocusLostCallback) {
        l.g(audioFocusLostCallback, "audioFocusLostCallback");
        this.audioFocusLostCallback = audioFocusLostCallback;
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: oa.g
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i10) {
                h.c(this.f41748q, i10);
            }
        };
        this.audioFocusChangedListener = onAudioFocusChangeListener;
        AudioFocusRequest.Builder builder = new AudioFocusRequest.Builder(2);
        AudioAttributes.Builder builder2 = new AudioAttributes.Builder();
        builder2.setUsage(2);
        builder2.setContentType(1);
        builder.setAudioAttributes(builder2.build());
        builder.setOnAudioFocusChangeListener(onAudioFocusChangeListener);
        AudioFocusRequest audioFocusRequestBuild = builder.build();
        l.f(audioFocusRequestBuild, "run(...)");
        this.audioFocusRequest = audioFocusRequestBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(h hVar, int i10) {
        hVar.d(i10);
        if (i10 == -2) {
            hVar.audioFocusLostCallback.invoke();
        }
    }

    private final void d(int focusChange) {
        if (focusChange == -3) {
            C3028c.f40820a.a("AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK");
            return;
        }
        if (focusChange == -2) {
            C3028c.f40820a.a("AUDIOFOCUS_LOSS_TRANSIENT");
            return;
        }
        if (focusChange == -1) {
            C3028c.f40820a.a("AUDIOFOCUS_LOSS");
            return;
        }
        if (focusChange == 1) {
            C3028c.f40820a.a("AUDIOFOCUS_GAIN");
            return;
        }
        if (focusChange == 2) {
            C3028c.f40820a.a("AUDIOFOCUS_GAIN_TRANSIENT");
            return;
        }
        if (focusChange == 3) {
            C3028c.f40820a.a("AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK");
        } else if (focusChange != 4) {
            C3028c.f40820a.a("AUDIOFOCUS UNKNOWN");
        } else {
            C3028c.f40820a.a("AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE");
        }
    }

    private final AudioManager e(Context context) {
        Object systemService = context.getSystemService("audio");
        l.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return (AudioManager) systemService;
    }

    public final void b(Context context) {
        l.g(context, "context");
        try {
            int iRequestAudioFocus = e(context).requestAudioFocus(this.audioFocusRequest);
            if (iRequestAudioFocus == 0) {
                C3028c.f40820a.a("AUDIOFOCUS_REQUEST_FAILED");
            } else if (iRequestAudioFocus == 1) {
                C3028c.f40820a.a("AUDIOFOCUS_REQUEST_GRANTED");
            } else if (iRequestAudioFocus == 2) {
                C3028c.f40820a.a("AUDIOFOCUS_REQUEST_DELAYED");
            }
        } catch (Exception e10) {
            C3028c.f40820a.a(String.valueOf(e10.getMessage()));
        }
    }

    public final void f(Context context) {
        l.g(context, "context");
        try {
            e(context).abandonAudioFocusRequest(this.audioFocusRequest);
        } catch (Exception e10) {
            C3028c.f40820a.a(String.valueOf(e10.getMessage()));
        }
    }
}
