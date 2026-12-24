package V9;

import kotlin.Metadata;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LV9/o0;", "LV9/c;", "", "id", "message", "", "wasVideoRecorded", "", "cause", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Throwable;)V", "w", "Z", "d", "()Z", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class o0 extends AbstractC1139c {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final boolean wasVideoRecorded;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(String id2, String message, boolean z10, Throwable th) {
        super("capture", id2, message, th);
        kotlin.jvm.internal.l.g(id2, "id");
        kotlin.jvm.internal.l.g(message, "message");
        this.wasVideoRecorded = z10;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getWasVideoRecorded() {
        return this.wasVideoRecorded;
    }
}
