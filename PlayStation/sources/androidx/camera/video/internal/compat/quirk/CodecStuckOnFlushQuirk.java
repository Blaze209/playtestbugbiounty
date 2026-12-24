package androidx.camera.video.internal.compat.quirk;

import A.P0;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class CodecStuckOnFlushQuirk implements P0 {
    private static boolean g() {
        return "Nokia".equalsIgnoreCase(Build.BRAND) && "Nokia 1".equalsIgnoreCase(Build.MODEL);
    }

    static boolean i() {
        return g();
    }

    public boolean h(String str) {
        return "video/mp4v-es".equals(str);
    }
}
