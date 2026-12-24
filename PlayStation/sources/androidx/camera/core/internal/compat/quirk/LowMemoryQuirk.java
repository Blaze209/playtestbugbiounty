package androidx.camera.core.internal.compat.quirk;

import A.P0;
import android.os.Build;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class LowMemoryQuirk implements P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f15138a = new HashSet(Arrays.asList("SM-A520W", "MOTOG3"));

    static boolean g() {
        return f15138a.contains(Build.MODEL.toUpperCase(Locale.US));
    }
}
