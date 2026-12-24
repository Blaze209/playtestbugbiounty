package com.google.android.material.appbar;

import J8.h;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C1371a;
import androidx.core.view.C1382f0;
import androidx.core.view.H;
import androidx.core.view.H0;
import androidx.core.view.M;
import com.google.android.material.internal.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p243p8.k;
import p243p8.l;
import p355x0.v;

/* JADX INFO: loaded from: classes2.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final int f27003S = k.f42741h;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private List<b> f27004A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f27005B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f27006C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f27007D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f27008E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f27009F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private WeakReference<View> f27010G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final boolean f27011H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private ValueAnimator f27012I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private ValueAnimator.AnimatorUpdateListener f27013J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final List<f> f27014K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final long f27015L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final TimeInterpolator f27016M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int[] f27017N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private Drawable f27018O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private Integer f27019P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final float f27020Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private Behavior f27021R;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f27022q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f27023u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f27024v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f27025w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f27026x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f27027y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private H0 f27028z;

    protected static class BaseBehavior<T extends AppBarLayout> extends com.google.android.material.appbar.c<T> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f27029k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f27030l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private ValueAnimator f27031m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private c f27032n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private WeakReference<View> f27033o;

        class a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f27034a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f27035b;

            a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.f27034a = coordinatorLayout;
                this.f27035b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseBehavior.this.P(this.f27034a, this.f27035b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        class b extends C1371a {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f27037d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f27038e;

            b(AppBarLayout appBarLayout, CoordinatorLayout coordinatorLayout) {
                this.f27037d = appBarLayout;
                this.f27038e = coordinatorLayout;
            }

            @Override // androidx.core.view.C1371a
            public void g(View view, v vVar) {
                View viewF0;
                super.g(view, vVar);
                vVar.k0(ScrollView.class.getName());
                if (this.f27037d.getTotalScrollRange() == 0 || (viewF0 = BaseBehavior.this.f0(this.f27038e)) == null || !BaseBehavior.this.b0(this.f27037d)) {
                    return;
                }
                if (BaseBehavior.this.M() != (-this.f27037d.getTotalScrollRange())) {
                    vVar.b(v.a.f48756q);
                    vVar.F0(true);
                }
                if (BaseBehavior.this.M() != 0) {
                    if (!viewF0.canScrollVertically(-1)) {
                        vVar.b(v.a.f48757r);
                        vVar.F0(true);
                    } else if ((-this.f27037d.getDownNestedPreScrollRange()) != 0) {
                        vVar.b(v.a.f48757r);
                        vVar.F0(true);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // androidx.core.view.C1371a
            public boolean j(View view, int i10, Bundle bundle) {
                if (i10 == 4096) {
                    this.f27037d.setExpanded(false);
                    return true;
                }
                if (i10 != 8192) {
                    return super.j(view, i10, bundle);
                }
                if (BaseBehavior.this.M() != 0) {
                    View viewF0 = BaseBehavior.this.f0(this.f27038e);
                    if (!viewF0.canScrollVertically(-1)) {
                        this.f27037d.setExpanded(true);
                        return true;
                    }
                    int i11 = -this.f27037d.getDownNestedPreScrollRange();
                    if (i11 != 0) {
                        BaseBehavior.this.q(this.f27038e, this.f27037d, viewF0, 0, i11, new int[]{0, 0}, 1);
                        return true;
                    }
                }
                return false;
            }
        }

        public BaseBehavior() {
        }

        private void U(CoordinatorLayout coordinatorLayout, T t10) {
            if (C1382f0.M(coordinatorLayout)) {
                return;
            }
            C1382f0.n0(coordinatorLayout, new b(t10, coordinatorLayout));
        }

        private void V(CoordinatorLayout coordinatorLayout, T t10, int i10, float f10) {
            int iAbs = Math.abs(M() - i10);
            float fAbs = Math.abs(f10);
            W(coordinatorLayout, t10, i10, fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / t10.getHeight()) + 1.0f) * 150.0f));
        }

        private void W(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11) {
            int iM = M();
            if (iM == i10) {
                ValueAnimator valueAnimator = this.f27031m;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f27031m.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f27031m;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f27031m = valueAnimator3;
                valueAnimator3.setInterpolator(p258q8.a.f45178e);
                this.f27031m.addUpdateListener(new a(coordinatorLayout, t10));
            } else {
                valueAnimator2.cancel();
            }
            this.f27031m.setDuration(Math.min(i11, 600));
            this.f27031m.setIntValues(iM, i10);
            this.f27031m.start();
        }

        private int X(int i10, int i11, int i12) {
            return i10 < (i11 + i12) / 2 ? i11 : i12;
        }

        private boolean Z(CoordinatorLayout coordinatorLayout, T t10, View view) {
            return t10.k() && coordinatorLayout.getHeight() - view.getHeight() <= t10.getHeight();
        }

        private static boolean a0(int i10, int i11) {
            return (i10 & i11) == i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b0(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (((e) appBarLayout.getChildAt(i10).getLayoutParams()).f27048a != 0) {
                    return true;
                }
            }
            return false;
        }

        private View c0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if ((childAt instanceof H) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        private static View d0(AppBarLayout appBarLayout, int i10) {
            int iAbs = Math.abs(i10);
            int childCount = appBarLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = appBarLayout.getChildAt(i11);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        private int e0(T t10, int i10) {
            int childCount = t10.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = t10.getChildAt(i11);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                e eVar = (e) childAt.getLayoutParams();
                if (a0(eVar.c(), 32)) {
                    top -= ((LinearLayout.LayoutParams) eVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) eVar).bottomMargin;
                }
                int i12 = -i10;
                if (top <= i12 && bottom >= i12) {
                    return i11;
                }
            }
            return -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public View f0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (((CoordinatorLayout.f) childAt.getLayoutParams()).f() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        private int i0(T t10, int i10) {
            int iAbs = Math.abs(i10);
            int childCount = t10.getChildCount();
            int topInset = 0;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = t10.getChildAt(i11);
                e eVar = (e) childAt.getLayoutParams();
                Interpolator interpolatorD = eVar.d();
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    if (interpolatorD == null) {
                        break;
                    }
                    int iC = eVar.c();
                    if ((iC & 1) != 0) {
                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                        if ((iC & 2) != 0) {
                            topInset -= C1382f0.A(childAt);
                        }
                    }
                    if (C1382f0.w(childAt)) {
                        topInset -= t10.getTopInset();
                    }
                    if (topInset <= 0) {
                        break;
                    }
                    float f10 = topInset;
                    return Integer.signum(i10) * (childAt.getTop() + Math.round(f10 * interpolatorD.getInterpolation((iAbs - childAt.getTop()) / f10)));
                }
            }
            return i10;
        }

        private boolean v0(CoordinatorLayout coordinatorLayout, T t10) {
            List<View> listT = coordinatorLayout.t(t10);
            int size = listT.size();
            for (int i10 = 0; i10 < size; i10++) {
                CoordinatorLayout.c cVarF = ((CoordinatorLayout.f) listT.get(i10).getLayoutParams()).f();
                if (cVarF instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) cVarF).K() != 0;
                }
            }
            return false;
        }

        private void w0(CoordinatorLayout coordinatorLayout, T t10) {
            int topInset = t10.getTopInset() + t10.getPaddingTop();
            int iM = M() - topInset;
            int iE0 = e0(t10, iM);
            if (iE0 >= 0) {
                View childAt = t10.getChildAt(iE0);
                e eVar = (e) childAt.getLayoutParams();
                int iC = eVar.c();
                if ((iC & 17) == 17) {
                    int topInset2 = -childAt.getTop();
                    int iA = -childAt.getBottom();
                    if (iE0 == 0 && C1382f0.w(t10) && C1382f0.w(childAt)) {
                        topInset2 -= t10.getTopInset();
                    }
                    if (a0(iC, 2)) {
                        iA += C1382f0.A(childAt);
                    } else if (a0(iC, 5)) {
                        int iA2 = C1382f0.A(childAt) + iA;
                        if (iM < iA2) {
                            topInset2 = iA2;
                        } else {
                            iA = iA2;
                        }
                    }
                    if (a0(iC, 32)) {
                        topInset2 += ((LinearLayout.LayoutParams) eVar).topMargin;
                        iA -= ((LinearLayout.LayoutParams) eVar).bottomMargin;
                    }
                    V(coordinatorLayout, t10, p295t0.a.b(X(iM, iA, topInset2) + topInset, -t10.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        private void x0(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11, boolean z10) {
            View viewD0 = d0(t10, i10);
            boolean zB = false;
            if (viewD0 != null) {
                int iC = ((e) viewD0.getLayoutParams()).c();
                if ((iC & 1) != 0) {
                    int iA = C1382f0.A(viewD0);
                    if (i11 <= 0 || (iC & 12) == 0 ? !((iC & 2) == 0 || (-i10) < (viewD0.getBottom() - iA) - t10.getTopInset()) : (-i10) >= (viewD0.getBottom() - iA) - t10.getTopInset()) {
                        zB = true;
                    }
                }
            }
            if (t10.o()) {
                zB = t10.B(c0(coordinatorLayout));
            }
            boolean zY = t10.y(zB);
            if (z10 || (zY && v0(coordinatorLayout, t10))) {
                if (t10.getBackground() != null) {
                    t10.getBackground().jumpToCurrentState();
                }
                if (t10.getForeground() != null) {
                    t10.getForeground().jumpToCurrentState();
                }
                if (t10.getStateListAnimator() != null) {
                    t10.getStateListAnimator().jumpToCurrentState();
                }
            }
        }

        @Override // com.google.android.material.appbar.c
        int M() {
            return E() + this.f27029k;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.c
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public boolean H(T t10) {
            WeakReference<View> weakReference = this.f27033o;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.c
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        public int K(T t10) {
            return (-t10.getDownNestedScrollRange()) + t10.getTopInset();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.c
        /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
        public int L(T t10) {
            return t10.getTotalScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.c
        /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
        public void N(CoordinatorLayout coordinatorLayout, T t10) {
            w0(coordinatorLayout, t10);
            if (t10.o()) {
                t10.y(t10.B(c0(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.e, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
        public boolean l(CoordinatorLayout coordinatorLayout, T t10, int i10) {
            boolean zL = super.l(coordinatorLayout, t10, i10);
            int pendingAction = t10.getPendingAction();
            c cVar = this.f27032n;
            if (cVar == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z10 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i11 = -t10.getUpNestedPreScrollRange();
                        if (z10) {
                            V(coordinatorLayout, t10, i11, 0.0f);
                        } else {
                            P(coordinatorLayout, t10, i11);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z10) {
                            V(coordinatorLayout, t10, 0, 0.0f);
                        } else {
                            P(coordinatorLayout, t10, 0);
                        }
                    }
                }
            } else if (cVar.f27040v) {
                P(coordinatorLayout, t10, -t10.getTotalScrollRange());
            } else if (cVar.f27041w) {
                P(coordinatorLayout, t10, 0);
            } else {
                View childAt = t10.getChildAt(cVar.f27042x);
                P(coordinatorLayout, t10, (-childAt.getBottom()) + (this.f27032n.f27044z ? C1382f0.A(childAt) + t10.getTopInset() : Math.round(childAt.getHeight() * this.f27032n.f27043y)));
            }
            t10.u();
            this.f27032n = null;
            G(p295t0.a.b(E(), -t10.getTotalScrollRange(), 0));
            x0(coordinatorLayout, t10, E(), 0, true);
            t10.s(E());
            U(coordinatorLayout, t10);
            return zL;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public boolean m(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11, int i12, int i13) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) t10.getLayoutParams())).height != -2) {
                return super.m(coordinatorLayout, t10, i10, i11, i12, i13);
            }
            coordinatorLayout.L(t10, i10, i11, View.MeasureSpec.makeMeasureSpec(0, 0), i13);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public void q(CoordinatorLayout coordinatorLayout, T t10, View view, int i10, int i11, int[] iArr, int i12) {
            int i13;
            int downNestedPreScrollRange;
            if (i11 != 0) {
                if (i11 < 0) {
                    i13 = -t10.getTotalScrollRange();
                    downNestedPreScrollRange = t10.getDownNestedPreScrollRange() + i13;
                } else {
                    i13 = -t10.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i14 = i13;
                int i15 = downNestedPreScrollRange;
                if (i14 != i15) {
                    iArr[1] = O(coordinatorLayout, t10, i11, i14, i15);
                }
            }
            if (t10.o()) {
                t10.y(t10.B(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public void t(CoordinatorLayout coordinatorLayout, T t10, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            if (i13 < 0) {
                iArr[1] = O(coordinatorLayout, t10, i13, -t10.getDownNestedScrollRange(), 0);
            }
            if (i13 == 0) {
                U(coordinatorLayout, t10);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public void x(CoordinatorLayout coordinatorLayout, T t10, Parcelable parcelable) {
            if (parcelable instanceof c) {
                s0((c) parcelable, true);
                super.x(coordinatorLayout, t10, this.f27032n.a());
            } else {
                super.x(coordinatorLayout, t10, parcelable);
                this.f27032n = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public Parcelable y(CoordinatorLayout coordinatorLayout, T t10) {
            Parcelable parcelableY = super.y(coordinatorLayout, t10);
            c cVarT0 = t0(parcelableY, t10);
            return cVarT0 == null ? parcelableY : cVarT0;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public boolean A(CoordinatorLayout coordinatorLayout, T t10, View view, View view2, int i10, int i11) {
            ValueAnimator valueAnimator;
            boolean z10 = (i10 & 2) != 0 && (t10.o() || Z(coordinatorLayout, t10, view));
            if (z10 && (valueAnimator = this.f27031m) != null) {
                valueAnimator.cancel();
            }
            this.f27033o = null;
            this.f27030l = i11;
            return z10;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
        public void C(CoordinatorLayout coordinatorLayout, T t10, View view, int i10) {
            if (this.f27030l == 0 || i10 == 1) {
                w0(coordinatorLayout, t10);
                if (t10.o()) {
                    t10.y(t10.B(view));
                }
            }
            this.f27033o = new WeakReference<>(view);
        }

        void s0(c cVar, boolean z10) {
            if (this.f27032n == null || z10) {
                this.f27032n = cVar;
            }
        }

        c t0(Parcelable parcelable, T t10) {
            int iE = E();
            int childCount = t10.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = t10.getChildAt(i10);
                int bottom = childAt.getBottom() + iE;
                if (childAt.getTop() + iE <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = I0.a.f3580u;
                    }
                    c cVar = new c(parcelable);
                    boolean z10 = iE == 0;
                    cVar.f27041w = z10;
                    cVar.f27040v = !z10 && (-iE) >= t10.getTotalScrollRange();
                    cVar.f27042x = i10;
                    cVar.f27044z = bottom == C1382f0.A(childAt) + t10.getTopInset();
                    cVar.f27043y = bottom / childAt.getHeight();
                    return cVar;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.c
        /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
        public int Q(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11, int i12) {
            int iM = M();
            int i13 = 0;
            if (i11 == 0 || iM < i11 || iM > i12) {
                this.f27029k = 0;
            } else {
                int iB = p295t0.a.b(i10, i11, i12);
                if (iM != iB) {
                    int iI0 = t10.i() ? i0(t10, iB) : iB;
                    boolean zG = G(iI0);
                    int i14 = iM - iB;
                    this.f27029k = iB - iI0;
                    if (zG) {
                        while (i13 < t10.getChildCount()) {
                            e eVar = (e) t10.getChildAt(i13).getLayoutParams();
                            c cVarB = eVar.b();
                            if (cVarB != null && (eVar.c() & 1) != 0) {
                                cVarB.a(t10, t10.getChildAt(i13), E());
                            }
                            i13++;
                        }
                    }
                    if (!zG && t10.i()) {
                        coordinatorLayout.g(t10);
                    }
                    t10.s(E());
                    x0(coordinatorLayout, t10, iB, iB < iM ? -1 : 1, false);
                    i13 = i14;
                }
            }
            U(coordinatorLayout, t10);
            return i13;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        protected static class c extends I0.a {
            public static final Parcelable.Creator<c> CREATOR = new a();

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            boolean f27040v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            boolean f27041w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            int f27042x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            float f27043y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            boolean f27044z;

            class a implements Parcelable.ClassLoaderCreator<c> {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public c createFromParcel(Parcel parcel) {
                    return new c(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new c(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public c[] newArray(int i10) {
                    return new c[i10];
                }
            }

            public c(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f27040v = parcel.readByte() != 0;
                this.f27041w = parcel.readByte() != 0;
                this.f27042x = parcel.readInt();
                this.f27043y = parcel.readFloat();
                this.f27044z = parcel.readByte() != 0;
            }

            @Override // I0.a, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                super.writeToParcel(parcel, i10);
                parcel.writeByte(this.f27040v ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f27041w ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f27042x);
                parcel.writeFloat(this.f27043y);
                parcel.writeByte(this.f27044z ? (byte) 1 : (byte) 0);
            }

            public c(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        @Override // com.google.android.material.appbar.c, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.D(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.e
        public /* bridge */ /* synthetic */ int E() {
            return super.E();
        }

        @Override // com.google.android.material.appbar.e
        public /* bridge */ /* synthetic */ boolean G(int i10) {
            return super.G(i10);
        }

        @Override // com.google.android.material.appbar.c, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.k(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: k0 */
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10) {
            return super.l(coordinatorLayout, appBarLayout, i10);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: l0 */
        public /* bridge */ /* synthetic */ boolean m(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11, int i12, int i13) {
            return super.m(coordinatorLayout, appBarLayout, i10, i11, i12, i13);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: m0 */
        public /* bridge */ /* synthetic */ void q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int[] iArr, int i12) {
            super.q(coordinatorLayout, appBarLayout, view, i10, i11, iArr, i12);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: n0 */
        public /* bridge */ /* synthetic */ void t(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            super.t(coordinatorLayout, appBarLayout, view, i10, i11, i12, i13, i14, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: o0 */
        public /* bridge */ /* synthetic */ void x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.x(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: p0 */
        public /* bridge */ /* synthetic */ Parcelable y(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.y(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: q0 */
        public /* bridge */ /* synthetic */ boolean A(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i10, int i11) {
            return super.A(coordinatorLayout, appBarLayout, view, view2, i10, i11);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: r0 */
        public /* bridge */ /* synthetic */ void C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10) {
            super.C(coordinatorLayout, appBarLayout, view, i10);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends com.google.android.material.appbar.d {
        public ScrollingViewBehavior() {
        }

        private static int R(AppBarLayout appBarLayout) {
            CoordinatorLayout.c cVarF = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).f();
            if (cVarF instanceof BaseBehavior) {
                return ((BaseBehavior) cVarF).M();
            }
            return 0;
        }

        private void S(View view, View view2) {
            CoordinatorLayout.c cVarF = ((CoordinatorLayout.f) view2.getLayoutParams()).f();
            if (cVarF instanceof BaseBehavior) {
                C1382f0.Y(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) cVarF).f27029k) + M()) - I(view2));
            }
        }

        private void T(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.o()) {
                    appBarLayout.y(appBarLayout.B(view));
                }
            }
        }

        @Override // com.google.android.material.appbar.d
        float J(View view) {
            int i10;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int iR = R(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iR > downNestedPreScrollRange) && (i10 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iR / i10) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.d
        int L(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.L(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.d
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public AppBarLayout H(List<View> list) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = list.get(i10);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            S(view, view2);
            T(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                C1382f0.n0(coordinatorLayout, null);
            }
        }

        @Override // com.google.android.material.appbar.e, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
            return super.l(coordinatorLayout, view, i10);
        }

        @Override // com.google.android.material.appbar.d, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
            return super.m(coordinatorLayout, view, i10, i11, i12, i13);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z10) {
            AppBarLayout appBarLayoutH = H(coordinatorLayout.s(view));
            if (appBarLayoutH != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                Rect rect3 = this.f27075d;
                rect3.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect3.contains(rect2)) {
                    appBarLayoutH.v(false, !z10);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f43140p5);
            O(typedArrayObtainStyledAttributes.getDimensionPixelSize(l.f43149q5, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    class a implements M {
        a() {
        }

        @Override // androidx.core.view.M
        public H0 a(View view, H0 h10) {
            return AppBarLayout.this.t(h10);
        }
    }

    public interface b<T extends AppBarLayout> {
        void a(T t10, int i10);
    }

    public static abstract class c {
        public abstract void a(AppBarLayout appBarLayout, View view, float f10);
    }

    public static class d extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f27046a = new Rect();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f27047b = new Rect();

        private static void b(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.c
        public void a(AppBarLayout appBarLayout, View view, float f10) {
            b(this.f27046a, appBarLayout, view);
            float fAbs = this.f27046a.top - Math.abs(f10);
            if (fAbs > 0.0f) {
                C1382f0.u0(view, null);
                view.setTranslationY(0.0f);
                view.setVisibility(0);
                return;
            }
            float fA = 1.0f - p295t0.a.a(Math.abs(fAbs / this.f27046a.height()), 0.0f, 1.0f);
            float fHeight = (-fAbs) - ((this.f27046a.height() * 0.3f) * (1.0f - (fA * fA)));
            view.setTranslationY(fHeight);
            view.getDrawingRect(this.f27047b);
            this.f27047b.offset(0, (int) (-fHeight));
            if (fHeight >= this.f27047b.height()) {
                view.setVisibility(4);
            } else {
                view.setVisibility(0);
            }
            C1382f0.u0(view, this.f27047b);
        }
    }

    public interface f {
        void a(float f10, int i10);
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }

    private boolean A() {
        return this.f27018O != null && getTopInset() > 0;
    }

    private boolean C() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        return (childAt.getVisibility() == 8 || C1382f0.w(childAt)) ? false : true;
    }

    private void D(float f10, float f11) {
        ValueAnimator valueAnimator = this.f27012I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, f11);
        this.f27012I = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f27015L);
        this.f27012I.setInterpolator(this.f27016M);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f27013J;
        if (animatorUpdateListener != null) {
            this.f27012I.addUpdateListener(animatorUpdateListener);
        }
        this.f27012I.start();
    }

    private void E() {
        setWillNotDraw(!A());
    }

    private void c() {
        WeakReference<View> weakReference = this.f27010G;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f27010G = null;
    }

    private Integer d() {
        Drawable drawable = this.f27018O;
        if (drawable instanceof J8.g) {
            return Integer.valueOf(((J8.g) drawable).y());
        }
        ColorStateList colorStateListF = com.google.android.material.drawable.d.f(drawable);
        if (colorStateListF != null) {
            return Integer.valueOf(colorStateListF.getDefaultColor());
        }
        return null;
    }

    private View e(View view) {
        int i10;
        if (this.f27010G == null && (i10 = this.f27009F) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i10) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f27009F);
            }
            if (viewFindViewById != null) {
                this.f27010G = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.f27010G;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private boolean j() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((e) getChildAt(i10).getLayoutParams()).e()) {
                return true;
            }
        }
        return false;
    }

    private void l(final J8.g gVar, final ColorStateList colorStateList, final ColorStateList colorStateList2) {
        final Integer numF = p393z8.a.f(getContext(), p243p8.b.f42525s);
        this.f27013J = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f27058a.q(colorStateList, colorStateList2, gVar, numF, valueAnimator);
            }
        };
        C1382f0.r0(this, gVar);
    }

    private void m(Context context, final J8.g gVar) {
        gVar.O(context);
        this.f27013J = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f27063a.r(gVar, valueAnimator);
            }
        };
        C1382f0.r0(this, gVar);
    }

    private void n() {
        Behavior behavior = this.f27021R;
        BaseBehavior.c cVarT0 = (behavior == null || this.f27023u == -1 || this.f27027y != 0) ? null : behavior.t0(I0.a.f3580u, this);
        this.f27023u = -1;
        this.f27024v = -1;
        this.f27025w = -1;
        if (cVarT0 != null) {
            this.f27021R.s0(cVarT0, false);
        }
    }

    private boolean p() {
        return getBackground() instanceof J8.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(ColorStateList colorStateList, ColorStateList colorStateList2, J8.g gVar, Integer num, ValueAnimator valueAnimator) {
        Integer num2;
        int iJ = p393z8.a.j(colorStateList.getDefaultColor(), colorStateList2.getDefaultColor(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
        gVar.Z(ColorStateList.valueOf(iJ));
        if (this.f27018O != null && (num2 = this.f27019P) != null && num2.equals(num)) {
            androidx.core.graphics.drawable.a.n(this.f27018O, iJ);
        }
        if (this.f27014K.isEmpty()) {
            return;
        }
        for (f fVar : this.f27014K) {
            if (gVar.v() != null) {
                fVar.a(0.0f, iJ);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(J8.g gVar, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        gVar.Y(fFloatValue);
        Drawable drawable = this.f27018O;
        if (drawable instanceof J8.g) {
            ((J8.g) drawable).Y(fFloatValue);
        }
        Iterator<f> it = this.f27014K.iterator();
        while (it.hasNext()) {
            it.next().a(fFloatValue, gVar.y());
        }
    }

    private void w(boolean z10, boolean z11, boolean z12) {
        this.f27027y = (z10 ? 1 : 2) | (z11 ? 4 : 0) | (z12 ? 8 : 0);
        requestLayout();
    }

    private boolean x(boolean z10) {
        if (this.f27006C == z10) {
            return false;
        }
        this.f27006C = z10;
        refreshDrawableState();
        return true;
    }

    boolean B(View view) {
        View viewE = e(view);
        if (viewE != null) {
            view = viewE;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (A()) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.f27022q);
            this.f27018O.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f27018O;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.f27021R = behavior;
        return behavior;
    }

    int getDownNestedPreScrollRange() {
        int iMin;
        int iA;
        int i10 = this.f27024v;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = eVar.f27048a;
                if ((i12 & 5) != 5) {
                    if (i11 > 0) {
                        break;
                    }
                } else {
                    int i13 = ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                    if ((i12 & 8) != 0) {
                        iA = C1382f0.A(childAt);
                    } else {
                        if ((i12 & 2) != 0) {
                            iA = measuredHeight - C1382f0.A(childAt);
                        } else {
                            iMin = i13 + measuredHeight;
                        }
                        if (childCount == 0 && C1382f0.w(childAt)) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                        i11 += iMin;
                    }
                    iMin = i13 + iA;
                    if (childCount == 0) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                    i11 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i11);
        this.f27024v = iMax;
        return iMax;
    }

    int getDownNestedScrollRange() {
        int i10 = this.f27025w;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int iA = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                int i12 = eVar.f27048a;
                if ((i12 & 1) == 0) {
                    break;
                }
                iA += measuredHeight;
                if ((i12 & 2) != 0) {
                    iA -= C1382f0.A(childAt);
                    break;
                }
            }
        }
        int iMax = Math.max(0, iA);
        this.f27025w = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f27009F;
    }

    public J8.g getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof J8.g) {
            return (J8.g) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int iA = C1382f0.A(this);
        if (iA == 0) {
            int childCount = getChildCount();
            iA = childCount >= 1 ? C1382f0.A(getChildAt(childCount - 1)) : 0;
            if (iA == 0) {
                return getHeight() / 3;
            }
        }
        return (iA * 2) + topInset;
    }

    int getPendingAction() {
        return this.f27027y;
    }

    public Drawable getStatusBarForeground() {
        return this.f27018O;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    final int getTopInset() {
        H0 h10 = this.f27028z;
        if (h10 != null) {
            return h10.m();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i10 = this.f27023u;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int iA = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = eVar.f27048a;
                if ((i12 & 1) == 0) {
                    break;
                }
                iA += measuredHeight + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                if (i11 == 0 && C1382f0.w(childAt)) {
                    iA -= getTopInset();
                }
                if ((i12 & 2) != 0) {
                    iA -= C1382f0.A(childAt);
                    break;
                }
            }
        }
        int iMax = Math.max(0, iA);
        this.f27023u = iMax;
        return iMax;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new e((LinearLayout.LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    boolean i() {
        return this.f27026x;
    }

    boolean k() {
        return getTotalScrollRange() != 0;
    }

    public boolean o() {
        return this.f27008E;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        if (this.f27017N == null) {
            this.f27017N = new int[4];
        }
        int[] iArr = this.f27017N;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + iArr.length);
        boolean z10 = this.f27006C;
        int i11 = p243p8.b.f42504c0;
        if (!z10) {
            i11 = -i11;
        }
        iArr[0] = i11;
        iArr[1] = (z10 && this.f27007D) ? p243p8.b.f42506d0 : -p243p8.b.f42506d0;
        int i12 = p243p8.b.f42497Y;
        if (!z10) {
            i12 = -i12;
        }
        iArr[2] = i12;
        iArr[3] = (z10 && this.f27007D) ? p243p8.b.f42496X : -p243p8.b.f42496X;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        boolean z11 = true;
        if (C1382f0.w(this) && C()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                C1382f0.Y(getChildAt(childCount), topInset);
            }
        }
        n();
        this.f27026x = false;
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            if (((e) getChildAt(i14).getLayoutParams()).d() != null) {
                this.f27026x = true;
                break;
            }
        }
        Drawable drawable = this.f27018O;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f27005B) {
            return;
        }
        if (!this.f27008E && !j()) {
            z11 = false;
        }
        x(z11);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != 1073741824 && C1382f0.w(this) && C()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = p295t0.a.b(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i11));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        n();
    }

    void s(int i10) {
        this.f27022q = i10;
        if (!willNotDraw()) {
            C1382f0.e0(this);
        }
        List<b> list = this.f27004A;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = this.f27004A.get(i11);
                if (bVar != null) {
                    bVar.a(this, i10);
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        h.d(this, f10);
    }

    public void setExpanded(boolean z10) {
        v(z10, C1382f0.R(this));
    }

    public void setLiftOnScroll(boolean z10) {
        this.f27008E = z10;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f27009F = -1;
        if (view == null) {
            c();
        } else {
            this.f27010G = new WeakReference<>(view);
        }
    }

    public void setLiftOnScrollTargetViewId(int i10) {
        this.f27009F = i10;
        c();
    }

    public void setLiftableOverrideEnabled(boolean z10) {
        this.f27005B = z10;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (i10 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i10);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f27018O;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.f27018O = drawable != null ? drawable.mutate() : null;
            this.f27019P = d();
            Drawable drawable3 = this.f27018O;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f27018O.setState(getDrawableState());
                }
                androidx.core.graphics.drawable.a.m(this.f27018O, C1382f0.z(this));
                this.f27018O.setVisible(getVisibility() == 0, false);
                this.f27018O.setCallback(this);
            }
            E();
            C1382f0.e0(this);
        }
    }

    public void setStatusBarForegroundColor(int i10) {
        setStatusBarForeground(new ColorDrawable(i10));
    }

    public void setStatusBarForegroundResource(int i10) {
        setStatusBarForeground(p083f.a.b(getContext(), i10));
    }

    @Deprecated
    public void setTargetElevation(float f10) {
        g.b(this, f10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f27018O;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
    }

    H0 t(H0 h10) {
        H0 h11 = C1382f0.w(this) ? h10 : null;
        if (!p340w0.b.a(this.f27028z, h11)) {
            this.f27028z = h11;
            E();
            requestLayout();
        }
        return h10;
    }

    void u() {
        this.f27027y = 0;
    }

    public void v(boolean z10, boolean z11) {
        w(z10, z11, true);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f27018O;
    }

    boolean y(boolean z10) {
        return z(z10, !this.f27005B);
    }

    boolean z(boolean z10, boolean z11) {
        if (!z11 || this.f27007D == z10) {
            return false;
        }
        this.f27007D = z10;
        refreshDrawableState();
        if (!p()) {
            return true;
        }
        if (this.f27011H) {
            D(z10 ? 0.0f : 1.0f, z10 ? 1.0f : 0.0f);
            return true;
        }
        if (!this.f27008E) {
            return true;
        }
        D(z10 ? 0.0f : this.f27020Q, z10 ? this.f27020Q : 0.0f);
        return true;
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p243p8.b.f42499a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppBarLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f27003S;
        super(N8.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f27023u = -1;
        this.f27024v = -1;
        this.f27025w = -1;
        this.f27027y = 0;
        this.f27014K = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            g.a(this);
        }
        g.c(this, attributeSet, i10, i11);
        TypedArray typedArrayI = r.i(context2, attributeSet, l.f43089k, i10, i11, new int[0]);
        C1382f0.r0(this, typedArrayI.getDrawable(l.f43098l));
        ColorStateList colorStateListA = G8.c.a(context2, typedArrayI, l.f43152r);
        this.f27011H = colorStateListA != null;
        ColorStateList colorStateListF = com.google.android.material.drawable.d.f(getBackground());
        if (colorStateListF != null) {
            J8.g gVar = new J8.g();
            gVar.Z(colorStateListF);
            if (colorStateListA != null) {
                l(gVar, colorStateListF, colorStateListA);
            } else {
                m(context2, gVar);
            }
        }
        this.f27015L = E8.e.f(context2, p243p8.b.f42481I, getResources().getInteger(p243p8.g.f42680a));
        this.f27016M = E8.e.g(context2, p243p8.b.f42492T, p258q8.a.f45174a);
        if (typedArrayI.hasValue(l.f43134p)) {
            w(typedArrayI.getBoolean(l.f43134p, false), false, false);
        }
        if (typedArrayI.hasValue(l.f43125o)) {
            g.b(this, typedArrayI.getDimensionPixelSize(l.f43125o, 0));
        }
        if (typedArrayI.hasValue(l.f43116n)) {
            setKeyboardNavigationCluster(typedArrayI.getBoolean(l.f43116n, false));
        }
        if (typedArrayI.hasValue(l.f43107m)) {
            setTouchscreenBlocksFocus(typedArrayI.getBoolean(l.f43107m, false));
        }
        this.f27020Q = getResources().getDimension(p243p8.d.f42566a);
        this.f27008E = typedArrayI.getBoolean(l.f43143q, false);
        this.f27009F = typedArrayI.getResourceId(l.f43161s, -1);
        setStatusBarForeground(typedArrayI.getDrawable(l.f43170t));
        typedArrayI.recycle();
        C1382f0.B0(this, new a());
    }

    public static class e extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f27049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Interpolator f27050c;

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f27048a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f43188v);
            this.f27048a = typedArrayObtainStyledAttributes.getInt(l.f43206x, 0);
            f(typedArrayObtainStyledAttributes.getInt(l.f43197w, 0));
            if (typedArrayObtainStyledAttributes.hasValue(l.f43215y)) {
                this.f27050c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(l.f43215y, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        private c a(int i10) {
            if (i10 != 1) {
                return null;
            }
            return new d();
        }

        public c b() {
            return this.f27049b;
        }

        public int c() {
            return this.f27048a;
        }

        public Interpolator d() {
            return this.f27050c;
        }

        boolean e() {
            int i10 = this.f27048a;
            return (i10 & 1) == 1 && (i10 & 10) != 0;
        }

        public void f(int i10) {
            this.f27049b = a(i10);
        }

        public void g(int i10) {
            this.f27048a = i10;
        }

        public e(int i10, int i11) {
            super(i10, i11);
            this.f27048a = 1;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f27048a = 1;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f27048a = 1;
        }

        public e(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f27048a = 1;
        }
    }
}
