package V9;

import kotlin.Metadata;

/* JADX INFO: renamed from: V9.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "wasVideoCaptured", "", "b", "(Z)Ljava/lang/String;", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C1140d {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(boolean z10) {
        return z10 ? "The output file was generated, so the recording may be valid." : "The output file was generated but the recording will not be valid, so you should delete the file.";
    }
}
