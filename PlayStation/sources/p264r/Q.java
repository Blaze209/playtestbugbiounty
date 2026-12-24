package p264r;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraManagerCompatApi29Impl.java */
/* JADX INFO: loaded from: classes.dex */
class Q extends P {
    Q(Context context) {
        super(context);
    }

    @Override // p264r.P, p264r.T, r.O.b
    public CameraCharacteristics c(String str) throws C3151g {
        try {
            return this.f45370a.getCameraCharacteristics(str);
        } catch (CameraAccessException e10) {
            throw C3151g.e(e10);
        }
    }

    @Override // p264r.P, p264r.T, r.O.b
    public void f(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws C3151g {
        try {
            this.f45370a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e10) {
            throw C3151g.e(e10);
        }
    }
}
