package p264r;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import java.util.List;
import p279s.j;
import p279s.k;
import p279s.q;
import p340w0.f;

/* JADX INFO: compiled from: CameraDeviceCompatApi24Impl.java */
/* JADX INFO: loaded from: classes.dex */
class I extends H {
    I(CameraDevice cameraDevice, Object obj) {
        super(cameraDevice, obj);
    }

    static I e(CameraDevice cameraDevice, Handler handler) {
        return new I(cameraDevice, new K.a(handler));
    }

    @Override // r.C.a
    public void a(q qVar) throws C3151g {
        K.c(this.f45356a, qVar);
        C3152h.c cVar = new C3152h.c(qVar.a(), qVar.e());
        List<k> listC = qVar.c();
        Handler handler = ((K.a) f.g((K.a) this.f45357b)).f45358a;
        j jVarB = qVar.b();
        try {
            if (jVarB != null) {
                InputConfiguration inputConfiguration = (InputConfiguration) jVarB.a();
                f.g(inputConfiguration);
                this.f45356a.createReprocessableCaptureSessionByConfigurations(inputConfiguration, q.h(listC), cVar, handler);
            } else if (qVar.d() == 1) {
                this.f45356a.createConstrainedHighSpeedCaptureSession(K.d(listC), cVar, handler);
            } else {
                this.f45356a.createCaptureSessionByOutputConfigurations(q.h(listC), cVar, handler);
            }
        } catch (CameraAccessException e10) {
            throw C3151g.e(e10);
        }
    }
}
