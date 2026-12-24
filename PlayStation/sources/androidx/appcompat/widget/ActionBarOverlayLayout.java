package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.core.view.C1382f0;
import androidx.core.view.H0;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements I, androidx.core.view.J, androidx.core.view.K {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    static final int[] f14296c0 = {p067e.a.f31249b, R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final H0 f14297d0 = new H0.b().d(androidx.core.graphics.d.c(0, 1, 0, 1)).a();

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final Rect f14298e0 = new Rect();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f14299A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f14300B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    boolean f14301C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f14302D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f14303E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Rect f14304F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Rect f14305G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Rect f14306H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Rect f14307I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Rect f14308J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Rect f14309K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final Rect f14310L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final Rect f14311M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private H0 f14312N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private H0 f14313O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private H0 f14314P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private H0 f14315Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private d f14316R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private OverScroller f14317S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    ViewPropertyAnimator f14318T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    final AnimatorListenerAdapter f14319U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final Runnable f14320V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final Runnable f14321W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final androidx.core.view.L f14322a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final f f14323b0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f14324q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f14325u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ContentFrameLayout f14326v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    ActionBarContainer f14327w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private J f14328x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f14329y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f14330z;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f14318T = null;
            actionBarOverlayLayout.f14301C = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f14318T = null;
            actionBarOverlayLayout.f14301C = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.v();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f14318T = actionBarOverlayLayout.f14327w.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f14319U);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.v();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f14318T = actionBarOverlayLayout.f14327w.animate().translationY(-ActionBarOverlayLayout.this.f14327w.getHeight()).setListener(ActionBarOverlayLayout.this.f14319U);
        }
    }

    public interface d {
        void a();

        void b();

        void c(boolean z10);

        void d();

        void e();

        void f(int i10);
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i10, int i11) {
            super(i10, i11);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    private static final class f extends View {
        f(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14325u = 0;
        this.f14304F = new Rect();
        this.f14305G = new Rect();
        this.f14306H = new Rect();
        this.f14307I = new Rect();
        this.f14308J = new Rect();
        this.f14309K = new Rect();
        this.f14310L = new Rect();
        this.f14311M = new Rect();
        H0 h10 = H0.f16315b;
        this.f14312N = h10;
        this.f14313O = h10;
        this.f14314P = h10;
        this.f14315Q = h10;
        this.f14319U = new a();
        this.f14320V = new b();
        this.f14321W = new c();
        w(context);
        this.f14322a0 = new androidx.core.view.L(this);
        f fVar = new f(context);
        this.f14323b0 = fVar;
        addView(fVar);
    }

    private void B() {
        v();
        this.f14320V.run();
    }

    private boolean C(float f10) {
        this.f14317S.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f14317S.getFinalY() > this.f14327w.getHeight();
    }

    private void p() {
        v();
        this.f14321W.run();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private boolean q(View view, Rect rect, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        e eVar = (e) view.getLayoutParams();
        if (z10) {
            int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
            int i11 = rect.left;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i11;
                z14 = true;
            } else {
                z14 = false;
            }
        } else {
            z14 = false;
        }
        if (z11) {
            int i12 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
            int i13 = rect.top;
            if (i12 != i13) {
                ((ViewGroup.MarginLayoutParams) eVar).topMargin = i13;
                z14 = true;
            }
        }
        if (z13) {
            int i14 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
            int i15 = rect.right;
            if (i14 != i15) {
                ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i15;
                z14 = true;
            }
        }
        if (z12) {
            int i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i17;
                return true;
            }
        }
        return z14;
    }

    private boolean r() {
        C1382f0.f(this.f14323b0, f14297d0, this.f14307I);
        return !this.f14307I.equals(f14298e0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private J u(View view) {
        if (view instanceof J) {
            return (J) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void w(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f14296c0);
        this.f14324q = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f14329y = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f14317S = new OverScroller(context);
    }

    private void y() {
        v();
        postDelayed(this.f14321W, 600L);
    }

    private void z() {
        v();
        postDelayed(this.f14320V, 600L);
    }

    void A() {
        if (this.f14326v == null) {
            this.f14326v = (ContentFrameLayout) findViewById(p067e.f.f31356b);
            this.f14327w = (ActionBarContainer) findViewById(p067e.f.f31357c);
            this.f14328x = u(findViewById(p067e.f.f31355a));
        }
    }

    @Override // androidx.appcompat.widget.I
    public void a(Menu menu, androidx.appcompat.view.menu.j.a aVar) {
        A();
        this.f14328x.a(menu, aVar);
    }

    @Override // androidx.appcompat.widget.I
    public boolean b() {
        A();
        return this.f14328x.b();
    }

    @Override // androidx.appcompat.widget.I
    public void c() {
        A();
        this.f14328x.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.I
    public boolean d() {
        A();
        return this.f14328x.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f14329y != null) {
            int bottom = this.f14327w.getVisibility() == 0 ? (int) (this.f14327w.getBottom() + this.f14327w.getTranslationY() + 0.5f) : 0;
            this.f14329y.setBounds(0, bottom, getWidth(), this.f14329y.getIntrinsicHeight() + bottom);
            this.f14329y.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.I
    public boolean e() {
        A();
        return this.f14328x.e();
    }

    @Override // androidx.appcompat.widget.I
    public boolean f() {
        A();
        return this.f14328x.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.I
    public boolean g() {
        A();
        return this.f14328x.g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f14327w;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f14322a0.a();
    }

    public CharSequence getTitle() {
        A();
        return this.f14328x.getTitle();
    }

    @Override // androidx.appcompat.widget.I
    public void h(int i10) {
        A();
        if (i10 == 2) {
            this.f14328x.u();
        } else if (i10 == 5) {
            this.f14328x.v();
        } else {
            if (i10 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.I
    public void i() {
        A();
        this.f14328x.h();
    }

    @Override // androidx.core.view.K
    public void j(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        k(view, i10, i11, i12, i13, i14);
    }

    @Override // androidx.core.view.J
    public void k(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // androidx.core.view.J
    public boolean l(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    @Override // androidx.core.view.J
    public void m(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // androidx.core.view.J
    public void n(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.J
    public void o(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        A();
        H0 h0Y = H0.y(windowInsets, this);
        boolean zQ = q(this.f14327w, new Rect(h0Y.k(), h0Y.m(), h0Y.l(), h0Y.j()), true, true, false, true);
        C1382f0.f(this, h0Y, this.f14304F);
        Rect rect = this.f14304F;
        H0 h0N = h0Y.n(rect.left, rect.top, rect.right, rect.bottom);
        this.f14312N = h0N;
        boolean z10 = true;
        if (!this.f14313O.equals(h0N)) {
            this.f14313O = this.f14312N;
            zQ = true;
        }
        if (this.f14305G.equals(this.f14304F)) {
            z10 = zQ;
        } else {
            this.f14305G.set(this.f14304F);
        }
        if (z10) {
            requestLayout();
        }
        return h0Y.a().c().b().w();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        w(getContext());
        C1382f0.k0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int measuredHeight;
        A();
        measureChildWithMargins(this.f14327w, i10, 0, i11, 0);
        e eVar = (e) this.f14327w.getLayoutParams();
        int iMax = Math.max(0, this.f14327w.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f14327w.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f14327w.getMeasuredState());
        boolean z10 = (C1382f0.K(this) & 256) != 0;
        if (z10) {
            measuredHeight = this.f14324q;
            if (this.f14299A && this.f14327w.getTabContainer() != null) {
                measuredHeight += this.f14324q;
            }
        } else {
            measuredHeight = this.f14327w.getVisibility() != 8 ? this.f14327w.getMeasuredHeight() : 0;
        }
        this.f14306H.set(this.f14304F);
        this.f14314P = this.f14312N;
        if (this.f14330z || z10 || !r()) {
            this.f14314P = new H0.b(this.f14314P).d(androidx.core.graphics.d.c(this.f14314P.k(), this.f14314P.m() + measuredHeight, this.f14314P.l(), this.f14314P.j())).a();
        } else {
            Rect rect = this.f14306H;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f14314P = this.f14314P.n(0, measuredHeight, 0, 0);
        }
        q(this.f14326v, this.f14306H, true, true, true, true);
        if (!this.f14315Q.equals(this.f14314P)) {
            H0 h10 = this.f14314P;
            this.f14315Q = h10;
            C1382f0.g(this.f14326v, h10);
        }
        measureChildWithMargins(this.f14326v, i10, 0, i11, 0);
        e eVar2 = (e) this.f14326v.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f14326v.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f14326v.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f14326v.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f14300B || !z10) {
            return false;
        }
        if (C(f11)) {
            p();
        } else {
            B();
        }
        this.f14301C = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f14302D + i11;
        this.f14302D = i14;
        setActionBarHideOffset(i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f14322a0.b(view, view2, i10);
        this.f14302D = getActionBarHideOffset();
        v();
        d dVar = this.f14316R;
        if (dVar != null) {
            dVar.e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f14327w.getVisibility() != 0) {
            return false;
        }
        return this.f14300B;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f14300B && !this.f14301C) {
            if (this.f14302D <= this.f14327w.getHeight()) {
                z();
            } else {
                y();
            }
        }
        d dVar = this.f14316R;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        A();
        int i11 = this.f14303E ^ i10;
        this.f14303E = i10;
        boolean z10 = (i10 & 4) == 0;
        boolean z11 = (i10 & 256) != 0;
        d dVar = this.f14316R;
        if (dVar != null) {
            dVar.c(!z11);
            if (z10 || !z11) {
                this.f14316R.a();
            } else {
                this.f14316R.d();
            }
        }
        if ((i11 & 256) == 0 || this.f14316R == null) {
            return;
        }
        C1382f0.k0(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f14325u = i10;
        d dVar = this.f14316R;
        if (dVar != null) {
            dVar.f(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    public void setActionBarHideOffset(int i10) {
        v();
        this.f14327w.setTranslationY(-Math.max(0, Math.min(i10, this.f14327w.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f14316R = dVar;
        if (getWindowToken() != null) {
            this.f14316R.f(this.f14325u);
            int i10 = this.f14303E;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                C1382f0.k0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f14299A = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f14300B) {
            this.f14300B = z10;
            if (z10) {
                return;
            }
            v();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i10) {
        A();
        this.f14328x.setIcon(i10);
    }

    public void setLogo(int i10) {
        A();
        this.f14328x.m(i10);
    }

    public void setOverlayMode(boolean z10) {
        this.f14330z = z10;
    }

    @Override // androidx.appcompat.widget.I
    public void setWindowCallback(Window.Callback callback) {
        A();
        this.f14328x.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.I
    public void setWindowTitle(CharSequence charSequence) {
        A();
        this.f14328x.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    void v() {
        removeCallbacks(this.f14320V);
        removeCallbacks(this.f14321W);
        ViewPropertyAnimator viewPropertyAnimator = this.f14318T;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public boolean x() {
        return this.f14330z;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        A();
        this.f14328x.setIcon(drawable);
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }
}
