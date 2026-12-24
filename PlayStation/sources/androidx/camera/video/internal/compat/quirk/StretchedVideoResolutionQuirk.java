package androidx.camera.video.internal.compat.quirk;

import A.P0;
import android.os.Build;
import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public class StretchedVideoResolutionQuirk implements P0 {
    private static boolean h() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL);
    }

    static boolean i() {
        return h();
    }

    public Size g(int i10) {
        if (i10 == 4) {
            return new Size(640, 480);
        }
        if (i10 == 5) {
            return new Size(960, 720);
        }
        if (i10 != 6) {
            return null;
        }
        return new Size(1440, 1080);
    }
}
