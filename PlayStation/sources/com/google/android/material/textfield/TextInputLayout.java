package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.C1356k;
import androidx.appcompat.widget.D;
import androidx.appcompat.widget.O;
import androidx.appcompat.widget.h0;
import androidx.core.view.C1371a;
import androidx.core.view.C1382f0;
import androidx.transition.C1690c;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private static final int f28157V0 = p243p8.k.f42746m;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private static final int[][] f28158W0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f28159A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private Drawable f28160A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f28161B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private ColorStateList f28162B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final u f28163C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private ColorStateList f28164C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    boolean f28165D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private int f28166D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f28167E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private int f28168E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f28169F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private int f28170F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private e f28171G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private ColorStateList f28172G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private TextView f28173H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private int f28174H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f28175I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private int f28176I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f28177J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private int f28178J0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private CharSequence f28179K;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private int f28180K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f28181L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private int f28182L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private TextView f28183M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    int f28184M0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private ColorStateList f28185N;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private boolean f28186N0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f28187O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    final com.google.android.material.internal.a f28188O0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private C1690c f28189P;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private boolean f28190P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private C1690c f28191Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private boolean f28192Q0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private ColorStateList f28193R;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private ValueAnimator f28194R0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private ColorStateList f28195S;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private boolean f28196S0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private ColorStateList f28197T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private boolean f28198T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private ColorStateList f28199U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private boolean f28200U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f28201V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private CharSequence f28202W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f28203a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private J8.g f28204b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private J8.g f28205c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private StateListDrawable f28206d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f28207e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private J8.g f28208f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private J8.g f28209g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private J8.k f28210h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f28211i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final int f28212j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f28213k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f28214l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f28215m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f28216n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f28217o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f28218p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final FrameLayout f28219q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f28220q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final Rect f28221r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final Rect f28222s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final RectF f28223t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final z f28224u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private Typeface f28225u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final r f28226v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private Drawable f28227v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    EditText f28228w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f28229w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f28230x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final LinkedHashSet<f> f28231x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f28232y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private Drawable f28233y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f28234z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f28235z0;

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f28226v.h();
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f28188O0.c0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class d extends C1371a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final TextInputLayout f28241d;

        public d(TextInputLayout textInputLayout) {
            this.f28241d = textInputLayout;
        }

        @Override // androidx.core.view.C1371a
        public void g(View view, p355x0.v vVar) {
            super.g(view, vVar);
            EditText editText = this.f28241d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f28241d.getHint();
            CharSequence error = this.f28241d.getError();
            CharSequence placeholderText = this.f28241d.getPlaceholderText();
            int counterMaxLength = this.f28241d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f28241d.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zP = this.f28241d.P();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z10 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            this.f28241d.f28224u.A(vVar);
            if (!zIsEmpty) {
                vVar.L0(text);
            } else if (!TextUtils.isEmpty(string)) {
                vVar.L0(string);
                if (!zP && placeholderText != null) {
                    vVar.L0(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                vVar.L0(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                vVar.u0(string);
                vVar.H0(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            vVar.x0(counterMaxLength);
            if (z10) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                vVar.q0(error);
            }
            View viewT = this.f28241d.f28163C.t();
            if (viewT != null) {
                vVar.v0(viewT);
            }
            this.f28241d.f28226v.m().o(view, vVar);
        }

        @Override // androidx.core.view.C1371a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            super.h(view, accessibilityEvent);
            this.f28241d.f28226v.m().p(view, accessibilityEvent);
        }
    }

    public interface e {
        int a(Editable editable);
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public interface g {
        void a(TextInputLayout textInputLayout, int i10);
    }

    static class h extends I0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        CharSequence f28242v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f28243w;

        class a implements Parcelable.ClassLoaderCreator<h> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h[] newArray(int i10) {
                return new h[i10];
            }
        }

        h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f28242v) + "}";
        }

        @Override // I0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.f28242v, parcel, i10);
            parcel.writeInt(this.f28243w ? 1 : 0);
        }

        h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f28242v = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f28243w = parcel.readInt() == 1;
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p243p8.b.f42510f0);
    }

    private C1690c A() {
        C1690c c1690c = new C1690c();
        c1690c.c0(E8.e.f(getContext(), p243p8.b.f42483K, 87));
        c1690c.e0(E8.e.g(getContext(), p243p8.b.f42489Q, p258q8.a.f45174a));
        return c1690c;
    }

    private boolean B() {
        return this.f28201V && !TextUtils.isEmpty(this.f28202W) && (this.f28204b0 instanceof com.google.android.material.textfield.h);
    }

    private void C() {
        Iterator<f> it = this.f28231x0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    private void D(Canvas canvas) {
        J8.g gVar;
        if (this.f28209g0 == null || (gVar = this.f28208f0) == null) {
            return;
        }
        gVar.draw(canvas);
        if (this.f28228w.isFocused()) {
            Rect bounds = this.f28209g0.getBounds();
            Rect bounds2 = this.f28208f0.getBounds();
            float fX = this.f28188O0.x();
            int iCenterX = bounds2.centerX();
            bounds.left = p258q8.a.c(iCenterX, bounds2.left, fX);
            bounds.right = p258q8.a.c(iCenterX, bounds2.right, fX);
            this.f28209g0.draw(canvas);
        }
    }

    private void E(Canvas canvas) {
        if (this.f28201V) {
            this.f28188O0.l(canvas);
        }
    }

    private void F(boolean z10) {
        ValueAnimator valueAnimator = this.f28194R0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f28194R0.cancel();
        }
        if (z10 && this.f28192Q0) {
            l(0.0f);
        } else {
            this.f28188O0.c0(0.0f);
        }
        if (B() && ((com.google.android.material.textfield.h) this.f28204b0).n0()) {
            y();
        }
        this.f28186N0 = true;
        L();
        this.f28224u.l(true);
        this.f28226v.H(true);
    }

    private J8.g G(boolean z10) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(p243p8.d.f42601r0);
        float f10 = z10 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f28228w;
        float popupElevation = editText instanceof v ? ((v) editText).getPopupElevation() : getResources().getDimensionPixelOffset(p243p8.d.f42542C);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(p243p8.d.f42593n0);
        J8.k kVarM = J8.k.a().B(f10).G(f10).s(dimensionPixelOffset).w(dimensionPixelOffset).m();
        EditText editText2 = this.f28228w;
        J8.g gVarM = J8.g.m(getContext(), popupElevation, editText2 instanceof v ? ((v) editText2).getDropDownBackgroundTintList() : null);
        gVarM.setShapeAppearanceModel(kVarM);
        gVarM.b0(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return gVarM;
    }

    private static Drawable H(J8.g gVar, int i10, int i11, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{p393z8.a.j(i11, i10, 0.1f), i10}), gVar, gVar);
    }

    private int I(int i10, boolean z10) {
        int compoundPaddingLeft;
        if (z10 || getPrefixText() == null) {
            compoundPaddingLeft = (!z10 || getSuffixText() == null) ? this.f28228w.getCompoundPaddingLeft() : this.f28226v.y();
        } else {
            compoundPaddingLeft = this.f28224u.c();
        }
        return i10 + compoundPaddingLeft;
    }

    private int J(int i10, boolean z10) {
        int compoundPaddingRight;
        if (z10 || getSuffixText() == null) {
            compoundPaddingRight = (!z10 || getPrefixText() == null) ? this.f28228w.getCompoundPaddingRight() : this.f28224u.c();
        } else {
            compoundPaddingRight = this.f28226v.y();
        }
        return i10 - compoundPaddingRight;
    }

    private static Drawable K(Context context, J8.g gVar, int i10, int[][] iArr) {
        int iC = p393z8.a.c(context, p243p8.b.f42525s, "TextInputLayout");
        J8.g gVar2 = new J8.g(gVar.C());
        int iJ = p393z8.a.j(i10, iC, 0.1f);
        gVar2.Z(new ColorStateList(iArr, new int[]{iJ, 0}));
        gVar2.setTint(iC);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iJ, iC});
        J8.g gVar3 = new J8.g(gVar.C());
        gVar3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar2, gVar3), gVar});
    }

    private void L() {
        TextView textView = this.f28183M;
        if (textView == null || !this.f28181L) {
            return;
        }
        textView.setText((CharSequence) null);
        androidx.transition.r.a(this.f28219q, this.f28191Q);
        this.f28183M.setVisibility(4);
    }

    private boolean Q() {
        return d0() || (this.f28173H != null && this.f28169F);
    }

    private boolean S() {
        return this.f28213k0 == 1 && this.f28228w.getMinLines() <= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int T(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U() {
        this.f28228w.requestLayout();
    }

    private void V() {
        p();
        r0();
        A0();
        h0();
        k();
        if (this.f28213k0 != 0) {
            t0();
        }
        b0();
    }

    private void W() {
        if (B()) {
            RectF rectF = this.f28223t0;
            this.f28188O0.o(rectF, this.f28228w.getWidth(), this.f28228w.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            o(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f28215m0);
            ((com.google.android.material.textfield.h) this.f28204b0).q0(rectF);
        }
    }

    private void X() {
        if (!B() || this.f28186N0) {
            return;
        }
        y();
        W();
    }

    private static void Y(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                Y((ViewGroup) childAt, z10);
            }
        }
    }

    private void a0() {
        TextView textView = this.f28183M;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void b0() {
        EditText editText = this.f28228w;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i10 = this.f28213k0;
                if (i10 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i10 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    private boolean e0() {
        return (this.f28226v.G() || ((this.f28226v.A() && M()) || this.f28226v.w() != null)) && this.f28226v.getMeasuredWidth() > 0;
    }

    private boolean f0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f28224u.getMeasuredWidth() > 0;
    }

    private void g0() {
        if (this.f28183M == null || !this.f28181L || TextUtils.isEmpty(this.f28179K)) {
            return;
        }
        this.f28183M.setText(this.f28179K);
        androidx.transition.r.a(this.f28219q, this.f28189P);
        this.f28183M.setVisibility(0);
        this.f28183M.bringToFront();
        announceForAccessibility(this.f28179K);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f28228w;
        if (!(editText instanceof AutoCompleteTextView) || q.a(editText)) {
            return this.f28204b0;
        }
        int iD = p393z8.a.d(this.f28228w, p243p8.b.f42515i);
        int i10 = this.f28213k0;
        if (i10 == 2) {
            return K(getContext(), this.f28204b0, iD, f28158W0);
        }
        if (i10 == 1) {
            return H(this.f28204b0, this.f28220q0, iD, f28158W0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f28206d0 == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f28206d0 = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f28206d0.addState(new int[0], G(false));
        }
        return this.f28206d0;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f28205c0 == null) {
            this.f28205c0 = G(true);
        }
        return this.f28205c0;
    }

    private void h0() {
        if (this.f28213k0 == 1) {
            if (G8.c.k(getContext())) {
                this.f28214l0 = getResources().getDimensionPixelSize(p243p8.d.f42556Q);
            } else if (G8.c.j(getContext())) {
                this.f28214l0 = getResources().getDimensionPixelSize(p243p8.d.f42555P);
            }
        }
    }

    private void i0(Rect rect) {
        J8.g gVar = this.f28208f0;
        if (gVar != null) {
            int i10 = rect.bottom;
            gVar.setBounds(rect.left, i10 - this.f28216n0, rect.right, i10);
        }
        J8.g gVar2 = this.f28209g0;
        if (gVar2 != null) {
            int i11 = rect.bottom;
            gVar2.setBounds(rect.left, i11 - this.f28217o0, rect.right, i11);
        }
    }

    private void j() {
        TextView textView = this.f28183M;
        if (textView != null) {
            this.f28219q.addView(textView);
            this.f28183M.setVisibility(0);
        }
    }

    private void j0() {
        if (this.f28173H != null) {
            EditText editText = this.f28228w;
            k0(editText == null ? null : editText.getText());
        }
    }

    private void k() {
        if (this.f28228w == null || this.f28213k0 != 1) {
            return;
        }
        if (G8.c.k(getContext())) {
            EditText editText = this.f28228w;
            C1382f0.D0(editText, C1382f0.E(editText), getResources().getDimensionPixelSize(p243p8.d.f42554O), C1382f0.D(this.f28228w), getResources().getDimensionPixelSize(p243p8.d.f42553N));
        } else if (G8.c.j(getContext())) {
            EditText editText2 = this.f28228w;
            C1382f0.D0(editText2, C1382f0.E(editText2), getResources().getDimensionPixelSize(p243p8.d.f42552M), C1382f0.D(this.f28228w), getResources().getDimensionPixelSize(p243p8.d.f42551L));
        }
    }

    private static void l0(Context context, TextView textView, int i10, int i11, boolean z10) {
        textView.setContentDescription(context.getString(z10 ? p243p8.j.f42707c : p243p8.j.f42706b, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    private void m() {
        J8.g gVar = this.f28204b0;
        if (gVar == null) {
            return;
        }
        J8.k kVarC = gVar.C();
        J8.k kVar = this.f28210h0;
        if (kVarC != kVar) {
            this.f28204b0.setShapeAppearanceModel(kVar);
        }
        if (w()) {
            this.f28204b0.d0(this.f28215m0, this.f28218p0);
        }
        int iQ = q();
        this.f28220q0 = iQ;
        this.f28204b0.Z(ColorStateList.valueOf(iQ));
        n();
        r0();
    }

    private void m0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f28173H;
        if (textView != null) {
            c0(textView, this.f28169F ? this.f28175I : this.f28177J);
            if (!this.f28169F && (colorStateList2 = this.f28193R) != null) {
                this.f28173H.setTextColor(colorStateList2);
            }
            if (!this.f28169F || (colorStateList = this.f28195S) == null) {
                return;
            }
            this.f28173H.setTextColor(colorStateList);
        }
    }

    private void n() {
        if (this.f28208f0 == null || this.f28209g0 == null) {
            return;
        }
        if (x()) {
            this.f28208f0.Z(this.f28228w.isFocused() ? ColorStateList.valueOf(this.f28166D0) : ColorStateList.valueOf(this.f28218p0));
            this.f28209g0.Z(ColorStateList.valueOf(this.f28218p0));
        }
        invalidate();
    }

    private void n0() {
        ColorStateList colorStateList;
        ColorStateList colorStateListG = this.f28197T;
        if (colorStateListG == null) {
            colorStateListG = p393z8.a.g(getContext(), p243p8.b.f42513h);
        }
        EditText editText = this.f28228w;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = androidx.core.graphics.drawable.a.r(this.f28228w.getTextCursorDrawable()).mutate();
        if (Q() && (colorStateList = this.f28199U) != null) {
            colorStateListG = colorStateList;
        }
        androidx.core.graphics.drawable.a.o(drawableMutate, colorStateListG);
    }

    private void o(RectF rectF) {
        float f10 = rectF.left;
        int i10 = this.f28212j0;
        rectF.left = f10 - i10;
        rectF.right += i10;
    }

    private void p() {
        int i10 = this.f28213k0;
        if (i10 == 0) {
            this.f28204b0 = null;
            this.f28208f0 = null;
            this.f28209g0 = null;
            return;
        }
        if (i10 == 1) {
            this.f28204b0 = new J8.g(this.f28210h0);
            this.f28208f0 = new J8.g();
            this.f28209g0 = new J8.g();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(this.f28213k0 + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f28201V || (this.f28204b0 instanceof com.google.android.material.textfield.h)) {
                this.f28204b0 = new J8.g(this.f28210h0);
            } else {
                this.f28204b0 = com.google.android.material.textfield.h.l0(this.f28210h0);
            }
            this.f28208f0 = null;
            this.f28209g0 = null;
        }
    }

    private int q() {
        return this.f28213k0 == 1 ? p393z8.a.i(p393z8.a.e(this, p243p8.b.f42525s, 0), this.f28220q0) : this.f28220q0;
    }

    private void q0() {
        C1382f0.r0(this.f28228w, getEditTextBoxBackground());
    }

    private Rect r(Rect rect) {
        if (this.f28228w == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f28222s0;
        boolean zG = com.google.android.material.internal.u.g(this);
        rect2.bottom = rect.bottom;
        int i10 = this.f28213k0;
        if (i10 == 1) {
            rect2.left = I(rect.left, zG);
            rect2.top = rect.top + this.f28214l0;
            rect2.right = J(rect.right, zG);
            return rect2;
        }
        if (i10 != 2) {
            rect2.left = I(rect.left, zG);
            rect2.top = getPaddingTop();
            rect2.right = J(rect.right, zG);
            return rect2;
        }
        rect2.left = rect.left + this.f28228w.getPaddingLeft();
        rect2.top = rect.top - v();
        rect2.right = rect.right - this.f28228w.getPaddingRight();
        return rect2;
    }

    private int s(Rect rect, Rect rect2, float f10) {
        return S() ? (int) (rect2.top + f10) : rect.bottom - this.f28228w.getCompoundPaddingBottom();
    }

    private boolean s0() {
        int iMax;
        if (this.f28228w == null || this.f28228w.getMeasuredHeight() >= (iMax = Math.max(this.f28226v.getMeasuredHeight(), this.f28224u.getMeasuredHeight()))) {
            return false;
        }
        this.f28228w.setMinimumHeight(iMax);
        return true;
    }

    private void setEditText(EditText editText) {
        if (this.f28228w != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f28228w = editText;
        int i10 = this.f28232y;
        if (i10 != -1) {
            setMinEms(i10);
        } else {
            setMinWidth(this.f28159A);
        }
        int i11 = this.f28234z;
        if (i11 != -1) {
            setMaxEms(i11);
        } else {
            setMaxWidth(this.f28161B);
        }
        this.f28207e0 = false;
        V();
        setTextInputAccessibilityDelegate(new d(this));
        this.f28188O0.i0(this.f28228w.getTypeface());
        this.f28188O0.a0(this.f28228w.getTextSize());
        int i12 = Build.VERSION.SDK_INT;
        this.f28188O0.X(this.f28228w.getLetterSpacing());
        int gravity = this.f28228w.getGravity();
        this.f28188O0.S((gravity & (-113)) | 48);
        this.f28188O0.Z(gravity);
        this.f28184M0 = C1382f0.A(editText);
        this.f28228w.addTextChangedListener(new a(editText));
        if (this.f28162B0 == null) {
            this.f28162B0 = this.f28228w.getHintTextColors();
        }
        if (this.f28201V) {
            if (TextUtils.isEmpty(this.f28202W)) {
                CharSequence hint = this.f28228w.getHint();
                this.f28230x = hint;
                setHint(hint);
                this.f28228w.setHint((CharSequence) null);
            }
            this.f28203a0 = true;
        }
        if (i12 >= 29) {
            n0();
        }
        if (this.f28173H != null) {
            k0(this.f28228w.getText());
        }
        p0();
        this.f28163C.f();
        this.f28224u.bringToFront();
        this.f28226v.bringToFront();
        C();
        this.f28226v.x0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        v0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f28202W)) {
            return;
        }
        this.f28202W = charSequence;
        this.f28188O0.g0(charSequence);
        if (this.f28186N0) {
            return;
        }
        W();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.f28181L == z10) {
            return;
        }
        if (z10) {
            j();
        } else {
            a0();
            this.f28183M = null;
        }
        this.f28181L = z10;
    }

    private int t(Rect rect, float f10) {
        return S() ? (int) (rect.centerY() - (f10 / 2.0f)) : rect.top + this.f28228w.getCompoundPaddingTop();
    }

    private void t0() {
        if (this.f28213k0 != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f28219q.getLayoutParams();
            int iV = v();
            if (iV != layoutParams.topMargin) {
                layoutParams.topMargin = iV;
                this.f28219q.requestLayout();
            }
        }
    }

    private Rect u(Rect rect) {
        if (this.f28228w == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f28222s0;
        float fW = this.f28188O0.w();
        rect2.left = rect.left + this.f28228w.getCompoundPaddingLeft();
        rect2.top = t(rect, fW);
        rect2.right = rect.right - this.f28228w.getCompoundPaddingRight();
        rect2.bottom = s(rect, rect2, fW);
        return rect2;
    }

    private int v() {
        float fQ;
        if (!this.f28201V) {
            return 0;
        }
        int i10 = this.f28213k0;
        if (i10 == 0) {
            fQ = this.f28188O0.q();
        } else {
            if (i10 != 2) {
                return 0;
            }
            fQ = this.f28188O0.q() / 2.0f;
        }
        return (int) fQ;
    }

    private void v0(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f28228w;
        boolean z12 = false;
        boolean z13 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f28228w;
        if (editText2 != null && editText2.hasFocus()) {
            z12 = true;
        }
        ColorStateList colorStateList2 = this.f28162B0;
        if (colorStateList2 != null) {
            this.f28188O0.M(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f28162B0;
            this.f28188O0.M(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f28182L0) : this.f28182L0));
        } else if (d0()) {
            this.f28188O0.M(this.f28163C.r());
        } else if (this.f28169F && (textView = this.f28173H) != null) {
            this.f28188O0.M(textView.getTextColors());
        } else if (z12 && (colorStateList = this.f28164C0) != null) {
            this.f28188O0.R(colorStateList);
        }
        if (z13 || !this.f28190P0 || (isEnabled() && z12)) {
            if (z11 || this.f28186N0) {
                z(z10);
                return;
            }
            return;
        }
        if (z11 || !this.f28186N0) {
            F(z10);
        }
    }

    private boolean w() {
        return this.f28213k0 == 2 && x();
    }

    private void w0() {
        EditText editText;
        if (this.f28183M == null || (editText = this.f28228w) == null) {
            return;
        }
        this.f28183M.setGravity(editText.getGravity());
        this.f28183M.setPadding(this.f28228w.getCompoundPaddingLeft(), this.f28228w.getCompoundPaddingTop(), this.f28228w.getCompoundPaddingRight(), this.f28228w.getCompoundPaddingBottom());
    }

    private boolean x() {
        return this.f28215m0 > -1 && this.f28218p0 != 0;
    }

    private void x0() {
        EditText editText = this.f28228w;
        y0(editText == null ? null : editText.getText());
    }

    private void y() {
        if (B()) {
            ((com.google.android.material.textfield.h) this.f28204b0).o0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(Editable editable) {
        if (this.f28171G.a(editable) != 0 || this.f28186N0) {
            L();
        } else {
            g0();
        }
    }

    private void z(boolean z10) {
        ValueAnimator valueAnimator = this.f28194R0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f28194R0.cancel();
        }
        if (z10 && this.f28192Q0) {
            l(1.0f);
        } else {
            this.f28188O0.c0(1.0f);
        }
        this.f28186N0 = false;
        if (B()) {
            W();
        }
        x0();
        this.f28224u.l(false);
        this.f28226v.H(false);
    }

    private void z0(boolean z10, boolean z11) {
        int defaultColor = this.f28172G0.getDefaultColor();
        int colorForState = this.f28172G0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f28172G0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.f28218p0 = colorForState2;
        } else if (z11) {
            this.f28218p0 = colorForState;
        } else {
            this.f28218p0 = defaultColor;
        }
    }

    void A0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f28204b0 == null || this.f28213k0 == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.f28228w) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f28228w) != null && editText.isHovered())) {
            z10 = true;
        }
        if (!isEnabled()) {
            this.f28218p0 = this.f28182L0;
        } else if (d0()) {
            if (this.f28172G0 != null) {
                z0(z11, z10);
            } else {
                this.f28218p0 = getErrorCurrentTextColors();
            }
        } else if (!this.f28169F || (textView = this.f28173H) == null) {
            if (z11) {
                this.f28218p0 = this.f28170F0;
            } else if (z10) {
                this.f28218p0 = this.f28168E0;
            } else {
                this.f28218p0 = this.f28166D0;
            }
        } else if (this.f28172G0 != null) {
            z0(z11, z10);
        } else {
            this.f28218p0 = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            n0();
        }
        this.f28226v.I();
        Z();
        if (this.f28213k0 == 2) {
            int i10 = this.f28215m0;
            if (z11 && isEnabled()) {
                this.f28215m0 = this.f28217o0;
            } else {
                this.f28215m0 = this.f28216n0;
            }
            if (this.f28215m0 != i10) {
                X();
            }
        }
        if (this.f28213k0 == 1) {
            if (!isEnabled()) {
                this.f28220q0 = this.f28176I0;
            } else if (z10 && !z11) {
                this.f28220q0 = this.f28180K0;
            } else if (z11) {
                this.f28220q0 = this.f28178J0;
            } else {
                this.f28220q0 = this.f28174H0;
            }
        }
        m();
    }

    public boolean M() {
        return this.f28226v.F();
    }

    public boolean N() {
        return this.f28163C.A();
    }

    public boolean O() {
        return this.f28163C.B();
    }

    final boolean P() {
        return this.f28186N0;
    }

    public boolean R() {
        return this.f28203a0;
    }

    public void Z() {
        this.f28224u.m();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f28219q.addView(view, layoutParams2);
        this.f28219q.setLayoutParams(layoutParams);
        t0();
        setEditText((EditText) view);
    }

    void c0(TextView textView, int i10) {
        try {
            androidx.core.widget.i.o(textView, i10);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        androidx.core.widget.i.o(textView, p243p8.k.f42735b);
        textView.setTextColor(androidx.core.content.b.c(getContext(), p243p8.c.f42534b));
    }

    boolean d0() {
        return this.f28163C.l();
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i10) {
        EditText editText = this.f28228w;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.f28230x != null) {
            boolean z10 = this.f28203a0;
            this.f28203a0 = false;
            CharSequence hint = editText.getHint();
            this.f28228w.setHint(this.f28230x);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.f28228w.setHint(hint);
                this.f28203a0 = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        viewStructure.setChildCount(this.f28219q.getChildCount());
        for (int i11 = 0; i11 < this.f28219q.getChildCount(); i11++) {
            View childAt = this.f28219q.getChildAt(i11);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i10);
            if (childAt == this.f28228w) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f28198T0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f28198T0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        E(canvas);
        D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f28196S0) {
            return;
        }
        this.f28196S0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.f28188O0;
        boolean zF0 = aVar != null ? aVar.f0(drawableState) : false;
        if (this.f28228w != null) {
            u0(C1382f0.R(this) && isEnabled());
        }
        p0();
        A0();
        if (zF0) {
            invalidate();
        }
        this.f28196S0 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f28228w;
        return editText != null ? editText.getBaseline() + getPaddingTop() + v() : super.getBaseline();
    }

    J8.g getBoxBackground() {
        int i10 = this.f28213k0;
        if (i10 == 1 || i10 == 2) {
            return this.f28204b0;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f28220q0;
    }

    public int getBoxBackgroundMode() {
        return this.f28213k0;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f28214l0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return com.google.android.material.internal.u.g(this) ? this.f28210h0.j().a(this.f28223t0) : this.f28210h0.l().a(this.f28223t0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return com.google.android.material.internal.u.g(this) ? this.f28210h0.l().a(this.f28223t0) : this.f28210h0.j().a(this.f28223t0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return com.google.android.material.internal.u.g(this) ? this.f28210h0.r().a(this.f28223t0) : this.f28210h0.t().a(this.f28223t0);
    }

    public float getBoxCornerRadiusTopStart() {
        return com.google.android.material.internal.u.g(this) ? this.f28210h0.t().a(this.f28223t0) : this.f28210h0.r().a(this.f28223t0);
    }

    public int getBoxStrokeColor() {
        return this.f28170F0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f28172G0;
    }

    public int getBoxStrokeWidth() {
        return this.f28216n0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f28217o0;
    }

    public int getCounterMaxLength() {
        return this.f28167E;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f28165D && this.f28169F && (textView = this.f28173H) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f28195S;
    }

    public ColorStateList getCounterTextColor() {
        return this.f28193R;
    }

    public ColorStateList getCursorColor() {
        return this.f28197T;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f28199U;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f28162B0;
    }

    public EditText getEditText() {
        return this.f28228w;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f28226v.l();
    }

    public Drawable getEndIconDrawable() {
        return this.f28226v.n();
    }

    public int getEndIconMinSize() {
        return this.f28226v.o();
    }

    public int getEndIconMode() {
        return this.f28226v.p();
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f28226v.q();
    }

    CheckableImageButton getEndIconView() {
        return this.f28226v.r();
    }

    public CharSequence getError() {
        if (this.f28163C.A()) {
            return this.f28163C.p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f28163C.n();
    }

    public CharSequence getErrorContentDescription() {
        return this.f28163C.o();
    }

    public int getErrorCurrentTextColors() {
        return this.f28163C.q();
    }

    public Drawable getErrorIconDrawable() {
        return this.f28226v.s();
    }

    public CharSequence getHelperText() {
        if (this.f28163C.B()) {
            return this.f28163C.s();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f28163C.u();
    }

    public CharSequence getHint() {
        if (this.f28201V) {
            return this.f28202W;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.f28188O0.q();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.f28188O0.t();
    }

    public ColorStateList getHintTextColor() {
        return this.f28164C0;
    }

    public e getLengthCounter() {
        return this.f28171G;
    }

    public int getMaxEms() {
        return this.f28234z;
    }

    public int getMaxWidth() {
        return this.f28161B;
    }

    public int getMinEms() {
        return this.f28232y;
    }

    public int getMinWidth() {
        return this.f28159A;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f28226v.u();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f28226v.v();
    }

    public CharSequence getPlaceholderText() {
        if (this.f28181L) {
            return this.f28179K;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f28187O;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f28185N;
    }

    public CharSequence getPrefixText() {
        return this.f28224u.a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.f28224u.b();
    }

    public TextView getPrefixTextView() {
        return this.f28224u.d();
    }

    public J8.k getShapeAppearanceModel() {
        return this.f28210h0;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f28224u.e();
    }

    public Drawable getStartIconDrawable() {
        return this.f28224u.f();
    }

    public int getStartIconMinSize() {
        return this.f28224u.g();
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f28224u.h();
    }

    public CharSequence getSuffixText() {
        return this.f28226v.w();
    }

    public ColorStateList getSuffixTextColor() {
        return this.f28226v.x();
    }

    public TextView getSuffixTextView() {
        return this.f28226v.z();
    }

    public Typeface getTypeface() {
        return this.f28225u0;
    }

    public void i(f fVar) {
        this.f28231x0.add(fVar);
        if (this.f28228w != null) {
            fVar.a(this);
        }
    }

    void k0(Editable editable) {
        int iA = this.f28171G.a(editable);
        boolean z10 = this.f28169F;
        int i10 = this.f28167E;
        if (i10 == -1) {
            this.f28173H.setText(String.valueOf(iA));
            this.f28173H.setContentDescription(null);
            this.f28169F = false;
        } else {
            this.f28169F = iA > i10;
            l0(getContext(), this.f28173H, iA, this.f28167E, this.f28169F);
            if (z10 != this.f28169F) {
                m0();
            }
            this.f28173H.setText(androidx.core.text.a.c().j(getContext().getString(p243p8.j.f42708d, Integer.valueOf(iA), Integer.valueOf(this.f28167E))));
        }
        if (this.f28228w == null || z10 == this.f28169F) {
            return;
        }
        u0(false);
        A0();
        p0();
    }

    void l(float f10) {
        if (this.f28188O0.x() == f10) {
            return;
        }
        if (this.f28194R0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f28194R0 = valueAnimator;
            valueAnimator.setInterpolator(E8.e.g(getContext(), p243p8.b.f42488P, p258q8.a.f45175b));
            this.f28194R0.setDuration(E8.e.f(getContext(), p243p8.b.f42482J, 167));
            this.f28194R0.addUpdateListener(new c());
        }
        this.f28194R0.setFloatValues(this.f28188O0.x(), f10);
        this.f28194R0.start();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    boolean o0() {
        boolean z10;
        if (this.f28228w == null) {
            return false;
        }
        boolean z11 = true;
        if (f0()) {
            int measuredWidth = this.f28224u.getMeasuredWidth() - this.f28228w.getPaddingLeft();
            if (this.f28227v0 == null || this.f28229w0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f28227v0 = colorDrawable;
                this.f28229w0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrA = androidx.core.widget.i.a(this.f28228w);
            Drawable drawable = drawableArrA[0];
            Drawable drawable2 = this.f28227v0;
            if (drawable != drawable2) {
                androidx.core.widget.i.i(this.f28228w, drawable2, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (this.f28227v0 != null) {
            Drawable[] drawableArrA2 = androidx.core.widget.i.a(this.f28228w);
            androidx.core.widget.i.i(this.f28228w, null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
            this.f28227v0 = null;
            z10 = true;
        } else {
            z10 = false;
        }
        if (e0()) {
            int measuredWidth2 = this.f28226v.z().getMeasuredWidth() - this.f28228w.getPaddingRight();
            CheckableImageButton checkableImageButtonK = this.f28226v.k();
            if (checkableImageButtonK != null) {
                measuredWidth2 = measuredWidth2 + checkableImageButtonK.getMeasuredWidth() + androidx.core.view.A.b((ViewGroup.MarginLayoutParams) checkableImageButtonK.getLayoutParams());
            }
            Drawable[] drawableArrA3 = androidx.core.widget.i.a(this.f28228w);
            Drawable drawable3 = this.f28233y0;
            if (drawable3 == null || this.f28235z0 == measuredWidth2) {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.f28233y0 = colorDrawable2;
                    this.f28235z0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = drawableArrA3[2];
                Drawable drawable5 = this.f28233y0;
                if (drawable4 != drawable5) {
                    this.f28160A0 = drawable4;
                    androidx.core.widget.i.i(this.f28228w, drawableArrA3[0], drawableArrA3[1], drawable5, drawableArrA3[3]);
                } else {
                    z11 = z10;
                }
            } else {
                this.f28235z0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                androidx.core.widget.i.i(this.f28228w, drawableArrA3[0], drawableArrA3[1], this.f28233y0, drawableArrA3[3]);
            }
        } else {
            if (this.f28233y0 == null) {
                return z10;
            }
            Drawable[] drawableArrA4 = androidx.core.widget.i.a(this.f28228w);
            if (drawableArrA4[2] == this.f28233y0) {
                androidx.core.widget.i.i(this.f28228w, drawableArrA4[0], drawableArrA4[1], this.f28160A0, drawableArrA4[3]);
            } else {
                z11 = z10;
            }
            this.f28233y0 = null;
        }
        return z11;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f28188O0.H(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f28226v.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f28200U0 = false;
        boolean zS0 = s0();
        boolean zO0 = o0();
        if (zS0 || zO0) {
            this.f28228w.post(new Runnable() { // from class: com.google.android.material.textfield.B
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28154q.U();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.f28228w;
        if (editText != null) {
            Rect rect = this.f28221r0;
            com.google.android.material.internal.c.a(this, editText, rect);
            i0(rect);
            if (this.f28201V) {
                this.f28188O0.a0(this.f28228w.getTextSize());
                int gravity = this.f28228w.getGravity();
                this.f28188O0.S((gravity & (-113)) | 48);
                this.f28188O0.Z(gravity);
                this.f28188O0.O(r(rect));
                this.f28188O0.W(u(rect));
                this.f28188O0.J();
                if (!B() || this.f28186N0) {
                    return;
                }
                W();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!this.f28200U0) {
            this.f28226v.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f28200U0 = true;
        }
        w0();
        this.f28226v.x0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.a());
        setError(hVar.f28242v);
        if (hVar.f28243w) {
            post(new b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = i10 == 1;
        if (z10 != this.f28211i0) {
            float fA = this.f28210h0.r().a(this.f28223t0);
            float fA2 = this.f28210h0.t().a(this.f28223t0);
            J8.k kVarM = J8.k.a().A(this.f28210h0.s()).F(this.f28210h0.q()).r(this.f28210h0.k()).v(this.f28210h0.i()).B(fA2).G(fA).s(this.f28210h0.l().a(this.f28223t0)).w(this.f28210h0.j().a(this.f28223t0)).m();
            this.f28211i0 = z10;
            setShapeAppearanceModel(kVarM);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (d0()) {
            hVar.f28242v = getError();
        }
        hVar.f28243w = this.f28226v.E();
        return hVar;
    }

    void p0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f28228w;
        if (editText == null || this.f28213k0 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (O.a(background)) {
            background = background.mutate();
        }
        if (d0()) {
            background.setColorFilter(C1356k.e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f28169F && (textView = this.f28173H) != null) {
            background.setColorFilter(C1356k.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            androidx.core.graphics.drawable.a.c(background);
            this.f28228w.refreshDrawableState();
        }
    }

    void r0() {
        EditText editText = this.f28228w;
        if (editText == null || this.f28204b0 == null) {
            return;
        }
        if ((this.f28207e0 || editText.getBackground() == null) && this.f28213k0 != 0) {
            q0();
            this.f28207e0 = true;
        }
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.f28220q0 != i10) {
            this.f28220q0 = i10;
            this.f28174H0 = i10;
            this.f28178J0 = i10;
            this.f28180K0 = i10;
            m();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(androidx.core.content.b.c(getContext(), i10));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f28174H0 = defaultColor;
        this.f28220q0 = defaultColor;
        this.f28176I0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f28178J0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f28180K0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.f28213k0) {
            return;
        }
        this.f28213k0 = i10;
        if (this.f28228w != null) {
            V();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.f28214l0 = i10;
    }

    public void setBoxCornerFamily(int i10) {
        this.f28210h0 = this.f28210h0.v().z(i10, this.f28210h0.r()).E(i10, this.f28210h0.t()).q(i10, this.f28210h0.j()).u(i10, this.f28210h0.l()).m();
        m();
    }

    public void setBoxStrokeColor(int i10) {
        if (this.f28170F0 != i10) {
            this.f28170F0 = i10;
            A0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f28166D0 = colorStateList.getDefaultColor();
            this.f28182L0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f28168E0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f28170F0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f28170F0 != colorStateList.getDefaultColor()) {
            this.f28170F0 = colorStateList.getDefaultColor();
        }
        A0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f28172G0 != colorStateList) {
            this.f28172G0 = colorStateList;
            A0();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.f28216n0 = i10;
        A0();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.f28217o0 = i10;
        A0();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.f28165D != z10) {
            if (z10) {
                D d10 = new D(getContext());
                this.f28173H = d10;
                d10.setId(p243p8.f.f42647T);
                Typeface typeface = this.f28225u0;
                if (typeface != null) {
                    this.f28173H.setTypeface(typeface);
                }
                this.f28173H.setMaxLines(1);
                this.f28163C.e(this.f28173H, 2);
                androidx.core.view.A.d((ViewGroup.MarginLayoutParams) this.f28173H.getLayoutParams(), getResources().getDimensionPixelOffset(p243p8.d.f42611w0));
                m0();
                j0();
            } else {
                this.f28163C.C(this.f28173H, 2);
                this.f28173H = null;
            }
            this.f28165D = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.f28167E != i10) {
            if (i10 > 0) {
                this.f28167E = i10;
            } else {
                this.f28167E = -1;
            }
            if (this.f28165D) {
                j0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.f28175I != i10) {
            this.f28175I = i10;
            m0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f28195S != colorStateList) {
            this.f28195S = colorStateList;
            m0();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.f28177J != i10) {
            this.f28177J = i10;
            m0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f28193R != colorStateList) {
            this.f28193R = colorStateList;
            m0();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f28197T != colorStateList) {
            this.f28197T = colorStateList;
            n0();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f28199U != colorStateList) {
            this.f28199U = colorStateList;
            if (Q()) {
                n0();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f28162B0 = colorStateList;
        this.f28164C0 = colorStateList;
        if (this.f28228w != null) {
            u0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        Y(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.f28226v.N(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.f28226v.O(z10);
    }

    public void setEndIconContentDescription(int i10) {
        this.f28226v.P(i10);
    }

    public void setEndIconDrawable(int i10) {
        this.f28226v.R(i10);
    }

    public void setEndIconMinSize(int i10) {
        this.f28226v.T(i10);
    }

    public void setEndIconMode(int i10) {
        this.f28226v.U(i10);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.f28226v.V(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f28226v.W(onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        this.f28226v.X(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.f28226v.Y(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.f28226v.Z(mode);
    }

    public void setEndIconVisible(boolean z10) {
        this.f28226v.a0(z10);
    }

    public void setError(CharSequence charSequence) {
        if (!this.f28163C.A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f28163C.w();
        } else {
            this.f28163C.Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        this.f28163C.E(i10);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f28163C.F(charSequence);
    }

    public void setErrorEnabled(boolean z10) {
        this.f28163C.G(z10);
    }

    public void setErrorIconDrawable(int i10) {
        this.f28226v.b0(i10);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.f28226v.d0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f28226v.e0(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f28226v.f0(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.f28226v.g0(mode);
    }

    public void setErrorTextAppearance(int i10) {
        this.f28163C.H(i10);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f28163C.I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.f28190P0 != z10) {
            this.f28190P0 = z10;
            u0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (O()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!O()) {
                setHelperTextEnabled(true);
            }
            this.f28163C.R(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f28163C.L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        this.f28163C.K(z10);
    }

    public void setHelperTextTextAppearance(int i10) {
        this.f28163C.J(i10);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f28201V) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.f28192Q0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.f28201V) {
            this.f28201V = z10;
            if (z10) {
                CharSequence hint = this.f28228w.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f28202W)) {
                        setHint(hint);
                    }
                    this.f28228w.setHint((CharSequence) null);
                }
                this.f28203a0 = true;
            } else {
                this.f28203a0 = false;
                if (!TextUtils.isEmpty(this.f28202W) && TextUtils.isEmpty(this.f28228w.getHint())) {
                    this.f28228w.setHint(this.f28202W);
                }
                setHintInternal(null);
            }
            if (this.f28228w != null) {
                t0();
            }
        }
    }

    public void setHintTextAppearance(int i10) {
        this.f28188O0.P(i10);
        this.f28164C0 = this.f28188O0.p();
        if (this.f28228w != null) {
            u0(false);
            t0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f28164C0 != colorStateList) {
            if (this.f28162B0 == null) {
                this.f28188O0.R(colorStateList);
            }
            this.f28164C0 = colorStateList;
            if (this.f28228w != null) {
                u0(false);
            }
        }
    }

    public void setLengthCounter(e eVar) {
        this.f28171G = eVar;
    }

    public void setMaxEms(int i10) {
        this.f28234z = i10;
        EditText editText = this.f28228w;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxEms(i10);
    }

    public void setMaxWidth(int i10) {
        this.f28161B = i10;
        EditText editText = this.f28228w;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxWidth(i10);
    }

    public void setMaxWidthResource(int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.f28232y = i10;
        EditText editText = this.f28228w;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinEms(i10);
    }

    public void setMinWidth(int i10) {
        this.f28159A = i10;
        EditText editText = this.f28228w;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinWidth(i10);
    }

    public void setMinWidthResource(int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i10) {
        this.f28226v.i0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        this.f28226v.k0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        this.f28226v.m0(z10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f28226v.n0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f28226v.o0(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f28183M == null) {
            D d10 = new D(getContext());
            this.f28183M = d10;
            d10.setId(p243p8.f.f42650W);
            C1382f0.w0(this.f28183M, 2);
            C1690c c1690cA = A();
            this.f28189P = c1690cA;
            c1690cA.h0(67L);
            this.f28191Q = A();
            setPlaceholderTextAppearance(this.f28187O);
            setPlaceholderTextColor(this.f28185N);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f28181L) {
                setPlaceholderTextEnabled(true);
            }
            this.f28179K = charSequence;
        }
        x0();
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.f28187O = i10;
        TextView textView = this.f28183M;
        if (textView != null) {
            androidx.core.widget.i.o(textView, i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f28185N != colorStateList) {
            this.f28185N = colorStateList;
            TextView textView = this.f28183M;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f28224u.n(charSequence);
    }

    public void setPrefixTextAppearance(int i10) {
        this.f28224u.o(i10);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f28224u.p(colorStateList);
    }

    public void setShapeAppearanceModel(J8.k kVar) {
        J8.g gVar = this.f28204b0;
        if (gVar == null || gVar.C() == kVar) {
            return;
        }
        this.f28210h0 = kVar;
        m();
    }

    public void setStartIconCheckable(boolean z10) {
        this.f28224u.q(z10);
    }

    public void setStartIconContentDescription(int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? p083f.a.b(getContext(), i10) : null);
    }

    public void setStartIconMinSize(int i10) {
        this.f28224u.t(i10);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.f28224u.u(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f28224u.v(onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        this.f28224u.w(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.f28224u.x(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.f28224u.y(mode);
    }

    public void setStartIconVisible(boolean z10) {
        this.f28224u.z(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f28226v.p0(charSequence);
    }

    public void setSuffixTextAppearance(int i10) {
        this.f28226v.q0(i10);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f28226v.r0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(d dVar) {
        EditText editText = this.f28228w;
        if (editText != null) {
            C1382f0.n0(editText, dVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f28225u0) {
            this.f28225u0 = typeface;
            this.f28188O0.i0(typeface);
            this.f28163C.N(typeface);
            TextView textView = this.f28173H;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    void u0(boolean z10) {
        v0(z10, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f28157V0;
        super(N8.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f28232y = -1;
        this.f28234z = -1;
        this.f28159A = -1;
        this.f28161B = -1;
        this.f28163C = new u(this);
        this.f28171G = new e() { // from class: com.google.android.material.textfield.C
            @Override // com.google.android.material.textfield.TextInputLayout.e
            public final int a(Editable editable) {
                return TextInputLayout.T(editable);
            }
        };
        this.f28221r0 = new Rect();
        this.f28222s0 = new Rect();
        this.f28223t0 = new RectF();
        this.f28231x0 = new LinkedHashSet<>();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.f28188O0 = aVar;
        this.f28200U0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f28219q = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = p258q8.a.f45174a;
        aVar.h0(timeInterpolator);
        aVar.e0(timeInterpolator);
        aVar.S(8388659);
        h0 h0VarJ = com.google.android.material.internal.r.j(context2, attributeSet, p243p8.l.f43213x6, i10, i11, p243p8.l.f42947U6, p243p8.l.f42929S6, p243p8.l.f43115m7, p243p8.l.f43160r7, p243p8.l.f43196v7);
        z zVar = new z(this, h0VarJ);
        this.f28224u = zVar;
        this.f28201V = h0VarJ.a(p243p8.l.f43187u7, true);
        setHint(h0VarJ.p(p243p8.l.f42785C6));
        this.f28192Q0 = h0VarJ.a(p243p8.l.f43178t7, true);
        this.f28190P0 = h0VarJ.a(p243p8.l.f43133o7, true);
        if (h0VarJ.s(p243p8.l.f42803E6)) {
            setMinEms(h0VarJ.k(p243p8.l.f42803E6, -1));
        } else if (h0VarJ.s(p243p8.l.f42776B6)) {
            setMinWidth(h0VarJ.f(p243p8.l.f42776B6, -1));
        }
        if (h0VarJ.s(p243p8.l.f42794D6)) {
            setMaxEms(h0VarJ.k(p243p8.l.f42794D6, -1));
        } else if (h0VarJ.s(p243p8.l.f42767A6)) {
            setMaxWidth(h0VarJ.f(p243p8.l.f42767A6, -1));
        }
        this.f28210h0 = J8.k.e(context2, attributeSet, i10, i11).m();
        this.f28212j0 = context2.getResources().getDimensionPixelOffset(p243p8.d.f42605t0);
        this.f28214l0 = h0VarJ.e(p243p8.l.f42830H6, 0);
        this.f28216n0 = h0VarJ.f(p243p8.l.f42893O6, context2.getResources().getDimensionPixelSize(p243p8.d.f42607u0));
        this.f28217o0 = h0VarJ.f(p243p8.l.f42902P6, context2.getResources().getDimensionPixelSize(p243p8.d.f42609v0));
        this.f28215m0 = this.f28216n0;
        float fD = h0VarJ.d(p243p8.l.f42866L6, -1.0f);
        float fD2 = h0VarJ.d(p243p8.l.f42857K6, -1.0f);
        float fD3 = h0VarJ.d(p243p8.l.f42839I6, -1.0f);
        float fD4 = h0VarJ.d(p243p8.l.f42848J6, -1.0f);
        J8.k.b bVarV = this.f28210h0.v();
        if (fD >= 0.0f) {
            bVarV.B(fD);
        }
        if (fD2 >= 0.0f) {
            bVarV.G(fD2);
        }
        if (fD3 >= 0.0f) {
            bVarV.w(fD3);
        }
        if (fD4 >= 0.0f) {
            bVarV.s(fD4);
        }
        this.f28210h0 = bVarV.m();
        ColorStateList colorStateListB = G8.c.b(context2, h0VarJ, p243p8.l.f42812F6);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.f28174H0 = defaultColor;
            this.f28220q0 = defaultColor;
            if (colorStateListB.isStateful()) {
                this.f28176I0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.f28178J0 = colorStateListB.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f28180K0 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f28178J0 = this.f28174H0;
                ColorStateList colorStateListA = p083f.a.a(context2, p243p8.c.f42536d);
                this.f28176I0 = colorStateListA.getColorForState(new int[]{-16842910}, -1);
                this.f28180K0 = colorStateListA.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f28220q0 = 0;
            this.f28174H0 = 0;
            this.f28176I0 = 0;
            this.f28178J0 = 0;
            this.f28180K0 = 0;
        }
        if (h0VarJ.s(p243p8.l.f43231z6)) {
            ColorStateList colorStateListC = h0VarJ.c(p243p8.l.f43231z6);
            this.f28164C0 = colorStateListC;
            this.f28162B0 = colorStateListC;
        }
        ColorStateList colorStateListB2 = G8.c.b(context2, h0VarJ, p243p8.l.f42875M6);
        this.f28170F0 = h0VarJ.b(p243p8.l.f42875M6, 0);
        this.f28166D0 = androidx.core.content.b.c(context2, p243p8.c.f42537e);
        this.f28182L0 = androidx.core.content.b.c(context2, p243p8.c.f42538f);
        this.f28168E0 = androidx.core.content.b.c(context2, p243p8.c.f42539g);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        if (h0VarJ.s(p243p8.l.f42884N6)) {
            setBoxStrokeErrorColor(G8.c.b(context2, h0VarJ, p243p8.l.f42884N6));
        }
        if (h0VarJ.n(p243p8.l.f43196v7, -1) != -1) {
            setHintTextAppearance(h0VarJ.n(p243p8.l.f43196v7, 0));
        }
        this.f28197T = h0VarJ.c(p243p8.l.f42965W6);
        this.f28199U = h0VarJ.c(p243p8.l.f42974X6);
        int iN = h0VarJ.n(p243p8.l.f43115m7, 0);
        CharSequence charSequenceP = h0VarJ.p(p243p8.l.f43070h7);
        int iK = h0VarJ.k(p243p8.l.f43061g7, 1);
        boolean zA = h0VarJ.a(p243p8.l.f43079i7, false);
        int iN2 = h0VarJ.n(p243p8.l.f43160r7, 0);
        boolean zA2 = h0VarJ.a(p243p8.l.f43151q7, false);
        CharSequence charSequenceP2 = h0VarJ.p(p243p8.l.f43142p7);
        int iN3 = h0VarJ.n(p243p8.l.f42795D7, 0);
        CharSequence charSequenceP3 = h0VarJ.p(p243p8.l.f42786C7);
        boolean zA3 = h0VarJ.a(p243p8.l.f42911Q6, false);
        setCounterMaxLength(h0VarJ.k(p243p8.l.f42920R6, -1));
        this.f28177J = h0VarJ.n(p243p8.l.f42947U6, 0);
        this.f28175I = h0VarJ.n(p243p8.l.f42929S6, 0);
        setBoxBackgroundMode(h0VarJ.k(p243p8.l.f42821G6, 0));
        setErrorContentDescription(charSequenceP);
        setErrorAccessibilityLiveRegion(iK);
        setCounterOverflowTextAppearance(this.f28175I);
        setHelperTextTextAppearance(iN2);
        setErrorTextAppearance(iN);
        setCounterTextAppearance(this.f28177J);
        setPlaceholderText(charSequenceP3);
        setPlaceholderTextAppearance(iN3);
        if (h0VarJ.s(p243p8.l.f43124n7)) {
            setErrorTextColor(h0VarJ.c(p243p8.l.f43124n7));
        }
        if (h0VarJ.s(p243p8.l.f43169s7)) {
            setHelperTextColor(h0VarJ.c(p243p8.l.f43169s7));
        }
        if (h0VarJ.s(p243p8.l.f43205w7)) {
            setHintTextColor(h0VarJ.c(p243p8.l.f43205w7));
        }
        if (h0VarJ.s(p243p8.l.f42956V6)) {
            setCounterTextColor(h0VarJ.c(p243p8.l.f42956V6));
        }
        if (h0VarJ.s(p243p8.l.f42938T6)) {
            setCounterOverflowTextColor(h0VarJ.c(p243p8.l.f42938T6));
        }
        if (h0VarJ.s(p243p8.l.f42804E7)) {
            setPlaceholderTextColor(h0VarJ.c(p243p8.l.f42804E7));
        }
        r rVar = new r(this, h0VarJ);
        this.f28226v = rVar;
        boolean zA4 = h0VarJ.a(p243p8.l.f43222y6, true);
        h0VarJ.x();
        C1382f0.w0(this, 2);
        C1382f0.y0(this, 1);
        frameLayout.addView(zVar);
        frameLayout.addView(rVar);
        addView(frameLayout);
        setEnabled(zA4);
        setHelperTextEnabled(zA2);
        setErrorEnabled(zA);
        setCounterEnabled(zA3);
        setHelperText(charSequenceP2);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.f28226v.Q(charSequence);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f28226v.S(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f28226v.c0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f28226v.j0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f28226v.l0(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f28224u.r(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f28224u.s(drawable);
    }

    public void setHint(int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }

    class a implements TextWatcher {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f28236q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ EditText f28237u;

        a(EditText editText) {
            this.f28237u = editText;
            this.f28236q = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.u0(!textInputLayout.f28198T0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f28165D) {
                textInputLayout2.k0(editable);
            }
            if (TextInputLayout.this.f28181L) {
                TextInputLayout.this.y0(editable);
            }
            int lineCount = this.f28237u.getLineCount();
            int i10 = this.f28236q;
            if (lineCount != i10) {
                if (lineCount < i10) {
                    int iA = C1382f0.A(this.f28237u);
                    int i11 = TextInputLayout.this.f28184M0;
                    if (iA != i11) {
                        this.f28237u.setMinimumHeight(i11);
                    }
                }
                this.f28236q = lineCount;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
