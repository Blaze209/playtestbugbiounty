package androidx.camera.video.internal.compat.quirk;

import A.P0;
import android.os.Build;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class CameraUseInconsistentTimebaseQuirk implements P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f15205a = new HashSet(Arrays.asList("samsungexynos7570", "samsungexynos7870", "qcom"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<String> f15206b = new HashSet(Arrays.asList("sm4350", "sm6375", "sm7325"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<String> f15207c = new HashSet(Arrays.asList("m2007j20cg", "m2007j20ct"));

    private static boolean g() {
        return f15207c.contains(Build.MODEL.toLowerCase());
    }

    private static boolean h() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && f15205a.contains(Build.HARDWARE.toLowerCase());
    }

    static boolean i() {
        return j() || h() || g();
    }

    private static boolean j() {
        return Build.VERSION.SDK_INT >= 31 && f15206b.contains(Build.SOC_MODEL.toLowerCase());
    }
}
