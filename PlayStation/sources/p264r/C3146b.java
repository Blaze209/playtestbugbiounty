package p264r;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;

/* JADX INFO: renamed from: r.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class C3146b {
    public static void a(CameraCaptureSession.StateCallback stateCallback, CameraCaptureSession cameraCaptureSession, Surface surface) {
        stateCallback.onSurfacePrepared(cameraCaptureSession, surface);
    }
}
