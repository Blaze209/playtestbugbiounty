package p105g5;

import L4.k;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: compiled from: RoundedCornersDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends C2344g implements j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Matrix f33976A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final float[] f33977B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final float[] f33978C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    final Paint f33979D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f33980E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f33981F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f33982G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f33983H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private float f33984I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f33985J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f33986K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final Path f33987L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final Path f33988M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final RectF f33989N;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    b f33990x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final RectF f33991y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private RectF f33992z;

    /* JADX INFO: compiled from: RoundedCornersDrawable.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f33993a;

        static {
            int[] iArr = new int[b.values().length];
            f33993a = iArr;
            try {
                iArr[b.CLIPPING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33993a[b.OVERLAY_COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: RoundedCornersDrawable.java */
    public enum b {
        OVERLAY_COLOR,
        CLIPPING
    }

    public m(Drawable drawable) {
        super((Drawable) k.g(drawable));
        this.f33990x = b.OVERLAY_COLOR;
        this.f33991y = new RectF();
        this.f33977B = new float[8];
        this.f33978C = new float[8];
        this.f33979D = new Paint(1);
        this.f33980E = false;
        this.f33981F = 0.0f;
        this.f33982G = 0;
        this.f33983H = 0;
        this.f33984I = 0.0f;
        this.f33985J = false;
        this.f33986K = false;
        this.f33987L = new Path();
        this.f33988M = new Path();
        this.f33989N = new RectF();
    }

    private void z() {
        float[] fArr;
        this.f33987L.reset();
        this.f33988M.reset();
        this.f33989N.set(getBounds());
        RectF rectF = this.f33989N;
        float f10 = this.f33984I;
        rectF.inset(f10, f10);
        if (this.f33990x == b.OVERLAY_COLOR) {
            this.f33987L.addRect(this.f33989N, Path.Direction.CW);
        }
        if (this.f33980E) {
            this.f33987L.addCircle(this.f33989N.centerX(), this.f33989N.centerY(), Math.min(this.f33989N.width(), this.f33989N.height()) / 2.0f, Path.Direction.CW);
        } else {
            this.f33987L.addRoundRect(this.f33989N, this.f33977B, Path.Direction.CW);
        }
        RectF rectF2 = this.f33989N;
        float f11 = this.f33984I;
        rectF2.inset(-f11, -f11);
        RectF rectF3 = this.f33989N;
        float f12 = this.f33981F;
        rectF3.inset(f12 / 2.0f, f12 / 2.0f);
        if (this.f33980E) {
            this.f33988M.addCircle(this.f33989N.centerX(), this.f33989N.centerY(), Math.min(this.f33989N.width(), this.f33989N.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i10 = 0;
            while (true) {
                fArr = this.f33978C;
                if (i10 >= fArr.length) {
                    break;
                }
                fArr[i10] = (this.f33977B[i10] + this.f33984I) - (this.f33981F / 2.0f);
                i10++;
            }
            this.f33988M.addRoundRect(this.f33989N, fArr, Path.Direction.CW);
        }
        RectF rectF4 = this.f33989N;
        float f13 = this.f33981F;
        rectF4.inset((-f13) / 2.0f, (-f13) / 2.0f);
    }

    @Override // p105g5.j
    public void c(int i10, float f10) {
        this.f33982G = i10;
        this.f33981F = f10;
        z();
        invalidateSelf();
    }

    @Override // p105g5.C2344g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f33991y.set(getBounds());
        int i10 = a.f33993a[this.f33990x.ordinal()];
        if (i10 == 1) {
            int iSave = canvas.save();
            canvas.clipPath(this.f33987L);
            super.draw(canvas);
            canvas.restoreToCount(iSave);
        } else if (i10 == 2) {
            if (this.f33985J) {
                RectF rectF = this.f33992z;
                if (rectF == null) {
                    this.f33992z = new RectF(this.f33991y);
                    this.f33976A = new Matrix();
                } else {
                    rectF.set(this.f33991y);
                }
                RectF rectF2 = this.f33992z;
                float f10 = this.f33981F;
                rectF2.inset(f10, f10);
                Matrix matrix = this.f33976A;
                if (matrix != null) {
                    matrix.setRectToRect(this.f33991y, this.f33992z, Matrix.ScaleToFit.FILL);
                }
                int iSave2 = canvas.save();
                canvas.clipRect(this.f33991y);
                canvas.concat(this.f33976A);
                super.draw(canvas);
                canvas.restoreToCount(iSave2);
            } else {
                super.draw(canvas);
            }
            this.f33979D.setStyle(Paint.Style.FILL);
            this.f33979D.setColor(this.f33983H);
            this.f33979D.setStrokeWidth(0.0f);
            this.f33979D.setFilterBitmap(x());
            this.f33987L.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.f33987L, this.f33979D);
            if (this.f33980E) {
                float fWidth = ((this.f33991y.width() - this.f33991y.height()) + this.f33981F) / 2.0f;
                float fHeight = ((this.f33991y.height() - this.f33991y.width()) + this.f33981F) / 2.0f;
                if (fWidth > 0.0f) {
                    RectF rectF3 = this.f33991y;
                    float f11 = rectF3.left;
                    canvas.drawRect(f11, rectF3.top, f11 + fWidth, rectF3.bottom, this.f33979D);
                    RectF rectF4 = this.f33991y;
                    float f12 = rectF4.right;
                    canvas.drawRect(f12 - fWidth, rectF4.top, f12, rectF4.bottom, this.f33979D);
                }
                if (fHeight > 0.0f) {
                    RectF rectF5 = this.f33991y;
                    float f13 = rectF5.left;
                    float f14 = rectF5.top;
                    canvas.drawRect(f13, f14, rectF5.right, f14 + fHeight, this.f33979D);
                    RectF rectF6 = this.f33991y;
                    float f15 = rectF6.left;
                    float f16 = rectF6.bottom;
                    canvas.drawRect(f15, f16 - fHeight, rectF6.right, f16, this.f33979D);
                }
            }
        }
        if (this.f33982G != 0) {
            this.f33979D.setStyle(Paint.Style.STROKE);
            this.f33979D.setColor(this.f33982G);
            this.f33979D.setStrokeWidth(this.f33981F);
            this.f33987L.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.f33988M, this.f33979D);
        }
    }

    @Override // p105g5.j
    public void f(boolean z10) {
        this.f33980E = z10;
        z();
        invalidateSelf();
    }

    @Override // p105g5.j
    public void i(boolean z10) {
        if (this.f33986K != z10) {
            this.f33986K = z10;
            invalidateSelf();
        }
    }

    @Override // p105g5.j
    public void l(boolean z10) {
        this.f33985J = z10;
        z();
        invalidateSelf();
    }

    @Override // p105g5.j
    public void o(float f10) {
        this.f33984I = f10;
        z();
        invalidateSelf();
    }

    @Override // p105g5.C2344g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        z();
    }

    @Override // p105g5.j
    public void r(float f10) {
        Arrays.fill(this.f33977B, f10);
        z();
        invalidateSelf();
    }

    @Override // p105g5.j
    public void t(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f33977B, 0.0f);
        } else {
            k.c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f33977B, 0, 8);
        }
        z();
        invalidateSelf();
    }

    public boolean x() {
        return this.f33986K;
    }

    public void y(int i10) {
        this.f33983H = i10;
        invalidateSelf();
    }

    @Override // p105g5.j
    public void e(boolean z10) {
    }
}
