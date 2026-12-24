package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.C1382f0;

/* JADX INFO: compiled from: FastScroller.java */
/* JADX INFO: loaded from: classes.dex */
class d extends RecyclerView.o implements RecyclerView.t {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int[] f20644D = {R.attr.state_pressed};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final int[] f20645E = new int[0];

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    int f20646A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Runnable f20647B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final RecyclerView.u f20648C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final StateListDrawable f20651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Drawable f20652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f20653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f20654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final StateListDrawable f20655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Drawable f20656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f20657i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f20658j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f20659k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f20660l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f20661m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f20662n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f20663o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f20664p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RecyclerView f20667s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final ValueAnimator f20674z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f20665q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f20666r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f20668t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f20669u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f20670v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f20671w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int[] f20672x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int[] f20673y = new int[2];

    /* JADX INFO: compiled from: FastScroller.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.q(500);
        }
    }

    /* JADX INFO: compiled from: FastScroller.java */
    class b extends RecyclerView.u {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void b(RecyclerView recyclerView, int i10, int i11) {
            d.this.B(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* JADX INFO: compiled from: FastScroller.java */
    private class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f20677a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f20677a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f20677a) {
                this.f20677a = false;
                return;
            }
            if (((Float) d.this.f20674z.getAnimatedValue()).floatValue() == 0.0f) {
                d dVar = d.this;
                dVar.f20646A = 0;
                dVar.y(0);
            } else {
                d dVar2 = d.this;
                dVar2.f20646A = 2;
                dVar2.v();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FastScroller.java */
    private class C0254d implements ValueAnimator.AnimatorUpdateListener {
        C0254d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            d.this.f20651c.setAlpha(iFloatValue);
            d.this.f20652d.setAlpha(iFloatValue);
            d.this.v();
        }
    }

    d(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f20674z = valueAnimatorOfFloat;
        this.f20646A = 0;
        this.f20647B = new a();
        this.f20648C = new b();
        this.f20651c = stateListDrawable;
        this.f20652d = drawable;
        this.f20655g = stateListDrawable2;
        this.f20656h = drawable2;
        this.f20653e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f20654f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f20657i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f20658j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f20649a = i11;
        this.f20650b = i12;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new C0254d());
        j(recyclerView);
    }

    private void C(float f10) {
        int[] iArrP = p();
        float fMax = Math.max(iArrP[0], Math.min(iArrP[1], f10));
        if (Math.abs(this.f20660l - fMax) < 2.0f) {
            return;
        }
        int iX = x(this.f20661m, fMax, iArrP, this.f20667s.computeVerticalScrollRange(), this.f20667s.computeVerticalScrollOffset(), this.f20666r);
        if (iX != 0) {
            this.f20667s.scrollBy(0, iX);
        }
        this.f20661m = fMax;
    }

    private void k() {
        this.f20667s.removeCallbacks(this.f20647B);
    }

    private void l() {
        this.f20667s.c1(this);
        this.f20667s.d1(this);
        this.f20667s.e1(this.f20648C);
        k();
    }

    private void m(Canvas canvas) {
        int i10 = this.f20666r;
        int i11 = this.f20657i;
        int i12 = i10 - i11;
        int i13 = this.f20663o;
        int i14 = this.f20662n;
        int i15 = i13 - (i14 / 2);
        this.f20655g.setBounds(0, 0, i14, i11);
        this.f20656h.setBounds(0, 0, this.f20665q, this.f20658j);
        canvas.translate(0.0f, i12);
        this.f20656h.draw(canvas);
        canvas.translate(i15, 0.0f);
        this.f20655g.draw(canvas);
        canvas.translate(-i15, -i12);
    }

    private void n(Canvas canvas) {
        int i10 = this.f20665q;
        int i11 = this.f20653e;
        int i12 = i10 - i11;
        int i13 = this.f20660l;
        int i14 = this.f20659k;
        int i15 = i13 - (i14 / 2);
        this.f20651c.setBounds(0, 0, i11, i14);
        this.f20652d.setBounds(0, 0, this.f20654f, this.f20666r);
        if (!s()) {
            canvas.translate(i12, 0.0f);
            this.f20652d.draw(canvas);
            canvas.translate(0.0f, i15);
            this.f20651c.draw(canvas);
            canvas.translate(-i12, -i15);
            return;
        }
        this.f20652d.draw(canvas);
        canvas.translate(this.f20653e, i15);
        canvas.scale(-1.0f, 1.0f);
        this.f20651c.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f20653e, -i15);
    }

    private int[] o() {
        int[] iArr = this.f20673y;
        int i10 = this.f20650b;
        iArr[0] = i10;
        iArr[1] = this.f20665q - i10;
        return iArr;
    }

    private int[] p() {
        int[] iArr = this.f20672x;
        int i10 = this.f20650b;
        iArr[0] = i10;
        iArr[1] = this.f20666r - i10;
        return iArr;
    }

    private void r(float f10) {
        int[] iArrO = o();
        float fMax = Math.max(iArrO[0], Math.min(iArrO[1], f10));
        if (Math.abs(this.f20663o - fMax) < 2.0f) {
            return;
        }
        int iX = x(this.f20664p, fMax, iArrO, this.f20667s.computeHorizontalScrollRange(), this.f20667s.computeHorizontalScrollOffset(), this.f20665q);
        if (iX != 0) {
            this.f20667s.scrollBy(iX, 0);
        }
        this.f20664p = fMax;
    }

