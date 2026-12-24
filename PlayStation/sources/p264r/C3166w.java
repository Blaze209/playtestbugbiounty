package p264r;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: r.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraCaptureSessionCompatApi28Impl.java */
/* JADX INFO: loaded from: classes.dex */
class C3166w extends x {
    C3166w(CameraCaptureSession cameraCaptureSession) {
        super(cameraCaptureSession, null);
    }

    @Override // p264r.x, p264r.C3152h.a
    public int b(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.f45433a.setSingleRepeatingRequest(captureRequest, executor, captureCallback);
    }

    @Override // p264r.x, p264r.C3152h.a
    public int c(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.f45433a.captureBurstRequests(list, executor, captureCallback);
    }
}
