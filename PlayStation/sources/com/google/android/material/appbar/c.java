package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C1382f0;

/* JADX INFO: compiled from: HeaderBehavior.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class c<V extends View> extends e<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f27065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    OverScroller f27066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f27067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f27068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f27069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f27070i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private VelocityTracker f27071j;

    /* JADX INFO: compiled from: HeaderBehavior.java */
    private class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final CoordinatorLayout f27072q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final V f27073u;

        a(CoordinatorLayout coordinatorLayout, V v10) {
            this.f27072q = coordinatorLayout;
            this.f27073u = v10;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f27073u == null || (overScroller = c.this.f27066e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                c.this.N(this.f27072q, this.f27073u);
                return;
            }
            c cVar = c.this;
            cVar.P(this.f27072q, this.f27073u, cVar.f27066e.getCurrY());
            C1382f0.f0(this.f27073u, this);
        }
    }

    public c() {
        this.f27068g = -1;
        this.f27070i = -1;
    }

    private void I() {
        if (this.f27071j == null) {
            this.f27071j = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:33:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:37:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.f27071j;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.f27071j.computeCurrentVelocity(1000);
                J(coordinatorLayout, v10, -L(v10), 0, this.f27071j.getYVelocity(this.f27068g));
                z10 = true;
            }
            this.f27067f = false;
            this.f27068g = -1;
            velocityTracker = this.f27071j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f27071j = null;
            }
            velocityTracker2 = this.f27071j;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.f27067f) {
                return true;
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f27068g);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int i10 = this.f27069h - y10;
            this.f27069h = y10;
            O(coordinatorLayout, v10, i10, K(v10), 0);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i11 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.f27068g = motionEvent.getPointerId(i11);
                this.f27069h = (int) (motionEvent.getY(i11) + 0.5f);
            }
        }
        z10 = false;
        velocityTracker2 = this.f27071j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.f27067f || z10;
        z10 = false;
        this.f27067f = false;
        this.f27068g = -1;
        velocityTracker = this.f27071j;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f27071j = null;
        }
        velocityTracker2 = this.f27071j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f27067f) {
            return true;
        }
    }

    boolean H(V v10) {
        return false;
    }

    final boolean J(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, float f10) {
        Runnable runnable = this.f27065d;
        if (runnable != null) {
            v10.removeCallbacks(runnable);
            this.f27065d = null;
        }
        if (this.f27066e == null) {
            this.f27066e = new OverScroller(v10.getContext());
        }
        this.f27066e.fling(0, E(), 0, Math.round(f10), 0, 0, i10, i11);
        if (!this.f27066e.computeScrollOffset()) {
            N(coordinatorLayout, v10);
            return false;
        }
        a aVar = new a(coordinatorLayout, v10);
        this.f27065d = aVar;
        C1382f0.f0(v10, aVar);
        return true;
    }

    int K(V v10) {
        return -v10.getHeight();
    }

    int L(V v10) {
        return v10.getHeight();
    }

    int M() {
        return E();
    }

    final int O(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12) {
        return Q(coordinatorLayout, v10, M() - i10, i11, i12);
    }

    int P(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        return Q(coordinatorLayout, v10, i10, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    int Q(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12) {
        int iB;
        int iE = E();
        if (i11 == 0 || iE < i11 || iE > i12 || iE == (iB = p295t0.a.b(i10, i11, i12))) {
            return 0;
        }
        G(iB);
        return iE - iB;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f27070i < 0) {
            this.f27070i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f27067f) {
            int i10 = this.f27068g;
            if (i10 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y10 - this.f27069h) > this.f27070i) {
                this.f27069h = y10;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f27068g = -1;
            int x10 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            boolean z10 = H(v10) && coordinatorLayout.C(v10, x10, y11);
            this.f27067f = z10;
            if (z10) {
                this.f27069h = y11;
                this.f27068g = motionEvent.getPointerId(0);
                I();
                OverScroller overScroller = this.f27066e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f27066e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f27071j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27068g = -1;
        this.f27070i = -1;
    }

    void N(CoordinatorLayout coordinatorLayout, V v10) {
    }
}
