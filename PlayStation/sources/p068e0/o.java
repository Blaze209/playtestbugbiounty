package p068e0;

import D.s;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Rational;
import android.util.Size;
import p354x.AbstractC3244k0;

/* JADX INFO: compiled from: PreviewViewMeteringPointFactory.java */
/* JADX INFO: loaded from: classes.dex */
class o extends AbstractC3244k0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final PointF f31761e = new PointF(2.0f, 2.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f31762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Rect f31763c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Matrix f31764d;

    o(f fVar) {
        this.f31762b = fVar;
    }

    @Override // p354x.AbstractC3244k0
    protected PointF a(float f10, float f11) {
        float[] fArr = {f10, f11};
        synchronized (this) {
            try {
                Matrix matrix = this.f31764d;
                if (matrix == null) {
                    return f31761e;
                }
                matrix.mapPoints(fArr);
                return new PointF(fArr[0], fArr[1]);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void f(Size size, int i10) {
        Rect rect;
        s.b();
        synchronized (this) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0 && (rect = this.f31763c) != null) {
                    this.f31764d = this.f31762b.c(size, i10, rect);
                    return;
                }
                this.f31764d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g(Rect rect) {
        e(new Rational(rect.width(), rect.height()));
        synchronized (this) {
            this.f31763c = rect;
        }
    }
}
