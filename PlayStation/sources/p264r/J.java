package p264r;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;
import p279s.q;
import p340w0.f;

/* JADX INFO: compiled from: CameraDeviceCompatApi28Impl.java */
/* JADX INFO: loaded from: classes.dex */
class J extends I {
    J(CameraDevice cameraDevice) {
        super((CameraDevice) f.g(cameraDevice), null);
    }

    @Override // p264r.I, r.C.a
    public void a(q qVar) throws C3151g {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) qVar.j();
        f.g(sessionConfiguration);
        try {
            this.f45356a.createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e10) {
            throw C3151g.e(e10);
        }
    }
}
