package p249q;

import A.AbstractC0633p;
import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: compiled from: CaptureCallbackContainer.java */
/* JADX INFO: loaded from: classes.dex */
final class X0 extends AbstractC0633p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CameraCaptureSession.CaptureCallback f44224a;

    private X0(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback == null) {
            throw new NullPointerException("captureCallback is null");
        }
        this.f44224a = captureCallback;
    }

    static X0 f(CameraCaptureSession.CaptureCallback captureCallback) {
        return new X0(captureCallback);
    }

    CameraCaptureSession.CaptureCallback g() {
        return this.f44224a;
    }
}
