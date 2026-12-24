package F1;

import Z0.C1276u;
import androidx.media3.exoplayer.AbstractC1453d;
import androidx.media3.exoplayer.v0;
import java.nio.ByteBuffer;
import p037c1.C;
import p037c1.S;
import p356x1.D;

/* JADX INFO: compiled from: CameraMotionRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractC1453d {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final p131i1.f f2160K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final C f2161L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private long f2162M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private a f2163N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private long f2164O;

    public b() {
        super(6);
        this.f2160K = new p131i1.f(1);
        this.f2161L = new C();
    }

    private float[] p0(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f2161L.S(byteBuffer.array(), byteBuffer.limit());
        this.f2161L.U(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i10 = 0; i10 < 3; i10++) {
            fArr[i10] = Float.intBitsToFloat(this.f2161L.u());
        }
        return fArr;
    }

    private void q0() {
        a aVar = this.f2163N;
        if (aVar != null) {
            aVar.c();
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d, androidx.media3.exoplayer.s0.b
    public void G(int i10, Object obj) {
        if (i10 == 8) {
            this.f2163N = (a) obj;
        } else {
            super.G(i10, obj);
        }
    }

    @Override // androidx.media3.exoplayer.v0
    public int b(C1276u c1276u) {
        return "application/x-camera-motion".equals(c1276u.f12337n) ? v0.B(4) : v0.B(0);
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void b0() {
        q0();
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void e0(long j10, boolean z10) {
        this.f2164O = Long.MIN_VALUE;
        q0();
    }

    @Override // androidx.media3.exoplayer.u0
    public boolean f() {
        return h();
    }

    @Override // androidx.media3.exoplayer.u0
    public boolean g() {
        return true;
    }

    @Override // androidx.media3.exoplayer.u0, androidx.media3.exoplayer.v0
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // androidx.media3.exoplayer.u0
    public void k(long j10, long j11) {
        while (!h() && this.f2164O < 100000 + j10) {
            this.f2160K.j();
            if (m0(V(), this.f2160K, 0) != -4 || this.f2160K.m()) {
                return;
            }
            long j12 = this.f2160K.f36817y;
            this.f2164O = j12;
            boolean z10 = j12 < X();
            if (this.f2163N != null && !z10) {
                this.f2160K.v();
                float[] fArrP0 = p0((ByteBuffer) S.l(this.f2160K.f36815w));
                if (fArrP0 != null) {
                    ((a) S.l(this.f2163N)).b(this.f2164O - this.f2162M, fArrP0);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1453d
    protected void k0(C1276u[] c1276uArr, long j10, long j11, D.b bVar) {
        this.f2162M = j11;
    }
}
