package p339w;

import A.F0;
import A.G0;
import A.L0;
import A.U0;
import A.Z;
import android.hardware.camera2.CaptureRequest;
import p354x.E;

/* JADX INFO: compiled from: CaptureRequestOptions.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements U0 {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Z f47940K;

    /* JADX INFO: compiled from: CaptureRequestOptions.java */
    public static final class a implements E<k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final G0 f47941a = G0.f0();

        public static a e(final Z z10) {
            final a aVar = new a();
            z10.a("camera2.captureRequest.option.", new Z.b() { // from class: w.j
                @Override // A.Z.b
                public final boolean a(Z.a aVar2) {
                    return k.a.f(this.f47938a, z10, aVar2);
                }
            });
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean f(a aVar, Z z10, Z.a aVar2) {
            aVar.b().D(aVar2, z10.g(aVar2), z10.f(aVar2));
            return true;
        }

        @Override // p354x.E
        public F0 b() {
            return this.f47941a;
        }

        public k d() {
            return new k(L0.d0(this.f47941a));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> a g(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f47941a.W(p234p.a.b0(key), valuet);
            return this;
        }
    }

    public k(Z z10) {
        this.f47940K = z10;
    }

    @Override // A.U0
    public Z p() {
        return this.f47940K;
    }
}
