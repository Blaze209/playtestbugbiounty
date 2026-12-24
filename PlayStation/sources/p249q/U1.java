package p249q;

import A.AbstractC0616g0;
import A.T0;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p264r.C3152h;
import p279s.k;
import p279s.q;

/* JADX INFO: compiled from: SynchronizedCaptureSession.java */
/* JADX INFO: loaded from: classes.dex */
public interface U1 {

    /* JADX INFO: compiled from: SynchronizedCaptureSession.java */
    public interface a {
        Executor b();

        q i(int i10, List<k> list, c cVar);

        com.google.common.util.concurrent.q<List<Surface>> l(List<AbstractC0616g0> list, long j10);

        com.google.common.util.concurrent.q<Void> n(CameraDevice cameraDevice, q qVar, List<AbstractC0616g0> list);

        boolean stop();
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSession.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f44210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ScheduledExecutorService f44211b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f44212c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final C3084h1 f44213d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final T0 f44214e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final T0 f44215f;

        b(Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler, C3084h1 c3084h1, T0 t10, T0 t11) {
            this.f44210a = executor;
            this.f44211b = scheduledExecutorService;
            this.f44212c = handler;
            this.f44213d = c3084h1;
            this.f44214e = t10;
            this.f44215f = t11;
        }

        a a() {
            return new e2(this.f44214e, this.f44215f, this.f44213d, this.f44210a, this.f44211b, this.f44212c);
        }
    }

    void a();

    void c();

    void close();

    c d();

    void e();

    int f(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback);

    C3152h g();

    void h(int i10);

    CameraDevice j();

    int k(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback);

    com.google.common.util.concurrent.q<Void> m();

    /* JADX INFO: compiled from: SynchronizedCaptureSession.java */
    public static abstract class c {
        void o(U1 u10) {
        }

        void p(U1 u10) {
        }

        public void q(U1 u10) {
        }

        public void r(U1 u10) {
        }

        void s(U1 u10) {
        }

        void t(U1 u10) {
        }

        void u(U1 u10) {
        }

        void v(U1 u10, Surface surface) {
        }
    }
}
