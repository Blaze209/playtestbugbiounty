package androidx.camera.camera2.internal.compat.quirk;

import A.P0;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import p264r.B;

/* JADX INFO: loaded from: classes.dex */
public class CaptureNoResponseQuirk implements P0 {
    static boolean g(B b10) {
        String str = Build.HARDWARE;
        return ("samsungexynos7420".equalsIgnoreCase(str) || "universal7420".equalsIgnoreCase(str)) && ((Integer) b10.a(CameraCharacteristics.LENS_FACING)).intValue() == 1;
    }
}
