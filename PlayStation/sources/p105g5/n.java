package p105g5;

import L4.k;
import V5.b;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: compiled from: RoundedDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends Drawable implements j, E {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    float[] f34000D;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    RectF f34005I;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    Matrix f34011O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    Matrix f34012P;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private F f34018V;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Drawable f34019q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f34020u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected boolean f34021v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected float f34022w = 0.0f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected final Path f34023x = new Path();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected boolean f34024y = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected int f34025z = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected final Path f33997A = new Path();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final float[] f33998B = new float[8];

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final float[] f33999C = new float[8];

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    final RectF f34001E = new RectF();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    final RectF f34002F = new RectF();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    final RectF f34003G = new RectF();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    final RectF f34004H = new RectF();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    final Matrix f34006J = new Matrix();

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    final Matrix f34007K = new Matrix();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    final Matrix f34008L = new Matrix();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    final Matrix f34009M = new Matrix();

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    final Matrix f34010N = new Matrix();

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    final Matrix f34013Q = new Matrix();

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private float f34014R = 0.0f;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f34015S = false;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f34016T = false;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f34017U = true;

    n(Drawable drawable) {
        this.f34019q = drawable;
    }

    private static Matrix a(Matrix matrix) {
        if (matrix == null) {
            return null;
        }
        return new Matrix(matrix);
    }

    private static boolean d(Matrix matrix, Matrix matrix2) {
        if (matrix == null && matrix2 == null) {
            return true;
        }
        if (matrix == null || matrix2 == null) {
            return false;
        }
        return matrix.equals(matrix2);
    }

    public boolean b() {
        return this.f34016T;
    }

    @Override // p105g5.j
    public void c(int i10, float f10) {
        if (this.f34025z == i10 && this.f34022w == f10) {
            return;
        }
        this.f34025z = i10;
        this.f34022w = f10;
        this.f34017U = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        this.f34019q.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (b.d()) {
            b.a("RoundedDrawable#draw");
        }
        this.f34019q.draw(canvas);
        if (b.d()) {
            b.b();
        }
    }

    @Override // p105g5.j
    public void f(boolean z10) {
        this.f34020u = z10;
        this.f34017U = true;
        invalidateSelf();
    }

    boolean g() {
        return this.f34020u || this.f34021v || this.f34022w > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f34019q.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f34019q.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f34019q.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f34019q.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f34019q.getOpacity();
    }

    protected void h() {
        float[] fArr;
        if (this.f34017U) {
            this.f33997A.reset();
            RectF rectF = this.f34001E;
            float f10 = this.f34022w;
            rectF.inset(f10 / 2.0f, f10 / 2.0f);
            if (this.f34020u) {
                this.f33997A.addCircle(this.f34001E.centerX(), this.f34001E.centerY(), Math.min(this.f34001E.width(), this.f34001E.height()) / 2.0f, Path.Direction.CW);
            } else {
                int i10 = 0;
                while (true) {
                    fArr = this.f33999C;
                    if (i10 >= fArr.length) {
                        break;
                    }
                    fArr[i10] = (this.f33998B[i10] + this.f34014R) - (this.f34022w / 2.0f);
                    i10++;
                }
                this.f33997A.addRoundRect(this.f34001E, fArr, Path.Direction.CW);
            }
            RectF rectF2 = this.f34001E;
            float f11 = this.f34022w;
            rectF2.inset((-f11) / 2.0f, (-f11) / 2.0f);
            this.f34023x.reset();
            float f12 = this.f34014R + (this.f34015S ? this.f34022w : 0.0f);
            this.f34001E.inset(f12, f12);
            if (this.f34020u) {
                this.f34023x.addCircle(this.f34001E.centerX(), this.f34001E.centerY(), Math.min(this.f34001E.width(), this.f34001E.height()) / 2.0f, Path.Direction.CW);
            } else if (this.f34015S) {
                if (this.f34000D == null) {
                    this.f34000D = new float[8];
                }
                for (int i11 = 0; i11 < this.f33999C.length; i11++) {
                    this.f34000D[i11] = this.f33998B[i11] - this.f34022w;
                }
                this.f34023x.addRoundRect(this.f34001E, this.f34000D, Path.Direction.CW);
            } else {
                this.f34023x.addRoundRect(this.f34001E, this.f33998B, Path.Direction.CW);
            }
            float f13 = -f12;
            this.f34001E.inset(f13, f13);
            this.f34023x.setFillType(Path.FillType.WINDING);
            this.f34017U = false;
        }
    }

    @Override // p105g5.j
    public void i(boolean z10) {
        if (this.f34016T != z10) {
            this.f34016T = z10;
            invalidateSelf();
        }
    }

    @Override // p105g5.E
    public void j(F f10) {
        this.f34018V = f10;
    }

    protected void k() {
        Matrix matrix;
        Matrix matrix2;
        F f10 = this.f34018V;
        if (f10 != null) {
            f10.h(this.f34008L);
            this.f34018V.n(this.f34001E);
        } else {
            this.f34008L.reset();
            this.f34001E.set(getBounds());
        }
        this.f34003G.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        this.f34004H.set(this.f34019q.getBounds());
        Matrix matrix3 = this.f34006J;
        RectF rectF = this.f34003G;
        RectF rectF2 = this.f34004H;
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        matrix3.setRectToRect(rectF, rectF2, scaleToFit);
        if (this.f34015S) {
            RectF rectF3 = this.f34005I;
            if (rectF3 == null) {
                this.f34005I = new RectF(this.f34001E);
            } else {
                rectF3.set(this.f34001E);
            }
            RectF rectF4 = this.f34005I;
            float f11 = this.f34022w;
            rectF4.inset(f11, f11);
            if (this.f34011O == null) {
                this.f34011O = new Matrix();
            }
            this.f34011O.setRectToRect(this.f34001E, this.f34005I, scaleToFit);
        } else {
            Matrix matrix4 = this.f34011O;
            if (matrix4 != null) {
                matrix4.reset();
            }
        }
        if (!this.f34008L.equals(this.f34009M) || !this.f34006J.equals(this.f34007K) || ((matrix2 = this.f34011O) != null && !d(matrix2, this.f34012P))) {
            this.f34024y = true;
            this.f34008L.invert(this.f34010N);
            this.f34013Q.set(this.f34008L);
            if (this.f34015S && (matrix = this.f34011O) != null) {
                this.f34013Q.postConcat(matrix);
            }
            this.f34013Q.preConcat(this.f34006J);
            this.f34009M.set(this.f34008L);
            this.f34007K.set(this.f34006J);
            if (this.f34015S) {
                Matrix matrix5 = this.f34012P;
                if (matrix5 == null) {
                    this.f34012P = a(this.f34011O);
                } else {
                    matrix5.set(this.f34011O);
                }
            } else {
                Matrix matrix6 = this.f34012P;
                if (matrix6 != null) {
                    matrix6.reset();
                }
            }
        }
        if (this.f34001E.equals(this.f34002F)) {
            return;
        }
        this.f34017U = true;
        this.f34002F.set(this.f34001E);
    }

    @Override // p105g5.j
    public void l(boolean z10) {
        if (this.f34015S != z10) {
            this.f34015S = z10;
            this.f34017U = true;
            invalidateSelf();
        }
    }

    @Override // p105g5.j
    public void o(float f10) {
        if (this.f34014R != f10) {
            this.f34014R = f10;
            this.f34017U = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f34019q.setBounds(rect);
    }

    @Override // p105g5.j
    public void r(float f10) {
        k.i(f10 >= 0.0f);
        Arrays.fill(this.f33998B, f10);
        this.f34021v = f10 != 0.0f;
        this.f34017U = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f34019q.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int i10, PorterDuff.Mode mode) {
        this.f34019q.setColorFilter(i10, mode);
    }

    @Override // p105g5.j
    public void t(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f33998B, 0.0f);
            this.f34021v = false;
        } else {
            k.c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f33998B, 0, 8);
            this.f34021v = false;
            for (int i10 = 0; i10 < 8; i10++) {
                this.f34021v |= fArr[i10] > 0.0f;
            }
        }
        this.f34017U = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f34019q.setColorFilter(colorFilter);
    }

    public void e(boolean z10) {
    }
}
