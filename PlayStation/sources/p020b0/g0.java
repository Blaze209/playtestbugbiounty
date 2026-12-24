package p020b0;

import android.media.MediaCodecInfo;
import java.util.Objects;

/* JADX INFO: compiled from: EncoderInfoImpl.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g0 implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodecInfo f21683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final MediaCodecInfo.CodecCapabilities f21684b;

    g0(MediaCodecInfo mediaCodecInfo, String str) throws k0 {
        this.f21683a = mediaCodecInfo;
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
            Objects.requireNonNull(capabilitiesForType);
            this.f21684b = capabilitiesForType;
        } catch (RuntimeException e10) {
            throw new k0("Unable to get CodecCapabilities for mime: " + str, e10);
        }
    }
}
