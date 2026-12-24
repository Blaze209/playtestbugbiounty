package p130i0;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: RoundRectDrawable.java */
/* JADX INFO: loaded from: classes.dex */
class e extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f36786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f36787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f36788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f36789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f36790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f36791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f36792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f36793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuffColorFilter f36794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f36795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PorterDuff.Mode f36796k;

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    private void e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f36793h = colorStateList;
        this.f36787b.setColor(colorStateList.getColorForState(getState(), this.f36793h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f36788c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f36789d.set(rect);
        if (this.f36791f) {
            this.f36789d.inset((int) Math.ceil(f.a(this.f36790e, this.f36786a, this.f36792g)), (int) Math.ceil(f.b(this.f36790e, this.f36786a, this.f36792g)));
            this.f36788c.set(this.f36789d);
        }
    }

    public ColorStateList b() {
        return this.f36793h;
    }

    float c() {
        return this.f36790e;
    }

    public float d() {
        return this.f36786a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f36787b;
        if (this.f36794i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f36794i);
            z10 = true;
        }
        RectF rectF = this.f36788c;
        float f10 = this.f36786a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    public void f(ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    void g(float f10, boolean z10, boolean z11) {
        if (f10 == this.f36790e && this.f36791f == z10 && this.f36792g == z11) {
            return;
        }
        this.f36790e = f10;
        this.f36791f = z10;
        this.f36792g = z11;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f36789d, this.f36786a);
    }

    void h(float f10) {
        if (f10 == this.f36786a) {
            return;
        }
        this.f36786a = f10;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f36795j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f36793h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f36793h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z10 = colorForState != this.f36787b.getColor();
        if (z10) {
            this.f36787b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f36795j;
        if (colorStateList2 == null || (mode = this.f36796k) == null) {
            return z10;
        }
        this.f36794i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f36787b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f36787b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f36795j = colorStateList;
        this.f36794i = a(colorStateList, this.f36796k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f36796k = mode;
        this.f36794i = a(this.f36795j, mode);
        invalidateSelf();
    }
}
