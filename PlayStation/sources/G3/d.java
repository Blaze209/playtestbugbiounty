package G3;

import A3.q;
import K3.j;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import p358x3.L;
import p358x3.O;
import p358x3.T;

/* JADX INFO: compiled from: ImageLayer.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends b {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Paint f3030E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Rect f3031F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Rect f3032G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final O f3033H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private A3.a<ColorFilter, ColorFilter> f3034I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private A3.a<Bitmap, Bitmap> f3035J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private A3.c f3036K;

    d(L l10, e eVar) {
        super(l10, eVar);
        this.f3030E = new p373y3.a(3);
        this.f3031F = new Rect();
        this.f3032G = new Rect();
        this.f3033H = l10.P(eVar.n());
        if (z() != null) {
            this.f3036K = new A3.c(this, this, z());
        }
    }

    private Bitmap Q() {
        Bitmap bitmapH;
        A3.a<Bitmap, Bitmap> aVar = this.f3035J;
        if (aVar != null && (bitmapH = aVar.h()) != null) {
            return bitmapH;
        }
        Bitmap bitmapG = this.f3009p.G(this.f3010q.n());
        if (bitmapG != null) {
            return bitmapG;
        }
        O o10 = this.f3033H;
        if (o10 != null) {
            return o10.b();
        }
        return null;
    }

    @Override // G3.b, D3.f
    public <T> void d(T t10, L3.c<T> cVar) {
        super.d(t10, cVar);
        if (t10 == T.f49304K) {
            if (cVar == null) {
                this.f3034I = null;
                return;
            } else {
                this.f3034I = new q(cVar);
                return;
            }
        }
        if (t10 == T.f49307N) {
            if (cVar == null) {
                this.f3035J = null;
            } else {
                this.f3035J = new q(cVar);
            }
        }
    }

    @Override // G3.b, p388z3.e
    public void f(RectF rectF, Matrix matrix, boolean z10) {
        super.f(rectF, matrix, z10);
        if (this.f3033H != null) {
            float fE = j.e();
            rectF.set(0.0f, 0.0f, this.f3033H.f() * fE, this.f3033H.d() * fE);
            this.f3008o.mapRect(rectF);
        }
    }

    @Override // G3.b
    public void u(Canvas canvas, Matrix matrix, int i10) {
        Bitmap bitmapQ = Q();
        if (bitmapQ == null || bitmapQ.isRecycled() || this.f3033H == null) {
            return;
        }
        float fE = j.e();
        this.f3030E.setAlpha(i10);
        A3.a<ColorFilter, ColorFilter> aVar = this.f3034I;
        if (aVar != null) {
            this.f3030E.setColorFilter(aVar.h());
        }
        canvas.save();
        canvas.concat(matrix);
        this.f3031F.set(0, 0, bitmapQ.getWidth(), bitmapQ.getHeight());
        if (this.f3009p.Q()) {
            this.f3032G.set(0, 0, (int) (this.f3033H.f() * fE), (int) (this.f3033H.d() * fE));
        } else {
            this.f3032G.set(0, 0, (int) (bitmapQ.getWidth() * fE), (int) (bitmapQ.getHeight() * fE));
        }
        A3.c cVar = this.f3036K;
        if (cVar != null) {
            cVar.b(this.f3030E, matrix, i10);
        }
        canvas.drawBitmap(bitmapQ, this.f3031F, this.f3032G, this.f3030E);
        canvas.restore();
    }
}
