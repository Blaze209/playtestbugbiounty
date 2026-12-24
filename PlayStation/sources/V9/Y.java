package V9;

import kotlin.Metadata;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LV9/Y;", "LV9/c;", "", "unionName", "unionValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Y extends AbstractC1139c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(String unionName, String str) {
        super("parameter", "invalid-parameter", "The given value for " + unionName + " could not be parsed! (Received: " + str + ")", null, 8, null);
        kotlin.jvm.internal.l.g(unionName, "unionName");
    }
}
