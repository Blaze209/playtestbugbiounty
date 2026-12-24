package V9;

import kotlin.Metadata;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LV9/W;", "LV9/c;", "", "path", "<init>", "(Ljava/lang/String;)V", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class W extends AbstractC1139c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(String path) {
        super("capture", "invalid-path", "The given path (" + path + ") is invalid, or not writable!", null, 8, null);
        kotlin.jvm.internal.l.g(path, "path");
    }
}
