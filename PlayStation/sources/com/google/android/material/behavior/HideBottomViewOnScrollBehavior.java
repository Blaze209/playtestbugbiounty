package com.google.android.material.behavior;

import E8.e;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f27090j = p243p8.b.f42479G;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f27091k = p243p8.b.f42482J;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f27092l = p243p8.b.f42488P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashSet<b> f27093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeInterpolator f27096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TimeInterpolator f27097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f27098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f27099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f27100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ViewPropertyAnimator f27101i;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f27101i = null;
        }
    }

    public interface b {
        void a(View view, int i10);
    }

    public HideBottomViewOnScrollBehavior() {
        this.f27093a = new LinkedHashSet<>();
        this.f27098f = 0;
        this.f27099g = 2;
        this.f27100h = 0;
    }

    private void F(V v10, int i10, long j10, TimeInterpolator timeInterpolator) {
        this.f27101i = v10.animate().translationY(i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new a());
    }

    private void N(V v10, int i10) {
        this.f27099g = i10;
        Iterator<b> it = this.f27093a.iterator();
        while (it.hasNext()) {
            it.next().a(v10, this.f27099g);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, V v10, View view, View view2, int i10, int i11) {
        return i10 == 2;
    }

    public boolean G() {
        return this.f27099g == 1;
    }

    public boolean H() {
        return this.f27099g == 2;
    }

    public void I(V v10, int i10) {
        this.f27100h = i10;
        if (this.f27099g == 1) {
            v10.setTranslationY(this.f27098f + i10);
        }
    }

    public void J(V v10) {
        K(v10, true);
    }

    public void K(V v10, boolean z10) {
        if (G()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f27101i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v10.clearAnimation();
        }
        N(v10, 1);
        int i10 = this.f27098f + this.f27100h;
        if (z10) {
            F(v10, i10, this.f27095c, this.f27097e);
        } else {
            v10.setTranslationY(i10);
        }
    }

    public void L(V v10) {
        M(v10, true);
    }

    public void M(V v10, boolean z10) {
        if (H()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f27101i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v10.clearAnimation();
        }
        N(v10, 2);
        if (z10) {
            F(v10, 0, this.f27094b, this.f27096d);
        } else {
            v10.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        this.f27098f = v10.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v10.getLayoutParams()).bottomMargin;
        this.f27094b = e.f(v10.getContext(), f27090j, 225);
        this.f27095c = e.f(v10.getContext(), f27091k, 175);
        Context context = v10.getContext();
        int i11 = f27092l;
        this.f27096d = e.g(context, i11, p258q8.a.f45177d);
        this.f27097e = e.g(v10.getContext(), i11, p258q8.a.f45176c);
        return super.l(coordinatorLayout, v10, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i11 > 0) {
            J(v10);
        } else if (i11 < 0) {
            L(v10);
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27093a = new LinkedHashSet<>();
        this.f27098f = 0;
        this.f27099g = 2;
        this.f27100h = 0;
    }
}
