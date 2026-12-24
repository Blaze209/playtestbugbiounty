package p099g;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.a;

/* JADX INFO: compiled from: DrawerArrowDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f33671m = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f33672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f33673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f33674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f33675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f33676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f33677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f33678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f33679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f33680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f33681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f33682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f33683l;

    private static float a(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    public void b(float f10) {
        if (this.f33681j != f10) {
            this.f33681j = f10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i10 = this.f33683l;
        boolean z10 = false;
        if (i10 != 0 && (i10 == 1 || (i10 == 3 ? a.f(this) == 0 : a.f(this) == 1))) {
            z10 = true;
        }
        float f10 = this.f33673b;
        float fA = a(this.f33674c, (float) Math.sqrt(f10 * f10 * 2.0f), this.f33681j);
        float fA2 = a(this.f33674c, this.f33675d, this.f33681j);
        float fRound = Math.round(a(0.0f, this.f33682k, this.f33681j));
        float fA3 = a(0.0f, f33671m, this.f33681j);
        float fA4 = a(z10 ? 0.0f : -180.0f, z10 ? 180.0f : 0.0f, this.f33681j);
        double d10 = fA;
        double d11 = fA3;
        boolean z11 = z10;
        float fRound2 = Math.round(Math.cos(d11) * d10);
        float fRound3 = Math.round(d10 * Math.sin(d11));
        this.f33678g.rewind();
        float fA5 = a(this.f33676e + this.f33672a.getStrokeWidth(), -this.f33682k, this.f33681j);
        float f11 = (-fA2) / 2.0f;
        this.f33678g.moveTo(f11 + fRound, 0.0f);
        this.f33678g.rLineTo(fA2 - (fRound * 2.0f), 0.0f);
        this.f33678g.moveTo(f11, fA5);
        this.f33678g.rLineTo(fRound2, fRound3);
        this.f33678g.moveTo(f11, -fA5);
        this.f33678g.rLineTo(fRound2, -fRound3);
        this.f33678g.close();
        canvas.save();
        float strokeWidth = this.f33672a.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        float f12 = this.f33676e;
        canvas.translate(bounds.centerX(), ((((int) (fHeight - (2.0f * f12))) / 4) * 2) + (strokeWidth * 1.5f) + f12);
        if (this.f33677f) {
            canvas.rotate(fA4 * (this.f33680i ^ z11 ? -1 : 1));
        } else if (z11) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f33678g, this.f33672a);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f33679h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f33679h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f33672a.getAlpha()) {
            this.f33672a.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f33672a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
