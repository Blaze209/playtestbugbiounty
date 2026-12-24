package androidx.camera.video.internal.compat.quirk;

import A.I;
import U.C1129x;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class VideoEncoderCrashQuirk implements VideoQualityQuirk {
    private static boolean g() {
        return "positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL);
    }

    static boolean h() {
        return g();
    }

    @Override // androidx.camera.video.internal.compat.quirk.VideoQualityQuirk
    public boolean f(I i10, C1129x c1129x) {
        return g() && i10.k() == 0 && c1129x == C1129x.f9305a;
    }
}
