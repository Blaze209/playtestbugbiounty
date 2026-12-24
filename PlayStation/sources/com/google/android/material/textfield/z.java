package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.D;
import androidx.appcompat.widget.h0;
import androidx.core.view.C1382f0;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: StartCompoundLayout.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class z extends LinearLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ImageView.ScaleType f28369A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private View.OnLongClickListener f28370B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f28371C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final TextInputLayout f28372q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final TextView f28373u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private CharSequence f28374v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final CheckableImageButton f28375w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ColorStateList f28376x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private PorterDuff.Mode f28377y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f28378z;

    z(TextInputLayout textInputLayout, h0 h0Var) {
        super(textInputLayout.getContext());
        this.f28372q = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(p243p8.h.f42686d, (ViewGroup) this, false);
        this.f28375w = checkableImageButton;
        t.e(checkableImageButton);
        D d10 = new D(getContext());
        this.f28373u = d10;
        j(h0Var);
        i(h0Var);
        addView(checkableImageButton);
        addView(d10);
    }

    private void C() {
        int i10 = (this.f28374v == null || this.f28371C) ? 8 : 0;
        setVisibility((this.f28375w.getVisibility() == 0 || i10 == 0) ? 0 : 8);
        this.f28373u.setVisibility(i10);
        this.f28372q.o0();
    }

    private void i(h0 h0Var) {
        this.f28373u.setVisibility(8);
        this.f28373u.setId(p243p8.f.f42651X);
        this.f28373u.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        C1382f0.p0(this.f28373u, 1);
        o(h0Var.n(p243p8.l.f42822G7, 0));
        if (h0Var.s(p243p8.l.f42831H7)) {
            p(h0Var.c(p243p8.l.f42831H7));
        }
        n(h0Var.p(p243p8.l.f42813F7));
    }

    private void j(h0 h0Var) {
        if (G8.c.j(getContext())) {
            androidx.core.view.A.c((ViewGroup.MarginLayoutParams) this.f28375w.getLayoutParams(), 0);
        }
        u(null);
        v(null);
        if (h0Var.s(p243p8.l.f42885N7)) {
            this.f28376x = G8.c.b(getContext(), h0Var, p243p8.l.f42885N7);
        }
        if (h0Var.s(p243p8.l.f42894O7)) {
            this.f28377y = com.google.android.material.internal.u.i(h0Var.k(p243p8.l.f42894O7, -1), null);
        }
        if (h0Var.s(p243p8.l.f42858K7)) {
            s(h0Var.g(p243p8.l.f42858K7));
            if (h0Var.s(p243p8.l.f42849J7)) {
                r(h0Var.p(p243p8.l.f42849J7));
            }
            q(h0Var.a(p243p8.l.f42840I7, true));
        }
        t(h0Var.f(p243p8.l.f42867L7, getResources().getDimensionPixelSize(p243p8.d.f42595o0)));
        if (h0Var.s(p243p8.l.f42876M7)) {
            w(t.b(h0Var.k(p243p8.l.f42876M7, -1)));
        }
    }

    void A(p355x0.v vVar) {
        if (this.f28373u.getVisibility() != 0) {
            vVar.N0(this.f28375w);
        } else {
            vVar.v0(this.f28373u);
            vVar.N0(this.f28373u);
        }
    }

    void B() {
        EditText editText = this.f28372q.f28228w;
        if (editText == null) {
            return;
        }
        C1382f0.D0(this.f28373u, k() ? 0 : C1382f0.E(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(p243p8.d.f42560U), editText.getCompoundPaddingBottom());
    }

    CharSequence a() {
        return this.f28374v;
    }

    ColorStateList b() {
        return this.f28373u.getTextColors();
    }

    int c() {
        return C1382f0.E(this) + C1382f0.E(this.f28373u) + (k() ? this.f28375w.getMeasuredWidth() + androidx.core.view.A.a((ViewGroup.MarginLayoutParams) this.f28375w.getLayoutParams()) : 0);
    }

    TextView d() {
        return this.f28373u;
    }

    CharSequence e() {
        return this.f28375w.getContentDescription();
    }

    Drawable f() {
        return this.f28375w.getDrawable();
    }

    int g() {
        return this.f28378z;
    }

    ImageView.ScaleType h() {
        return this.f28369A;
    }

    boolean k() {
        return this.f28375w.getVisibility() == 0;
    }

    void l(boolean z10) {
        this.f28371C = z10;
        C();
    }

    void m() {
        t.d(this.f28372q, this.f28375w, this.f28376x);
    }

    void n(CharSequence charSequence) {
        this.f28374v = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f28373u.setText(charSequence);
        C();
    }

    void o(int i10) {
        androidx.core.widget.i.o(this.f28373u, i10);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        B();
    }

    void p(ColorStateList colorStateList) {
        this.f28373u.setTextColor(colorStateList);
    }

    void q(boolean z10) {
        this.f28375w.setCheckable(z10);
    }

    void r(CharSequence charSequence) {
        if (e() != charSequence) {
            this.f28375w.setContentDescription(charSequence);
        }
    }

    void s(Drawable drawable) {
        this.f28375w.setImageDrawable(drawable);
        if (drawable != null) {
            t.a(this.f28372q, this.f28375w, this.f28376x, this.f28377y);
            z(true);
            m();
        } else {
            z(false);
            u(null);
            v(null);
            r(null);
        }
    }

    void t(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i10 != this.f28378z) {
            this.f28378z = i10;
            t.g(this.f28375w, i10);
        }
    }

    void u(View.OnClickListener onClickListener) {
        t.h(this.f28375w, onClickListener, this.f28370B);
    }

    void v(View.OnLongClickListener onLongClickListener) {
        this.f28370B = onLongClickListener;
        t.i(this.f28375w, onLongClickListener);
    }

    void w(ImageView.ScaleType scaleType) {
        this.f28369A = scaleType;
        t.j(this.f28375w, scaleType);
    }

    void x(ColorStateList colorStateList) {
        if (this.f28376x != colorStateList) {
            this.f28376x = colorStateList;
            t.a(this.f28372q, this.f28375w, colorStateList, this.f28377y);
        }
    }

    void y(PorterDuff.Mode mode) {
        if (this.f28377y != mode) {
            this.f28377y = mode;
            t.a(this.f28372q, this.f28375w, this.f28376x, mode);
        }
    }

    void z(boolean z10) {
        if (k() != z10) {
            this.f28375w.setVisibility(z10 ? 0 : 8);
            B();
            C();
        }
    }
}
