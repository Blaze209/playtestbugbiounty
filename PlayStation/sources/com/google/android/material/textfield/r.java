package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.D;
import androidx.appcompat.widget.h0;
import androidx.core.view.C1382f0;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: EndCompoundLayout.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class r extends LinearLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final d f28285A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f28286B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final LinkedHashSet<TextInputLayout.g> f28287C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private ColorStateList f28288D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private PorterDuff.Mode f28289E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f28290F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private ImageView.ScaleType f28291G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private View.OnLongClickListener f28292H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private CharSequence f28293I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final TextView f28294J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f28295K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private EditText f28296L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final AccessibilityManager f28297M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private x0.c.a f28298N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final TextWatcher f28299O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final TextInputLayout.f f28300P;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final TextInputLayout f28301q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final FrameLayout f28302u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final CheckableImageButton f28303v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ColorStateList f28304w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private PorterDuff.Mode f28305x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View.OnLongClickListener f28306y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final CheckableImageButton f28307z;

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    class a extends com.google.android.material.internal.q {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            r.this.m().a(editable);
        }

        @Override // com.google.android.material.internal.q, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            r.this.m().b(charSequence, i10, i11, i12);
        }
    }

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    class b implements TextInputLayout.f {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            if (r.this.f28296L == textInputLayout.getEditText()) {
                return;
            }
            if (r.this.f28296L != null) {
                r.this.f28296L.removeTextChangedListener(r.this.f28299O);
                if (r.this.f28296L.getOnFocusChangeListener() == r.this.m().e()) {
                    r.this.f28296L.setOnFocusChangeListener(null);
                }
            }
            r.this.f28296L = textInputLayout.getEditText();
            if (r.this.f28296L != null) {
                r.this.f28296L.addTextChangedListener(r.this.f28299O);
            }
            r.this.m().n(r.this.f28296L);
            r rVar = r.this;
            rVar.h0(rVar.m());
        }
    }

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            r.this.g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            r.this.M();
        }
    }

    /* JADX INFO: compiled from: EndCompoundLayout.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray<s> f28311a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final r f28312b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f28313c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f28314d;

        d(r rVar, h0 h0Var) {
            this.f28312b = rVar;
            this.f28313c = h0Var.n(p243p8.l.f43002a7, 0);
            this.f28314d = h0Var.n(p243p8.l.f43223y7, 0);
        }

        private s b(int i10) {
            if (i10 == -1) {
                return new g(this.f28312b);
            }
            if (i10 == 0) {
                return new w(this.f28312b);
            }
            if (i10 == 1) {
                return new y(this.f28312b, this.f28314d);
            }
            if (i10 == 2) {
                return new f(this.f28312b);
            }
            if (i10 == 3) {
                return new p(this.f28312b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i10);
        }

        s c(int i10) {
            s sVar = this.f28311a.get(i10);
            if (sVar != null) {
                return sVar;
            }
            s sVarB = b(i10);
            this.f28311a.append(i10, sVarB);
            return sVarB;
        }
    }

    r(TextInputLayout textInputLayout, h0 h0Var) {
        super(textInputLayout.getContext());
        this.f28286B = 0;
        this.f28287C = new LinkedHashSet<>();
        this.f28299O = new a();
        b bVar = new b();
        this.f28300P = bVar;
        this.f28297M = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f28301q = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f28302u = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonI = i(this, layoutInflaterFrom, p243p8.f.f42646S);
        this.f28303v = checkableImageButtonI;
        CheckableImageButton checkableImageButtonI2 = i(frameLayout, layoutInflaterFrom, p243p8.f.f42645R);
        this.f28307z = checkableImageButtonI2;
        this.f28285A = new d(this, h0Var);
        D d10 = new D(getContext());
        this.f28294J = d10;
        C(h0Var);
        B(h0Var);
        D(h0Var);
        frameLayout.addView(checkableImageButtonI2);
        addView(d10);
        addView(frameLayout);
        addView(checkableImageButtonI);
        textInputLayout.i(bVar);
        addOnAttachStateChangeListener(new c());
    }

    private void B(h0 h0Var) {
        if (!h0Var.s(p243p8.l.f43232z7)) {
            if (h0Var.s(p243p8.l.f43042e7)) {
                this.f28288D = G8.c.b(getContext(), h0Var, p243p8.l.f43042e7);
            }
            if (h0Var.s(p243p8.l.f43052f7)) {
                this.f28289E = com.google.android.material.internal.u.i(h0Var.k(p243p8.l.f43052f7, -1), null);
            }
        }
        if (h0Var.s(p243p8.l.f43022c7)) {
            U(h0Var.k(p243p8.l.f43022c7, 0));
            if (h0Var.s(p243p8.l.f42992Z6)) {
                Q(h0Var.p(p243p8.l.f42992Z6));
            }
            O(h0Var.a(p243p8.l.f42983Y6, true));
        } else if (h0Var.s(p243p8.l.f43232z7)) {
            if (h0Var.s(p243p8.l.f42768A7)) {
                this.f28288D = G8.c.b(getContext(), h0Var, p243p8.l.f42768A7);
            }
            if (h0Var.s(p243p8.l.f42777B7)) {
                this.f28289E = com.google.android.material.internal.u.i(h0Var.k(p243p8.l.f42777B7, -1), null);
            }
            U(h0Var.a(p243p8.l.f43232z7, false) ? 1 : 0);
            Q(h0Var.p(p243p8.l.f43214x7));
        }
        T(h0Var.f(p243p8.l.f43012b7, getResources().getDimensionPixelSize(p243p8.d.f42595o0)));
        if (h0Var.s(p243p8.l.f43032d7)) {
            X(t.b(h0Var.k(p243p8.l.f43032d7, -1)));
        }
    }

    private void C(h0 h0Var) {
        if (h0Var.s(p243p8.l.f43097k7)) {
            this.f28304w = G8.c.b(getContext(), h0Var, p243p8.l.f43097k7);
        }
        if (h0Var.s(p243p8.l.f43106l7)) {
            this.f28305x = com.google.android.material.internal.u.i(h0Var.k(p243p8.l.f43106l7, -1), null);
        }
        if (h0Var.s(p243p8.l.f43088j7)) {
            c0(h0Var.g(p243p8.l.f43088j7));
        }
        this.f28303v.setContentDescription(getResources().getText(p243p8.j.f42710f));
        C1382f0.w0(this.f28303v, 2);
        this.f28303v.setClickable(false);
        this.f28303v.setPressable(false);
        this.f28303v.setFocusable(false);
    }

    private void D(h0 h0Var) {
        this.f28294J.setVisibility(8);
        this.f28294J.setId(p243p8.f.f42652Y);
        this.f28294J.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        C1382f0.p0(this.f28294J, 1);
        q0(h0Var.n(p243p8.l.f42912Q7, 0));
        if (h0Var.s(p243p8.l.f42921R7)) {
            r0(h0Var.c(p243p8.l.f42921R7));
        }
        p0(h0Var.p(p243p8.l.f42903P7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        AccessibilityManager accessibilityManager;
        x0.c.a aVar = this.f28298N;
        if (aVar == null || (accessibilityManager = this.f28297M) == null) {
            return;
        }
        p355x0.c.b(accessibilityManager, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f28298N == null || this.f28297M == null || !C1382f0.Q(this)) {
            return;
        }
        p355x0.c.a(this.f28297M, this.f28298N);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(s sVar) {
        if (this.f28296L == null) {
            return;
        }
        if (sVar.e() != null) {
            this.f28296L.setOnFocusChangeListener(sVar.e());
        }
        if (sVar.g() != null) {
            this.f28307z.setOnFocusChangeListener(sVar.g());
        }
    }

    private CheckableImageButton i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(p243p8.h.f42685c, viewGroup, false);
        checkableImageButton.setId(i10);
        t.e(checkableImageButton);
        if (G8.c.j(getContext())) {
            androidx.core.view.A.d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    private void j(int i10) {
        Iterator<TextInputLayout.g> it = this.f28287C.iterator();
        while (it.hasNext()) {
            it.next().a(this.f28301q, i10);
        }
    }

    private void s0(s sVar) {
        sVar.s();
        this.f28298N = sVar.h();
        g();
    }

    private int t(s sVar) {
        int i10 = this.f28285A.f28313c;
        return i10 == 0 ? sVar.d() : i10;
    }

    private void t0(s sVar) {
        M();
        this.f28298N = null;
        sVar.u();
    }

    private void u0(boolean z10) {
        if (!z10 || n() == null) {
            t.a(this.f28301q, this.f28307z, this.f28288D, this.f28289E);
            return;
        }
        Drawable drawableMutate = androidx.core.graphics.drawable.a.r(n()).mutate();
        androidx.core.graphics.drawable.a.n(drawableMutate, this.f28301q.getErrorCurrentTextColors());
        this.f28307z.setImageDrawable(drawableMutate);
    }

    private void v0() {
        this.f28302u.setVisibility((this.f28307z.getVisibility() != 0 || G()) ? 8 : 0);
        setVisibility((F() || G() || ((this.f28293I == null || this.f28295K) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    private void w0() {
        this.f28303v.setVisibility(s() != null && this.f28301q.N() && this.f28301q.d0() ? 0 : 8);
        v0();
        x0();
        if (A()) {
            return;
        }
        this.f28301q.o0();
    }

    private void y0() {
        int visibility = this.f28294J.getVisibility();
        int i10 = (this.f28293I == null || this.f28295K) ? 8 : 0;
        if (visibility != i10) {
            m().q(i10 == 0);
        }
        v0();
        this.f28294J.setVisibility(i10);
        this.f28301q.o0();
    }

    boolean A() {
        return this.f28286B != 0;
    }

    boolean E() {
        return A() && this.f28307z.isChecked();
    }

    boolean F() {
        return this.f28302u.getVisibility() == 0 && this.f28307z.getVisibility() == 0;
    }

    boolean G() {
        return this.f28303v.getVisibility() == 0;
    }

    void H(boolean z10) {
        this.f28295K = z10;
        y0();
    }

    void I() {
        w0();
        K();
        J();
        if (m().t()) {
            u0(this.f28301q.d0());
        }
    }

    void J() {
        t.d(this.f28301q, this.f28307z, this.f28288D);
    }

    void K() {
        t.d(this.f28301q, this.f28303v, this.f28304w);
    }

    void L(boolean z10) {
        boolean z11;
        boolean zIsActivated;
        boolean zIsChecked;
        s sVarM = m();
        boolean z12 = true;
        if (!sVarM.l() || (zIsChecked = this.f28307z.isChecked()) == sVarM.m()) {
            z11 = false;
        } else {
            this.f28307z.setChecked(!zIsChecked);
            z11 = true;
        }
        if (!sVarM.j() || (zIsActivated = this.f28307z.isActivated()) == sVarM.k()) {
            z12 = z11;
        } else {
            N(!zIsActivated);
        }
        if (z10 || z12) {
            J();
        }
    }

    void N(boolean z10) {
        this.f28307z.setActivated(z10);
    }

    void O(boolean z10) {
        this.f28307z.setCheckable(z10);
    }

    void P(int i10) {
        Q(i10 != 0 ? getResources().getText(i10) : null);
    }

    void Q(CharSequence charSequence) {
        if (l() != charSequence) {
            this.f28307z.setContentDescription(charSequence);
        }
    }

    void R(int i10) {
        S(i10 != 0 ? p083f.a.b(getContext(), i10) : null);
    }

    void S(Drawable drawable) {
        this.f28307z.setImageDrawable(drawable);
        if (drawable != null) {
            t.a(this.f28301q, this.f28307z, this.f28288D, this.f28289E);
            J();
        }
    }

    void T(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i10 != this.f28290F) {
            this.f28290F = i10;
            t.g(this.f28307z, i10);
            t.g(this.f28303v, i10);
        }
    }

    void U(int i10) {
        if (this.f28286B == i10) {
            return;
        }
        t0(m());
        int i11 = this.f28286B;
        this.f28286B = i10;
        j(i11);
        a0(i10 != 0);
        s sVarM = m();
        R(t(sVarM));
        P(sVarM.c());
        O(sVarM.l());
        if (!sVarM.i(this.f28301q.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f28301q.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
        }
        s0(sVarM);
        V(sVarM.f());
        EditText editText = this.f28296L;
        if (editText != null) {
            sVarM.n(editText);
            h0(sVarM);
        }
        t.a(this.f28301q, this.f28307z, this.f28288D, this.f28289E);
        L(true);
    }

    void V(View.OnClickListener onClickListener) {
        t.h(this.f28307z, onClickListener, this.f28292H);
    }

    void W(View.OnLongClickListener onLongClickListener) {
        this.f28292H = onLongClickListener;
        t.i(this.f28307z, onLongClickListener);
    }

    void X(ImageView.ScaleType scaleType) {
        this.f28291G = scaleType;
        t.j(this.f28307z, scaleType);
        t.j(this.f28303v, scaleType);
    }

    void Y(ColorStateList colorStateList) {
        if (this.f28288D != colorStateList) {
            this.f28288D = colorStateList;
            t.a(this.f28301q, this.f28307z, colorStateList, this.f28289E);
        }
    }

    void Z(PorterDuff.Mode mode) {
        if (this.f28289E != mode) {
            this.f28289E = mode;
            t.a(this.f28301q, this.f28307z, this.f28288D, mode);
        }
    }

    void a0(boolean z10) {
        if (F() != z10) {
            this.f28307z.setVisibility(z10 ? 0 : 8);
            v0();
            x0();
            this.f28301q.o0();
        }
    }

    void b0(int i10) {
        c0(i10 != 0 ? p083f.a.b(getContext(), i10) : null);
        K();
    }

    void c0(Drawable drawable) {
        this.f28303v.setImageDrawable(drawable);
        w0();
        t.a(this.f28301q, this.f28303v, this.f28304w, this.f28305x);
    }

    void d0(View.OnClickListener onClickListener) {
        t.h(this.f28303v, onClickListener, this.f28306y);
    }

    void e0(View.OnLongClickListener onLongClickListener) {
        this.f28306y = onLongClickListener;
        t.i(this.f28303v, onLongClickListener);
    }

    void f0(ColorStateList colorStateList) {
        if (this.f28304w != colorStateList) {
            this.f28304w = colorStateList;
            t.a(this.f28301q, this.f28303v, colorStateList, this.f28305x);
        }
    }

    void g0(PorterDuff.Mode mode) {
        if (this.f28305x != mode) {
            this.f28305x = mode;
            t.a(this.f28301q, this.f28303v, this.f28304w, mode);
        }
    }

    void h() {
        this.f28307z.performClick();
        this.f28307z.jumpDrawablesToCurrentState();
    }

    void i0(int i10) {
        j0(i10 != 0 ? getResources().getText(i10) : null);
    }

    void j0(CharSequence charSequence) {
        this.f28307z.setContentDescription(charSequence);
    }

    CheckableImageButton k() {
        if (G()) {
            return this.f28303v;
        }
        if (A() && F()) {
            return this.f28307z;
        }
        return null;
    }

    void k0(int i10) {
        l0(i10 != 0 ? p083f.a.b(getContext(), i10) : null);
    }

    CharSequence l() {
        return this.f28307z.getContentDescription();
    }

    void l0(Drawable drawable) {
        this.f28307z.setImageDrawable(drawable);
    }

    s m() {
        return this.f28285A.c(this.f28286B);
    }

    void m0(boolean z10) {
        if (z10 && this.f28286B != 1) {
            U(1);
        } else {
            if (z10) {
                return;
            }
            U(0);
        }
    }

    Drawable n() {
        return this.f28307z.getDrawable();
    }

    void n0(ColorStateList colorStateList) {
        this.f28288D = colorStateList;
        t.a(this.f28301q, this.f28307z, colorStateList, this.f28289E);
    }

    int o() {
        return this.f28290F;
    }

    void o0(PorterDuff.Mode mode) {
        this.f28289E = mode;
        t.a(this.f28301q, this.f28307z, this.f28288D, mode);
    }

    int p() {
        return this.f28286B;
    }

    void p0(CharSequence charSequence) {
        this.f28293I = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f28294J.setText(charSequence);
        y0();
    }

    ImageView.ScaleType q() {
        return this.f28291G;
    }

    void q0(int i10) {
        androidx.core.widget.i.o(this.f28294J, i10);
    }

    CheckableImageButton r() {
        return this.f28307z;
    }

    void r0(ColorStateList colorStateList) {
        this.f28294J.setTextColor(colorStateList);
    }

    Drawable s() {
        return this.f28303v.getDrawable();
    }

    CharSequence u() {
        return this.f28307z.getContentDescription();
    }

    Drawable v() {
        return this.f28307z.getDrawable();
    }

    CharSequence w() {
        return this.f28293I;
    }

    ColorStateList x() {
        return this.f28294J.getTextColors();
    }

    void x0() {
        if (this.f28301q.f28228w == null) {
            return;
        }
        C1382f0.D0(this.f28294J, getContext().getResources().getDimensionPixelSize(p243p8.d.f42560U), this.f28301q.f28228w.getPaddingTop(), (F() || G()) ? 0 : C1382f0.D(this.f28301q.f28228w), this.f28301q.f28228w.getPaddingBottom());
    }

    int y() {
        return C1382f0.D(this) + C1382f0.D(this.f28294J) + ((F() || G()) ? this.f28307z.getMeasuredWidth() + androidx.core.view.A.b((ViewGroup.MarginLayoutParams) this.f28307z.getLayoutParams()) : 0);
    }

    TextView z() {
        return this.f28294J;
    }
}
