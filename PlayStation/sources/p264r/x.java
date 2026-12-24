package p264r;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import java.util.List;
import java.util.concurrent.Executor;
import p340w0.f;

/* JADX INFO: compiled from: CameraCaptureSessionCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class x implements C3152h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CameraCaptureSession f45433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f45434b;

    /* JADX INFO: compiled from: CameraCaptureSessionCompatBaseImpl.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Handler f45435a;

        a(Handler handler) {
            this.f45435a = handler;
        }
    }

    x(CameraCaptureSession cameraCaptureSession, Object obj) {
        this.f45433a = (CameraCaptureSession) f.g(cameraCaptureSession);
        this.f45434b = obj;
    }

    static C3152h.a d(CameraCaptureSession cameraCaptureSession, Handler handler) {
        return new x(cameraCaptureSession, new a(handler));
    }

    @Override // p264r.C3152h.a
    public CameraCaptureSession a() {
        return this.f45433a;
    }

    @Override // p264r.C3152h.a
    public int b(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.f45433a.setRepeatingRequest(captureRequest, new C3152h.b(executor, captureCallback), ((a) this.f45434b).f45435a);
    }

    @Override // p264r.C3152h.a
    public int c(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.f45433a.captureBurst(list, new C3152h.b(executor, captureCallback), ((a) this.f45434b).f45435a);
    }
}
