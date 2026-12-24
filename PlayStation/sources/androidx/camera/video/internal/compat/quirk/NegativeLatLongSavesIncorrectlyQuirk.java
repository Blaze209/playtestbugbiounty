package androidx.camera.video.internal.compat.quirk;

import A.P0;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class NegativeLatLongSavesIncorrectlyQuirk implements P0 {
    static boolean g() {
        return Build.VERSION.SDK_INT < 34;
    }
}
