package com.google.android.material.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.T;

/* JADX INFO: compiled from: ForegroundLinearLayout.java */
/* JADX INFO: loaded from: classes2.dex */
public class h extends T {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Drawable f27863I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Rect f27864J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Rect f27865K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f27866L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    protected boolean f27867M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    boolean f27868N;

    public h(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f27863I;
        if (drawable != null) {
            if (this.f27868N) {
                this.f27868N = false;
                Rect rect = this.f27864J;
                Rect rect2 = this.f27865K;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f27867M) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f27866L, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    @TargetApi(21)
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f27863I;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f27863I;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f27863I.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f27863I;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f27866L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f27863I;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.T, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f27868N = z10 | this.f27868N;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f27868N = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f27863I;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f27863I);
            }
            this.f27863I = drawable;
            this.f27868N = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f27866L == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i10) {
        if (this.f27866L != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.f27866L = i10;
            if (i10 == 119 && this.f27863I != null) {
                this.f27863I.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f27863I;
    }

    public h(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f27864J = new Rect();
        this.f27865K = new Rect();
        this.f27866L = 119;
        this.f27867M = true;
        this.f27868N = false;
        TypedArray typedArrayI = r.i(context, attributeSet, p243p8.l.f43110m2, i10, 0, new int[0]);
        this.f27866L = typedArrayI.getInt(p243p8.l.f43128o2, this.f27866L);
        Drawable drawable = typedArrayI.getDrawable(p243p8.l.f43119n2);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f27867M = typedArrayI.getBoolean(p243p8.l.f43137p2, true);
        typedArrayI.recycle();
    }
}
