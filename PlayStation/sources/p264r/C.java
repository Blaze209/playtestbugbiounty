package p264r;

import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import java.util.concurrent.Executor;
import p279s.q;

/* JADX INFO: compiled from: CameraDeviceCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f45344a;

    /* JADX INFO: compiled from: CameraDeviceCompat.java */
    interface a {
        void a(q qVar);
    }

    /* JADX INFO: compiled from: CameraDeviceCompat.java */
    static final class b extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CameraDevice.StateCallback f45345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f45346b;

        b(Executor executor, CameraDevice.StateCallback stateCallback) {
            this.f45346b = executor;
            this.f45345a = stateCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(CameraDevice cameraDevice) {
            this.f45345a.onClosed(cameraDevice);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(CameraDevice cameraDevice) {
            this.f45345a.onDisconnected(cameraDevice);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(CameraDevice cameraDevice, int i10) {
            this.f45345a.onError(cameraDevice, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(CameraDevice cameraDevice) {
            this.f45345a.onOpened(cameraDevice);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(final CameraDevice cameraDevice) {
            this.f45346b.execute(new Runnable() { // from class: r.D
                @Override // java.lang.Runnable
                public final void run() {
                    this.f45347q.e(cameraDevice);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(final CameraDevice cameraDevice) {
            this.f45346b.execute(new Runnable() { // from class: r.F
                @Override // java.lang.Runnable
                public final void run() {
                    this.f45352q.f(cameraDevice);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(final CameraDevice cameraDevice, final int i10) {
            this.f45346b.execute(new Runnable() { // from class: r.E
                @Override // java.lang.Runnable
                public final void run() {
                    this.f45349q.g(cameraDevice, i10);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice cameraDevice) {
            this.f45346b.execute(new Runnable() { // from class: r.G
                @Override // java.lang.Runnable
                public final void run() {
                    this.f45354q.h(cameraDevice);
                }
            });
        }
    }

    private C(CameraDevice cameraDevice, Handler handler) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f45344a = new J(cameraDevice);
        } else {
            this.f45344a = I.e(cameraDevice, handler);
        }
    }

    public static C b(CameraDevice cameraDevice, Handler handler) {
        return new C(cameraDevice, handler);
    }

    public void a(q qVar) {
        this.f45344a.a(qVar);
    }
}
