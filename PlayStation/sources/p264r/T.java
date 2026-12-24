package p264r;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import p340w0.f;

/* JADX INFO: compiled from: CameraManagerCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class T implements O.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CameraManager f45370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f45371b;

    /* JADX INFO: compiled from: CameraManagerCompatBaseImpl.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<CameraManager.AvailabilityCallback, O.a> f45372a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Handler f45373b;

        a(Handler handler) {
            this.f45373b = handler;
        }
    }

    T(Context context, Object obj) {
        this.f45370a = (CameraManager) context.getSystemService("camera");
        this.f45371b = obj;
    }

    static T h(Context context, Handler handler) {
        return new T(context, new a(handler));
    }

    @Override // r.O.b
    public void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        O.a aVar;
        if (executor == null) {
            throw new IllegalArgumentException("executor was null");
        }
        a aVar2 = (a) this.f45371b;
        if (availabilityCallback != null) {
            synchronized (aVar2.f45372a) {
                try {
                    aVar = aVar2.f45372a.get(availabilityCallback);
                    if (aVar == null) {
                        aVar = new O.a(executor, availabilityCallback);
                        aVar2.f45372a.put(availabilityCallback, aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            aVar = null;
        }
        this.f45370a.registerAvailabilityCallback(aVar, aVar2.f45373b);
    }

    @Override // r.O.b
    public void b(CameraManager.AvailabilityCallback availabilityCallback) {
        O.a aVarRemove;
        if (availabilityCallback != null) {
            a aVar = (a) this.f45371b;
            synchronized (aVar.f45372a) {
                aVarRemove = aVar.f45372a.remove(availabilityCallback);
            }
        } else {
            aVarRemove = null;
        }
        if (aVarRemove != null) {
            aVarRemove.g();
        }
        this.f45370a.unregisterAvailabilityCallback(aVarRemove);
    }

    @Override // r.O.b
    public CameraCharacteristics c(String str) throws C3151g {
        try {
            return this.f45370a.getCameraCharacteristics(str);
        } catch (CameraAccessException e10) {
            throw C3151g.e(e10);
        }
    }

    @Override // r.O.b
    public Set<Set<String>> e() {
        return Collections.emptySet();
    }

    @Override // r.O.b
    public void f(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws C3151g {
        f.g(executor);
        f.g(stateCallback);
        try {
            this.f45370a.openCamera(str, new C.b(executor, stateCallback), ((a) this.f45371b).f45373b);
        } catch (CameraAccessException e10) {
            throw C3151g.e(e10);
        }
    }

    @Override // r.O.b
    public String[] g() throws C3151g {
        try {
            return this.f45370a.getCameraIdList();
        } catch (CameraAccessException e10) {
            throw C3151g.e(e10);
        }
    }
}
