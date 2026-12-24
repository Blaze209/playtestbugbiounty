package com.google.android.material.navigation;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.m0;
import androidx.core.view.C1382f0;
import androidx.core.view.Q;
import androidx.core.widget.i;
import p243p8.f;
import p243p8.j;
import p355x0.v;

/* JADX INFO: compiled from: NavigationBarItemView.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends FrameLayout implements k.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final int[] f27912c0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final d f27913d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final d f27914e0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private float f27915A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private float f27916B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f27917C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f27918D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final FrameLayout f27919E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final View f27920F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final ImageView f27921G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final ViewGroup f27922H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final TextView f27923I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final TextView f27924J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f27925K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f27926L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private g f27927M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private ColorStateList f27928N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private Drawable f27929O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private Drawable f27930P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private ValueAnimator f27931Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private d f27932R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private float f27933S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f27934T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f27935U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f27936V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f27937W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f27938a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private p273r8.a f27939b0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f27940q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ColorStateList f27941u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    Drawable f27942v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f27943w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f27944x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f27945y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f27946z;

    /* JADX INFO: renamed from: com.google.android.material.navigation.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NavigationBarItemView.java */
    class ViewOnLayoutChangeListenerC0334a implements View.OnLayoutChangeListener {
        ViewOnLayoutChangeListenerC0334a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (a.this.f27921G.getVisibility() == 0) {
                a aVar = a.this;
                aVar.w(aVar.f27921G);
            }
        }
    }

    /* JADX INFO: compiled from: NavigationBarItemView.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f27948q;

        b(int i10) {
            this.f27948q = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.x(this.f27948q);
        }
    }

    /* JADX INFO: compiled from: NavigationBarItemView.java */
    class c implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f27950a;

        c(float f10) {
            this.f27950a = f10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            a.this.q(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f27950a);
        }
    }

    /* JADX INFO: compiled from: NavigationBarItemView.java */
    private static class d {
        private d() {
        }

        protected float a(float f10, float f11) {
            return p258q8.a.b(0.0f, 1.0f, f11 == 0.0f ? 0.8f : 0.0f, f11 == 0.0f ? 1.0f : 0.2f, f10);
        }

        protected float b(float f10, float f11) {
            return p258q8.a.a(0.4f, 1.0f, f10);
        }

        protected float c(float f10, float f11) {
            return 1.0f;
        }

        public void d(float f10, float f11, View view) {
            view.setScaleX(b(f10, f11));
            view.setScaleY(c(f10, f11));
            view.setAlpha(a(f10, f11));
        }

        /* synthetic */ d(ViewOnLayoutChangeListenerC0334a viewOnLayoutChangeListenerC0334a) {
            this();
        }
    }

    /* JADX INFO: compiled from: NavigationBarItemView.java */
    private static class e extends d {
        private e() {
            super(null);
        }

        @Override // com.google.android.material.navigation.a.d
        protected float c(float f10, float f11) {
            return b(f10, f11);
        }

        /* synthetic */ e(ViewOnLayoutChangeListenerC0334a viewOnLayoutChangeListenerC0334a) {
            this();
        }
    }

    static {
        ViewOnLayoutChangeListenerC0334a viewOnLayoutChangeListenerC0334a = null;
        f27913d0 = new d(viewOnLayoutChangeListenerC0334a);
        f27914e0 = new e(viewOnLayoutChangeListenerC0334a);
    }

    public a(Context context) {
        super(context);
        this.f27940q = false;
        this.f27925K = -1;
        this.f27926L = 0;
        this.f27932R = f27913d0;
        this.f27933S = 0.0f;
        this.f27934T = false;
        this.f27935U = 0;
        this.f27936V = 0;
        this.f27937W = false;
        this.f27938a0 = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f27919E = (FrameLayout) findViewById(f.f42636I);
        this.f27920F = findViewById(f.f42635H);
        ImageView imageView = (ImageView) findViewById(f.f42637J);
        this.f27921G = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(f.f42638K);
        this.f27922H = viewGroup;
        TextView textView = (TextView) findViewById(f.f42640M);
        this.f27923I = textView;
        TextView textView2 = (TextView) findViewById(f.f42639L);
        this.f27924J = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f27943w = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f27944x = viewGroup.getPaddingBottom();
        this.f27945y = getResources().getDimensionPixelSize(p243p8.d.f42543D);
        C1382f0.w0(textView, 2);
        C1382f0.w0(textView2, 2);
        setFocusable(true);
        g(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0334a());
        }
    }

    private void g(float f10, float f11) {
        this.f27946z = f10 - f11;
        this.f27915A = (f11 * 1.0f) / f10;
        this.f27916B = (f10 * 1.0f) / f11;
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f27919E;
        return frameLayout != null ? frameLayout : this.f27921G;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i10 = 0;
        for (int i11 = 0; i11 < iIndexOfChild; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof a) && childAt.getVisibility() == 0) {
                i10++;
            }
        }
        return i10;
    }

    private int getSuggestedIconHeight() {
        return ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin + getIconOrContainer().getMeasuredHeight();
    }

    private int getSuggestedIconWidth() {
        p273r8.a aVar = this.f27939b0;
        int minimumWidth = aVar == null ? 0 : aVar.getMinimumWidth() - this.f27939b0.n();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.leftMargin) + this.f27921G.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.rightMargin);
    }

    private static Drawable i(ColorStateList colorStateList) {
        return new RippleDrawable(H8.b.a(colorStateList), null, null);
    }

    private FrameLayout j(View view) {
        ImageView imageView = this.f27921G;
        if (view == imageView && p273r8.c.f45762a) {
            return (FrameLayout) imageView.getParent();
        }
        return null;
    }

    private boolean k() {
        return this.f27939b0 != null;
    }

    private boolean l() {
        return this.f27937W && this.f27917C == 2;
    }

    private void m(float f10) {
        if (!this.f27934T || !this.f27940q || !C1382f0.Q(this)) {
            q(f10, f10);
            return;
        }
        ValueAnimator valueAnimator = this.f27931Q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f27931Q = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f27933S, f10);
        this.f27931Q = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new c(f10));
        this.f27931Q.setInterpolator(E8.e.g(getContext(), p243p8.b.f42488P, p258q8.a.f45175b));
        this.f27931Q.setDuration(E8.e.f(getContext(), p243p8.b.f42479G, getResources().getInteger(p243p8.g.f42681b)));
        this.f27931Q.start();
    }

    private void n() {
        g gVar = this.f27927M;
        if (gVar != null) {
            setChecked(gVar.isChecked());
        }
    }

    private void o() {
        Drawable drawableI = this.f27942v;
        RippleDrawable rippleDrawable = null;
        boolean z10 = true;
        if (this.f27941u != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f27934T && getActiveIndicatorDrawable() != null && this.f27919E != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(H8.b.d(this.f27941u), null, activeIndicatorDrawable);
                z10 = false;
            } else if (drawableI == null) {
                drawableI = i(this.f27941u);
            }
        }
        FrameLayout frameLayout = this.f27919E;
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            this.f27919E.setForeground(rippleDrawable);
        }
        C1382f0.r0(this, drawableI);
        setDefaultFocusHighlightEnabled(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(float f10, float f11) {
        View view = this.f27920F;
        if (view != null) {
            this.f27932R.d(f10, f11, view);
        }
        this.f27933S = f10;
    }

    private static void r(TextView textView, int i10) {
        i.o(textView, i10);
        int i11 = G8.c.i(textView.getContext(), i10, 0);
        if (i11 != 0) {
            textView.setTextSize(0, i11);
        }
    }

    private static void s(View view, float f10, float f11, int i10) {
        view.setScaleX(f10);
        view.setScaleY(f11);
        view.setVisibility(i10);
    }

    private static void t(View view, int i10, int i11) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i10;
        layoutParams.bottomMargin = i10;
        layoutParams.gravity = i11;
        view.setLayoutParams(layoutParams);
    }

    private void u(View view) {
        if (k() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            p273r8.c.a(this.f27939b0, view, j(view));
        }
    }

    private void v(View view) {
        if (k()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                p273r8.c.d(this.f27939b0, view);
            }
            this.f27939b0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(View view) {
        if (k()) {
            p273r8.c.e(this.f27939b0, view, j(view));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(int i10) {
        if (this.f27920F == null || i10 <= 0) {
            return;
        }
        int iMin = Math.min(this.f27935U, i10 - (this.f27938a0 * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f27920F.getLayoutParams();
        layoutParams.height = l() ? iMin : this.f27936V;
        layoutParams.width = iMin;
        this.f27920F.setLayoutParams(layoutParams);
    }

    private void y() {
        if (l()) {
            this.f27932R = f27914e0;
        } else {
            this.f27932R = f27913d0;
        }
    }

    private static void z(View view, int i10) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean d() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.f27919E;
        if (frameLayout != null && this.f27934T) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void e(g gVar, int i10) {
        this.f27927M = gVar;
        setCheckable(gVar.isCheckable());
        setChecked(gVar.isChecked());
        setEnabled(gVar.isEnabled());
        setIcon(gVar.getIcon());
        setTitle(gVar.getTitle());
        setId(gVar.getItemId());
        if (!TextUtils.isEmpty(gVar.getContentDescription())) {
            setContentDescription(gVar.getContentDescription());
        }
        m0.a(this, !TextUtils.isEmpty(gVar.getTooltipText()) ? gVar.getTooltipText() : gVar.getTitle());
        setVisibility(gVar.isVisible() ? 0 : 8);
        this.f27940q = true;
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.f27920F;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public p273r8.a getBadge() {
        return this.f27939b0;
    }

    protected int getItemBackgroundResId() {
        return p243p8.e.f42626l;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.f27927M;
    }

    protected int getItemDefaultMarginResId() {
        return p243p8.d.f42599q0;
    }

    protected abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f27925K;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f27922H.getLayoutParams();
        return getSuggestedIconHeight() + (this.f27922H.getVisibility() == 0 ? this.f27945y : 0) + layoutParams.topMargin + this.f27922H.getMeasuredHeight() + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f27922H.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), layoutParams.leftMargin + this.f27922H.getMeasuredWidth() + layoutParams.rightMargin);
    }

    void h() {
        p();
        this.f27927M = null;
        this.f27933S = 0.0f;
        this.f27940q = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        g gVar = this.f27927M;
        if (gVar != null && gVar.isCheckable() && this.f27927M.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f27912c0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        p273r8.a aVar = this.f27939b0;
        if (aVar != null && aVar.isVisible()) {
            CharSequence title = this.f27927M.getTitle();
            if (!TextUtils.isEmpty(this.f27927M.getContentDescription())) {
                title = this.f27927M.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.f27939b0.k()));
        }
        v vVarR0 = v.R0(accessibilityNodeInfo);
        vVarR0.n0(v.f.b(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            vVarR0.l0(false);
            vVarR0.d0(v.a.f48748i);
        }
        vVarR0.D0(getResources().getString(j.f42712h));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        post(new b(i10));
    }

    void p() {
        v(this.f27921G);
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.f27920F;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        o();
    }

    public void setActiveIndicatorEnabled(boolean z10) {
        this.f27934T = z10;
        o();
        View view = this.f27920F;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i10) {
        this.f27936V = i10;
        x(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        if (this.f27945y != i10) {
            this.f27945y = i10;
            n();
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i10) {
        this.f27938a0 = i10;
        x(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z10) {
        this.f27937W = z10;
    }

    public void setActiveIndicatorWidth(int i10) {
        this.f27935U = i10;
        x(getWidth());
    }

    void setBadge(p273r8.a aVar) {
        if (this.f27939b0 == aVar) {
            return;
        }
        if (k() && this.f27921G != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            v(this.f27921G);
        }
        this.f27939b0 = aVar;
        ImageView imageView = this.f27921G;
        if (imageView != null) {
            u(imageView);
        }
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
    }

    public void setChecked(boolean z10) {
        TextView textView = this.f27924J;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.f27924J;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.f27923I;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.f27923I;
        textView4.setPivotY(textView4.getBaseline());
        m(z10 ? 1.0f : 0.0f);
        int i10 = this.f27917C;
        if (i10 != -1) {
            if (i10 == 0) {
                if (z10) {
                    t(getIconOrContainer(), this.f27943w, 49);
                    z(this.f27922H, this.f27944x);
                    this.f27924J.setVisibility(0);
                } else {
                    t(getIconOrContainer(), this.f27943w, 17);
                    z(this.f27922H, 0);
                    this.f27924J.setVisibility(4);
                }
                this.f27923I.setVisibility(4);
            } else if (i10 == 1) {
                z(this.f27922H, this.f27944x);
                if (z10) {
                    t(getIconOrContainer(), (int) (this.f27943w + this.f27946z), 49);
                    s(this.f27924J, 1.0f, 1.0f, 0);
                    TextView textView5 = this.f27923I;
                    float f10 = this.f27915A;
                    s(textView5, f10, f10, 4);
                } else {
                    t(getIconOrContainer(), this.f27943w, 49);
                    TextView textView6 = this.f27924J;
                    float f11 = this.f27916B;
                    s(textView6, f11, f11, 4);
                    s(this.f27923I, 1.0f, 1.0f, 0);
                }
            } else if (i10 == 2) {
                t(getIconOrContainer(), this.f27943w, 17);
                this.f27924J.setVisibility(8);
                this.f27923I.setVisibility(8);
            }
        } else if (this.f27918D) {
            if (z10) {
                t(getIconOrContainer(), this.f27943w, 49);
                z(this.f27922H, this.f27944x);
                this.f27924J.setVisibility(0);
            } else {
                t(getIconOrContainer(), this.f27943w, 17);
                z(this.f27922H, 0);
                this.f27924J.setVisibility(4);
            }
            this.f27923I.setVisibility(4);
        } else {
            z(this.f27922H, this.f27944x);
            if (z10) {
                t(getIconOrContainer(), (int) (this.f27943w + this.f27946z), 49);
                s(this.f27924J, 1.0f, 1.0f, 0);
                TextView textView7 = this.f27923I;
                float f12 = this.f27915A;
                s(textView7, f12, f12, 4);
            } else {
                t(getIconOrContainer(), this.f27943w, 49);
                TextView textView8 = this.f27924J;
                float f13 = this.f27916B;
                s(textView8, f13, f13, 4);
                s(this.f27923I, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z10);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f27923I.setEnabled(z10);
        this.f27924J.setEnabled(z10);
        this.f27921G.setEnabled(z10);
        if (z10) {
            C1382f0.E0(this, Q.b(getContext(), 1002));
        } else {
            C1382f0.E0(this, null);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f27929O) {
            return;
        }
        this.f27929O = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
            this.f27930P = drawable;
            ColorStateList colorStateList = this.f27928N;
            if (colorStateList != null) {
                androidx.core.graphics.drawable.a.o(drawable, colorStateList);
            }
        }
        this.f27921G.setImageDrawable(drawable);
    }

    public void setIconSize(int i10) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f27921G.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i10;
        this.f27921G.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f27928N = colorStateList;
        if (this.f27927M == null || (drawable = this.f27930P) == null) {
            return;
        }
        androidx.core.graphics.drawable.a.o(drawable, colorStateList);
        this.f27930P.invalidateSelf();
    }

    public void setItemBackground(int i10) {
        setItemBackground(i10 == 0 ? null : androidx.core.content.b.e(getContext(), i10));
    }

    public void setItemPaddingBottom(int i10) {
        if (this.f27944x != i10) {
            this.f27944x = i10;
            n();
        }
    }

    public void setItemPaddingTop(int i10) {
        if (this.f27943w != i10) {
            this.f27943w = i10;
            n();
        }
    }

    public void setItemPosition(int i10) {
        this.f27925K = i10;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f27941u = colorStateList;
        o();
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.f27917C != i10) {
            this.f27917C = i10;
            y();
            x(getWidth());
            n();
        }
    }

    public void setShifting(boolean z10) {
        if (this.f27918D != z10) {
            this.f27918D = z10;
            n();
        }
    }

    public void setTextAppearanceActive(int i10) {
        this.f27926L = i10;
        r(this.f27924J, i10);
        g(this.f27923I.getTextSize(), this.f27924J.getTextSize());
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z10) {
        setTextAppearanceActive(this.f27926L);
        TextView textView = this.f27924J;
        textView.setTypeface(textView.getTypeface(), z10 ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i10) {
        r(this.f27923I, i10);
        g(this.f27923I.getTextSize(), this.f27924J.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f27923I.setTextColor(colorStateList);
            this.f27924J.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f27923I.setText(charSequence);
        this.f27924J.setText(charSequence);
        g gVar = this.f27927M;
        if (gVar == null || TextUtils.isEmpty(gVar.getContentDescription())) {
            setContentDescription(charSequence);
        }
        g gVar2 = this.f27927M;
        if (gVar2 != null && !TextUtils.isEmpty(gVar2.getTooltipText())) {
            charSequence = this.f27927M.getTooltipText();
        }
        m0.a(this, charSequence);
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f27942v = drawable;
        o();
    }
}
