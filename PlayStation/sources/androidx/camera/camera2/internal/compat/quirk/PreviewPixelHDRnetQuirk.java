package androidx.camera.camera2.internal.compat.quirk;

import A.P0;
import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class PreviewPixelHDRnetQuirk implements P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f15057a = Arrays.asList("sunfish", "bramble", "redfin", "barbet");

    static boolean g() {
        return "Google".equals(Build.MANUFACTURER) && f15057a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()));
    }
}
