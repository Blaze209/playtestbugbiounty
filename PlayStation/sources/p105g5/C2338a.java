package p105g5;

import L4.k;
import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: g5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArrayDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class C2338a extends Drawable implements Drawable.Callback, F, E {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private F f33905q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Drawable[] f33907v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final InterfaceC2340c[] f33908w;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C2341d f33906u = new C2341d();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Rect f33909x = new Rect();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f33910y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f33911z = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f33904A = false;

    /* JADX INFO: renamed from: g5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArrayDrawable.java */
    class C0404a implements InterfaceC2340c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f33912q;

        C0404a(int i10) {
            this.f33912q = i10;
        }

        @Override // p105g5.InterfaceC2340c
        public Drawable a(Drawable drawable) {
            return C2338a.this.e(this.f33912q, drawable);
        }

        @Override // p105g5.InterfaceC2340c
        public Drawable s() {
            return C2338a.this.b(this.f33912q);
        }
    }

    public C2338a(Drawable[] drawableArr) {
        int i10 = 0;
        k.g(drawableArr);
        this.f33907v = drawableArr;
        while (true) {
            Drawable[] drawableArr2 = this.f33907v;
            if (i10 >= drawableArr2.length) {
                this.f33908w = new InterfaceC2340c[drawableArr2.length];
                return;
            } else {
                C2342e.d(drawableArr2[i10], this, this);
                i10++;
            }
        }
    }

    private InterfaceC2340c a(int i10) {
        return new C0404a(i10);
    }

    public Drawable b(int i10) {
        k.b(Boolean.valueOf(i10 >= 0));
        k.b(Boolean.valueOf(i10 < this.f33907v.length));
        return this.f33907v[i10];
    }

    public InterfaceC2340c c(int i10) {
        k.b(Boolean.valueOf(i10 >= 0));
        k.b(Boolean.valueOf(i10 < this.f33908w.length));
        InterfaceC2340c[] interfaceC2340cArr = this.f33908w;
        if (interfaceC2340cArr[i10] == null) {
            interfaceC2340cArr[i10] = a(i10);
        }
        return this.f33908w[i10];
    }

    public int d() {
        return this.f33907v.length;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f33907v;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.draw(canvas);
            }
            i10++;
        }
    }

    public Drawable e(int i10, Drawable drawable) {
        k.b(Boolean.valueOf(i10 >= 0));
        k.b(Boolean.valueOf(i10 < this.f33907v.length));
        Drawable drawable2 = this.f33907v[i10];
        if (drawable != drawable2) {
            if (drawable != null && this.f33904A) {
                drawable.mutate();
            }
            C2342e.d(this.f33907v[i10], null, null);
            C2342e.d(drawable, null, null);
            C2342e.e(drawable, this.f33906u);
            C2342e.a(drawable, this);
            C2342e.d(drawable, this, this);
            this.f33911z = false;
            this.f33907v[i10] = drawable;
            invalidateSelf();
        }
        return drawable2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i10 = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.f33907v;
            if (i10 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicHeight());
            }
            i10++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i10 = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.f33907v;
            if (i10 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicWidth());
            }
            i10++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f33907v.length == 0) {
            return -2;
        }
        int i10 = 1;
        int iResolveOpacity = -1;
        while (true) {
            Drawable[] drawableArr = this.f33907v;
            if (i10 >= drawableArr.length) {
                return iResolveOpacity;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                iResolveOpacity = Drawable.resolveOpacity(iResolveOpacity, drawable.getOpacity());
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int i10 = 0;
        rect.left = 0;
        rect.top = 0;
        rect.right = 0;
        rect.bottom = 0;
        Rect rect2 = this.f33909x;
        while (true) {
            Drawable[] drawableArr = this.f33907v;
            if (i10 >= drawableArr.length) {
                return true;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.getPadding(rect2);
                rect.left = Math.max(rect.left, rect2.left);
                rect.top = Math.max(rect.top, rect2.top);
                rect.right = Math.max(rect.right, rect2.right);
                rect.bottom = Math.max(rect.bottom, rect2.bottom);
            }
            i10++;
        }
    }

    @Override // p105g5.F
    public void h(Matrix matrix) {
        F f10 = this.f33905q;
        if (f10 != null) {
            f10.h(matrix);
        } else {
            matrix.reset();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (!this.f33911z) {
            this.f33910y = false;
            int i10 = 0;
            while (true) {
                Drawable[] drawableArr = this.f33907v;
                boolean z10 = true;
                if (i10 >= drawableArr.length) {
                    break;
                }
                Drawable drawable = drawableArr[i10];
                boolean z11 = this.f33910y;
                if (drawable == null || !drawable.isStateful()) {
                    z10 = false;
                }
                this.f33910y = z11 | z10;
                i10++;
            }
            this.f33911z = true;
        }
        return this.f33910y;
    }

    @Override // p105g5.E
    public void j(F f10) {
        this.f33905q = f10;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f33907v;
            if (i10 >= drawableArr.length) {
                this.f33904A = true;
                return this;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.mutate();
            }
            i10++;
        }
    }

    @Override // p105g5.F
    public void n(RectF rectF) {
        F f10 = this.f33905q;
        if (f10 != null) {
            f10.n(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f33907v;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setBounds(rect);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        int i11 = 0;
        boolean z10 = false;
        while (true) {
            Drawable[] drawableArr = this.f33907v;
            if (i11 >= drawableArr.length) {
                return z10;
            }
            Drawable drawable = drawableArr[i11];
            if (drawable != null && drawable.setLevel(i10)) {
                z10 = true;
            }
            i11++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            Drawable[] drawableArr = this.f33907v;
            if (i10 >= drawableArr.length) {
                return z10;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null && drawable.setState(iArr)) {
                z10 = true;
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f33906u.b(i10);
        int i11 = 0;
        while (true) {
            Drawable[] drawableArr = this.f33907v;
            if (i11 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i11];
            if (drawable != null) {
                drawable.setAlpha(i10);
            }
            i11++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f33906u.c(colorFilter);
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f33907v;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f33906u.d(z10);
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f33907v;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setDither(z10);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f33906u.e(z10);
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f33907v;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setFilterBitmap(z10);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void setHotspot(float f10, float f11) {
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f33907v;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setHotspot(f10, f11);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f33907v;
            if (i10 >= drawableArr.length) {
                return visible;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setVisible(z10, z11);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
