package androidx.camera.video.internal.compat.quirk;

import A.P0;
import android.os.Build;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EncoderNotUsePersistentInputSurfaceQuirk implements P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f15208a = Arrays.asList("SM-N9208", "SM-G920V");

    static boolean g() {
        return f15208a.contains(Build.MODEL.toUpperCase());
    }
}
