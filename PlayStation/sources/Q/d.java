package Q;

import A.G0;
import A.L0;
import A.U0;
import A.Z;
import android.hardware.camera2.CaptureRequest;

/* JADX INFO: compiled from: RequestOptionConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements U0 {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private Z f7455K;

    /* JADX INFO: compiled from: RequestOptionConfig.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private G0 f7456a = G0.f0();

        public d a() {
            return new d(L0.d0(this.f7456a));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> b b(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f7456a.W(d.b0(key), valuet);
            return this;
        }
    }

    static Z.a<Object> b0(CaptureRequest.Key<?> key) {
        return Z.a.b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    @Override // A.U0
    public Z p() {
        return this.f7455K;
    }

    private d(Z z10) {
        this.f7455K = z10;
    }
}
