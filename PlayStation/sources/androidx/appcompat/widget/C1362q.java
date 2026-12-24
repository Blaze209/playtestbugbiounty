package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.view.C1382f0;

/* JADX INFO: renamed from: androidx.appcompat.widget.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatImageHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class C1362q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f14908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f0 f14909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f0 f14910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f0 f14911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14912e = 0;

    public C1362q(ImageView imageView) {
        this.f14908a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f14911d == null) {
            this.f14911d = new f0();
        }
        f0 f0Var = this.f14911d;
        f0Var.a();
        ColorStateList colorStateListA = androidx.core.widget.e.a(this.f14908a);
        if (colorStateListA != null) {
            f0Var.f14830d = true;
            f0Var.f14827a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.e.b(this.f14908a);
        if (modeB != null) {
            f0Var.f14829c = true;
            f0Var.f14828b = modeB;
        }
        if (!f0Var.f14830d && !f0Var.f14829c) {
            return false;
        }
        C1356k.i(drawable, f0Var, this.f14908a.getDrawableState());
        return true;
    }

    private boolean l() {
        return this.f14909b != null;
    }

    void b() {
        if (this.f14908a.getDrawable() != null) {
            this.f14908a.getDrawable().setLevel(this.f14912e);
        }
    }

    void c() {
        Drawable drawable = this.f14908a.getDrawable();
        if (drawable != null) {
            O.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            f0 f0Var = this.f14910c;
            if (f0Var != null) {
                C1356k.i(drawable, f0Var, this.f14908a.getDrawableState());
                return;
            }
            f0 f0Var2 = this.f14909b;
            if (f0Var2 != null) {
                C1356k.i(drawable, f0Var2, this.f14908a.getDrawableState());
            }
        }
    }

    ColorStateList d() {
        f0 f0Var = this.f14910c;
        if (f0Var != null) {
            return f0Var.f14827a;
        }
        return null;
    }

    PorterDuff.Mode e() {
        f0 f0Var = this.f14910c;
        if (f0Var != null) {
            return f0Var.f14828b;
        }
        return null;
    }

    boolean f() {
        return !(this.f14908a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i10) {
        int iN;
        h0 h0VarV = h0.v(this.f14908a.getContext(), attributeSet, p067e.j.f31492P, i10, 0);
        ImageView imageView = this.f14908a;
        C1382f0.l0(imageView, imageView.getContext(), p067e.j.f31492P, attributeSet, h0VarV.r(), i10, 0);
        try {
            Drawable drawable = this.f14908a.getDrawable();
            if (drawable == null && (iN = h0VarV.n(p067e.j.f31497Q, -1)) != -1 && (drawable = p083f.a.b(this.f14908a.getContext(), iN)) != null) {
                this.f14908a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                O.b(drawable);
            }
            if (h0VarV.s(p067e.j.f31502R)) {
                androidx.core.widget.e.c(this.f14908a, h0VarV.c(p067e.j.f31502R));
            }
            if (h0VarV.s(p067e.j.f31507S)) {
                androidx.core.widget.e.d(this.f14908a, O.e(h0VarV.k(p067e.j.f31507S, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void h(Drawable drawable) {
        this.f14912e = drawable.getLevel();
    }

    public void i(int i10) {
        if (i10 != 0) {
            Drawable drawableB = p083f.a.b(this.f14908a.getContext(), i10);
            if (drawableB != null) {
                O.b(drawableB);
            }
            this.f14908a.setImageDrawable(drawableB);
        } else {
            this.f14908a.setImageDrawable(null);
        }
        c();
    }

    void j(ColorStateList colorStateList) {
        if (this.f14910c == null) {
            this.f14910c = new f0();
        }
        f0 f0Var = this.f14910c;
        f0Var.f14827a = colorStateList;
        f0Var.f14830d = true;
        c();
    }

    void k(PorterDuff.Mode mode) {
        if (this.f14910c == null) {
            this.f14910c = new f0();
        }
        f0 f0Var = this.f14910c;
        f0Var.f14828b = mode;
        f0Var.f14829c = true;
        c();
    }
}
