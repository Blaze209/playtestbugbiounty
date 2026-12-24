package androidx.camera.camera2.internal.compat.quirk;

import A.P0;
import android.os.Build;
import android.util.Pair;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class FlashAvailabilityBufferUnderflowQuirk implements P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<Pair<String, String>> f15042a = new HashSet();

    static {
        g("sprd", "lemp");
        g("sprd", "DM20C");
    }

    private static void g(String str, String str2) {
        Set<Pair<String, String>> set = f15042a;
        Locale locale = Locale.US;
        set.add(new Pair<>(str.toLowerCase(locale), str2.toLowerCase(locale)));
    }

    static boolean h() {
        Set<Pair<String, String>> set = f15042a;
        String str = Build.MANUFACTURER;
        Locale locale = Locale.US;
        return set.contains(new Pair(str.toLowerCase(locale), Build.MODEL.toLowerCase(locale)));
    }
}
