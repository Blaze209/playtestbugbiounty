package p249q;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import p264r.C3151g;
import p264r.O;
import p354x.C3234f0;

/* JADX INFO: compiled from: CameraIdUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class S0 {
    public static boolean a(O o10, String str) throws C3234f0 {
        if ("robolectric".equals(Build.FINGERPRINT)) {
            return true;
        }
        try {
            int[] iArr = (int[]) o10.c(str).a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i10 : iArr) {
                    if (i10 == 0) {
                        return true;
                    }
                }
            }
            return false;
        } catch (C3151g e10) {
            throw new C3234f0(V0.a(e10));
        }
    }
}
