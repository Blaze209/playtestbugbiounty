package p020b0;

import android.media.MediaCodecInfo;
import java.util.Objects;

/* JADX INFO: renamed from: b0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioEncoderInfoImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class C1712b extends g0 implements f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MediaCodecInfo.AudioCapabilities f21638c;

    C1712b(MediaCodecInfo mediaCodecInfo, String str) {
        super(mediaCodecInfo, str);
        MediaCodecInfo.AudioCapabilities audioCapabilities = this.f21684b.getAudioCapabilities();
        Objects.requireNonNull(audioCapabilities);
        this.f21638c = audioCapabilities;
    }
}
