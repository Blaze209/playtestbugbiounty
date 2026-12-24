package p264r;

import android.hardware.camera2.CameraManager;

/* JADX INFO: renamed from: r.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class C3150f {
    public static void a(CameraManager.AvailabilityCallback availabilityCallback) {
        availabilityCallback.onCameraAccessPrioritiesChanged();
    }
}
