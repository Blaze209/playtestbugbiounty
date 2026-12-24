package androidx.camera.camera2.internal.compat.quirk;

import A.P0;
import android.hardware.camera2.CameraCharacteristics;
import p264r.B;

/* JADX INFO: loaded from: classes.dex */
public class ConfigureSurfaceToSecondarySessionFailQuirk implements P0 {
    static boolean g(B b10) {
        Integer num = (Integer) b10.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }
}
