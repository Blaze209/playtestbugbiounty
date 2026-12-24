package V9;

import kotlin.Metadata;

/* JADX INFO: renamed from: V9.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LV9/f;", "LV9/c;", "", "cause", "<init>", "(Ljava/lang/Throwable;)V", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1142f extends AbstractC1139c {
    public C1142f(Throwable th) {
        super("system", "camera-is-restricted", "Camera functionality is not available because it has been restricted by the operating system, possibly due to a device policy.", th);
    }
}
