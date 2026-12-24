package p264r;

import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: renamed from: r.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class C3148d {
    public static void a(CameraCaptureSession.StateCallback stateCallback, CameraCaptureSession cameraCaptureSession) {
        stateCallback.onCaptureQueueEmpty(cameraCaptureSession);
    }
}
