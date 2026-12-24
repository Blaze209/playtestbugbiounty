package L;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import p354x.C3236g0;
import p354x.y0;

/* JADX INFO: compiled from: SurfaceOutputImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class Q implements y0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final float[] f5259A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final float[] f5260B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final float[] f5261C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final float[] f5262D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private p340w0.a<y0.b> f5263E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Executor f5264F;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final com.google.common.util.concurrent.q<Void> f5267I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private androidx.concurrent.futures.c.a<Void> f5268J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private Matrix f5269K;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Surface f5271u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f5272v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f5273w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Size f5274x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final y0.a f5275y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final y0.a f5276z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f5270q = new Object();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f5265G = false;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f5266H = false;

    Q(Surface surface, int i10, int i11, Size size, y0.a aVar, y0.a aVar2, Matrix matrix) {
        float[] fArr = new float[16];
        this.f5259A = fArr;
        float[] fArr2 = new float[16];
        this.f5260B = fArr2;
        float[] fArr3 = new float[16];
        this.f5261C = fArr3;
        float[] fArr4 = new float[16];
        this.f5262D = fArr4;
        this.f5271u = surface;
        this.f5272v = i10;
        this.f5273w = i11;
        this.f5274x = size;
        this.f5275y = aVar;
        this.f5276z = aVar2;
        this.f5269K = matrix;
        p(fArr, fArr3, aVar);
        p(fArr2, fArr4, aVar2);
        this.f5267I = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: L.O
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar3) {
                return this.f5256a.D(aVar3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object D(androidx.concurrent.futures.c.a aVar) {
        this.f5268J = aVar;
        return "SurfaceOutputImpl close future complete";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(AtomicReference atomicReference) {
        ((p340w0.a) atomicReference.get()).accept(y0.b.c(0, this));
    }

    private static void p(float[] fArr, float[] fArr2, y0.a aVar) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        if (aVar == null) {
            return;
        }
        D.o.d(fArr, 0.5f);
        D.o.c(fArr, aVar.e(), 0.5f, 0.5f);
        if (aVar.d()) {
            android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeP = D.t.p(aVar.c(), aVar.e());
        Matrix matrixE = D.t.e(D.t.s(aVar.c()), D.t.s(sizeP), aVar.e(), aVar.d());
        RectF rectF = new RectF(aVar.b());
        matrixE.mapRect(rectF);
        float width = rectF.left / sizeP.getWidth();
        float height = ((sizeP.getHeight() - rectF.height()) - rectF.top) / sizeP.getHeight();
        float fWidth = rectF.width() / sizeP.getWidth();
        float fHeight = rectF.height() / sizeP.getHeight();
        android.opengl.Matrix.translateM(fArr, 0, width, height, 0.0f);
        android.opengl.Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        t(fArr2, aVar.a());
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    private static void t(float[] fArr, A.J j10) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        D.o.d(fArr, 0.5f);
        if (j10 != null) {
            p340w0.f.j(j10.m(), "Camera has no transform.");
            D.o.c(fArr, j10.d().a(), 0.5f, 0.5f);
            if (j10.e()) {
                android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
                android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        android.opengl.Matrix.invertM(fArr, 0, fArr, 0);
    }

    public com.google.common.util.concurrent.q<Void> A() {
        return this.f5267I;
    }

    @Override // p354x.y0
    public void H(float[] fArr, float[] fArr2, boolean z10) {
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, z10 ? this.f5259A : this.f5260B, 0);
    }

    @Override // p354x.y0
    public void J(float[] fArr, float[] fArr2) {
        H(fArr, fArr2, true);
    }

    public void S() {
        Executor executor;
        p340w0.a<y0.b> aVar;
        final AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f5270q) {
            try {
                if (this.f5264F == null || (aVar = this.f5263E) == null) {
                    this.f5265G = true;
                } else if (!this.f5266H) {
                    atomicReference.set(aVar);
                    executor = this.f5264F;
                    this.f5265G = false;
                }
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new Runnable() { // from class: L.P
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f5257q.I(atomicReference);
                    }
                });
            } catch (RejectedExecutionException e10) {
                C3236g0.b("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e10);
            }
        }
    }

    @Override // p354x.y0
    public Size a() {
        return this.f5274x;
    }

    @Override // p354x.y0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f5270q) {
            try {
                if (!this.f5266H) {
                    this.f5266H = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f5268J.c(null);
    }

    @Override // p354x.y0
    public int f() {
        return this.f5273w;
    }

    @Override // p354x.y0
    public Surface l1(Executor executor, p340w0.a<y0.b> aVar) {
        boolean z10;
        synchronized (this.f5270q) {
            this.f5264F = executor;
            this.f5263E = aVar;
            z10 = this.f5265G;
        }
        if (z10) {
            S();
        }
        return this.f5271u;
    }
}
