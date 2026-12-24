package androidx.camera.extensions.internal.compat.quirk;

import A.P0;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class GetAvailableKeysNeedsOnInit implements P0 {
    static boolean g() {
        return Build.BRAND.equalsIgnoreCase("SAMSUNG");
    }
}
