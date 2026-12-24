package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.D;
import androidx.core.view.C1382f0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: IndicatorViewController.java */
/* JADX INFO: loaded from: classes2.dex */
final class u {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ColorStateList f28319A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Typeface f28320B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f28322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f28323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TimeInterpolator f28324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f28325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TimeInterpolator f28326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f28327g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TextInputLayout f28328h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f28329i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f28330j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FrameLayout f28331k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Animator f28332l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f28333m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f28334n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f28335o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f28336p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f28337q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f28338r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f28339s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f28340t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f28341u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ColorStateList f28342v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CharSequence f28343w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f28344x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f28345y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f28346z;

    /* JADX INFO: compiled from: IndicatorViewController.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f28347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f28348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f28349c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextView f28350d;

        a(int i10, TextView textView, int i11, TextView textView2) {
            this.f28347a = i10;
            this.f28348b = textView;
            this.f28349c = i11;
            this.f28350d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            u.this.f28334n = this.f28347a;
            u.this.f28332l = null;
            TextView textView = this.f28348b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f28349c == 1 && u.this.f28338r != null) {
                    u.this.f28338r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f28350d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f28350d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f28350d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f28350d.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: compiled from: IndicatorViewController.java */
    class b extends View.AccessibilityDelegate {
        b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = u.this.f28328h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public u(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f28327g = context;
        this.f28328h = textInputLayout;
        this.f28333m = context.getResources().getDimensionPixelSize(p243p8.d.f42594o);
        this.f28321a = E8.e.f(context, p243p8.b.f42485M, 217);
        this.f28322b = E8.e.f(context, p243p8.b.f42482J, 167);
        this.f28323c = E8.e.f(context, p243p8.b.f42485M, 167);
        this.f28324d = E8.e.g(context, p243p8.b.f42487O, p258q8.a.f45177d);
        int i10 = p243p8.b.f42487O;
        TimeInterpolator timeInterpolator = p258q8.a.f45174a;
        this.f28325e = E8.e.g(context, i10, timeInterpolator);
        this.f28326f = E8.e.g(context, p243p8.b.f42489Q, timeInterpolator);
    }

    private void D(int i10, int i11) {
        TextView textViewM;
        TextView textViewM2;
        if (i10 == i11) {
            return;
        }
        if (i11 != 0 && (textViewM2 = m(i11)) != null) {
            textViewM2.setVisibility(0);
            textViewM2.setAlpha(1.0f);
        }
        if (i10 != 0 && (textViewM = m(i10)) != null) {
            textViewM.setVisibility(4);
            if (i10 == 1) {
                textViewM.setText((CharSequence) null);
            }
        }
        this.f28334n = i11;
    }

    private void M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void O(ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean P(TextView textView, CharSequence charSequence) {
        return C1382f0.R(this.f28328h) && this.f28328h.isEnabled() && !(this.f28335o == this.f28334n && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    private void S(int i10, int i11, boolean z10) {
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f28332l = animatorSet;
            ArrayList arrayList = new ArrayList();
            i(arrayList, this.f28344x, this.f28345y, 2, i10, i11);
            i(arrayList, this.f28337q, this.f28338r, 1, i10, i11);
            p258q8.b.a(animatorSet, arrayList);
            animatorSet.addListener(new a(i11, m(i10), i10, m(i11)));
            animatorSet.start();
        } else {
            D(i10, i11);
        }
        this.f28328h.p0();
        this.f28328h.u0(z10);
        this.f28328h.A0();
    }

    private boolean g() {
        return (this.f28329i == null || this.f28328h.getEditText() == null) ? false : true;
    }

    private void i(List<Animator> list, boolean z10, TextView textView, int i10, int i11, int i12) {
        if (textView == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            ObjectAnimator objectAnimatorJ = j(textView, i12 == i10);
            if (i10 == i12 && i11 != 0) {
                objectAnimatorJ.setStartDelay(this.f28323c);
            }
            list.add(objectAnimatorJ);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorK = k(textView);
            objectAnimatorK.setStartDelay(this.f28323c);
            list.add(objectAnimatorK);
        }
    }

    private ObjectAnimator j(TextView textView, boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z10 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z10 ? this.f28322b : this.f28323c);
        objectAnimatorOfFloat.setInterpolator(z10 ? this.f28325e : this.f28326f);
        return objectAnimatorOfFloat;
    }

    private ObjectAnimator k(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f28333m, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f28321a);
        objectAnimatorOfFloat.setInterpolator(this.f28324d);
        return objectAnimatorOfFloat;
    }

