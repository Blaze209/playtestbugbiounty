package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.core.view.C1382f0;

/* JADX INFO: renamed from: androidx.appcompat.widget.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatCheckedTextViewHelper.java */
/* JADX INFO: loaded from: classes.dex */
class C1354i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CheckedTextView f14843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f14844b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f14845c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14846d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14847e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f14848f;

    C1354i(CheckedTextView checkedTextView) {
        this.f14843a = checkedTextView;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.b.a(this.f14843a);
        if (drawableA != null) {
            if (this.f14846d || this.f14847e) {
                Drawable drawableMutate = androidx.core.graphics.drawable.a.r(drawableA).mutate();
                if (this.f14846d) {
                    androidx.core.graphics.drawable.a.o(drawableMutate, this.f14844b);
                }
                if (this.f14847e) {
                    androidx.core.graphics.drawable.a.p(drawableMutate, this.f14845c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f14843a.getDrawableState());
                }
                this.f14843a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f14844b;
    }

    PorterDuff.Mode c() {
        return this.f14845c;
    }

    void d(AttributeSet attributeSet, int i10) {
        int iN;
        int iN2;
        h0 h0VarV = h0.v(this.f14843a.getContext(), attributeSet, p067e.j.f31493P0, i10, 0);
        CheckedTextView checkedTextView = this.f14843a;
        C1382f0.l0(checkedTextView, checkedTextView.getContext(), p067e.j.f31493P0, attributeSet, h0VarV.r(), i10, 0);
        try {
            if (h0VarV.s(p067e.j.f31503R0) && (iN2 = h0VarV.n(p067e.j.f31503R0, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f14843a;
                    checkedTextView2.setCheckMarkDrawable(p083f.a.b(checkedTextView2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (h0VarV.s(p067e.j.f31498Q0)) {
                        CheckedTextView checkedTextView3 = this.f14843a;
                        checkedTextView3.setCheckMarkDrawable(p083f.a.b(checkedTextView3.getContext(), iN));
                    }
                }
            } else if (h0VarV.s(p067e.j.f31498Q0) && (iN = h0VarV.n(p067e.j.f31498Q0, 0)) != 0) {
                CheckedTextView checkedTextView4 = this.f14843a;
                checkedTextView4.setCheckMarkDrawable(p083f.a.b(checkedTextView4.getContext(), iN));
            }
            if (h0VarV.s(p067e.j.f31508S0)) {
                androidx.core.widget.b.b(this.f14843a, h0VarV.c(p067e.j.f31508S0));
            }
            if (h0VarV.s(p067e.j.f31512T0)) {
                androidx.core.widget.b.c(this.f14843a, O.e(h0VarV.k(p067e.j.f31512T0, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void e() {
        if (this.f14848f) {
            this.f14848f = false;
        } else {
            this.f14848f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f14844b = colorStateList;
        this.f14846d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f14845c = mode;
        this.f14847e = true;
        a();
    }
}
