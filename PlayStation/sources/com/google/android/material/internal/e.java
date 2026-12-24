package com.google.android.material.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: FadeThroughDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f27855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Drawable f27856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f27857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f27858d;

    public void a(float f10) {
        if (this.f27858d != f10) {
            this.f27858d = f10;
            f.a(f10, this.f27857c);
            this.f27855a.setAlpha((int) (this.f27857c[0] * 255.0f));
            this.f27856b.setAlpha((int) (this.f27857c[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f27855a.draw(canvas);
        this.f27856b.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return Math.max(this.f27855a.getIntrinsicHeight(), this.f27856b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.max(this.f27855a.getIntrinsicWidth(), this.f27856b.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return Math.max(this.f27855a.getMinimumHeight(), this.f27856b.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return Math.max(this.f27855a.getMinimumWidth(), this.f27856b.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f27855a.isStateful() || this.f27856b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f27858d <= 0.5f) {
            this.f27855a.setAlpha(i10);
            this.f27856b.setAlpha(0);
        } else {
            this.f27855a.setAlpha(0);
            this.f27856b.setAlpha(i10);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        this.f27855a.setBounds(i10, i11, i12, i13);
        this.f27856b.setBounds(i10, i11, i12, i13);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f27855a.setColorFilter(colorFilter);
        this.f27856b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return this.f27855a.setState(iArr) || this.f27856b.setState(iArr);
    }
}
