package p249q;

import A.AbstractC0633p;
import A.i1;
import A.r;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import p340w0.f;

/* JADX INFO: compiled from: CaptureCallbackAdapter.java */
/* JADX INFO: loaded from: classes.dex */
final class W0 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0633p f44220a;

    W0(AbstractC0633p abstractC0633p) {
        if (abstractC0633p == null) {
            throw new NullPointerException("cameraCaptureCallback is null");
        }
        this.f44220a = abstractC0633p;
    }

    private int a(CaptureRequest captureRequest) {
        Integer num;
        if ((captureRequest.getTag() instanceof i1) && (num = (Integer) ((i1) captureRequest.getTag()).d("CAPTURE_CONFIG_ID_KEY")) != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        i1 i1VarB;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        Object tag = captureRequest.getTag();
        if (tag != null) {
            f.b(tag instanceof i1, "The tagBundle object from the CaptureResult is not a TagBundle object.");
            i1VarB = (i1) tag;
        } else {
            i1VarB = i1.b();
        }
        this.f44220a.b(a(captureRequest), new C3082h(i1VarB, totalCaptureResult));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        this.f44220a.c(a(captureRequest), new r(r.a.ERROR));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        this.f44220a.e(a(captureRequest));
    }
}
