package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.view.C1382f0;

/* JADX INFO: renamed from: androidx.appcompat.widget.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatCompoundButtonHelper.java */
/* JADX INFO: loaded from: classes.dex */
class C1355j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f14850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f14851b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f14852c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14853d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14854e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f14855f;

    C1355j(CompoundButton compoundButton) {
        this.f14850a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f14850a);
        if (drawableA != null) {
            if (this.f14853d || this.f14854e) {
                Drawable drawableMutate = androidx.core.graphics.drawable.a.r(drawableA).mutate();
                if (this.f14853d) {
                    androidx.core.graphics.drawable.a.o(drawableMutate, this.f14851b);
                }
                if (this.f14854e) {
                    androidx.core.graphics.drawable.a.p(drawableMutate, this.f14852c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f14850a.getDrawableState());
                }
                this.f14850a.setButtonDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f14851b;
    }

    PorterDuff.Mode c() {
        return this.f14852c;
    }

    void d(AttributeSet attributeSet, int i10) {
        int iN;
        int iN2;
        h0 h0VarV = h0.v(this.f14850a.getContext(), attributeSet, p067e.j.f31516U0, i10, 0);
        CompoundButton compoundButton = this.f14850a;
        C1382f0.l0(compoundButton, compoundButton.getContext(), p067e.j.f31516U0, attributeSet, h0VarV.r(), i10, 0);
        try {
            if (h0VarV.s(p067e.j.f31524W0) && (iN2 = h0VarV.n(p067e.j.f31524W0, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f14850a;
                    compoundButton2.setButtonDrawable(p083f.a.b(compoundButton2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (h0VarV.s(p067e.j.f31520V0)) {
                        CompoundButton compoundButton3 = this.f14850a;
                        compoundButton3.setButtonDrawable(p083f.a.b(compoundButton3.getContext(), iN));
                    }
                }
            } else if (h0VarV.s(p067e.j.f31520V0) && (iN = h0VarV.n(p067e.j.f31520V0, 0)) != 0) {
                CompoundButton compoundButton4 = this.f14850a;
                compoundButton4.setButtonDrawable(p083f.a.b(compoundButton4.getContext(), iN));
            }
            if (h0VarV.s(p067e.j.f31528X0)) {
                androidx.core.widget.c.d(this.f14850a, h0VarV.c(p067e.j.f31528X0));
            }
            if (h0VarV.s(p067e.j.f31532Y0)) {
                androidx.core.widget.c.e(this.f14850a, O.e(h0VarV.k(p067e.j.f31532Y0, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void e() {
        if (this.f14855f) {
            this.f14855f = false;
        } else {
            this.f14855f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f14851b = colorStateList;
        this.f14853d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f14852c = mode;
        this.f14854e = true;
        a();
    }
}
