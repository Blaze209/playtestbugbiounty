package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.C1382f0;

/* JADX INFO: renamed from: androidx.appcompat.widget.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatBackgroundHelper.java */
/* JADX INFO: loaded from: classes.dex */
class C1350e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f14814a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f0 f14817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f0 f14818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f0 f14819f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14816c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1356k f14815b = C1356k.b();

    C1350e(View view) {
        this.f14814a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f14819f == null) {
            this.f14819f = new f0();
        }
        f0 f0Var = this.f14819f;
        f0Var.a();
        ColorStateList colorStateListR = C1382f0.r(this.f14814a);
        if (colorStateListR != null) {
            f0Var.f14830d = true;
            f0Var.f14827a = colorStateListR;
        }
        PorterDuff.Mode modeS = C1382f0.s(this.f14814a);
        if (modeS != null) {
            f0Var.f14829c = true;
            f0Var.f14828b = modeS;
        }
        if (!f0Var.f14830d && !f0Var.f14829c) {
            return false;
        }
        C1356k.i(drawable, f0Var, this.f14814a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f14817d != null;
    }

    void b() {
        Drawable background = this.f14814a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            f0 f0Var = this.f14818e;
            if (f0Var != null) {
                C1356k.i(background, f0Var, this.f14814a.getDrawableState());
                return;
            }
            f0 f0Var2 = this.f14817d;
            if (f0Var2 != null) {
                C1356k.i(background, f0Var2, this.f14814a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        f0 f0Var = this.f14818e;
        if (f0Var != null) {
            return f0Var.f14827a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        f0 f0Var = this.f14818e;
        if (f0Var != null) {
            return f0Var.f14828b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i10) {
        h0 h0VarV = h0.v(this.f14814a.getContext(), attributeSet, p067e.j.f31471K3, i10, 0);
        View view = this.f14814a;
        C1382f0.l0(view, view.getContext(), p067e.j.f31471K3, attributeSet, h0VarV.r(), i10, 0);
        try {
            if (h0VarV.s(p067e.j.f31476L3)) {
                this.f14816c = h0VarV.n(p067e.j.f31476L3, -1);
                ColorStateList colorStateListF = this.f14815b.f(this.f14814a.getContext(), this.f14816c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            if (h0VarV.s(p067e.j.f31481M3)) {
                C1382f0.s0(this.f14814a, h0VarV.c(p067e.j.f31481M3));
            }
            if (h0VarV.s(p067e.j.f31486N3)) {
                C1382f0.t0(this.f14814a, O.e(h0VarV.k(p067e.j.f31486N3, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void f(Drawable drawable) {
        this.f14816c = -1;
        h(null);
        b();
    }

    void g(int i10) {
        this.f14816c = i10;
        C1356k c1356k = this.f14815b;
        h(c1356k != null ? c1356k.f(this.f14814a.getContext(), i10) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f14817d == null) {
                this.f14817d = new f0();
            }
            f0 f0Var = this.f14817d;
            f0Var.f14827a = colorStateList;
            f0Var.f14830d = true;
        } else {
            this.f14817d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f14818e == null) {
            this.f14818e = new f0();
        }
        f0 f0Var = this.f14818e;
        f0Var.f14827a = colorStateList;
        f0Var.f14830d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f14818e == null) {
            this.f14818e = new f0();
        }
        f0 f0Var = this.f14818e;
        f0Var.f14828b = mode;
        f0Var.f14829c = true;
        b();
    }
}
