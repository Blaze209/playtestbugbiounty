package androidx.camera.camera2.internal.compat.quirk;

import A.P0;
import android.os.Build;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ImageCapturePixelHDRPlusQuirk implements P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<String> f15048a = Arrays.asList("Pixel 2", "Pixel 2 XL", "Pixel 3", "Pixel 3 XL");

    static boolean g() {
        return f15048a.contains(Build.MODEL) && "Google".equals(Build.MANUFACTURER);
    }
}
