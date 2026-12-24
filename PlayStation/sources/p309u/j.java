package p309u;

import android.annotation.SuppressLint;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import p234p.a;

/* JADX INFO: compiled from: ImageCapturePixelHDRPlus.java */
/* JADX INFO: loaded from: classes.dex */
public class j {
    @SuppressLint({"NewApi"})
    public void a(int i10, a.C0479a c0479a) {
        if (((ImageCapturePixelHDRPlusQuirk) b.b(ImageCapturePixelHDRPlusQuirk.class)) == null) {
            return;
        }
        if (i10 == 0) {
            c0479a.f(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE);
        } else {
            if (i10 != 1) {
                return;
            }
            c0479a.f(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE);
        }
    }
}
