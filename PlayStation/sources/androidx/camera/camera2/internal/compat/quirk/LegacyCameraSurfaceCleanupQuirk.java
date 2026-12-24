package androidx.camera.camera2.internal.compat.quirk;

import A.P0;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import p264r.B;

/* JADX INFO: loaded from: classes.dex */
public class LegacyCameraSurfaceCleanupQuirk implements P0 {
    static boolean g(B b10) {
        Integer num = (Integer) b10.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    static boolean h(B b10) {
        return Build.VERSION.SDK_INT < 29 && g(b10);
    }
}