    private boolean s() {
        return C1382f0.z(this.f20667s) == 1;
    }

    private void w(int i10) {
        k();
        this.f20667s.postDelayed(this.f20647B, i10);
    }

    private int x(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / i13) * i14);
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    private void z() {
        this.f20667s.h(this);
        this.f20667s.j(this);
        this.f20667s.k(this.f20648C);
    }

    public void A() {
        int i10 = this.f20646A;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                this.f20674z.cancel();
            }
        }
        this.f20646A = 1;
        ValueAnimator valueAnimator = this.f20674z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f20674z.setDuration(500L);
        this.f20674z.setStartDelay(0L);
        this.f20674z.start();
    }

    void B(int i10, int i11) {
        int iComputeVerticalScrollRange = this.f20667s.computeVerticalScrollRange();
        int i12 = this.f20666r;
        this.f20668t = iComputeVerticalScrollRange - i12 > 0 && i12 >= this.f20649a;
        int iComputeHorizontalScrollRange = this.f20667s.computeHorizontalScrollRange();
        int i13 = this.f20665q;
        boolean z10 = iComputeHorizontalScrollRange - i13 > 0 && i13 >= this.f20649a;
        this.f20669u = z10;
        boolean z11 = this.f20668t;
        if (!z11 && !z10) {
            if (this.f20670v != 0) {
                y(0);
                return;
            }
            return;
        }
        if (z11) {
            float f10 = i12;
            this.f20660l = (int) ((f10 * (i11 + (f10 / 2.0f))) / iComputeVerticalScrollRange);
            this.f20659k = Math.min(i12, (i12 * i12) / iComputeVerticalScrollRange);
        }
        if (this.f20669u) {
            float f11 = i13;
            this.f20663o = (int) ((f11 * (i10 + (f11 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f20662n = Math.min(i13, (i13 * i13) / iComputeHorizontalScrollRange);
        }
        int i14 = this.f20670v;
        if (i14 == 0 || i14 == 1) {
            y(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f20670v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zU = u(motionEvent.getX(), motionEvent.getY());
            boolean zT = t(motionEvent.getX(), motionEvent.getY());
            if (zU || zT) {
                if (zT) {
                    this.f20671w = 1;
                    this.f20664p = (int) motionEvent.getX();
                } else if (zU) {
                    this.f20671w = 2;
                    this.f20661m = (int) motionEvent.getY();
                }
                y(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f20670v == 2) {
            this.f20661m = 0.0f;
            this.f20664p = 0.0f;
            y(1);
            this.f20671w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f20670v == 2) {
            A();
            if (this.f20671w == 1) {
                r(motionEvent.getX());
            }
            if (this.f20671w == 2) {
                C(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i10 = this.f20670v;
        if (i10 == 1) {
            boolean zU = u(motionEvent.getX(), motionEvent.getY());
            boolean zT = t(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!zU && !zT) {
                return false;
            }
            if (zT) {
                this.f20671w = 1;
                this.f20664p = (int) motionEvent.getX();
            } else if (zU) {
                this.f20671w = 2;
                this.f20661m = (int) motionEvent.getY();
            }
            y(2);
        } else if (i10 != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.B b10) {
        if (this.f20665q != this.f20667s.getWidth() || this.f20666r != this.f20667s.getHeight()) {
            this.f20665q = this.f20667s.getWidth();
            this.f20666r = this.f20667s.getHeight();
            y(0);
        } else if (this.f20646A != 0) {
            if (this.f20668t) {
                n(canvas);
            }
            if (this.f20669u) {
                m(canvas);
            }
        }
    }

    public void j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f20667s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            l();
        }
        this.f20667s = recyclerView;
        if (recyclerView != null) {
            z();
        }
    }

    void q(int i10) {
        int i11 = this.f20646A;
        if (i11 == 1) {
            this.f20674z.cancel();
        } else if (i11 != 2) {
            return;
        }
        this.f20646A = 3;
        ValueAnimator valueAnimator = this.f20674z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f20674z.setDuration(i10);
        this.f20674z.start();
    }

    boolean t(float f10, float f11) {
        if (f11 >= this.f20666r - this.f20657i) {
            int i10 = this.f20663o;
            int i11 = this.f20662n;
            if (f10 >= i10 - (i11 / 2) && f10 <= i10 + (i11 / 2)) {
                return true;
            }
        }
        return false;
    }

    boolean u(float f10, float f11) {
        if (!s() ? f10 >= this.f20665q - this.f20653e : f10 <= this.f20653e) {
            int i10 = this.f20660l;
            int i11 = this.f20659k;
            if (f11 >= i10 - (i11 / 2) && f11 <= i10 + (i11 / 2)) {
                return true;
            }
        }
        return false;
    }

    void v() {
        this.f20667s.invalidate();
    }

    void y(int i10) {
        if (i10 == 2 && this.f20670v != 2) {
            this.f20651c.setState(f20644D);
            k();
        }
        if (i10 == 0) {
            v();
        } else {
            A();
        }
        if (this.f20670v == 2 && i10 != 2) {
            this.f20651c.setState(f20645E);
            w(1200);
        } else if (i10 == 1) {
            w(1500);
        }
        this.f20670v = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void c(boolean z10) {
    }
}
