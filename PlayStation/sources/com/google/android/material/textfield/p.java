package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.C1382f0;

/* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
class p extends s {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final boolean f28269s = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f28270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f28271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TimeInterpolator f28272g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AutoCompleteTextView f28273h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View.OnClickListener f28274i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnFocusChangeListener f28275j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final x0.c.a f28276k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f28277l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f28278m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f28279n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f28280o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AccessibilityManager f28281p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ValueAnimator f28282q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ValueAnimator f28283r;

    /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            p.this.r();
            p.this.f28283r.start();
        }
    }

    p(r rVar) {
        super(rVar);
        this.f28274i = new View.OnClickListener() { // from class: com.google.android.material.textfield.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f28265q.J(view);
            }
        };
        this.f28275j = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                this.f28266a.K(view, z10);
            }
        };
        this.f28276k = new x0.c.a() { // from class: com.google.android.material.textfield.n
            @Override // x0.c.a
            public final void onTouchExplorationStateChanged(boolean z10) {
                this.f28267a.L(z10);
            }
        };
        this.f28280o = Long.MAX_VALUE;
        this.f28271f = E8.e.f(rVar.getContext(), p243p8.b.f42484L, 67);
        this.f28270e = E8.e.f(rVar.getContext(), p243p8.b.f42484L, 50);
        this.f28272g = E8.e.g(rVar.getContext(), p243p8.b.f42489Q, p258q8.a.f45174a);
    }

    private static AutoCompleteTextView D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator E(int i10, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f28272g);
        valueAnimatorOfFloat.setDuration(i10);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f28262a.I(valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void F() {
        this.f28283r = E(this.f28271f, 0.0f, 1.0f);
        ValueAnimator valueAnimatorE = E(this.f28270e, 1.0f, 0.0f);
        this.f28282q = valueAnimatorE;
        valueAnimatorE.addListener(new a());
    }

    private boolean G() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f28280o;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H() {
        boolean zIsPopupShowing = this.f28273h.isPopupShowing();
        O(zIsPopupShowing);
        this.f28278m = zIsPopupShowing;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(ValueAnimator valueAnimator) {
        this.f28318d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(View view) {
        Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(View view, boolean z10) {
        this.f28277l = z10;
        r();
        if (z10) {
            return;
        }
        O(false);
        this.f28278m = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(boolean z10) {
        AutoCompleteTextView autoCompleteTextView = this.f28273h;
        if (autoCompleteTextView == null || q.a(autoCompleteTextView)) {
            return;
        }
        C1382f0.w0(this.f28318d, z10 ? 2 : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean M(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (G()) {
                this.f28278m = false;
            }
            Q();
            R();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N() {
        R();
        O(false);
    }

    private void O(boolean z10) {
        if (this.f28279n != z10) {
            this.f28279n = z10;
            this.f28283r.cancel();
            this.f28282q.start();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void P() {
        this.f28273h.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f28263q.M(view, motionEvent);
            }
        });
        if (f28269s) {
            this.f28273h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.k
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    this.f28264a.N();
                }
            });
        }
        this.f28273h.setThreshold(0);
    }

    private void Q() {
        if (this.f28273h == null) {
            return;
        }
        if (G()) {
            this.f28278m = false;
        }
        if (this.f28278m) {
            this.f28278m = false;
            return;
        }
        if (f28269s) {
            O(!this.f28279n);
        } else {
            this.f28279n = !this.f28279n;
            r();
        }
        if (!this.f28279n) {
            this.f28273h.dismissDropDown();
        } else {
            this.f28273h.requestFocus();
            this.f28273h.showDropDown();
        }
    }

    private void R() {
        this.f28278m = true;
        this.f28280o = System.currentTimeMillis();
    }

    @Override // com.google.android.material.textfield.s
    public void a(Editable editable) {
        if (this.f28281p.isTouchExplorationEnabled() && q.a(this.f28273h) && !this.f28318d.hasFocus()) {
            this.f28273h.dismissDropDown();
        }
        this.f28273h.post(new Runnable() { // from class: com.google.android.material.textfield.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f28268q.H();
            }
        });
    }

    @Override // com.google.android.material.textfield.s
    int c() {
        return p243p8.j.f42711g;
    }

    @Override // com.google.android.material.textfield.s
    int d() {
        return f28269s ? p243p8.e.f42623i : p243p8.e.f42624j;
    }

    @Override // com.google.android.material.textfield.s
    View.OnFocusChangeListener e() {
        return this.f28275j;
    }

    @Override // com.google.android.material.textfield.s
    View.OnClickListener f() {
        return this.f28274i;
    }

    @Override // com.google.android.material.textfield.s
    public x0.c.a h() {
        return this.f28276k;
    }

    @Override // com.google.android.material.textfield.s
    boolean i(int i10) {
        return i10 != 0;
    }

    @Override // com.google.android.material.textfield.s
    boolean j() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    boolean k() {
        return this.f28277l;
    }

    @Override // com.google.android.material.textfield.s
    boolean l() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    boolean m() {
        return this.f28279n;
    }

    @Override // com.google.android.material.textfield.s
    public void n(EditText editText) {
        this.f28273h = D(editText);
        P();
        this.f28315a.setErrorIconDrawable((Drawable) null);
        if (!q.a(editText) && this.f28281p.isTouchExplorationEnabled()) {
            C1382f0.w0(this.f28318d, 2);
        }
        this.f28315a.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.s
    public void o(View view, p355x0.v vVar) {
        if (!q.a(this.f28273h)) {
            vVar.k0(Spinner.class.getName());
        }
        if (vVar.V()) {
            vVar.u0(null);
        }
    }

    @Override // com.google.android.material.textfield.s
    @SuppressLint({"WrongConstant"})
    public void p(View view, AccessibilityEvent accessibilityEvent) {
        if (!this.f28281p.isEnabled() || q.a(this.f28273h)) {
            return;
        }
        boolean z10 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f28279n && !this.f28273h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z10) {
            Q();
            R();
        }
    }

    @Override // com.google.android.material.textfield.s
    void s() {
        F();
        this.f28281p = (AccessibilityManager) this.f28317c.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.s
    boolean t() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    @SuppressLint({"ClickableViewAccessibility"})
    void u() {
        AutoCompleteTextView autoCompleteTextView = this.f28273h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (f28269s) {
                this.f28273h.setOnDismissListener(null);
            }
        }
    }
}
