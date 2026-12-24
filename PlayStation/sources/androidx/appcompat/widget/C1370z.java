package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.view.C1382f0;

/* JADX INFO: renamed from: androidx.appcompat.widget.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatSeekBarHelper.java */
/* JADX INFO: loaded from: classes.dex */
class C1370z extends C1365u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f14931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f14932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f14933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f14934g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14935h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f14936i;

    C1370z(SeekBar seekBar) {
        super(seekBar);
        this.f14933f = null;
        this.f14934g = null;
        this.f14935h = false;
        this.f14936i = false;
        this.f14931d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f14932e;
        if (drawable != null) {
            if (this.f14935h || this.f14936i) {
                Drawable drawableR = androidx.core.graphics.drawable.a.r(drawable.mutate());
                this.f14932e = drawableR;
                if (this.f14935h) {
                    androidx.core.graphics.drawable.a.o(drawableR, this.f14933f);
                }
                if (this.f14936i) {
                    androidx.core.graphics.drawable.a.p(this.f14932e, this.f14934g);
                }
                if (this.f14932e.isStateful()) {
                    this.f14932e.setState(this.f14931d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.C1365u
    void c(AttributeSet attributeSet, int i10) {
        super.c(attributeSet, i10);
        h0 h0VarV = h0.v(this.f14931d.getContext(), attributeSet, p067e.j.f31511T, i10, 0);
        SeekBar seekBar = this.f14931d;
        C1382f0.l0(seekBar, seekBar.getContext(), p067e.j.f31511T, attributeSet, h0VarV.r(), i10, 0);
        Drawable drawableH = h0VarV.h(p067e.j.f31515U);
        if (drawableH != null) {
            this.f14931d.setThumb(drawableH);
        }
        j(h0VarV.g(p067e.j.f31519V));
        if (h0VarV.s(p067e.j.f31527X)) {
            this.f14934g = O.e(h0VarV.k(p067e.j.f31527X, -1), this.f14934g);
            this.f14936i = true;
        }
        if (h0VarV.s(p067e.j.f31523W)) {
            this.f14933f = h0VarV.c(p067e.j.f31523W);
            this.f14935h = true;
        }
        h0VarV.x();
        f();
    }

    void g(Canvas canvas) {
        if (this.f14932e != null) {
            int max = this.f14931d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f14932e.getIntrinsicWidth();
                int intrinsicHeight = this.f14932e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f14932e.setBounds(-i10, -i11, i10, i11);
                float width = ((this.f14931d.getWidth() - this.f14931d.getPaddingLeft()) - this.f14931d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f14931d.getPaddingLeft(), this.f14931d.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f14932e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f14932e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f14931d.getDrawableState())) {
            this.f14931d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f14932e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f14932e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f14932e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f14931d);
            androidx.core.graphics.drawable.a.m(drawable, this.f14931d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f14931d.getDrawableState());
            }
            f();
        }
        this.f14931d.invalidate();
    }
}
