package p105g5;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: g5.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ForwardingDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class C2344g extends Drawable implements Drawable.Callback, F, E, InterfaceC2340c {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Matrix f33941w = new Matrix();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f33942q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C2341d f33943u = new C2341d();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected F f33944v;

    public C2344g(Drawable drawable) {
        this.f33942q = drawable;
        C2342e.d(drawable, this, this);
    }

    @Override // p105g5.InterfaceC2340c
    public Drawable a(Drawable drawable) {
        return v(drawable);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f33942q;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        Drawable drawable = this.f33942q;
        return drawable == null ? super.getConstantState() : drawable.getConstantState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f33942q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f33942q;
        return drawable == null ? super.getIntrinsicHeight() : drawable.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f33942q;
        return drawable == null ? super.getIntrinsicWidth() : drawable.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f33942q;
        if (drawable == null) {
            return 0;
        }
        return drawable.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Drawable drawable = this.f33942q;
        return drawable == null ? super.getPadding(rect) : drawable.getPadding(rect);
    }

    @Override // p105g5.F
    public void h(Matrix matrix) {
        u(matrix);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f33942q;
        if (drawable == null) {
            return false;
        }
        return drawable.isStateful();
    }

    @Override // p105g5.E
    public void j(F f10) {
        this.f33944v = f10;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f33942q;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // p105g5.F
    public void n(RectF rectF) {
        F f10 = this.f33944v;
        if (f10 != null) {
            f10.n(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f33942q;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        Drawable drawable = this.f33942q;
        return drawable == null ? super.onLevelChange(i10) : drawable.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f33942q;
        return drawable == null ? super.onStateChange(iArr) : drawable.setState(iArr);
    }

    @Override // p105g5.InterfaceC2340c
    public Drawable s() {
        return getCurrent();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f33943u.b(i10);
        Drawable drawable = this.f33942q;
        if (drawable != null) {
            drawable.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f33943u.c(colorFilter);
        Drawable drawable = this.f33942q;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f33943u.d(z10);
        Drawable drawable = this.f33942q;
        if (drawable != null) {
            drawable.setDither(z10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f33943u.e(z10);
        Drawable drawable = this.f33942q;
        if (drawable != null) {
            drawable.setFilterBitmap(z10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void setHotspot(float f10, float f11) {
        Drawable drawable = this.f33942q;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        Drawable drawable = this.f33942q;
        return drawable == null ? visible : drawable.setVisible(z10, z11);
    }

    protected void u(Matrix matrix) {
        F f10 = this.f33944v;
        if (f10 != null) {
            f10.h(matrix);
        } else {
            matrix.reset();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    public Drawable v(Drawable drawable) {
        Drawable drawableW = w(drawable);
        invalidateSelf();
        return drawableW;
    }

    protected Drawable w(Drawable drawable) {
        Drawable drawable2 = this.f33942q;
        C2342e.d(drawable2, null, null);
        C2342e.d(drawable, null, null);
        C2342e.e(drawable, this.f33943u);
        C2342e.a(drawable, this);
        C2342e.d(drawable, this, this);
        this.f33942q = drawable;
        return drawable2;
    }
}
