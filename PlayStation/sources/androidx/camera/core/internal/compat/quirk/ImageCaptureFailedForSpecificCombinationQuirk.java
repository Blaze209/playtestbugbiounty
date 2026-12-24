package androidx.camera.core.internal.compat.quirk;

import A.P0;
import A.q1;
import A.r1;
import android.os.Build;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import p354x.K0;
import p354x.X;
import p354x.r0;

/* JADX INFO: loaded from: classes.dex */
public final class ImageCaptureFailedForSpecificCombinationQuirk implements P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f15134a = new HashSet(Arrays.asList("pixel 4a", "pixel 4a (5g)", "pixel 5", "pixel 5a"));

    private static boolean g() {
        return "oneplus".equalsIgnoreCase(Build.BRAND) && "cph2583".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean h() {
        return "google".equalsIgnoreCase(Build.BRAND) && f15134a.contains(Build.MODEL.toLowerCase());
    }

    private boolean i(Collection<K0> collection) {
        if (collection.size() != 3) {
            return false;
        }
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        for (K0 k10 : collection) {
            if (k10 instanceof r0) {
                z10 = true;
            } else if (k10 instanceof X) {
                z12 = true;
            } else if (k10.k().b(q1.f312C)) {
                z11 = k10.k().F() == r1.b.VIDEO_CAPTURE;
            }
        }
        return z10 && z11 && z12;
    }

    static boolean j() {
        return g() || h();
    }

    private boolean l(String str, Collection<K0> collection) {
        return str.equals("1") && i(collection);
    }

    private boolean m(String str, Collection<K0> collection) {
        return str.equals("1") && i(collection);
    }

    public boolean k(String str, Collection<K0> collection) {
        if (g()) {
            return l(str, collection);
        }
        if (h()) {
            return m(str, collection);
        }
        return false;
    }
}
