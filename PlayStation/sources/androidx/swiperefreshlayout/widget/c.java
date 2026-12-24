package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.core.view.C1382f0;
import androidx.core.view.H;
import androidx.core.view.I;
import androidx.core.view.J;
import androidx.core.view.K;
import androidx.core.view.L;

/* JADX INFO: compiled from: SwipeRefreshLayout.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends ViewGroup implements K, J, H {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final String f20810l0 = "c";

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final int[] f20811m0 = {R.attr.enabled};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final I f20812A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final int[] f20813B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final int[] f20814C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final int[] f20815D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f20816E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f20817F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    int f20818G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private float f20819H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private float f20820I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f20821J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f20822K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    boolean f20823L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f20824M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final DecelerateInterpolator f20825N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    androidx.swiperefreshlayout.widget.a f20826O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f20827P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    protected int f20828Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    float f20829R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    protected int f20830S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    int f20831T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    int f20832U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    androidx.swiperefreshlayout.widget.b f20833V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private Animation f20834W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private Animation f20835a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private Animation f20836b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private Animation f20837c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private Animation f20838d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    boolean f20839e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f20840f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    boolean f20841g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f20842h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private Animation.AnimationListener f20843i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final Animation f20844j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final Animation f20845k0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f20846q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    j f20847u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f20848v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f20849w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f20850x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f20851y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final L f20852z;

    /* JADX INFO: compiled from: SwipeRefreshLayout.java */
    class b extends Animation {
        b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            c.this.setAnimationProgress(f10);
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SwipeRefreshLayout.java */
    class C0257c extends Animation {
        C0257c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            c.this.setAnimationProgress(1.0f - f10);
        }
    }

    /* JADX INFO: compiled from: SwipeRefreshLayout.java */
    class d extends Animation {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f20856q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f20857u;

        d(int i10, int i11) {
            this.f20856q = i10;
            this.f20857u = i11;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            androidx.swiperefreshlayout.widget.b bVar = c.this.f20833V;
            int i10 = this.f20856q;
            bVar.setAlpha((int) (i10 + ((this.f20857u - i10) * f10)));
        }
    }

    /* JADX INFO: compiled from: SwipeRefreshLayout.java */
    class f extends Animation {
        f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            c cVar = c.this;
            int iAbs = !cVar.f20841g0 ? cVar.f20831T - Math.abs(cVar.f20830S) : cVar.f20831T;
            c cVar2 = c.this;
            int i10 = cVar2.f20828Q;
            c.this.setTargetOffsetTopAndBottom((i10 + ((int) ((iAbs - i10) * f10))) - cVar2.f20826O.getTop());
            c.this.f20833V.e(1.0f - f10);
        }
    }

    /* JADX INFO: compiled from: SwipeRefreshLayout.java */
    class g extends Animation {
        g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            c.this.p(f10);
        }
    }

    /* JADX INFO: compiled from: SwipeRefreshLayout.java */
    class h extends Animation {
        h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            c cVar = c.this;
            float f11 = cVar.f20829R;
            cVar.setAnimationProgress(f11 + ((-f11) * f10));
            c.this.p(f10);
        }
    }

    /* JADX INFO: compiled from: SwipeRefreshLayout.java */
    public interface i {
    }

    /* JADX INFO: compiled from: SwipeRefreshLayout.java */
    public interface j {
        void a();
    }

    public c(Context context) {
        this(context, null);
    }

    private void A(Animation.AnimationListener animationListener) {
        this.f20826O.setVisibility(0);
        this.f20833V.setAlpha(255);
        b bVar = new b();
        this.f20834W = bVar;
        bVar.setDuration(this.f20817F);
        if (animationListener != null) {
            this.f20826O.b(animationListener);
        }
        this.f20826O.clearAnimation();
        this.f20826O.startAnimation(this.f20834W);
    }

    private void a(int i10, Animation.AnimationListener animationListener) {
        this.f20828Q = i10;
        this.f20844j0.reset();
        this.f20844j0.setDuration(200L);
        this.f20844j0.setInterpolator(this.f20825N);
        if (animationListener != null) {
            this.f20826O.b(animationListener);
        }
        this.f20826O.clearAnimation();
        this.f20826O.startAnimation(this.f20844j0);
    }

    private void b(int i10, Animation.AnimationListener animationListener) {
        if (this.f20823L) {
            z(i10, animationListener);
            return;
        }
        this.f20828Q = i10;
        this.f20845k0.reset();
        this.f20845k0.setDuration(200L);
        this.f20845k0.setInterpolator(this.f20825N);
        if (animationListener != null) {
            this.f20826O.b(animationListener);
        }
        this.f20826O.clearAnimation();
        this.f20826O.startAnimation(this.f20845k0);
    }

    private void d() {
        this.f20826O = new androidx.swiperefreshlayout.widget.a(getContext());
        androidx.swiperefreshlayout.widget.b bVar = new androidx.swiperefreshlayout.widget.b(getContext());
        this.f20833V = bVar;
        bVar.l(1);
        this.f20826O.setImageDrawable(this.f20833V);
        this.f20826O.setVisibility(8);
        addView(this.f20826O);
    }

    private void f() {
        if (this.f20846q == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.f20826O)) {
                    this.f20846q = childAt;
                    return;
                }
            }
        }
    }

    private void g(float f10) {
        if (f10 > this.f20850x) {
            t(true, true);
            return;
        }
        this.f20848v = false;
        this.f20833V.j(0.0f, 0.0f);
        b(this.f20818G, !this.f20823L ? new e() : null);
        this.f20833V.d(false);
    }

    private boolean h(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    private void i(float f10) {
        this.f20833V.d(true);
        float fMin = Math.min(1.0f, Math.abs(f10 / this.f20850x));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f10) - this.f20850x;
        int i10 = this.f20832U;
        if (i10 <= 0) {
            i10 = this.f20841g0 ? this.f20831T - this.f20830S : this.f20831T;
        }
        float f11 = i10;
        double dMax = Math.max(0.0f, Math.min(fAbs, f11 * 2.0f) / f11) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i11 = this.f20830S + ((int) ((f11 * fMin) + (f11 * fPow * 2.0f)));
        if (this.f20826O.getVisibility() != 0) {
            this.f20826O.setVisibility(0);
        }
        if (!this.f20823L) {
            this.f20826O.setScaleX(1.0f);
            this.f20826O.setScaleY(1.0f);
        }
        if (this.f20823L) {
            setAnimationProgress(Math.min(1.0f, f10 / this.f20850x));
        }
        if (f10 < this.f20850x) {
            if (this.f20833V.getAlpha() > 76 && !h(this.f20836b0)) {
                x();
            }
        } else if (this.f20833V.getAlpha() < 255 && !h(this.f20837c0)) {
            w();
        }
        this.f20833V.j(0.0f, Math.min(0.8f, fMax * 0.8f));
        this.f20833V.e(Math.min(1.0f, fMax));
        this.f20833V.g((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i11 - this.f20818G);
    }

    private void q(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f20822K) {
            this.f20822K = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    private void setColorViewAlpha(int i10) {
        this.f20826O.getBackground().setAlpha(i10);
        this.f20833V.setAlpha(i10);
    }

    private void t(boolean z10, boolean z11) {
        if (this.f20848v != z10) {
            this.f20839e0 = z11;
            f();
            this.f20848v = z10;
            if (z10) {
                a(this.f20818G, this.f20843i0);
            } else {
                y(this.f20843i0);
            }
        }
    }

    private Animation u(int i10, int i11) {
        d dVar = new d(i10, i11);
        dVar.setDuration(300L);
        this.f20826O.b(null);
        this.f20826O.clearAnimation();
        this.f20826O.startAnimation(dVar);
        return dVar;
    }

    private void v(float f10) {
        float f11 = this.f20820I;
        float f12 = f10 - f11;
        int i10 = this.f20849w;
        if (f12 <= i10 || this.f20821J) {
            return;
        }
        this.f20819H = f11 + i10;
        this.f20821J = true;
        this.f20833V.setAlpha(76);
    }

    private void w() {
        this.f20837c0 = u(this.f20833V.getAlpha(), 255);
    }

    private void x() {
        this.f20836b0 = u(this.f20833V.getAlpha(), 76);
    }

    private void z(int i10, Animation.AnimationListener animationListener) {
        this.f20828Q = i10;
        this.f20829R = this.f20826O.getScaleX();
        h hVar = new h();
        this.f20838d0 = hVar;
        hVar.setDuration(150L);
        if (animationListener != null) {
            this.f20826O.b(animationListener);
        }
        this.f20826O.clearAnimation();
        this.f20826O.startAnimation(this.f20838d0);
    }

    public boolean c() {
        View view = this.f20846q;
        return view instanceof ListView ? androidx.core.widget.g.a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f20812A.a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f20812A.b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f20812A.c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f20812A.f(i10, i11, i12, i13, iArr);
    }

    public void e(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        if (i14 == 0) {
            this.f20812A.e(i10, i11, i12, i13, iArr, i14, iArr2);
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.f20827P;
        if (i12 < 0) {
            return i11;
        }
        if (i11 == i10 - 1) {
            return i12;
        }
        return i11 >= i12 ? i11 + 1 : i11;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f20852z.a();
    }

    public int getProgressCircleDiameter() {
        return this.f20840f0;
    }

    public int getProgressViewEndOffset() {
        return this.f20831T;
    }

    public int getProgressViewStartOffset() {
        return this.f20830S;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f20812A.j();
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f20812A.l();
    }

    @Override // androidx.core.view.K
    public void j(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i14 != 0) {
            return;
        }
        int i15 = iArr[1];
        e(i10, i11, i12, i13, this.f20814C, i14, iArr);
        int i16 = i13 - (iArr[1] - i15);
        int i17 = i16 == 0 ? i13 + this.f20814C[1] : i16;
        if (i17 >= 0 || c()) {
            return;
        }
        float fAbs = this.f20851y + Math.abs(i17);
        this.f20851y = fAbs;
        i(fAbs);
        iArr[1] = iArr[1] + i16;
    }

    @Override // androidx.core.view.J
    public void k(View view, int i10, int i11, int i12, int i13, int i14) {
        j(view, i10, i11, i12, i13, i14, this.f20815D);
    }

    @Override // androidx.core.view.J
    public boolean l(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            return onStartNestedScroll(view, view2, i10);
        }
        return false;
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

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0058  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f20824M && actionMasked == 0) {
            this.f20824M = false;
        }
        if (!isEnabled() || this.f20824M || c() || this.f20848v || this.f20816E) {
            return false;
        }
        if (actionMasked == 0) {
            setTargetOffsetTopAndBottom(this.f20830S - this.f20826O.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f20822K = pointerId;
            this.f20821J = false;
            int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex < 0) {
                return false;
            }
            this.f20820I = motionEvent.getY(iFindPointerIndex);
        } else if (actionMasked == 1) {
            this.f20821J = false;
            this.f20822K = -1;
        } else if (actionMasked == 2) {
            int i10 = this.f20822K;
            if (i10 == -1) {
                Log.e(f20810l0, "Got ACTION_MOVE event but don't have an active pointer id.");
                return false;
            }
            int iFindPointerIndex2 = motionEvent.findPointerIndex(i10);
            if (iFindPointerIndex2 < 0) {
                return false;
            }
            v(motionEvent.getY(iFindPointerIndex2));
        } else if (actionMasked == 3) {
            this.f20821J = false;
            this.f20822K = -1;
        } else if (actionMasked == 6) {
            q(motionEvent);
        }
        return this.f20821J;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f20846q == null) {
            f();
        }
        View view = this.f20846q;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f20826O.getMeasuredWidth();
        int measuredHeight2 = this.f20826O.getMeasuredHeight();
        int i14 = measuredWidth / 2;
        int i15 = measuredWidth2 / 2;
        int i16 = this.f20818G;
        this.f20826O.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f20846q == null) {
            f();
        }
        View view = this.f20846q;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f20826O.measure(View.MeasureSpec.makeMeasureSpec(this.f20840f0, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f20840f0, 1073741824));
        this.f20827P = -1;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == this.f20826O) {
                this.f20827P = i12;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return dispatchNestedFling(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.f20851y;
            if (f10 > 0.0f) {
                float f11 = i11;
                if (f11 > f10) {
                    iArr[1] = (int) f10;
                    this.f20851y = 0.0f;
                } else {
                    this.f20851y = f10 - f11;
                    iArr[1] = i11;
                }
                i(this.f20851y);
            }
        }
        if (this.f20841g0 && i11 > 0 && this.f20851y == 0.0f && Math.abs(i11 - iArr[1]) > 0) {
            this.f20826O.setVisibility(8);
        }
        int[] iArr2 = this.f20813B;
        if (dispatchNestedPreScroll(i10 - iArr[0], i11 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        j(view, i10, i11, i12, i13, 0, this.f20815D);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f20852z.b(view, view2, i10);
        startNestedScroll(i10 & 2);
        this.f20851y = 0.0f;
        this.f20816E = true;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        k kVar = (k) parcelable;
        super.onRestoreInstanceState(kVar.getSuperState());
        setRefreshing(kVar.f20863q);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        return new k(super.onSaveInstanceState(), this.f20848v);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return (!isEnabled() || this.f20824M || this.f20848v || (i10 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f20852z.d(view);
        this.f20816E = false;
        float f10 = this.f20851y;
        if (f10 > 0.0f) {
            g(f10);
            this.f20851y = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f20824M && actionMasked == 0) {
            this.f20824M = false;
        }
        if (!isEnabled() || this.f20824M || c() || this.f20848v || this.f20816E) {
            return false;
        }
        if (actionMasked == 0) {
            this.f20822K = motionEvent.getPointerId(0);
            this.f20821J = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f20822K);
                if (iFindPointerIndex < 0) {
                    Log.e(f20810l0, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f20821J) {
                    float y10 = (motionEvent.getY(iFindPointerIndex) - this.f20819H) * 0.5f;
                    this.f20821J = false;
                    g(y10);
                }
                this.f20822K = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f20822K);
                if (iFindPointerIndex2 < 0) {
                    Log.e(f20810l0, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y11 = motionEvent.getY(iFindPointerIndex2);
                v(y11);
                if (this.f20821J) {
                    float f10 = (y11 - this.f20819H) * 0.5f;
                    if (f10 <= 0.0f) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    i(f10);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e(f20810l0, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.f20822K = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    q(motionEvent);
                }
            }
        }
        return true;
    }

    void p(float f10) {
        int i10 = this.f20828Q;
        setTargetOffsetTopAndBottom((i10 + ((int) ((this.f20830S - i10) * f10))) - this.f20826O.getTop());
    }

    void r() {
        this.f20826O.clearAnimation();
        this.f20833V.stop();
        this.f20826O.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f20823L) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f20830S - this.f20818G);
        }
        this.f20818G = this.f20826O.getTop();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        ViewParent parent;
        View view = this.f20846q;
        if (view == null || C1382f0.S(view)) {
            super.requestDisallowInterceptTouchEvent(z10);
        } else {
            if (this.f20842h0 || (parent = getParent()) == null) {
                return;
            }
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    public void s(boolean z10, int i10, int i11) {
        this.f20823L = z10;
        this.f20830S = i10;
        this.f20831T = i11;
        this.f20841g0 = true;
        r();
        this.f20848v = false;
    }

    void setAnimationProgress(float f10) {
        this.f20826O.setScaleX(f10);
        this.f20826O.setScaleY(f10);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        f();
        this.f20833V.f(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = androidx.core.content.b.c(context, iArr[i10]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i10) {
        this.f20850x = i10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (z10) {
            return;
        }
        r();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z10) {
        this.f20842h0 = z10;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.f20812A.m(z10);
    }

    public void setOnRefreshListener(j jVar) {
        this.f20847u = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i10) {
        setProgressBackgroundColorSchemeResource(i10);
    }

    public void setProgressBackgroundColorSchemeColor(int i10) {
        this.f20826O.setBackgroundColor(i10);
    }

    public void setProgressBackgroundColorSchemeResource(int i10) {
        setProgressBackgroundColorSchemeColor(androidx.core.content.b.c(getContext(), i10));
    }

    public void setRefreshing(boolean z10) {
        if (!z10 || this.f20848v == z10) {
            t(z10, false);
            return;
        }
        this.f20848v = z10;
        setTargetOffsetTopAndBottom((!this.f20841g0 ? this.f20831T + this.f20830S : this.f20831T) - this.f20818G);
        this.f20839e0 = false;
        A(this.f20843i0);
    }

    public void setSize(int i10) {
        if (i10 == 0 || i10 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i10 == 0) {
                this.f20840f0 = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f20840f0 = (int) (displayMetrics.density * 40.0f);
            }
            this.f20826O.setImageDrawable(null);
            this.f20833V.l(i10);
            this.f20826O.setImageDrawable(this.f20833V);
        }
    }

    public void setSlingshotDistance(int i10) {
        this.f20832U = i10;
    }

    void setTargetOffsetTopAndBottom(int i10) {
        this.f20826O.bringToFront();
        C1382f0.Y(this.f20826O, i10);
        this.f20818G = this.f20826O.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return this.f20812A.o(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f20812A.q();
    }

    void y(Animation.AnimationListener animationListener) {
        C0257c c0257c = new C0257c();
        this.f20835a0 = c0257c;
        c0257c.setDuration(150L);
        this.f20826O.b(animationListener);
        this.f20826O.clearAnimation();
        this.f20826O.startAnimation(this.f20835a0);
    }

    /* JADX INFO: compiled from: SwipeRefreshLayout.java */
    static class k extends View.BaseSavedState {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final boolean f20863q;

        /* JADX INFO: compiled from: SwipeRefreshLayout.java */
        class a implements Parcelable.Creator<k> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public k createFromParcel(Parcel parcel) {
                return new k(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public k[] newArray(int i10) {
                return new k[i10];
            }
        }

        k(Parcelable parcelable, boolean z10) {
            super(parcelable);
            this.f20863q = z10;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f20863q ? (byte) 1 : (byte) 0);
        }

        k(Parcel parcel) {
            super(parcel);
            this.f20863q = parcel.readByte() != 0;
        }
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20848v = false;
        this.f20850x = -1.0f;
        this.f20813B = new int[2];
        this.f20814C = new int[2];
        this.f20815D = new int[2];
        this.f20822K = -1;
        this.f20827P = -1;
        this.f20843i0 = new a();
        this.f20844j0 = new f();
        this.f20845k0 = new g();
        this.f20849w = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f20817F = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f20825N = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f20840f0 = (int) (displayMetrics.density * 40.0f);
        d();
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.f20831T = i10;
        this.f20850x = i10;
        this.f20852z = new L(this);
        this.f20812A = new I(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.f20840f0;
        this.f20818G = i11;
        this.f20830S = i11;
        p(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f20811m0);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: compiled from: SwipeRefreshLayout.java */
    class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j jVar;
            c cVar = c.this;
            if (!cVar.f20848v) {
                cVar.r();
                return;
            }
            cVar.f20833V.setAlpha(255);
            c.this.f20833V.start();
            c cVar2 = c.this;
            if (cVar2.f20839e0 && (jVar = cVar2.f20847u) != null) {
                jVar.a();
            }
            c cVar3 = c.this;
            cVar3.f20818G = cVar3.f20826O.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: compiled from: SwipeRefreshLayout.java */
    class e implements Animation.AnimationListener {
        e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            c cVar = c.this;
            if (cVar.f20823L) {
                return;
            }
            cVar.y(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public void setOnChildScrollUpCallback(i iVar) {
    }
}