    private TextView m(int i10) {
        if (i10 == 1) {
            return this.f28338r;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f28345y;
    }

    private int v(boolean z10, int i10, int i11) {
        return z10 ? this.f28327g.getResources().getDimensionPixelSize(i10) : i11;
    }

    private boolean y(int i10) {
        return (i10 != 1 || this.f28338r == null || TextUtils.isEmpty(this.f28336p)) ? false : true;
    }

    boolean A() {
        return this.f28337q;
    }

    boolean B() {
        return this.f28344x;
    }

    void C(TextView textView, int i10) {
        FrameLayout frameLayout;
        if (this.f28329i == null) {
            return;
        }
        if (!z(i10) || (frameLayout = this.f28331k) == null) {
            this.f28329i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i11 = this.f28330j - 1;
        this.f28330j = i11;
        O(this.f28329i, i11);
    }

    void E(int i10) {
        this.f28340t = i10;
        TextView textView = this.f28338r;
        if (textView != null) {
            C1382f0.p0(textView, i10);
        }
    }

    void F(CharSequence charSequence) {
        this.f28339s = charSequence;
        TextView textView = this.f28338r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    void G(boolean z10) {
        if (this.f28337q == z10) {
            return;
        }
        h();
        if (z10) {
            D d10 = new D(this.f28327g);
            this.f28338r = d10;
            d10.setId(p243p8.f.f42648U);
            this.f28338r.setTextAlignment(5);
            Typeface typeface = this.f28320B;
            if (typeface != null) {
                this.f28338r.setTypeface(typeface);
            }
            H(this.f28341u);
            I(this.f28342v);
            F(this.f28339s);
            E(this.f28340t);
            this.f28338r.setVisibility(4);
            e(this.f28338r, 0);
        } else {
            w();
            C(this.f28338r, 0);
            this.f28338r = null;
            this.f28328h.p0();
            this.f28328h.A0();
        }
        this.f28337q = z10;
    }

    void H(int i10) {
        this.f28341u = i10;
        TextView textView = this.f28338r;
        if (textView != null) {
            this.f28328h.c0(textView, i10);
        }
    }

    void I(ColorStateList colorStateList) {
        this.f28342v = colorStateList;
        TextView textView = this.f28338r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void J(int i10) {
        this.f28346z = i10;
        TextView textView = this.f28345y;
        if (textView != null) {
            androidx.core.widget.i.o(textView, i10);
        }
    }

    void K(boolean z10) {
        if (this.f28344x == z10) {
            return;
        }
        h();
        if (z10) {
            D d10 = new D(this.f28327g);
            this.f28345y = d10;
            d10.setId(p243p8.f.f42649V);
            this.f28345y.setTextAlignment(5);
            Typeface typeface = this.f28320B;
            if (typeface != null) {
                this.f28345y.setTypeface(typeface);
            }
            this.f28345y.setVisibility(4);
            C1382f0.p0(this.f28345y, 1);
            J(this.f28346z);
            L(this.f28319A);
            e(this.f28345y, 1);
            this.f28345y.setAccessibilityDelegate(new b());
        } else {
            x();
            C(this.f28345y, 1);
            this.f28345y = null;
            this.f28328h.p0();
            this.f28328h.A0();
        }
        this.f28344x = z10;
    }

    void L(ColorStateList colorStateList) {
        this.f28319A = colorStateList;
        TextView textView = this.f28345y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void N(Typeface typeface) {
        if (typeface != this.f28320B) {
            this.f28320B = typeface;
            M(this.f28338r, typeface);
            M(this.f28345y, typeface);
        }
    }

    void Q(CharSequence charSequence) {
        h();
        this.f28336p = charSequence;
        this.f28338r.setText(charSequence);
        int i10 = this.f28334n;
        if (i10 != 1) {
            this.f28335o = 1;
        }
        S(i10, this.f28335o, P(this.f28338r, charSequence));
    }

    void R(CharSequence charSequence) {
        h();
        this.f28343w = charSequence;
        this.f28345y.setText(charSequence);
        int i10 = this.f28334n;
        if (i10 != 2) {
            this.f28335o = 2;
        }
        S(i10, this.f28335o, P(this.f28345y, charSequence));
    }

    void e(TextView textView, int i10) {
        if (this.f28329i == null && this.f28331k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f28327g);
            this.f28329i = linearLayout;
            linearLayout.setOrientation(0);
            this.f28328h.addView(this.f28329i, -1, -2);
            this.f28331k = new FrameLayout(this.f28327g);
            this.f28329i.addView(this.f28331k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f28328h.getEditText() != null) {
                f();
            }
        }
        if (z(i10)) {
            this.f28331k.setVisibility(0);
            this.f28331k.addView(textView);
        } else {
            this.f28329i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f28329i.setVisibility(0);
        this.f28330j++;
    }

    void f() {
        if (g()) {
            EditText editText = this.f28328h.getEditText();
            boolean zJ = G8.c.j(this.f28327g);
            C1382f0.D0(this.f28329i, v(zJ, p243p8.d.f42558S, C1382f0.E(editText)), v(zJ, p243p8.d.f42559T, this.f28327g.getResources().getDimensionPixelSize(p243p8.d.f42557R)), v(zJ, p243p8.d.f42558S, C1382f0.D(editText)), 0);
        }
    }

    void h() {
        Animator animator = this.f28332l;
        if (animator != null) {
            animator.cancel();
        }
    }

    boolean l() {
        return y(this.f28335o);
    }

    int n() {
        return this.f28340t;
    }

    CharSequence o() {
        return this.f28339s;
    }

    CharSequence p() {
        return this.f28336p;
    }

    int q() {
        TextView textView = this.f28338r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    ColorStateList r() {
        TextView textView = this.f28338r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    CharSequence s() {
        return this.f28343w;
    }

    View t() {
        return this.f28345y;
    }

    int u() {
        TextView textView = this.f28345y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    void w() {
        this.f28336p = null;
        h();
        if (this.f28334n == 1) {
            if (!this.f28344x || TextUtils.isEmpty(this.f28343w)) {
                this.f28335o = 0;
            } else {
                this.f28335o = 2;
            }
        }
        S(this.f28334n, this.f28335o, P(this.f28338r, ""));
    }

    void x() {
        h();
        int i10 = this.f28334n;
        if (i10 == 2) {
            this.f28335o = 0;
        }
        S(i10, this.f28335o, P(this.f28345y, ""));
    }

    boolean z(int i10) {
        return i10 == 0 || i10 == 1;
    }
}
