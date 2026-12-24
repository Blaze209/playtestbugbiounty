package p264r;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraManagerCompatApi28Impl.java */
/* JADX INFO: loaded from: classes.dex */
class P extends T {
    P(Context context) {
        super(context, null);
    }

    static P i(Context context) {
        return new P(context);
    }

    private boolean j(Throwable th) {
        return Build.VERSION.SDK_INT == 28 && k(th);
    }

    private static boolean k(Throwable th) {
        StackTraceElement[] stackTrace;
        if (!th.getClass().equals(RuntimeException.class) || (stackTrace = th.getStackTrace()) == null || stackTrace.length < 0) {
            return false;
        }
        return "_enableShutterSound".equals(stackTrace[0].getMethodName());
    }

    private void l(Throwable th) throws C3151g {
        throw new C3151g(10001, th);
    }

    @Override // p264r.T, r.O.b
    public void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f45370a.registerAvailabilityCallback(executor, availabilityCallback);
    }

    @Override // p264r.T, r.O.b
    public void b(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f45370a.unregisterAvailabilityCallback(availabilityCallback);
    }

    @Override // p264r.T, r.O.b
    public CameraCharacteristics c(String str) throws C3151g {
        try {
            return super.c(str);
        } catch (RuntimeException e10) {
            if (j(e10)) {
                l(e10);
            }
            throw e10;
        }
    }

    @Override // p264r.T, r.O.b
    public void f(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws C3151g {
        try {
            this.f45370a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e10) {
            throw C3151g.e(e10);
        } catch (IllegalArgumentException e11) {
        } catch (SecurityException e12) {
            throw e12;
        } catch (RuntimeException e13) {
            if (j(e13)) {
                l(e13);
            }
            throw e13;
        }
    }
}
