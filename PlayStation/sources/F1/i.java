package F1;

import Z0.C1276u;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p037c1.C1774a;
import p037c1.C1786m;
import p037c1.H;
import p037c1.r;

/* JADX INFO: compiled from: SceneRenderer.java */
/* JADX INFO: loaded from: classes.dex */
final class i implements E1.m, a {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f2205B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private SurfaceTexture f2206C;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private byte[] f2209F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AtomicBoolean f2210q = new AtomicBoolean();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AtomicBoolean f2211u = new AtomicBoolean(true);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final g f2212v = new g();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final c f2213w = new c();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final H<Long> f2214x = new H<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final H<e> f2215y = new H<>();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final float[] f2216z = new float[16];

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final float[] f2204A = new float[16];

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private volatile int f2207D = 0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f2208E = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(SurfaceTexture surfaceTexture) {
        this.f2210q.set(true);
    }

    private void i(byte[] bArr, int i10, long j10) {
        byte[] bArr2 = this.f2209F;
        int i11 = this.f2208E;
        this.f2209F = bArr;
        if (i10 == -1) {
            i10 = this.f2207D;
        }
        this.f2208E = i10;
        if (i11 == i10 && Arrays.equals(bArr2, this.f2209F)) {
            return;
        }
        byte[] bArr3 = this.f2209F;
        e eVarA = bArr3 != null ? f.a(bArr3, this.f2208E) : null;
        if (eVarA == null || !g.c(eVarA)) {
            eVarA = e.b(this.f2208E);
        }
        this.f2215y.a(j10, eVarA);
    }

    @Override // F1.a
    public void b(long j10, float[] fArr) {
        this.f2213w.e(j10, fArr);
    }

    @Override // F1.a
    public void c() {
        this.f2214x.c();
        this.f2213w.d();
        this.f2211u.set(true);
    }

    @Override // E1.m
    public void d(long j10, long j11, C1276u c1276u, MediaFormat mediaFormat) {
        this.f2214x.a(j11, Long.valueOf(j10));
        i(c1276u.f12348y, c1276u.f12349z, j11);
    }

    public void e(float[] fArr, boolean z10) {
        GLES20.glClear(16384);
        try {
            C1786m.b();
        } catch (C1786m.a e10) {
            r.e("SceneRenderer", "Failed to draw a frame", e10);
        }
        if (this.f2210q.compareAndSet(true, false)) {
            ((SurfaceTexture) C1774a.f(this.f2206C)).updateTexImage();
            try {
                C1786m.b();
            } catch (C1786m.a e11) {
                r.e("SceneRenderer", "Failed to draw a frame", e11);
            }
            if (this.f2211u.compareAndSet(true, false)) {
                C1786m.k(this.f2216z);
            }
            long timestamp = this.f2206C.getTimestamp();
            Long lG = this.f2214x.g(timestamp);
            if (lG != null) {
                this.f2213w.c(this.f2216z, lG.longValue());
            }
            e eVarJ = this.f2215y.j(timestamp);
            if (eVarJ != null) {
                this.f2212v.d(eVarJ);
            }
        }
        Matrix.multiplyMM(this.f2204A, 0, fArr, 0, this.f2216z, 0);
        this.f2212v.a(this.f2205B, this.f2204A, z10);
    }

    public SurfaceTexture f() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            C1786m.b();
            this.f2212v.b();
            C1786m.b();
            this.f2205B = C1786m.f();
        } catch (C1786m.a e10) {
            r.e("SceneRenderer", "Failed to initialize the renderer", e10);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f2205B);
        this.f2206C = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: F1.h
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f2203q.g(surfaceTexture2);
            }
        });
        return this.f2206C;
    }

    public void h(int i10) {
        this.f2207D = i10;
    }
}
