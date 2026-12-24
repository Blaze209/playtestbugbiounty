package p105g5;

import L4.k;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: compiled from: RoundedColorDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends Drawable implements j {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    float[] f33971v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float[] f33969q = new float[8];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final float[] f33970u = new float[8];

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final Paint f33972w = new Paint(1);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f33973x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f33974y = 0.0f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f33975z = 0.0f;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f33961A = 0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f33962B = false;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f33963C = false;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    final Path f33964D = new Path();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    final Path f33965E = new Path();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f33966F = 0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final RectF f33967G = new RectF();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f33968H = 255;

    public l(int i10) {
        d(i10);
    }

    public static l a(ColorDrawable colorDrawable) {
        return new l(colorDrawable.getColor());
    }

    private void g() {
        float[] fArr;
        float[] fArr2;
        this.f33964D.reset();
        this.f33965E.reset();
        this.f33967G.set(getBounds());
        RectF rectF = this.f33967G;
        float f10 = this.f33974y;
        rectF.inset(f10 / 2.0f, f10 / 2.0f);
        int i10 = 0;
        if (this.f33973x) {
            this.f33965E.addCircle(this.f33967G.centerX(), this.f33967G.centerY(), Math.min(this.f33967G.width(), this.f33967G.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i11 = 0;
            while (true) {
                fArr = this.f33970u;
                if (i11 >= fArr.length) {
                    break;
                }
                fArr[i11] = (this.f33969q[i11] + this.f33975z) - (this.f33974y / 2.0f);
                i11++;
            }
            this.f33965E.addRoundRect(this.f33967G, fArr, Path.Direction.CW);
        }
        RectF rectF2 = this.f33967G;
        float f11 = this.f33974y;
        rectF2.inset((-f11) / 2.0f, (-f11) / 2.0f);
        float f12 = this.f33975z + (this.f33962B ? this.f33974y : 0.0f);
        this.f33967G.inset(f12, f12);
        if (this.f33973x) {
            this.f33964D.addCircle(this.f33967G.centerX(), this.f33967G.centerY(), Math.min(this.f33967G.width(), this.f33967G.height()) / 2.0f, Path.Direction.CW);
        } else if (this.f33962B) {
            if (this.f33971v == null) {
                this.f33971v = new float[8];
            }
            while (true) {
                fArr2 = this.f33971v;
                if (i10 >= fArr2.length) {
                    break;
                }
                fArr2[i10] = this.f33969q[i10] - this.f33974y;
                i10++;
            }
            this.f33964D.addRoundRect(this.f33967G, fArr2, Path.Direction.CW);
        } else {
            this.f33964D.addRoundRect(this.f33967G, this.f33969q, Path.Direction.CW);
        }
        float f13 = -f12;
        this.f33967G.inset(f13, f13);
    }

    public boolean b() {
        return this.f33963C;
    }

    @Override // p105g5.j
    public void c(int i10, float f10) {
        if (this.f33961A != i10) {
            this.f33961A = i10;
            invalidateSelf();
        }
        if (this.f33974y != f10) {
            this.f33974y = f10;
            g();
            invalidateSelf();
        }
    }

    public void d(int i10) {
        if (this.f33966F != i10) {
            this.f33966F = i10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f33972w.setColor(C2342e.c(this.f33966F, this.f33968H));
        this.f33972w.setStyle(Paint.Style.FILL);
        this.f33972w.setFilterBitmap(b());
        canvas.drawPath(this.f33964D, this.f33972w);
        if (this.f33974y != 0.0f) {
            this.f33972w.setColor(C2342e.c(this.f33961A, this.f33968H));
            this.f33972w.setStyle(Paint.Style.STROKE);
            this.f33972w.setStrokeWidth(this.f33974y);
            canvas.drawPath(this.f33965E, this.f33972w);
        }
    }

    @Override // p105g5.j
    public void f(boolean z10) {
        this.f33973x = z10;
        g();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f33968H;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return C2342e.b(C2342e.c(this.f33966F, this.f33968H));
    }

    @Override // p105g5.j
    public void i(boolean z10) {
        if (this.f33963C != z10) {
            this.f33963C = z10;
            invalidateSelf();
        }
    }

    @Override // p105g5.j
    public void l(boolean z10) {
        if (this.f33962B != z10) {
            this.f33962B = z10;
            g();
            invalidateSelf();
        }
    }

    @Override // p105g5.j
    public void o(float f10) {
        if (this.f33975z != f10) {
            this.f33975z = f10;
            g();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        g();
    }

    @Override // p105g5.j
    public void r(float f10) {
        k.c(f10 >= 0.0f, "radius should be non negative");
        Arrays.fill(this.f33969q, f10);
        g();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f33968H) {
            this.f33968H = i10;
            invalidateSelf();
        }
    }

    @Override // p105g5.j
    public void t(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f33969q, 0.0f);
        } else {
            k.c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f33969q, 0, 8);
        }
        g();
        invalidateSelf();
    }

    @Override // p105g5.j
    public void e(boolean z10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
