package p176l1;

import Z0.C1259c;
import Z0.C1276u;
import Z0.I;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: DefaultAudioOffloadSupportProvider.java */
/* JADX INFO: loaded from: classes.dex */
public final class D implements M.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f38718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f38719b;

    /* JADX INFO: compiled from: DefaultAudioOffloadSupportProvider.java */
    private static final class a {
        public static C2937k a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
            return !AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes) ? C2937k.f38921d : new C2937k.b().e(true).g(z10).d();
        }
    }

    /* JADX INFO: compiled from: DefaultAudioOffloadSupportProvider.java */
    private static final class b {
        public static C2937k a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
            if (playbackOffloadSupport == 0) {
                return C2937k.f38921d;
            }
            return new C2937k.b().e(true).f(S.f22447a > 32 && playbackOffloadSupport == 2).g(z10).d();
        }
    }

    public D(Context context) {
        this.f38718a = context;
    }

    private boolean b(Context context) {
        AudioManager audioManager;
        Boolean bool = this.f38719b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null || (audioManager = (AudioManager) context.getSystemService("audio")) == null) {
            this.f38719b = Boolean.FALSE;
        } else {
            String parameters = audioManager.getParameters("offloadVariableRateSupported");
            this.f38719b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
        }
        return this.f38719b.booleanValue();
    }

    @Override // l1.M.d
    public C2937k a(C1276u c1276u, C1259c c1259c) {
        C1774a.f(c1276u);
        C1774a.f(c1259c);
        int i10 = S.f22447a;
        if (i10 < 29 || c1276u.f12314C == -1) {
            return C2937k.f38921d;
        }
        boolean zB = b(this.f38718a);
        int iF = I.f((String) C1774a.f(c1276u.f12337n), c1276u.f12333j);
        if (iF == 0 || i10 < S.O(iF)) {
            return C2937k.f38921d;
        }
        int iR = S.R(c1276u.f12313B);
        if (iR == 0) {
            return C2937k.f38921d;
        }
        try {
            AudioFormat audioFormatQ = S.Q(c1276u.f12314C, iR, iF);
            return i10 >= 31 ? b.a(audioFormatQ, c1259c.b().f12096a, zB) : a.a(audioFormatQ, c1259c.b().f12096a, zB);
        } catch (IllegalArgumentException unused) {
            return C2937k.f38921d;
        }
    }
}
