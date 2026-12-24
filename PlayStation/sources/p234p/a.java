package p234p;

import A.F0;
import A.G0;
import A.L0;
import A.Z;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import p339w.k;
import p354x.E;

/* JADX INFO: compiled from: Camera2ImplConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends k {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final Z.a<Integer> f42164L = Z.a.a("camera2.captureRequest.templateType", Integer.TYPE);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final Z.a<Long> f42165M = Z.a.a("camera2.cameraCaptureSession.streamUseCase", Long.TYPE);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final Z.a<CameraDevice.StateCallback> f42166N = Z.a.a("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final Z.a<CameraCaptureSession.StateCallback> f42167O = Z.a.a("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final Z.a<CameraCaptureSession.CaptureCallback> f42168P = Z.a.a("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final Z.a<Object> f42169Q = Z.a.a("camera2.captureRequest.tag", Object.class);

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final Z.a<String> f42170R = Z.a.a("camera2.cameraCaptureSession.physicalCameraId", String.class);

    /* JADX INFO: renamed from: p.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Camera2ImplConfig.java */
    public static final class C0479a implements E<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final G0 f42171a = G0.f0();

        public a a() {
            return new a(L0.d0(this.f42171a));
        }

        @Override // p354x.E
        public F0 b() {
            return this.f42171a;
        }

        public C0479a d(Z z10) {
            e(z10, Z.c.OPTIONAL);
            return this;
        }

        public C0479a e(Z z10, Z.c cVar) {
            for (Z.a<?> aVar : z10.c()) {
                this.f42171a.D(aVar, cVar, z10.f(aVar));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> C0479a f(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f42171a.W(a.b0(key), valuet);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> C0479a g(CaptureRequest.Key<ValueT> key, ValueT valuet, Z.c cVar) {
            this.f42171a.D(a.b0(key), cVar, valuet);
            return this;
        }
    }

    public a(Z z10) {
        super(z10);
    }

    public static Z.a<Object> b0(CaptureRequest.Key<?> key) {
        return Z.a.b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    public k c0() {
        return k.a.e(p()).d();
    }

    public int d0(int i10) {
        return ((Integer) p().h(f42164L, Integer.valueOf(i10))).intValue();
    }

    public CameraDevice.StateCallback e0(CameraDevice.StateCallback stateCallback) {
        return (CameraDevice.StateCallback) p().h(f42166N, stateCallback);
    }

    public String f0(String str) {
        return (String) p().h(f42170R, str);
    }

    public CameraCaptureSession.CaptureCallback g0(CameraCaptureSession.CaptureCallback captureCallback) {
        return (CameraCaptureSession.CaptureCallback) p().h(f42168P, captureCallback);
    }

    public CameraCaptureSession.StateCallback h0(CameraCaptureSession.StateCallback stateCallback) {
        return (CameraCaptureSession.StateCallback) p().h(f42167O, stateCallback);
    }

    public long i0(long j10) {
        return ((Long) p().h(f42165M, Long.valueOf(j10))).longValue();
    }
}
