package androidx.camera.camera2.internal.compat.quirk;

import A.P0;
import android.os.Build;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ZslDisablerQuirk implements P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f15064a = Arrays.asList("SM-F936", "SM-S901U", "SM-S908U", "SM-S908U1", "SM-F721U1", "SM-S928U1");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f15065b = Arrays.asList("MI 8");

    private static boolean g(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean h() {
        return "samsung".equalsIgnoreCase(Build.BRAND) && g(f15064a);
    }

    private static boolean i() {
        return "xiaomi".equalsIgnoreCase(Build.BRAND) && g(f15065b);
    }

    static boolean j() {
        return h() || i();
    }
}
