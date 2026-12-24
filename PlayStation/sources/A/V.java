package A;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.LinkedHashSet;
import p354x.C3236g0;
import p354x.C3252q;

/* JADX INFO: compiled from: CameraValidator.java */
/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C3252q f82a = new C3252q.a().c(2).b();

    /* JADX INFO: compiled from: CameraValidator.java */
    private static class a {
        static int a(Context context) {
            return context.getDeviceId();
        }
    }

    /* JADX INFO: compiled from: CameraValidator.java */
    public static class b extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f83q;

        public b(String str, int i10, Throwable th) {
            super(str, th);
            this.f83q = i10;
        }

        public int a() {
            return this.f83q;
        }
    }

    public static void a(Context context, P p10, C3252q c3252q) throws b {
        Integer numD;
        int i10 = 0;
        IllegalArgumentException illegalArgumentException = null;
        if (Build.VERSION.SDK_INT >= 34 && a.a(context) != 0) {
            LinkedHashSet<J> linkedHashSetD = p10.d();
            if (linkedHashSetD.isEmpty()) {
                throw new b("No cameras available", 0, null);
            }
            C3236g0.a("CameraValidator", "Virtual device with ID: " + a.a(context) + " has " + linkedHashSetD.size() + " cameras. Skipping validation.");
            return;
        }
        if (c3252q != null) {
            try {
                numD = c3252q.d();
                if (numD == null) {
                    C3236g0.l("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e10) {
                C3236g0.d("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e10);
                return;
            }
        } else {
            numD = null;
        }
        C3236g0.a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + numD);
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (c3252q == null || numD.intValue() == 1)) {
                C3252q.f48620d.e(p10.d());
                i10 = 1;
            }
        } catch (IllegalArgumentException e11) {
            illegalArgumentException = e11;
            C3236g0.m("CameraValidator", "Camera LENS_FACING_BACK verification failed", illegalArgumentException);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front") && (c3252q == null || numD.intValue() == 0)) {
                C3252q.f48619c.e(p10.d());
                i10++;
            }
        } catch (IllegalArgumentException e12) {
            illegalArgumentException = e12;
            C3236g0.m("CameraValidator", "Camera LENS_FACING_FRONT verification failed", illegalArgumentException);
        }
        try {
            f82a.e(p10.d());
            C3236g0.a("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i10++;
        } catch (IllegalArgumentException unused) {
        }
        if (illegalArgumentException == null) {
            return;
        }
        C3236g0.c("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + p10.d());
        throw new b("Expected camera missing from device.", i10, illegalArgumentException);
    }
}
