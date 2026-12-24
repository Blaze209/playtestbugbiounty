package androidx.camera.camera2.internal.compat.quirk;

import A.P0;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class Preview3AThreadCrashQuirk implements P0 {
    static boolean g() {
        return "samsungexynos7870".equalsIgnoreCase(Build.HARDWARE);
    }
}
