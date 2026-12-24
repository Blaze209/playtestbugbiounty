package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C1382f0;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.u;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p243p8.k;

/* JADX INFO: loaded from: classes2.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private static final int f27121M0 = k.f42751r;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private static final int f27122N0 = p243p8.b.f42479G;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private static final int f27123O0 = p243p8.b.f42488P;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private final boolean f27124A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private boolean f27125B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private int f27126C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private ArrayList<g> f27127D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private int f27128E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private boolean f27129F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private boolean f27130G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private Behavior f27131H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private int f27132I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private int f27133J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private int f27134K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    AnimatorListenerAdapter f27135L0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private Integer f27136q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final J8.g f27137r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private Animator f27138s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private Animator f27139t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f27140u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f27141v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f27142w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final int f27143x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f27144y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f27145z0;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.u0();
            BottomAppBar.this.f27138s0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.v0();
        }
    }

    class b extends FloatingActionButton.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f27152a;

        class a extends FloatingActionButton.b {
            a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
            public void b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.u0();
            }
        }

        b(int i10) {
            this.f27152a = i10;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
        public void a(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.z0(this.f27152a));
            floatingActionButton.s(new a());
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.u0();
            BottomAppBar.this.f27129F0 = false;
            BottomAppBar.this.f27139t0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.v0();
        }
    }

    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f27156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ActionMenuView f27157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f27158c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f27159d;

        d(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.f27157b = actionMenuView;
            this.f27158c = i10;
            this.f27159d = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f27156a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f27156a) {
                return;
            }
            boolean z10 = BottomAppBar.this.f27128E0 != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.F0(bottomAppBar.f27128E0);
            BottomAppBar.this.L0(this.f27157b, this.f27158c, this.f27159d, z10);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ActionMenuView f27161q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f27162u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ boolean f27163v;

        e(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.f27161q = actionMenuView;
            this.f27162u = i10;
            this.f27163v = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuView actionMenuView = this.f27161q;
            actionMenuView.setTranslationX(BottomAppBar.this.y0(actionMenuView, this.f27162u, this.f27163v));
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.f27135L0.onAnimationStart(animator);
            FloatingActionButton floatingActionButtonW0 = BottomAppBar.this.w0();
            if (floatingActionButtonW0 != null) {
                floatingActionButtonW0.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    interface g {
        void a(BottomAppBar bottomAppBar);

        void b(BottomAppBar bottomAppBar);
    }

    static class h extends I0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f27166v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f27167w;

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

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // I0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f27166v);
            parcel.writeInt(this.f27167w ? 1 : 0);
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f27166v = parcel.readInt();
            this.f27167w = parcel.readInt() != 0;
        }
    }

    private boolean A0() {
        FloatingActionButton floatingActionButtonW0 = w0();
        return floatingActionButtonW0 != null && floatingActionButtonW0.p();
    }

    private void C0(int i10, boolean z10) {
        if (!C1382f0.R(this)) {
            this.f27129F0 = false;
            F0(this.f27128E0);
            return;
        }
        Animator animator = this.f27139t0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!A0()) {
            i10 = 0;
            z10 = false;
        }
        t0(i10, z10, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f27139t0 = animatorSet;
        animatorSet.addListener(new c());
        this.f27139t0.start();
    }

    private void D0(int i10) {
        if (this.f27140u0 == i10 || !C1382f0.R(this)) {
            return;
        }
        Animator animator = this.f27138s0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f27141v0 == 1) {
            s0(i10, arrayList);
        } else {
            r0(i10, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(E8.e.g(getContext(), f27123O0, p258q8.a.f45174a));
        this.f27138s0 = animatorSet;
        animatorSet.addListener(new a());
        this.f27138s0.start();
    }

    private Drawable E0(Drawable drawable) {
        if (drawable == null || this.f27136q0 == null) {
            return drawable;
        }
        Drawable drawableR = androidx.core.graphics.drawable.a.r(drawable.mutate());
        androidx.core.graphics.drawable.a.n(drawableR, this.f27136q0.intValue());
        return drawableR;
    }

    private void G0() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f27139t0 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (A0()) {
            K0(actionMenuView, this.f27140u0, this.f27130G0);
        } else {
            K0(actionMenuView, 0, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0() {
        getTopEdgeTreatment().o(getFabTranslationX());
        this.f27137r0.a0((this.f27130G0 && A0() && this.f27142w0 == 1) ? 1.0f : 0.0f);
        View viewX0 = x0();
        if (viewX0 != null) {
            viewX0.setTranslationY(getFabTranslationY());
            viewX0.setTranslationX(getFabTranslationX());
        }
    }

    private void K0(ActionMenuView actionMenuView, int i10, boolean z10) {
        L0(actionMenuView, i10, z10, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0(ActionMenuView actionMenuView, int i10, boolean z10, boolean z11) {
        e eVar = new e(actionMenuView, i10, z10);
        if (z11) {
            actionMenuView.post(eVar);
        } else {
            eVar.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void M0(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
        fVar.f15888d = 17;
        int i10 = bottomAppBar.f27142w0;
        if (i10 == 1) {
            fVar.f15888d = 17 | 48;
        }
        if (i10 == 0) {
            fVar.f15888d |= 80;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f27132I0;
    }

    private int getFabAlignmentAnimationDuration() {
        return E8.e.f(getContext(), f27122N0, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return z0(this.f27140u0);
    }

    private float getFabTranslationY() {
        if (this.f27142w0 == 1) {
            return -getTopEdgeTreatment().e();
        }
        View viewX0 = x0();
        return viewX0 != null ? (-((getMeasuredHeight() + getBottomInset()) - viewX0.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f27134K0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f27133J0;
    }

    private com.google.android.material.bottomappbar.b getTopEdgeTreatment() {
        return (com.google.android.material.bottomappbar.b) this.f27137r0.C().p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0(FloatingActionButton floatingActionButton) {
        floatingActionButton.e(this.f27135L0);
        floatingActionButton.f(new f());
        floatingActionButton.g(null);
    }

    private void q0() {
        Animator animator = this.f27139t0;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f27138s0;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    private void s0(int i10, List<Animator> list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(w0(), "translationX", z0(i10));
        objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
        list.add(objectAnimatorOfFloat);
    }

    private void t0(int i10, boolean z10, List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
        Animator animatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        animatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
        if (Math.abs(actionMenuView.getTranslationX() - y0(actionMenuView, i10, z10)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(animatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            objectAnimatorOfFloat.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
            objectAnimatorOfFloat.addListener(new d(actionMenuView, i10, z10));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, animatorOfFloat);
            list.add(animatorSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0() {
        ArrayList<g> arrayList;
        int i10 = this.f27126C0 - 1;
        this.f27126C0 = i10;
        if (i10 != 0 || (arrayList = this.f27127D0) == null) {
            return;
        }
        Iterator<g> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0() {
        ArrayList<g> arrayList;
        int i10 = this.f27126C0;
        this.f27126C0 = i10 + 1;
        if (i10 != 0 || (arrayList = this.f27127D0) == null) {
            return;
        }
        Iterator<g> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FloatingActionButton w0() {
        View viewX0 = x0();
        if (viewX0 instanceof FloatingActionButton) {
            return (FloatingActionButton) viewX0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View x0() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).t(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float z0(int i10) {
        boolean zG = u.g(this);
        if (i10 != 1) {
            return 0.0f;
        }
        View viewX0 = x0();
        return ((getMeasuredWidth() / 2) - ((zG ? this.f27134K0 : this.f27133J0) + ((this.f27144y0 == -1 || viewX0 == null) ? this.f27143x0 : (viewX0.getMeasuredWidth() / 2) + this.f27144y0))) * (zG ? -1 : 1);
    }

    public void F0(int i10) {
        if (i10 != 0) {
            this.f27128E0 = 0;
            getMenu().clear();
            z(i10);
        }
    }

    public void I0(int i10, int i11) {
        this.f27128E0 = i11;
        this.f27129F0 = true;
        C0(i10, this.f27130G0);
        D0(i10);
        this.f27140u0 = i10;
    }

    boolean J0(int i10) {
        float f10 = i10;
        if (f10 == getTopEdgeTreatment().i()) {
            return false;
        }
        getTopEdgeTreatment().n(f10);
        this.f27137r0.invalidateSelf();
        return true;
    }

    public ColorStateList getBackgroundTint() {
        return this.f27137r0.G();
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().e();
    }

    public int getFabAlignmentMode() {
        return this.f27140u0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f27144y0;
    }

    public int getFabAnchorMode() {
        return this.f27142w0;
    }

    public int getFabAnimationMode() {
        return this.f27141v0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().g();
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().h();
    }

    public boolean getHideOnScroll() {
        return this.f27125B0;
    }

    public int getMenuAlignmentMode() {
        return this.f27145z0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        J8.h.f(this, this.f27137r0);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            q0();
            H0();
            final View viewX0 = x0();
            if (viewX0 != null && C1382f0.R(viewX0)) {
                viewX0.post(new Runnable() { // from class: com.google.android.material.bottomappbar.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewX0.requestLayout();
                    }
                });
            }
        }
        G0();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.a());
        this.f27140u0 = hVar.f27166v;
        this.f27130G0 = hVar.f27167w;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        hVar.f27166v = this.f27140u0;
        hVar.f27167w = this.f27130G0;
        return hVar;
    }

    protected void r0(int i10, List<Animator> list) {
        FloatingActionButton floatingActionButtonW0 = w0();
        if (floatingActionButtonW0 == null || floatingActionButtonW0.o()) {
            return;
        }
        v0();
        floatingActionButtonW0.m(new b(i10));
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        androidx.core.graphics.drawable.a.o(this.f27137r0, colorStateList);
    }

    public void setCradleVerticalOffset(float f10) {
        if (f10 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().j(f10);
            this.f27137r0.invalidateSelf();
            H0();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        this.f27137r0.Y(f10);
        getBehavior().I(this, this.f27137r0.B() - this.f27137r0.A());
    }

    public void setFabAlignmentMode(int i10) {
        I0(i10, 0);
    }

    public void setFabAlignmentModeEndMargin(int i10) {
        if (this.f27144y0 != i10) {
            this.f27144y0 = i10;
            H0();
        }
    }

    public void setFabAnchorMode(int i10) {
        this.f27142w0 = i10;
        H0();
        View viewX0 = x0();
        if (viewX0 != null) {
            M0(this, viewX0);
            viewX0.requestLayout();
            this.f27137r0.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i10) {
        this.f27141v0 = i10;
    }

    void setFabCornerSize(float f10) {
        if (f10 != getTopEdgeTreatment().f()) {
            getTopEdgeTreatment().k(f10);
            this.f27137r0.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f10) {
        if (f10 != getFabCradleMargin()) {
            getTopEdgeTreatment().l(f10);
            this.f27137r0.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f10) {
        if (f10 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().m(f10);
            this.f27137r0.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z10) {
        this.f27125B0 = z10;
    }

    public void setMenuAlignmentMode(int i10) {
        if (this.f27145z0 != i10) {
            this.f27145z0 = i10;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                K0(actionMenuView, this.f27140u0, A0());
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(E0(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.f27136q0 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    protected int y0(ActionMenuView actionMenuView, int i10, boolean z10) {
        int dimensionPixelOffset = 0;
        if (this.f27145z0 != 1 && (i10 != 1 || !z10)) {
            return 0;
        }
        boolean zG = u.g(this);
        int measuredWidth = zG ? getMeasuredWidth() : 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if ((childAt.getLayoutParams() instanceof Toolbar.g) && (((Toolbar.g) childAt.getLayoutParams()).f13766a & 8388615) == 8388611) {
                measuredWidth = zG ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zG ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i12 = zG ? this.f27133J0 : -this.f27134K0;
        if (getNavigationIcon() == null) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(p243p8.d.f42612x);
            if (!zG) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
        }
        return measuredWidth - ((right + i12) + dimensionPixelOffset);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public Behavior getBehavior() {
        if (this.f27131H0 == null) {
            this.f27131H0 = new Behavior();
        }
        return this.f27131H0;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final Rect f27146m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private WeakReference<BottomAppBar> f27147n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f27148o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final View.OnLayoutChangeListener f27149p;

        class a implements View.OnLayoutChangeListener {
            a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f27147n.get();
                if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.j(Behavior.this.f27146m);
                    int iHeight = Behavior.this.f27146m.height();
                    bottomAppBar.J0(iHeight);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().r().a(new RectF(Behavior.this.f27146m)));
                    height = iHeight;
                }
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
                if (Behavior.this.f27148o == 0) {
                    if (bottomAppBar.f27142w0 == 1) {
                        ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(p243p8.d.f42567a0) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) fVar).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) fVar).rightMargin = bottomAppBar.getRightInset();
                    if (u.g(view)) {
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin += bottomAppBar.f27143x0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin += bottomAppBar.f27143x0;
                    }
                }
                bottomAppBar.H0();
            }
        }

        public Behavior() {
            this.f27149p = new a();
            this.f27146m = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public boolean l(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i10) {
            this.f27147n = new WeakReference<>(bottomAppBar);
            View viewX0 = bottomAppBar.x0();
            if (viewX0 != null && !C1382f0.R(viewX0)) {
                BottomAppBar.M0(bottomAppBar, viewX0);
                this.f27148o = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) viewX0.getLayoutParams())).bottomMargin;
                if (viewX0 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewX0;
                    if (bottomAppBar.f27142w0 == 0 && bottomAppBar.f27124A0) {
                        C1382f0.v0(floatingActionButton, 0.0f);
                        floatingActionButton.setCompatElevation(0.0f);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(p243p8.a.f42470b);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(p243p8.a.f42469a);
                    }
                    bottomAppBar.p0(floatingActionButton);
                }
                viewX0.addOnLayoutChangeListener(this.f27149p);
                bottomAppBar.H0();
            }
            coordinatorLayout.K(bottomAppBar, i10);
            return super.l(coordinatorLayout, bottomAppBar, i10);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public boolean A(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i10, int i11) {
            return bottomAppBar.getHideOnScroll() && super.A(coordinatorLayout, bottomAppBar, view, view2, i10, i11);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f27149p = new a();
            this.f27146m = new Rect();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
