package androidx.camera.core;

import A.InterfaceC0645v0;
import D.t;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import p354x.AbstractC3232e0;
import p354x.C3236g0;

/* JADX INFO: compiled from: ImageAnalysisAbstractAnalyzer.java */
/* JADX INFO: loaded from: classes.dex */
abstract class i implements InterfaceC0645v0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f.a f15114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f15115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f15116c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f15118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f15119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Executor f15120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q f15121h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageWriter f15122i;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    ByteBuffer f15127n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ByteBuffer f15128o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ByteBuffer f15129p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ByteBuffer f15130q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile int f15117d = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f15123j = new Rect();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f15124k = new Rect();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Matrix f15125l = new Matrix();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Matrix f15126m = new Matrix();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f15131r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f15132s = true;

    i() {
    }

    private void h(n nVar) {
        if (this.f15117d != 1) {
            if (this.f15117d == 2 && this.f15127n == null) {
                this.f15127n = ByteBuffer.allocateDirect(nVar.getWidth() * nVar.getHeight() * 4);
                return;
            }
            return;
        }
        if (this.f15128o == null) {
            this.f15128o = ByteBuffer.allocateDirect(nVar.getWidth() * nVar.getHeight());
        }
        this.f15128o.position(0);
        if (this.f15129p == null) {
            this.f15129p = ByteBuffer.allocateDirect((nVar.getWidth() * nVar.getHeight()) / 4);
        }
        this.f15129p.position(0);
        if (this.f15130q == null) {
            this.f15130q = ByteBuffer.allocateDirect((nVar.getWidth() * nVar.getHeight()) / 4);
        }
        this.f15130q.position(0);
    }

    private static q i(int i10, int i11, int i12, int i13, int i14) {
        boolean z10 = i12 == 90 || i12 == 270;
        int i15 = z10 ? i11 : i10;
        if (!z10) {
            i10 = i11;
        }
        return new q(o.a(i15, i10, i13, i14));
    }

    static Matrix k(int i10, int i11, int i12, int i13, int i14) {
        Matrix matrix = new Matrix();
        if (i14 > 0) {
            matrix.setRectToRect(new RectF(0.0f, 0.0f, i10, i11), t.f1514a, Matrix.ScaleToFit.FILL);
            matrix.postRotate(i14);
            matrix.postConcat(t.c(new RectF(0.0f, 0.0f, i12, i13)));
        }
        return matrix;
    }

    static Rect l(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(n nVar, Matrix matrix, n nVar2, Rect rect, f.a aVar, androidx.concurrent.futures.c.a aVar2) {
        if (!this.f15132s) {
            aVar2.f(new androidx.core.os.k("ImageAnalysis is detached"));
            return;
        }
        r rVar = new r(nVar2, AbstractC3232e0.f(nVar.l().c(), nVar.l().b(), this.f15118e ? 0 : this.f15115b, matrix));
        if (!rect.isEmpty()) {
            rVar.N0(rect);
        }
        aVar.c(rVar);
        aVar2.c(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(Executor executor, final n nVar, final Matrix matrix, final n nVar2, final Rect rect, final f.a aVar, final androidx.concurrent.futures.c.a aVar2) {
        executor.execute(new Runnable() { // from class: androidx.camera.core.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f15107q.m(nVar, matrix, nVar2, rect, aVar, aVar2);
            }
        });
        return "analyzeImage";
    }

    private void p(int i10, int i11, int i12, int i13) {
        Matrix matrixK = k(i10, i11, i12, i13, this.f15115b);
        this.f15124k = l(this.f15123j, matrixK);
        this.f15126m.setConcat(this.f15125l, matrixK);
    }

    private void q(n nVar, int i10) {
        q qVar = this.f15121h;
        if (qVar == null) {
            return;
        }
        qVar.m();
        this.f15121h = i(nVar.getWidth(), nVar.getHeight(), i10, this.f15121h.d(), this.f15121h.g());
        if (this.f15117d == 1) {
            ImageWriter imageWriter = this.f15122i;
            if (imageWriter != null) {
                H.a.a(imageWriter);
            }
            this.f15122i = H.a.c(this.f15121h.a(), this.f15121h.g());
        }
    }

    @Override // A.InterfaceC0645v0.a
    public void a(InterfaceC0645v0 interfaceC0645v0) {
        try {
            n nVarD = d(interfaceC0645v0);
            if (nVarD != null) {
                o(nVarD);
            }
        } catch (IllegalStateException e10) {
            C3236g0.d("ImageAnalysisAnalyzer", "Failed to acquire image.", e10);
        }
    }

    abstract n d(InterfaceC0645v0 interfaceC0645v0);

    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    com.google.common.util.concurrent.q<Void> e(final n nVar) {
        final Executor executor;
        final f.a aVar;
        boolean z10;
        q qVar;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        n nVarO;
        int i10 = this.f15118e ? this.f15115b : 0;
        synchronized (this.f15131r) {
            try {
                executor = this.f15120g;
                aVar = this.f15114a;
                z10 = this.f15118e && i10 != this.f15116c;
                if (z10) {
                    q(nVar, i10);
                }
                if (this.f15118e) {
                    h(nVar);
                }
                qVar = this.f15121h;
                imageWriter = this.f15122i;
                byteBuffer = this.f15127n;
                byteBuffer2 = this.f15128o;
                byteBuffer3 = this.f15129p;
                byteBuffer4 = this.f15130q;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar == null || executor == null || !this.f15132s) {
            return F.n.n(new androidx.core.os.k("No analyzer or executor currently set."));
        }
        if (qVar == null) {
            nVarO = null;
        } else if (this.f15117d == 2) {
            nVarO = ImageProcessingUtil.g(nVar, qVar, byteBuffer, i10, this.f15119f);
        } else if (this.f15117d != 1) {
            nVarO = null;
        } else {
            if (this.f15119f) {
                ImageProcessingUtil.c(nVar);
            }
            if (imageWriter == null || byteBuffer2 == null || byteBuffer3 == null || byteBuffer4 == null) {
                nVarO = null;
            } else {
                nVarO = ImageProcessingUtil.o(nVar, qVar, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i10);
            }
        }
        boolean z11 = nVarO == null;
        final n nVar2 = z11 ? nVar : nVarO;
        final Rect rect = new Rect();
        final Matrix matrix = new Matrix();
        synchronized (this.f15131r) {
            if (z10 && !z11) {
                try {
                    p(nVar.getWidth(), nVar.getHeight(), nVar2.getWidth(), nVar2.getHeight());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f15116c = i10;
            rect.set(this.f15124k);
            matrix.set(this.f15126m);
        }
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0194c() { // from class: androidx.camera.core.g
            @Override // androidx.concurrent.futures.c.InterfaceC0194c
            public final Object a(androidx.concurrent.futures.c.a aVar2) {
                return this.f15100a.n(executor, nVar, matrix, nVar2, rect, aVar, aVar2);
            }
        });
    }

    void f() {
        this.f15132s = true;
    }

    abstract void g();

    void j() {
        this.f15132s = false;
        g();
    }

    abstract void o(n nVar);

    void r(Executor executor, f.a aVar) {
        if (aVar == null) {
            g();
        }
        synchronized (this.f15131r) {
            this.f15114a = aVar;
            this.f15120g = executor;
        }
    }

    void s(boolean z10) {
        this.f15119f = z10;
    }

    void t(int i10) {
        this.f15117d = i10;
    }

    void u(boolean z10) {
        this.f15118e = z10;
    }

    void v(q qVar) {
        synchronized (this.f15131r) {
            this.f15121h = qVar;
        }
    }

    void w(int i10) {
        this.f15115b = i10;
    }

    void x(Matrix matrix) {
        synchronized (this.f15131r) {
            this.f15125l = matrix;
            this.f15126m = new Matrix(this.f15125l);
        }
    }

    void y(Rect rect) {
        synchronized (this.f15131r) {
            this.f15123j = rect;
            this.f15124k = new Rect(this.f15123j);
        }
    }
}
