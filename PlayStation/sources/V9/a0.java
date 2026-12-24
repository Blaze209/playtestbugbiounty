package V9;

import kotlin.Metadata;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LV9/a0;", "LV9/c;", "LX9/y;", "mode", "<init>", "(LX9/y;)V", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a0 extends AbstractC1139c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(X9.y mode) {
        super("format", "invalid-video-stabilization-mode", "The given format does not support the videoStabilizationMode \"" + mode.getUnionValue() + "\"! Select a format that contains " + mode.getUnionValue() + " in `format.supportedVideoStabilizationModes`.", null, 8, null);
        kotlin.jvm.internal.l.g(mode, "mode");
    }
}
