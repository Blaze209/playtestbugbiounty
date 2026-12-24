package p068e0;

import D.c;
import D.t;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import app.notifee.core.event.BlockStateEvent;
import p354x.C3236g0;
import p354x.J0;

/* JADX INFO: compiled from: PreviewTransformation.java */
/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final m.d f31705i = m.d.FILL_CENTER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Size f31706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f31707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f31708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Matrix f31709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f31710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f31711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f31712g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private m.d f31713h = f31705i;

    /* JADX INFO: compiled from: PreviewTransformation.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31714a;

        static {
            int[] iArr = new int[m.d.values().length];
            f31714a = iArr;
            try {
                iArr[m.d.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31714a[m.d.FILL_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31714a[m.d.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31714a[m.d.FILL_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31714a[m.d.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31714a[m.d.FILL_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    f() {
    }

    private static RectF b(RectF rectF, float f10) {
        float f11 = f10 + f10;
        return new RectF(f11 - rectF.right, rectF.top, f11 - rectF.left, rectF.bottom);
    }

    private int e() {
        return !this.f31712g ? this.f31708c : -c.b(this.f31710e);
    }

    private Size f() {
        return t.i(this.f31708c) ? new Size(this.f31707b.height(), this.f31707b.width()) : new Size(this.f31707b.width(), this.f31707b.height());
    }

    private RectF l(Size size, int i10) {
        p340w0.f.i(m());
        Matrix matrixJ = j(size, i10);
        RectF rectF = new RectF(0.0f, 0.0f, this.f31706a.getWidth(), this.f31706a.getHeight());
        matrixJ.mapRect(rectF);
        return rectF;
    }

    private boolean m() {
        return (this.f31707b == null || this.f31706a == null || !(!this.f31712g || this.f31710e != -1)) ? false : true;
    }

    private static void p(Matrix matrix, RectF rectF, RectF rectF2, m.d dVar) {
        Matrix.ScaleToFit scaleToFit;
        switch (a.f31714a[dVar.ordinal()]) {
            case 1:
            case 2:
                scaleToFit = Matrix.ScaleToFit.CENTER;
                break;
            case 3:
            case 4:
                scaleToFit = Matrix.ScaleToFit.END;
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                scaleToFit = Matrix.ScaleToFit.START;
                break;
            default:
                C3236g0.c("PreviewTransform", "Unexpected crop rect: " + dVar);
                scaleToFit = Matrix.ScaleToFit.FILL;
                break;
        }
        if (dVar == m.d.FIT_CENTER || dVar == m.d.FIT_START || dVar == m.d.FIT_END) {
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
        } else {
            matrix.setRectToRect(rectF2, rectF, scaleToFit);
            matrix.invert(matrix);
        }
    }

    Bitmap a(Bitmap bitmap, Size size, int i10) {
        if (!m()) {
            return bitmap;
        }
        Matrix matrixK = k();
        RectF rectFL = l(size, i10);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixK);
        matrix.postScale(rectFL.width() / this.f31706a.getWidth(), rectFL.height() / this.f31706a.getHeight());
        matrix.postTranslate(rectFL.left, rectFL.top);
        canvas.drawBitmap(bitmap, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    Matrix c(Size size, int i10, Rect rect) {
        if (!m()) {
            return null;
        }
        Matrix matrix = new Matrix();
        h(size, i10).invert(matrix);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(0.0f, 0.0f, rect.width(), rect.height()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }

    RectF d(Size size, int i10) {
        RectF rectF = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        Size sizeF = f();
        RectF rectF2 = new RectF(0.0f, 0.0f, sizeF.getWidth(), sizeF.getHeight());
        Matrix matrix = new Matrix();
        p(matrix, rectF2, rectF, this.f31713h);
        matrix.mapRect(rectF2);
        return i10 == 1 ? b(rectF2, size.getWidth() / 2.0f) : rectF2;
    }

    m.d g() {
        return this.f31713h;
    }

    Matrix h(Size size, int i10) {
        if (!m()) {
            return null;
        }
        Matrix matrix = new Matrix(this.f31709d);
        matrix.postConcat(j(size, i10));
        return matrix;
    }

    Rect i() {
        return this.f31707b;
    }

    Matrix j(Size size, int i10) {
        p340w0.f.i(m());
        Matrix matrixD = t.d(new RectF(this.f31707b), n(size) ? new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()) : d(size, i10), this.f31708c);
        if (this.f31711f && this.f31712g) {
            if (t.i(this.f31708c)) {
                matrixD.preScale(1.0f, -1.0f, this.f31707b.centerX(), this.f31707b.centerY());
            } else {
                matrixD.preScale(-1.0f, 1.0f, this.f31707b.centerX(), this.f31707b.centerY());
            }
        }
        return matrixD;
    }

    Matrix k() {
        p340w0.f.i(m());
        RectF rectF = new RectF(0.0f, 0.0f, this.f31706a.getWidth(), this.f31706a.getHeight());
        return t.d(rectF, rectF, e());
    }

    boolean n(Size size) {
        return t.k(size, true, f(), false);
    }

    void o(int i10, int i11) {
        if (this.f31712g) {
            this.f31708c = i10;
            this.f31710e = i11;
        }
    }

    void q(m.d dVar) {
        this.f31713h = dVar;
    }

    void r(J0.h hVar, Size size, boolean z10) {
        C3236g0.a("PreviewTransform", "Transformation info set: " + hVar + " " + size + " " + z10);
        this.f31707b = hVar.a();
        this.f31708c = hVar.b();
        this.f31710e = hVar.d();
        this.f31706a = size;
        this.f31711f = z10;
        this.f31712g = hVar.e();
        this.f31709d = hVar.c();
    }

    void s(Size size, int i10, View view) {
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            C3236g0.l("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (m()) {
            if (view instanceof TextureView) {
                ((TextureView) view).setTransform(k());
            } else {
                Display display = view.getDisplay();
                boolean z10 = false;
                boolean z11 = (!this.f31712g || display == null || display.getRotation() == this.f31710e) ? false : true;
                if (!this.f31712g && e() != 0) {
                    z10 = true;
                }
                if (z11 || z10) {
                    C3236g0.c("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFL = l(size, i10);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(rectFL.width() / this.f31706a.getWidth());
            view.setScaleY(rectFL.height() / this.f31706a.getHeight());
            view.setTranslationX(rectFL.left - view.getLeft());
            view.setTranslationY(rectFL.top - view.getTop());
        }
    }
}
