package androidx.camera.camera2.internal.compat.quirk;

import A.P0;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p264r.B;

/* JADX INFO: loaded from: classes.dex */
public class ImageCaptureFailWithAutoFlashQuirk implements P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f15044a = Arrays.asList("sm-j700f", "sm-j710f");

    static boolean g(B b10) {
        return f15044a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) b10.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
