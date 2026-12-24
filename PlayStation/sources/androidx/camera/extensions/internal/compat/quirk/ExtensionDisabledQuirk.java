package androidx.camera.extensions.internal.compat.quirk;

import A.P0;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class ExtensionDisabledQuirk implements P0 {
    private static boolean g() {
        return "motorola".equalsIgnoreCase(Build.BRAND);
    }

    private static boolean h() {
        return "google".equalsIgnoreCase(Build.BRAND) && "redfin".equalsIgnoreCase(Build.DEVICE);
    }

    private static boolean i() {
        return "realme".equalsIgnoreCase(Build.BRAND);
    }

    private static boolean j() {
        return "samsung".equalsIgnoreCase(Build.BRAND) && "a52sxq".equalsIgnoreCase(Build.DEVICE);
    }

    static boolean k() {
        return h() || g() || i() || j();
    }
}
