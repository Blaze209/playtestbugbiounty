package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: compiled from: ClearTextEndIconDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
class f extends s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f28249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f28250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TimeInterpolator f28251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TimeInterpolator f28252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private EditText f28253i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnClickListener f28254j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnFocusChangeListener f28255k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AnimatorSet f28256l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ValueAnimator f28257m;

    /* JADX INFO: compiled from: ClearTextEndIconDelegate.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f.this.f28316b.a0(true);
        }
    }

    /* JADX INFO: compiled from: ClearTextEndIconDelegate.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f.this.f28316b.a0(false);
        }
    }

    f(r rVar) {
        super(rVar);
        this.f28254j = new View.OnClickListener() { // from class: com.google.android.material.textfield.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f28244q.G(view);
            }
        };
        this.f28255k = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                this.f28245a.H(view, z10);
            }
        };
        this.f28249e = E8.e.f(rVar.getContext(), p243p8.b.f42484L, 100);
        this.f28250f = E8.e.f(rVar.getContext(), p243p8.b.f42484L, 150);
        this.f28251g = E8.e.g(rVar.getContext(), p243p8.b.f42489Q, p258q8.a.f45174a);
        this.f28252h = E8.e.g(rVar.getContext(), p243p8.b.f42488P, p258q8.a.f45177d);
    }

    private void A(boolean z10) {
        boolean z11 = this.f28316b.F() == z10;
        if (z10 && !this.f28256l.isRunning()) {
            this.f28257m.cancel();
            this.f28256l.start();
            if (z11) {
                this.f28256l.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.f28256l.cancel();
        this.f28257m.start();
        if (z11) {
            this.f28257m.end();
        }
    }

    private ValueAnimator B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f28251g);
        valueAnimatorOfFloat.setDuration(this.f28249e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f28246a.E(valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private ValueAnimator C() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f28252h);
        valueAnimatorOfFloat.setDuration(this.f28250f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f28248a.F(valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void D() {
        ValueAnimator valueAnimatorC = C();
        ValueAnimator valueAnimatorB = B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f28256l = animatorSet;
        animatorSet.playTogether(valueAnimatorC, valueAnimatorB);
        this.f28256l.addListener(new a());
        ValueAnimator valueAnimatorB2 = B(1.0f, 0.0f);
        this.f28257m = valueAnimatorB2;
        valueAnimatorB2.addListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(ValueAnimator valueAnimator) {
        this.f28318d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f28318d.setScaleX(fFloatValue);
        this.f28318d.setScaleY(fFloatValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(View view) {
        EditText editText = this.f28253i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(View view, boolean z10) {
        A(J());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() {
        A(true);
    }

    private boolean J() {
        EditText editText = this.f28253i;
        return editText != null && (editText.hasFocus() || this.f28318d.hasFocus()) && this.f28253i.getText().length() > 0;
    }

    @Override // com.google.android.material.textfield.s
    void a(Editable editable) {
        if (this.f28316b.w() != null) {
            return;
        }
        A(J());
    }

    @Override // com.google.android.material.textfield.s
    int c() {
        return p243p8.j.f42709e;
    }

    @Override // com.google.android.material.textfield.s
    int d() {
        return p243p8.e.f42625k;
    }

    @Override // com.google.android.material.textfield.s
    View.OnFocusChangeListener e() {
        return this.f28255k;
    }

    @Override // com.google.android.material.textfield.s
    View.OnClickListener f() {
        return this.f28254j;
    }

    @Override // com.google.android.material.textfield.s
    View.OnFocusChangeListener g() {
        return this.f28255k;
    }

    @Override // com.google.android.material.textfield.s
    public void n(EditText editText) {
        this.f28253i = editText;
        this.f28315a.setEndIconVisible(J());
    }

    @Override // com.google.android.material.textfield.s
    void q(boolean z10) {
        if (this.f28316b.w() == null) {
            return;
        }
        A(z10);
    }

    @Override // com.google.android.material.textfield.s
    void s() {
        D();
    }

    @Override // com.google.android.material.textfield.s
    void u() {
        EditText editText = this.f28253i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.google.android.material.textfield.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28247q.I();
                }
            });
        }
    }
}
