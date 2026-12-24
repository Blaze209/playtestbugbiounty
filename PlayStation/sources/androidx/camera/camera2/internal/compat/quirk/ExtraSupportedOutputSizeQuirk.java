package androidx.camera.camera2.internal.compat.quirk;

import A.P0;
import android.os.Build;
import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedOutputSizeQuirk implements P0 {
    private Size[] h() {
        return new Size[]{new Size(1440, 1080), new Size(960, 720)};
    }

    private static boolean i() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL);
    }

    static boolean j() {
        return i();
    }

    public Size[] g(int i10) {
        return (i10 == 34 && i()) ? h() : new Size[0];
    }
}
