package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.C1371a;
import androidx.core.view.C1382f0;
import androidx.core.view.C1390j0;
import androidx.core.view.G;
import androidx.core.view.H;
import androidx.core.view.I;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements H {

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private static final int[] f20304V0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private static final float f20305W0 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    static final boolean f20306X0 = false;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    static final boolean f20307Y0 = true;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    static final boolean f20308Z0 = true;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    static final boolean f20309a1 = true;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private static final boolean f20310b1 = false;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private static final boolean f20311c1 = false;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private static final Class<?>[] f20312d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    static final Interpolator f20313e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    static final C f20314f1;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f20315A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    e f20316A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final Runnable f20317B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    e.b f20318B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final Rect f20319C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    final B f20320C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Rect f20321D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private u f20322D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    final RectF f20323E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private List<u> f20324E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    h f20325F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    boolean f20326F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    p f20327G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    boolean f20328G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    x f20329H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private m.b f20330H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    final List<x> f20331I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    boolean f20332I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    final ArrayList<o> f20333J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    androidx.recyclerview.widget.k f20334J0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final ArrayList<t> f20335K;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private final int[] f20336K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private t f20337L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private I f20338L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    boolean f20339M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private final int[] f20340M0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    boolean f20341N;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private final int[] f20342N0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    boolean f20343O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    final int[] f20344O0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    boolean f20345P;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    final List<F> f20346P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f20347Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private Runnable f20348Q0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    boolean f20349R;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private boolean f20350R0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    boolean f20351S;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private int f20352S0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f20353T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private int f20354T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f20355U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private final androidx.recyclerview.widget.p.b f20356U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    boolean f20357V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final AccessibilityManager f20358W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private List<r> f20359a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    boolean f20360b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    boolean f20361c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f20362d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f20363e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private l f20364f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private EdgeEffect f20365g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private EdgeEffect f20366h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private EdgeEffect f20367i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private EdgeEffect f20368j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    m f20369k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f20370l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f20371m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private VelocityTracker f20372n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f20373o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f20374p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f20375q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f20376q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f20377r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f20378s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private s f20379t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final y f20380u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final int f20381u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final w f20382v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final int f20383v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    z f20384w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private float f20385w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    a f20386x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private float f20387x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    b f20388y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private boolean f20389y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final androidx.recyclerview.widget.p f20390z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    final E f20391z0;

    public static abstract class A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RecyclerView f20393b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p f20394c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f20395d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f20396e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f20397f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f20399h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f20392a = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final a f20398g = new a(0, 0);

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f20400a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f20401b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f20402c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f20403d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Interpolator f20404e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f20405f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f20406g;

            public a(int i10, int i11) {
                this(i10, i11, Integer.MIN_VALUE, null);
            }

            private void e() {
                if (this.f20404e != null && this.f20402c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f20402c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            boolean a() {
                return this.f20403d >= 0;
            }

            public void b(int i10) {
                this.f20403d = i10;
            }

            void c(RecyclerView recyclerView) {
                int i10 = this.f20403d;
                if (i10 >= 0) {
                    this.f20403d = -1;
                    recyclerView.z0(i10);
                    this.f20405f = false;
                } else {
                    if (!this.f20405f) {
                        this.f20406g = 0;
                        return;
                    }
                    e();
                    recyclerView.f20391z0.e(this.f20400a, this.f20401b, this.f20402c, this.f20404e);
                    int i11 = this.f20406g + 1;
                    this.f20406g = i11;
                    if (i11 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f20405f = false;
                }
            }

            public void d(int i10, int i11, int i12, Interpolator interpolator) {
                this.f20400a = i10;
                this.f20401b = i11;
                this.f20402c = i12;
                this.f20404e = interpolator;
                this.f20405f = true;
            }

            public a(int i10, int i11, int i12, Interpolator interpolator) {
                this.f20403d = -1;
                this.f20405f = false;
                this.f20406g = 0;
                this.f20400a = i10;
                this.f20401b = i11;
                this.f20402c = i12;
                this.f20404e = interpolator;
            }
        }

        public interface b {
            PointF c(int i10);
        }

        public PointF a(int i10) {
            Object objE = e();
            if (objE instanceof b) {
                return ((b) objE).c(i10);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View b(int i10) {
            return this.f20393b.f20327G.H(i10);
        }

        public int c() {
            return this.f20393b.f20327G.O();
        }

        public int d(View view) {
            return this.f20393b.g0(view);
        }

        public p e() {
            return this.f20394c;
        }

        public int f() {
            return this.f20392a;
        }

        public boolean g() {
            return this.f20395d;
        }

        public boolean h() {
            return this.f20396e;
        }

        protected void i(PointF pointF) {
            float f10 = pointF.x;
            float f11 = pointF.y;
            float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        void j(int i10, int i11) {
            PointF pointFA;
            RecyclerView recyclerView = this.f20393b;
            if (this.f20392a == -1 || recyclerView == null) {
                r();
            }
            if (this.f20395d && this.f20397f == null && this.f20394c != null && (pointFA = a(this.f20392a)) != null) {
                float f10 = pointFA.x;
                if (f10 != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.m1((int) Math.signum(f10), (int) Math.signum(pointFA.y), null);
                }
            }
            this.f20395d = false;
            View view = this.f20397f;
            if (view != null) {
                if (d(view) == this.f20392a) {
                    o(this.f20397f, recyclerView.f20320C0, this.f20398g);
                    this.f20398g.c(recyclerView);
                    r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f20397f = null;
                }
            }
            if (this.f20396e) {
                l(i10, i11, recyclerView.f20320C0, this.f20398g);
                boolean zA = this.f20398g.a();
                this.f20398g.c(recyclerView);
                if (zA && this.f20396e) {
                    this.f20395d = true;
                    recyclerView.f20391z0.d();
                }
            }
        }

        protected void k(View view) {
            if (d(view) == f()) {
                this.f20397f = view;
            }
        }

        protected abstract void l(int i10, int i11, B b10, a aVar);

        protected abstract void m();

        protected abstract void n();

        protected abstract void o(View view, B b10, a aVar);

        public void p(int i10) {
            this.f20392a = i10;
        }

        void q(RecyclerView recyclerView, p pVar) {
            recyclerView.f20391z0.f();
            if (this.f20399h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f20393b = recyclerView;
            this.f20394c = pVar;
            int i10 = this.f20392a;
            if (i10 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f20320C0.f20407a = i10;
            this.f20396e = true;
            this.f20395d = true;
            this.f20397f = b(f());
            m();
            this.f20393b.f20391z0.d();
            this.f20399h = true;
        }

        protected final void r() {
            if (this.f20396e) {
                this.f20396e = false;
                n();
                this.f20393b.f20320C0.f20407a = -1;
                this.f20397f = null;
                this.f20392a = -1;
                this.f20395d = false;
                this.f20394c.j1(this);
                this.f20394c = null;
                this.f20393b = null;
            }
        }
    }

    public static class B {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray<Object> f20408b;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f20419m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        long f20420n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f20421o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f20422p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f20423q;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20407a = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f20409c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f20410d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f20411e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f20412f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f20413g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f20414h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f20415i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f20416j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f20417k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f20418l = false;

        void a(int i10) {
            if ((this.f20411e & i10) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i10) + " but it is " + Integer.toBinaryString(this.f20411e));
        }

        public int b() {
            return this.f20414h ? this.f20409c - this.f20410d : this.f20412f;
        }

        public int c() {
            return this.f20407a;
        }

        public boolean d() {
            return this.f20407a != -1;
        }

        public boolean e() {
            return this.f20414h;
        }

        void f(h hVar) {
            this.f20411e = 1;
            this.f20412f = hVar.d();
            this.f20414h = false;
            this.f20415i = false;
            this.f20416j = false;
        }

        public boolean g() {
            return this.f20418l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f20407a + ", mData=" + this.f20408b + ", mItemCount=" + this.f20412f + ", mIsMeasuring=" + this.f20416j + ", mPreviousLayoutItemCount=" + this.f20409c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f20410d + ", mStructureChanged=" + this.f20413g + ", mInPreLayout=" + this.f20414h + ", mRunSimpleAnimations=" + this.f20417k + ", mRunPredictiveAnimations=" + this.f20418l + '}';
        }
    }

    static class C extends l {
        C() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        protected EdgeEffect a(RecyclerView recyclerView, int i10) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class D {
    }

    class E implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f20424q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f20425u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        OverScroller f20426v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Interpolator f20427w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private boolean f20428x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private boolean f20429y;

        E() {
            Interpolator interpolator = RecyclerView.f20313e1;
            this.f20427w = interpolator;
            this.f20428x = false;
            this.f20429y = false;
            this.f20426v = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i10, int i11) {
            int iAbs = Math.abs(i10);
            int iAbs2 = Math.abs(i11);
            boolean z10 = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z10 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z10) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }

        private void c() {
            RecyclerView.this.removeCallbacks(this);
            C1382f0.f0(RecyclerView.this, this);
        }

        public void b(int i10, int i11) {
            RecyclerView.this.setScrollState(2);
            this.f20425u = 0;
            this.f20424q = 0;
            Interpolator interpolator = this.f20427w;
            Interpolator interpolator2 = RecyclerView.f20313e1;
            if (interpolator != interpolator2) {
                this.f20427w = interpolator2;
                this.f20426v = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f20426v.fling(0, 0, i10, i11, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            d();
        }

        void d() {
            if (this.f20428x) {
                this.f20429y = true;
            } else {
                c();
            }
        }

        public void e(int i10, int i11, int i12, Interpolator interpolator) {
            if (i12 == Integer.MIN_VALUE) {
                i12 = a(i10, i11);
            }
            int i13 = i12;
            if (interpolator == null) {
                interpolator = RecyclerView.f20313e1;
            }
            if (this.f20427w != interpolator) {
                this.f20427w = interpolator;
                this.f20426v = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f20425u = 0;
            this.f20424q = 0;
            RecyclerView.this.setScrollState(2);
            this.f20426v.startScroll(0, 0, i10, i11, i13);
            d();
        }

        public void f() {
            RecyclerView.this.removeCallbacks(this);
            this.f20426v.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            int i11;
            int i12;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f20327G == null) {
                f();
                return;
            }
            this.f20429y = false;
            this.f20428x = true;
            recyclerView.x();
            OverScroller overScroller = this.f20426v;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i13 = currX - this.f20424q;
                int i14 = currY - this.f20425u;
                this.f20424q = currX;
                this.f20425u = currY;
                int iU = RecyclerView.this.u(i13);
                int iW = RecyclerView.this.w(i14);
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f20344O0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.I(iU, iW, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f20344O0;
                    iU -= iArr2[0];
                    iW -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.t(iU, iW);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f20325F != null) {
                    int[] iArr3 = recyclerView3.f20344O0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.m1(iU, iW, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f20344O0;
                    i11 = iArr4[0];
                    i10 = iArr4[1];
                    iU -= i11;
                    iW -= i10;
                    A a10 = recyclerView4.f20327G.f20481g;
                    if (a10 != null && !a10.g() && a10.h()) {
                        int iB = RecyclerView.this.f20320C0.b();
                        if (iB == 0) {
                            a10.r();
                        } else if (a10.f() >= iB) {
                            a10.p(iB - 1);
                            a10.j(i11, i10);
                        } else {
                            a10.j(i11, i10);
                        }
                    }
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                if (!RecyclerView.this.f20333J.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f20344O0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.J(i11, i10, iU, iW, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f20344O0;
                int i15 = iU - iArr6[0];
                int i16 = iW - iArr6[1];
                if (i11 != 0 || i10 != 0) {
                    recyclerView6.L(i11, i10);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z10 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i15 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i16 != 0));
                A a11 = RecyclerView.this.f20327G.f20481g;
                if ((a11 == null || !a11.g()) && z10) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i15 < 0) {
                            i12 = -currVelocity;
                        } else {
                            i12 = i15 > 0 ? currVelocity : 0;
                        }
                        if (i16 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i16 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.a(i12, currVelocity);
                    }
                    if (RecyclerView.f20309a1) {
                        RecyclerView.this.f20318B0.b();
                    }
                } else {
                    d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    e eVar = recyclerView7.f20316A0;
                    if (eVar != null) {
                        eVar.f(recyclerView7, i11, i10);
                    }
                }
            }
            A a12 = RecyclerView.this.f20327G.f20481g;
            if (a12 != null && a12.g()) {
                a12.j(0, 0);
            }
            this.f20428x = false;
            if (this.f20429y) {
                c();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.B1(1);
            }
        }
    }

    public static abstract class F {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final List<Object> f20431t = Collections.emptyList();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f20432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        WeakReference<RecyclerView> f20433b;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f20441j;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        RecyclerView f20449r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        h<? extends F> f20450s;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f20434c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f20435d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f20436e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f20437f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f20438g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        F f20439h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        F f20440i = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        List<Object> f20442k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        List<Object> f20443l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f20444m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        w f20445n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f20446o = false;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f20447p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f20448q = -1;

        public F(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f20432a = view;
        }

        private void g() {
            if (this.f20442k == null) {
                ArrayList arrayList = new ArrayList();
                this.f20442k = arrayList;
                this.f20443l = Collections.unmodifiableList(arrayList);
            }
        }

        void A(int i10, boolean z10) {
            if (this.f20435d == -1) {
                this.f20435d = this.f20434c;
            }
            if (this.f20438g == -1) {
                this.f20438g = this.f20434c;
            }
            if (z10) {
                this.f20438g += i10;
            }
            this.f20434c += i10;
            if (this.f20432a.getLayoutParams() != null) {
                ((q) this.f20432a.getLayoutParams()).f20501c = true;
            }
        }

        void B(RecyclerView recyclerView) {
            int i10 = this.f20448q;
            if (i10 != -1) {
                this.f20447p = i10;
            } else {
                this.f20447p = C1382f0.x(this.f20432a);
            }
            recyclerView.p1(this, 4);
        }

        void C(RecyclerView recyclerView) {
            recyclerView.p1(this, this.f20447p);
            this.f20447p = 0;
        }

        void D() {
            this.f20441j = 0;
            this.f20434c = -1;
            this.f20435d = -1;
            this.f20436e = -1L;
            this.f20438g = -1;
            this.f20444m = 0;
            this.f20439h = null;
            this.f20440i = null;
            d();
            this.f20447p = 0;
            this.f20448q = -1;
            RecyclerView.r(this);
        }

        void E() {
            if (this.f20435d == -1) {
                this.f20435d = this.f20434c;
            }
        }

        void F(int i10, int i11) {
            this.f20441j = (i10 & i11) | (this.f20441j & (~i11));
        }

        public final void G(boolean z10) {
            int i10 = this.f20444m;
            int i11 = z10 ? i10 - 1 : i10 + 1;
            this.f20444m = i11;
            if (i11 < 0) {
                this.f20444m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z10 && i11 == 1) {
                this.f20441j |= 16;
            } else if (z10 && i11 == 0) {
                this.f20441j &= -17;
            }
        }

        void H(w wVar, boolean z10) {
            this.f20445n = wVar;
            this.f20446o = z10;
        }

        boolean I() {
            return (this.f20441j & 16) != 0;
        }

        boolean J() {
            return (this.f20441j & 128) != 0;
        }

        void K() {
            this.f20445n.O(this);
        }

        boolean L() {
            return (this.f20441j & 32) != 0;
        }

        void a(Object obj) {
            if (obj == null) {
                b(1024);
            } else if ((1024 & this.f20441j) == 0) {
                g();
                this.f20442k.add(obj);
            }
        }

        void b(int i10) {
            this.f20441j = i10 | this.f20441j;
        }

        void c() {
            this.f20435d = -1;
            this.f20438g = -1;
        }

        void d() {
            List<Object> list = this.f20442k;
            if (list != null) {
                list.clear();
            }
            this.f20441j &= -1025;
        }

        void e() {
            this.f20441j &= -33;
        }

        void f() {
            this.f20441j &= -257;
        }

        boolean h() {
            return (this.f20441j & 16) == 0 && C1382f0.O(this.f20432a);
        }

        void i(int i10, int i11, boolean z10) {
            b(8);
            A(i11, z10);
            this.f20434c = i10;
        }

        public final int j() {
            RecyclerView recyclerView = this.f20449r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.e0(this);
        }

        public final long k() {
            return this.f20436e;
        }

        public final int l() {
            return this.f20437f;
        }

        public final int m() {
            int i10 = this.f20438g;
            return i10 == -1 ? this.f20434c : i10;
        }

        public final int n() {
            return this.f20435d;
        }

        List<Object> o() {
            if ((this.f20441j & 1024) != 0) {
                return f20431t;
            }
            List<Object> list = this.f20442k;
            return (list == null || list.size() == 0) ? f20431t : this.f20443l;
        }

        boolean p(int i10) {
            return (i10 & this.f20441j) != 0;
        }

        boolean q() {
            return (this.f20441j & 512) != 0 || t();
        }

        boolean r() {
            return (this.f20432a.getParent() == null || this.f20432a.getParent() == this.f20449r) ? false : true;
        }

        boolean s() {
            return (this.f20441j & 1) != 0;
        }

        boolean t() {
            return (this.f20441j & 4) != 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f20434c + " id=" + this.f20436e + ", oldPos=" + this.f20435d + ", pLpos:" + this.f20438g);
            if (w()) {
                sb2.append(" scrap ");
                sb2.append(this.f20446o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (t()) {
                sb2.append(" invalid");
            }
            if (!s()) {
                sb2.append(" unbound");
            }
            if (z()) {
                sb2.append(" update");
            }
            if (v()) {
                sb2.append(" removed");
            }
            if (J()) {
                sb2.append(" ignored");
            }
            if (x()) {
                sb2.append(" tmpDetached");
            }
            if (!u()) {
                sb2.append(" not recyclable(" + this.f20444m + ")");
            }
            if (q()) {
                sb2.append(" undefined adapter position");
            }
            if (this.f20432a.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }

        public final boolean u() {
            return (this.f20441j & 16) == 0 && !C1382f0.O(this.f20432a);
        }

        boolean v() {
            return (this.f20441j & 8) != 0;
        }

        boolean w() {
            return this.f20445n != null;
        }

        boolean x() {
            return (this.f20441j & 256) != 0;
        }

        boolean y() {
            return (this.f20441j & 2) != 0;
        }

        boolean z() {
            return (this.f20441j & 2) != 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$a, reason: case insensitive filesystem */
    class RunnableC1682a implements Runnable {
        RunnableC1682a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f20345P || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f20339M) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f20351S) {
                recyclerView2.f20349R = true;
            } else {
                recyclerView2.x();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$b, reason: case insensitive filesystem */
    class RunnableC1683b implements Runnable {
        RunnableC1683b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m mVar = RecyclerView.this.f20369k0;
            if (mVar != null) {
                mVar.u();
            }
            RecyclerView.this.f20332I0 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$c, reason: case insensitive filesystem */
    class InterpolatorC1684c implements Interpolator {
        InterpolatorC1684c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$d, reason: case insensitive filesystem */
    class C1685d implements androidx.recyclerview.widget.p.b {
        C1685d() {
        }

        @Override // androidx.recyclerview.widget.p.b
        public void a(F f10) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f20327G.q1(f10.f20432a, recyclerView.f20382v);
        }

        @Override // androidx.recyclerview.widget.p.b
        public void b(F f10, m.c cVar, m.c cVar2) {
            RecyclerView.this.l(f10, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.p.b
        public void c(F f10, m.c cVar, m.c cVar2) {
            RecyclerView.this.f20382v.O(f10);
            RecyclerView.this.n(f10, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.p.b
        public void d(F f10, m.c cVar, m.c cVar2) {
            f10.G(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f20360b0) {
                if (recyclerView.f20369k0.b(f10, f10, cVar, cVar2)) {
                    RecyclerView.this.Q0();
                }
            } else if (recyclerView.f20369k0.d(f10, cVar, cVar2)) {
                RecyclerView.this.Q0();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$e, reason: case insensitive filesystem */
    class C1686e implements b.InterfaceC0252b {
        C1686e() {
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0252b
        public void a(View view) {
            F fI0 = RecyclerView.i0(view);
            if (fI0 != null) {
                fI0.B(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0252b
        public void b() {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                RecyclerView.this.C(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0252b
        public int c(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0252b
        public F d(View view) {
            return RecyclerView.i0(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0252b
        public void e(int i10) {
            F fI0;
            View childAt = getChildAt(i10);
            if (childAt != null && (fI0 = RecyclerView.i0(childAt)) != null) {
                if (fI0.x() && !fI0.J()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + fI0 + RecyclerView.this.S());
                }
                fI0.b(256);
            }
            RecyclerView.this.detachViewFromParent(i10);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0252b
        public void f(View view) {
            F fI0 = RecyclerView.i0(view);
            if (fI0 != null) {
                fI0.C(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0252b
        public void g(View view, int i10) {
            RecyclerView.this.addView(view, i10);
            RecyclerView.this.B(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0252b
        public View getChildAt(int i10) {
            return RecyclerView.this.getChildAt(i10);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0252b
        public int getChildCount() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0252b
        public void h(int i10) {
            View childAt = RecyclerView.this.getChildAt(i10);
            if (childAt != null) {
                RecyclerView.this.C(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i10);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0252b
        public void i(View view, int i10, ViewGroup.LayoutParams layoutParams) {
            F fI0 = RecyclerView.i0(view);
            if (fI0 != null) {
                if (!fI0.x() && !fI0.J()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + fI0 + RecyclerView.this.S());
                }
                fI0.f();
            }
            RecyclerView.this.attachViewToParent(view, i10, layoutParams);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$f, reason: case insensitive filesystem */
    class C1687f implements a.InterfaceC0251a {
        C1687f() {
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0251a
        public void a(int i10, int i11) {
            RecyclerView.this.G0(i10, i11);
            RecyclerView.this.f20326F0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0251a
        public void b(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0251a
        public void c(int i10, int i11, Object obj) {
            RecyclerView.this.E1(i10, i11, obj);
            RecyclerView.this.f20328G0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0251a
        public void d(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0251a
        public F e(int i10) {
            F fC0 = RecyclerView.this.c0(i10, true);
            if (fC0 == null || RecyclerView.this.f20388y.n(fC0.f20432a)) {
                return null;
            }
            return fC0;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0251a
        public void f(int i10, int i11) {
            RecyclerView.this.H0(i10, i11, false);
            RecyclerView.this.f20326F0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0251a
        public void g(int i10, int i11) {
            RecyclerView.this.F0(i10, i11);
            RecyclerView.this.f20326F0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0251a
        public void h(int i10, int i11) {
            RecyclerView.this.H0(i10, i11, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f20326F0 = true;
            recyclerView.f20320C0.f20410d += i11;
        }

        void i(a.b bVar) {
            int i10 = bVar.f20584a;
            if (i10 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f20327G.V0(recyclerView, bVar.f20585b, bVar.f20587d);
                return;
            }
            if (i10 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f20327G.Y0(recyclerView2, bVar.f20585b, bVar.f20587d);
            } else if (i10 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f20327G.a1(recyclerView3, bVar.f20585b, bVar.f20587d, bVar.f20586c);
            } else {
                if (i10 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f20327G.X0(recyclerView4, bVar.f20585b, bVar.f20587d, 1);
            }
        }
    }

    static /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20456a;

        static {
            int[] iArr = new int[h.a.values().length];
            f20456a = iArr;
            try {
                iArr[h.a.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20456a[h.a.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static class i extends Observable<j> {
        i() {
        }

        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).a();
            }
        }
    }

    public interface k {
    }

    public static class l {
        protected EdgeEffect a(RecyclerView recyclerView, int i10) {
            throw null;
        }
    }

    private class n implements m.b {
        n() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m.b
        public void a(F f10) {
            f10.G(true);
            if (f10.f20439h != null && f10.f20440i == null) {
                f10.f20439h = null;
            }
            f10.f20440i = null;
            if (f10.I() || RecyclerView.this.b1(f10.f20432a) || !f10.x()) {
                return;
            }
            RecyclerView.this.removeDetachedView(f10.f20432a, false);
        }
    }

    public interface r {
        void a(View view);

        void b(View view);
    }

    public static abstract class s {
        public abstract boolean a(int i10, int i11);
    }

    public interface t {
        void a(RecyclerView recyclerView, MotionEvent motionEvent);

        boolean b(RecyclerView recyclerView, MotionEvent motionEvent);

        void c(boolean z10);
    }

    public static class v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SparseArray<a> f20503a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f20504b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Set<h<?>> f20505c = Collections.newSetFromMap(new IdentityHashMap());

        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ArrayList<F> f20506a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f20507b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            long f20508c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            long f20509d = 0;

            a() {
            }
        }

        private a i(int i10) {
            a aVar = this.f20503a.get(i10);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f20503a.put(i10, aVar2);
            return aVar2;
        }

        void a() {
            this.f20504b++;
        }

        void b(h<?> hVar) {
            this.f20505c.add(hVar);
        }

        public void c() {
            for (int i10 = 0; i10 < this.f20503a.size(); i10++) {
                a aVarValueAt = this.f20503a.valueAt(i10);
                Iterator<F> it = aVarValueAt.f20506a.iterator();
                while (it.hasNext()) {
                    H0.a.a(it.next().f20432a);
                }
                aVarValueAt.f20506a.clear();
            }
        }

        void d() {
            this.f20504b--;
        }

        void e(h<?> hVar, boolean z10) {
            this.f20505c.remove(hVar);
            if (this.f20505c.size() != 0 || z10) {
                return;
            }
            for (int i10 = 0; i10 < this.f20503a.size(); i10++) {
                SparseArray<a> sparseArray = this.f20503a;
                ArrayList<F> arrayList = sparseArray.get(sparseArray.keyAt(i10)).f20506a;
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    H0.a.a(arrayList.get(i11).f20432a);
                }
            }
        }

        void f(int i10, long j10) {
            a aVarI = i(i10);
            aVarI.f20509d = l(aVarI.f20509d, j10);
        }

        void g(int i10, long j10) {
            a aVarI = i(i10);
            aVarI.f20508c = l(aVarI.f20508c, j10);
        }

        public F h(int i10) {
            a aVar = this.f20503a.get(i10);
            if (aVar == null || aVar.f20506a.isEmpty()) {
                return null;
            }
            ArrayList<F> arrayList = aVar.f20506a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).r()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        void j(h<?> hVar, h<?> hVar2, boolean z10) {
            if (hVar != null) {
                d();
            }
            if (!z10 && this.f20504b == 0) {
                c();
            }
            if (hVar2 != null) {
                a();
            }
        }

        public void k(F f10) {
            int iL = f10.l();
            ArrayList<F> arrayList = i(iL).f20506a;
            if (this.f20503a.get(iL).f20507b <= arrayList.size()) {
                H0.a.a(f10.f20432a);
            } else {
                f10.D();
                arrayList.add(f10);
            }
        }

        long l(long j10, long j11) {
            return j10 == 0 ? j11 : ((j10 / 4) * 3) + (j11 / 4);
        }

        boolean m(int i10, long j10, long j11) {
            long j12 = i(i10).f20509d;
            return j12 == 0 || j10 + j12 < j11;
        }

        boolean n(int i10, long j10, long j11) {
            long j12 = i(i10).f20508c;
            return j12 == 0 || j10 + j12 < j11;
        }
    }

    public interface x {
        void a(F f10);
    }

    private class y extends j {
        y() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void a() {
            RecyclerView.this.o(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f20320C0.f20413g = true;
            recyclerView.T0(true);
            if (RecyclerView.this.f20386x.p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }
    }

    static {
        Class cls = Integer.TYPE;
        f20312d1 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f20313e1 = new InterpolatorC1684c();
        f20314f1 = new C();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p282s2.a.f46088a);
    }

    private boolean A(int i10, int i11) {
        X(this.f20336K0);
        int[] iArr = this.f20336K0;
        return (iArr[0] == i10 && iArr[1] == i11) ? false : true;
    }

    private void C0(int i10, int i11, MotionEvent motionEvent, int i12) {
        p pVar = this.f20327G;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f20351S) {
            return;
        }
        int[] iArr = this.f20344O0;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zP = pVar.p();
        boolean zQ = this.f20327G.q();
        int i13 = zQ ? (zP ? 1 : 0) | 2 : zP ? 1 : 0;
        float height = motionEvent == null ? getHeight() / 2.0f : motionEvent.getY();
        float width = motionEvent == null ? getWidth() / 2.0f : motionEvent.getX();
        int iY0 = i10 - Y0(i10, height);
        int iZ0 = i11 - Z0(i11, width);
        y1(i13, i12);
        if (I(zP ? iY0 : 0, zQ ? iZ0 : 0, this.f20344O0, this.f20340M0, i12)) {
            int[] iArr2 = this.f20344O0;
            iY0 -= iArr2[0];
            iZ0 -= iArr2[1];
        }
        l1(zP ? iY0 : 0, zQ ? iZ0 : 0, motionEvent, i12);
        e eVar = this.f20316A0;
        if (eVar != null && (iY0 != 0 || iZ0 != 0)) {
            eVar.f(this, iY0, iZ0);
        }
        B1(i12);
    }

    private void D() {
        int i10 = this.f20355U;
        this.f20355U = 0;
        if (i10 == 0 || !w0()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        p355x0.b.b(accessibilityEventObtain, i10);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    private void D1() {
        this.f20391z0.f();
        p pVar = this.f20327G;
        if (pVar != null) {
            pVar.O1();
        }
    }

    private void F() {
        this.f20320C0.a(1);
        T(this.f20320C0);
        this.f20320C0.f20416j = false;
        x1();
        this.f20390z.f();
        K0();
        S0();
        j1();
        B b10 = this.f20320C0;
        b10.f20415i = b10.f20417k && this.f20328G0;
        this.f20328G0 = false;
        this.f20326F0 = false;
        b10.f20414h = b10.f20418l;
        b10.f20412f = this.f20325F.d();
        X(this.f20336K0);
        if (this.f20320C0.f20417k) {
            int iG = this.f20388y.g();
            for (int i10 = 0; i10 < iG; i10++) {
                F fI0 = i0(this.f20388y.f(i10));
                if (!fI0.J() && (!fI0.t() || this.f20325F.h())) {
                    this.f20390z.e(fI0, this.f20369k0.t(this.f20320C0, fI0, m.e(fI0), fI0.o()));
                    if (this.f20320C0.f20415i && fI0.y() && !fI0.v() && !fI0.J() && !fI0.t()) {
                        this.f20390z.c(f0(fI0), fI0);
                    }
                }
            }
        }
        if (this.f20320C0.f20418l) {
            k1();
            B b11 = this.f20320C0;
            boolean z10 = b11.f20413g;
            b11.f20413g = false;
            this.f20327G.b1(this.f20382v, b11);
            this.f20320C0.f20413g = z10;
            for (int i11 = 0; i11 < this.f20388y.g(); i11++) {
                F fI1 = i0(this.f20388y.f(i11));
                if (!fI1.J() && !this.f20390z.i(fI1)) {
                    int iE = m.e(fI1);
                    boolean zP = fI1.p(8192);
                    if (!zP) {
                        iE |= 4096;
                    }
                    m.c cVarT = this.f20369k0.t(this.f20320C0, fI1, iE, fI1.o());
                    if (zP) {
                        V0(fI1, cVarT);
                    } else {
                        this.f20390z.a(fI1, cVarT);
                    }
                }
            }
            s();
        } else {
            s();
        }
        L0();
        A1(false);
        this.f20320C0.f20411e = 2;
    }

    private void G() {
        x1();
        K0();
        this.f20320C0.a(6);
        this.f20386x.j();
        this.f20320C0.f20412f = this.f20325F.d();
        this.f20320C0.f20410d = 0;
        if (this.f20384w != null && this.f20325F.b()) {
            Parcelable parcelable = this.f20384w.f20519v;
            if (parcelable != null) {
                this.f20327G.g1(parcelable);
            }
            this.f20384w = null;
        }
        B b10 = this.f20320C0;
        b10.f20414h = false;
        this.f20327G.b1(this.f20382v, b10);
        B b11 = this.f20320C0;
        b11.f20413g = false;
        b11.f20417k = b11.f20417k && this.f20369k0 != null;
        b11.f20411e = 4;
        L0();
        A1(false);
    }

    private void H() {
        this.f20320C0.a(4);
        x1();
        K0();
        B b10 = this.f20320C0;
        b10.f20411e = 1;
        if (b10.f20417k) {
            for (int iG = this.f20388y.g() - 1; iG >= 0; iG--) {
                F fI0 = i0(this.f20388y.f(iG));
                if (!fI0.J()) {
                    long jF0 = f0(fI0);
                    m.c cVarS = this.f20369k0.s(this.f20320C0, fI0);
                    F fG = this.f20390z.g(jF0);
                    if (fG == null || fG.J()) {
                        this.f20390z.d(fI0, cVarS);
                    } else {
                        boolean zH = this.f20390z.h(fG);
                        boolean zH2 = this.f20390z.h(fI0);
                        if (zH && fG == fI0) {
                            this.f20390z.d(fI0, cVarS);
                        } else {
                            m.c cVarN = this.f20390z.n(fG);
                            this.f20390z.d(fI0, cVarS);
                            m.c cVarM = this.f20390z.m(fI0);
                            if (cVarN == null) {
                                o0(jF0, fI0, fG);
                            } else {
                                m(fG, fI0, cVarN, cVarM, zH, zH2);
                            }
                        }
                    }
                }
            }
            this.f20390z.o(this.f20356U0);
        }
        this.f20327G.p1(this.f20382v);
        B b11 = this.f20320C0;
        b11.f20409c = b11.f20412f;
        this.f20360b0 = false;
        this.f20361c0 = false;
        b11.f20417k = false;
        b11.f20418l = false;
        this.f20327G.f20482h = false;
        ArrayList<F> arrayList = this.f20382v.f20511b;
        if (arrayList != null) {
            arrayList.clear();
        }
        p pVar = this.f20327G;
        if (pVar.f20488n) {
            pVar.f20487m = 0;
            pVar.f20488n = false;
            this.f20382v.P();
        }
        this.f20327G.c1(this.f20320C0);
        L0();
        A1(false);
        this.f20390z.f();
        int[] iArr = this.f20336K0;
        if (A(iArr[0], iArr[1])) {
            L(0, 0);
        }
        W0();
        h1();
    }

    private boolean N(MotionEvent motionEvent) {
        t tVar = this.f20337L;
        if (tVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return W(motionEvent);
        }
        tVar.a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f20337L = null;
        }
        return true;
    }

    private void N0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f20371m0) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f20371m0 = motionEvent.getPointerId(i10);
            int x10 = (int) (motionEvent.getX(i10) + 0.5f);
            this.f20376q0 = x10;
            this.f20373o0 = x10;
            int y10 = (int) (motionEvent.getY(i10) + 0.5f);
            this.f20377r0 = y10;
            this.f20374p0 = y10;
        }
    }

    private boolean R0() {
        return this.f20369k0 != null && this.f20327G.P1();
    }

    private void S0() {
        boolean z10;
        if (this.f20360b0) {
            this.f20386x.u();
            if (this.f20361c0) {
                this.f20327G.W0(this);
            }
        }
        if (R0()) {
            this.f20386x.s();
        } else {
            this.f20386x.j();
        }
        boolean z11 = this.f20326F0 || this.f20328G0;
        this.f20320C0.f20417k = this.f20345P && this.f20369k0 != null && ((z10 = this.f20360b0) || z11 || this.f20327G.f20482h) && (!z10 || this.f20325F.h());
        B b10 = this.f20320C0;
        b10.f20418l = b10.f20417k && z11 && !this.f20360b0 && R0();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    private void U0(float f10, float f11, float f12, float f13) {
        boolean z10;
        boolean z11 = true;
        if (f11 >= 0.0f) {
            if (f11 > 0.0f) {
                Q();
                androidx.core.widget.d.d(this.f20367i0, f11 / getWidth(), f12 / getHeight());
            } else {
                z10 = false;
            }
            if (f13 < 0.0f) {
                R();
                androidx.core.widget.d.d(this.f20366h0, (-f13) / getHeight(), f10 / getWidth());
            } else if (f13 > 0.0f) {
                O();
                androidx.core.widget.d.d(this.f20368j0, f13 / getHeight(), 1.0f - (f10 / getWidth()));
            } else {
                z11 = z10;
            }
            if (z11 && f11 == 0.0f && f13 == 0.0f) {
                return;
            }
            C1382f0.e0(this);
        }
        P();
        androidx.core.widget.d.d(this.f20365g0, (-f11) / getWidth(), 1.0f - (f12 / getHeight()));
        z10 = true;
        if (f13 < 0.0f) {
            R();
            androidx.core.widget.d.d(this.f20366h0, (-f13) / getHeight(), f10 / getWidth());
        } else if (f13 > 0.0f) {
            O();
            androidx.core.widget.d.d(this.f20368j0, f13 / getHeight(), 1.0f - (f10 / getWidth()));
        } else {
            z11 = z10;
        }
        if (z11) {
        }
        C1382f0.e0(this);
    }

    private boolean W(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f20335K.size();
        for (int i10 = 0; i10 < size; i10++) {
            t tVar = this.f20335K.get(i10);
            if (tVar.b(this, motionEvent) && action != 3) {
                this.f20337L = tVar;
                return true;
            }
        }
        return false;
    }

    private void W0() {
        View viewFindViewById;
        if (!this.f20389y0 || this.f20325F == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!f20311c1 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f20388y.n(focusedChild)) {
                    return;
                }
            } else if (this.f20388y.g() == 0) {
                requestFocus();
                return;
            }
        }
        View viewZ = null;
        F fB0 = (this.f20320C0.f20420n == -1 || !this.f20325F.h()) ? null : b0(this.f20320C0.f20420n);
        if (fB0 != null && !this.f20388y.n(fB0.f20432a) && fB0.f20432a.hasFocusable()) {
            viewZ = fB0.f20432a;
        } else if (this.f20388y.g() > 0) {
            viewZ = Z();
        }
        if (viewZ != null) {
            int i10 = this.f20320C0.f20421o;
            if (i10 != -1 && (viewFindViewById = viewZ.findViewById(i10)) != null && viewFindViewById.isFocusable()) {
                viewZ = viewFindViewById;
            }
            viewZ.requestFocus();
        }
    }

    private void X(int[] iArr) {
        int iG = this.f20388y.g();
        if (iG == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = Integer.MAX_VALUE;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < iG; i12++) {
            F fI0 = i0(this.f20388y.f(i12));
            if (!fI0.J()) {
                int iM = fI0.m();
                if (iM < i10) {
                    i10 = iM;
                }
                if (iM > i11) {
                    i11 = iM;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    private void X0() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f20365g0;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f20365g0.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.f20366h0;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f20366h0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f20367i0;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f20367i0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f20368j0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f20368j0.isFinished();
        }
        if (zIsFinished) {
            C1382f0.e0(this);
        }
    }

    static RecyclerView Y(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView recyclerViewY = Y(viewGroup.getChildAt(i10));
            if (recyclerViewY != null) {
                return recyclerViewY;
            }
        }
        return null;
    }

    private int Y0(int i10, float f10) {
        float height = f10 / getHeight();
        float width = i10 / getWidth();
        EdgeEffect edgeEffect = this.f20365g0;
        float f11 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f20367i0;
            if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.f20367i0.onRelease();
                } else {
                    float fD = androidx.core.widget.d.d(this.f20367i0, width, height);
                    if (androidx.core.widget.d.b(this.f20367i0) == 0.0f) {
                        this.f20367i0.onRelease();
                    }
                    f11 = fD;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.f20365g0.onRelease();
            } else {
                float f12 = -androidx.core.widget.d.d(this.f20365g0, -width, 1.0f - height);
                if (androidx.core.widget.d.b(this.f20365g0) == 0.0f) {
                    this.f20365g0.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getWidth());
    }

    private View Z() {
        F fA0;
        B b10 = this.f20320C0;
        int i10 = b10.f20419m;
        if (i10 == -1) {
            i10 = 0;
        }
        int iB = b10.b();
        for (int i11 = i10; i11 < iB; i11++) {
            F fA1 = a0(i11);
            if (fA1 == null) {
                break;
            }
            if (fA1.f20432a.hasFocusable()) {
                return fA1.f20432a;
            }
        }
        int iMin = Math.min(iB, i10);
        do {
            iMin--;
            if (iMin < 0 || (fA0 = a0(iMin)) == null) {
                return null;
            }
        } while (!fA0.f20432a.hasFocusable());
        return fA0.f20432a;
    }

    private int Z0(int i10, float f10) {
        float width = f10 / getWidth();
        float height = i10 / getHeight();
        EdgeEffect edgeEffect = this.f20366h0;
        float f11 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f20368j0;
            if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.f20368j0.onRelease();
                } else {
                    float fD = androidx.core.widget.d.d(this.f20368j0, height, 1.0f - width);
                    if (androidx.core.widget.d.b(this.f20368j0) == 0.0f) {
                        this.f20368j0.onRelease();
                    }
                    f11 = fD;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.f20366h0.onRelease();
            } else {
                float f12 = -androidx.core.widget.d.d(this.f20366h0, -height, width);
                if (androidx.core.widget.d.b(this.f20366h0) == 0.0f) {
                    this.f20366h0.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getHeight());
    }

    private void g(F f10) {
        View view = f10.f20432a;
        boolean z10 = view.getParent() == this;
        this.f20382v.O(h0(view));
        if (f10.x()) {
            this.f20388y.c(view, -1, view.getLayoutParams(), true);
        } else if (z10) {
            this.f20388y.k(view);
        } else {
            this.f20388y.b(view, true);
        }
    }

    private void g1(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f20319C.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof q) {
            q qVar = (q) layoutParams;
            if (!qVar.f20501c) {
                Rect rect = qVar.f20500b;
                Rect rect2 = this.f20319C;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f20319C);
            offsetRectIntoDescendantCoords(view, this.f20319C);
        }
        this.f20327G.w1(this, view, this.f20319C, !this.f20345P, view2 == null);
    }

    private I getScrollingChildHelper() {
        if (this.f20338L0 == null) {
            this.f20338L0 = new I(this);
        }
        return this.f20338L0;
    }

    private void h1() {
        B b10 = this.f20320C0;
        b10.f20420n = -1L;
        b10.f20419m = -1;
        b10.f20421o = -1;
    }

    static F i0(View view) {
        if (view == null) {
            return null;
        }
        return ((q) view.getLayoutParams()).f20499a;
    }

    private void i1() {
        VelocityTracker velocityTracker = this.f20372n0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        B1(0);
        X0();
    }

    static void j0(View view, Rect rect) {
        q qVar = (q) view.getLayoutParams();
        Rect rect2 = qVar.f20500b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) qVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) qVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) qVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin);
    }

    private void j1() {
        int iJ;
        View focusedChild = (this.f20389y0 && hasFocus() && this.f20325F != null) ? getFocusedChild() : null;
        F fV = focusedChild != null ? V(focusedChild) : null;
        if (fV == null) {
            h1();
            return;
        }
        this.f20320C0.f20420n = this.f20325F.h() ? fV.k() : -1L;
        B b10 = this.f20320C0;
        if (this.f20360b0) {
            iJ = -1;
        } else {
            iJ = fV.v() ? fV.f20435d : fV.j();
        }
        b10.f20419m = iJ;
        this.f20320C0.f20421o = k0(fV.f20432a);
    }

    private int k0(View view) {
        int id2 = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id2 = view.getId();
            }
        }
        return id2;
    }

    private String l0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private void m(F f10, F f11, m.c cVar, m.c cVar2, boolean z10, boolean z11) {
        f10.G(false);
        if (z10) {
            g(f10);
        }
        if (f10 != f11) {
            if (z11) {
                g(f11);
            }
            f10.f20439h = f11;
            g(f10);
            this.f20382v.O(f10);
            f11.G(false);
            f11.f20440i = f10;
        }
        if (this.f20369k0.b(f10, f11, cVar, cVar2)) {
            Q0();
        }
    }

    private float n0(int i10) {
        double dLog = Math.log((Math.abs(i10) * 0.35f) / (this.f20375q * 0.015f));
        float f10 = f20305W0;
        return (float) (((double) (this.f20375q * 0.015f)) * Math.exp((((double) f10) / (((double) f10) - 1.0d)) * dLog));
    }

    private void o0(long j10, F f10, F f11) {
        int iG = this.f20388y.g();
        for (int i10 = 0; i10 < iG; i10++) {
            F fI0 = i0(this.f20388y.f(i10));
            if (fI0 != f10 && f0(fI0) == j10) {
                h hVar = this.f20325F;
                if (hVar == null || !hVar.h()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + fI0 + " \n View Holder 2:" + f10 + S());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + fI0 + " \n View Holder 2:" + f10 + S());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + f11 + " cannot be found but it is necessary for " + f10 + S());
    }

    private void o1(h<?> hVar, boolean z10, boolean z11) {
        h hVar2 = this.f20325F;
        if (hVar2 != null) {
            hVar2.u(this.f20380u);
            this.f20325F.n(this);
        }
        if (!z10 || z11) {
            a1();
        }
        this.f20386x.u();
        h<?> hVar3 = this.f20325F;
        this.f20325F = hVar;
        if (hVar != null) {
            hVar.s(this.f20380u);
            hVar.j(this);
        }
        p pVar = this.f20327G;
        if (pVar != null) {
            pVar.I0(hVar3, this.f20325F);
        }
        this.f20382v.y(hVar3, this.f20325F, z10);
        this.f20320C0.f20413g = true;
    }

    private void q() {
        i1();
        setScrollState(0);
    }

    private boolean q0() {
        int iG = this.f20388y.g();
        for (int i10 = 0; i10 < iG; i10++) {
            F fI0 = i0(this.f20388y.f(i10));
            if (fI0 != null && !fI0.J() && fI0.y()) {
                return true;
            }
        }
        return false;
    }

    private boolean q1(EdgeEffect edgeEffect, int i10, int i11) {
        if (i10 > 0) {
            return true;
        }
        return n0(-i10) < androidx.core.widget.d.b(edgeEffect) * ((float) i11);
    }

    static void r(F f10) {
        WeakReference<RecyclerView> weakReference = f10.f20433b;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == f10.f20432a) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            f10.f20433b = null;
        }
    }

    @SuppressLint({"InlinedApi"})
    private void s0() {
        if (C1382f0.y(this) == 0) {
            C1382f0.y0(this, 8);
        }
    }

    private void t0() {
        this.f20388y = new b(new C1686e());
    }

    private int v(int i10, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i11) {
        if (i10 > 0 && edgeEffect != null && androidx.core.widget.d.b(edgeEffect) != 0.0f) {
            int iRound = Math.round(((-i11) / 4.0f) * androidx.core.widget.d.d(edgeEffect, ((-i10) * 4.0f) / i11, 0.5f));
            if (iRound != i10) {
                edgeEffect.finish();
            }
            return i10 - iRound;
        }
        if (i10 >= 0 || edgeEffect2 == null || androidx.core.widget.d.b(edgeEffect2) == 0.0f) {
            return i10;
        }
        float f10 = i11;
        int iRound2 = Math.round((f10 / 4.0f) * androidx.core.widget.d.d(edgeEffect2, (i10 * 4.0f) / f10, 0.5f));
        if (iRound2 != i10) {
            edgeEffect2.finish();
        }
        return i10 - iRound2;
    }

    private void y(Context context, String str, AttributeSet attributeSet, int i10, int i11) {
        Constructor constructor;
        Object[] objArr;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strL0 = l0(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strL0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(p.class);
                try {
                    constructor = clsAsSubclass.getConstructor(f20312d1);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i10), Integer.valueOf(i11)};
                } catch (NoSuchMethodException e10) {
                    try {
                        constructor = clsAsSubclass.getConstructor(new Class[0]);
                        objArr = null;
                    } catch (NoSuchMethodException e11) {
                        e11.initCause(e10);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strL0, e11);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((p) constructor.newInstance(objArr));
            } catch (ClassCastException e12) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strL0, e12);
            } catch (ClassNotFoundException e13) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strL0, e13);
            } catch (IllegalAccessException e14) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strL0, e14);
            } catch (InstantiationException e15) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strL0, e15);
            } catch (InvocationTargetException e16) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strL0, e16);
            }
        }
    }

    private boolean y0(View view, View view2, int i10) {
        int i11;
        if (view2 == null || view2 == this || view2 == view || U(view2) == null) {
            return false;
        }
        if (view == null || U(view) == null) {
            return true;
        }
        this.f20319C.set(0, 0, view.getWidth(), view.getHeight());
        this.f20321D.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f20319C);
        offsetDescendantRectToMyCoords(view2, this.f20321D);
        byte b10 = -1;
        int i12 = this.f20327G.d0() == 1 ? -1 : 1;
        Rect rect = this.f20319C;
        int i13 = rect.left;
        Rect rect2 = this.f20321D;
        int i14 = rect2.left;
        if ((i13 < i14 || rect.right <= i14) && rect.right < rect2.right) {
            i11 = 1;
        } else {
            int i15 = rect.right;
            int i16 = rect2.right;
            i11 = ((i15 > i16 || i13 >= i16) && i13 > i14) ? -1 : 0;
        }
        int i17 = rect.top;
        int i18 = rect2.top;
        if ((i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom) {
            b10 = 1;
        } else {
            int i19 = rect.bottom;
            int i20 = rect2.bottom;
            if ((i19 <= i20 && i17 < i20) || i17 <= i18) {
                b10 = 0;
            }
        }
        if (i10 == 1) {
            return b10 < 0 || (b10 == 0 && i11 * i12 < 0);
        }
        if (i10 == 2) {
            return b10 > 0 || (b10 == 0 && i11 * i12 > 0);
        }
        if (i10 == 17) {
            return i11 < 0;
        }
        if (i10 == 33) {
            return b10 < 0;
        }
        if (i10 == 66) {
            return i11 > 0;
        }
        if (i10 == 130) {
            return b10 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i10 + S());
    }

    private boolean z1(MotionEvent motionEvent) {
        boolean z10;
        EdgeEffect edgeEffect = this.f20365g0;
        if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
            z10 = false;
        } else {
            androidx.core.widget.d.d(this.f20365g0, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
            z10 = true;
        }
        EdgeEffect edgeEffect2 = this.f20367i0;
        if (edgeEffect2 != null && androidx.core.widget.d.b(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
            androidx.core.widget.d.d(this.f20367i0, 0.0f, motionEvent.getY() / getHeight());
            z10 = true;
        }
        EdgeEffect edgeEffect3 = this.f20366h0;
        if (edgeEffect3 != null && androidx.core.widget.d.b(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
            androidx.core.widget.d.d(this.f20366h0, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        }
        EdgeEffect edgeEffect4 = this.f20368j0;
        if (edgeEffect4 == null || androidx.core.widget.d.b(edgeEffect4) == 0.0f || canScrollVertically(1)) {
            return z10;
        }
        androidx.core.widget.d.d(this.f20368j0, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    void A0() {
        int iJ = this.f20388y.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            ((q) this.f20388y.i(i10).getLayoutParams()).f20501c = true;
        }
        this.f20382v.s();
    }

    void A1(boolean z10) {
        if (this.f20347Q < 1) {
            this.f20347Q = 1;
        }
        if (!z10 && !this.f20351S) {
            this.f20349R = false;
        }
        if (this.f20347Q == 1) {
            if (z10 && this.f20349R && !this.f20351S && this.f20327G != null && this.f20325F != null) {
                E();
            }
            if (!this.f20351S) {
                this.f20349R = false;
            }
        }
        this.f20347Q--;
    }

    void B(View view) {
        F fI0 = i0(view);
        I0(view);
        h hVar = this.f20325F;
        if (hVar != null && fI0 != null) {
            hVar.p(fI0);
        }
        List<r> list = this.f20359a0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f20359a0.get(size).b(view);
            }
        }
    }

    void B0() {
        int iJ = this.f20388y.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            F fI0 = i0(this.f20388y.i(i10));
            if (fI0 != null && !fI0.J()) {
                fI0.b(6);
            }
        }
        A0();
        this.f20382v.t();
    }

    public void B1(int i10) {
        getScrollingChildHelper().r(i10);
    }

    void C(View view) {
        F fI0 = i0(view);
        J0(view);
        h hVar = this.f20325F;
        if (hVar != null && fI0 != null) {
            hVar.q(fI0);
        }
        List<r> list = this.f20359a0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f20359a0.get(size).a(view);
            }
        }
    }

    public void C1() {
        setScrollState(0);
        D1();
    }

    public void D0(int i10) {
        int iG = this.f20388y.g();
        for (int i11 = 0; i11 < iG; i11++) {
            this.f20388y.f(i11).offsetLeftAndRight(i10);
        }
    }

    void E() {
        if (this.f20325F == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f20327G == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.f20320C0.f20416j = false;
        boolean z10 = this.f20350R0 && !(this.f20352S0 == getWidth() && this.f20354T0 == getHeight());
        this.f20352S0 = 0;
        this.f20354T0 = 0;
        this.f20350R0 = false;
        if (this.f20320C0.f20411e == 1) {
            F();
            this.f20327G.D1(this);
            G();
        } else if (this.f20386x.q() || z10 || this.f20327G.s0() != getWidth() || this.f20327G.b0() != getHeight()) {
            this.f20327G.D1(this);
            G();
        } else {
            this.f20327G.D1(this);
        }
        H();
    }

    public void E0(int i10) {
        int iG = this.f20388y.g();
        for (int i11 = 0; i11 < iG; i11++) {
            this.f20388y.f(i11).offsetTopAndBottom(i10);
        }
    }

    void E1(int i10, int i11, Object obj) {
        int i12;
        int iJ = this.f20388y.j();
        int i13 = i10 + i11;
        for (int i14 = 0; i14 < iJ; i14++) {
            View viewI = this.f20388y.i(i14);
            F fI0 = i0(viewI);
            if (fI0 != null && !fI0.J() && (i12 = fI0.f20434c) >= i10 && i12 < i13) {
                fI0.b(2);
                fI0.a(obj);
                ((q) viewI.getLayoutParams()).f20501c = true;
            }
        }
        this.f20382v.R(i10, i11);
    }

    void F0(int i10, int i11) {
        int iJ = this.f20388y.j();
        for (int i12 = 0; i12 < iJ; i12++) {
            F fI0 = i0(this.f20388y.i(i12));
            if (fI0 != null && !fI0.J() && fI0.f20434c >= i10) {
                fI0.A(i11, false);
                this.f20320C0.f20413g = true;
            }
        }
        this.f20382v.v(i10, i11);
        requestLayout();
    }

    void G0(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int iJ = this.f20388y.j();
        if (i10 < i11) {
            i14 = -1;
            i13 = i10;
            i12 = i11;
        } else {
            i12 = i10;
            i13 = i11;
            i14 = 1;
        }
        for (int i16 = 0; i16 < iJ; i16++) {
            F fI0 = i0(this.f20388y.i(i16));
            if (fI0 != null && (i15 = fI0.f20434c) >= i13 && i15 <= i12) {
                if (i15 == i10) {
                    fI0.A(i11 - i10, false);
                } else {
                    fI0.A(i14, false);
                }
                this.f20320C0.f20413g = true;
            }
        }
        this.f20382v.w(i10, i11);
        requestLayout();
    }

    void H0(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        int iJ = this.f20388y.j();
        for (int i13 = 0; i13 < iJ; i13++) {
            F fI0 = i0(this.f20388y.i(i13));
            if (fI0 != null && !fI0.J()) {
                int i14 = fI0.f20434c;
                if (i14 >= i12) {
                    fI0.A(-i11, z10);
                    this.f20320C0.f20413g = true;
                } else if (i14 >= i10) {
                    fI0.i(i10 - 1, -i11, z10);
                    this.f20320C0.f20413g = true;
                }
            }
        }
        this.f20382v.x(i10, i11, z10);
        requestLayout();
    }

    public boolean I(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return getScrollingChildHelper().d(i10, i11, iArr, iArr2, i12);
    }

    public final void J(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        getScrollingChildHelper().e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    void K(int i10) {
        p pVar = this.f20327G;
        if (pVar != null) {
            pVar.i1(i10);
        }
        O0(i10);
        u uVar = this.f20322D0;
        if (uVar != null) {
            uVar.a(this, i10);
        }
        List<u> list = this.f20324E0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f20324E0.get(size).a(this, i10);
            }
        }
    }

    void K0() {
        this.f20362d0++;
    }

    void L(int i10, int i11) {
        this.f20363e0++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        P0(i10, i11);
        u uVar = this.f20322D0;
        if (uVar != null) {
            uVar.b(this, i10, i11);
        }
        List<u> list = this.f20324E0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f20324E0.get(size).b(this, i10, i11);
            }
        }
        this.f20363e0--;
    }

    void L0() {
        M0(true);
    }

    void M() {
        int i10;
        for (int size = this.f20346P0.size() - 1; size >= 0; size--) {
            F f10 = this.f20346P0.get(size);
            if (f10.f20432a.getParent() == this && !f10.J() && (i10 = f10.f20448q) != -1) {
                C1382f0.w0(f10.f20432a, i10);
                f10.f20448q = -1;
            }
        }
        this.f20346P0.clear();
    }

    void M0(boolean z10) {
        int i10 = this.f20362d0 - 1;
        this.f20362d0 = i10;
        if (i10 < 1) {
            this.f20362d0 = 0;
            if (z10) {
                D();
                M();
            }
        }
    }

    void O() {
        if (this.f20368j0 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f20364f0.a(this, 3);
        this.f20368j0 = edgeEffectA;
        if (this.f20315A) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void P() {
        if (this.f20365g0 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f20364f0.a(this, 0);
        this.f20365g0 = edgeEffectA;
        if (this.f20315A) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void Q() {
        if (this.f20367i0 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f20364f0.a(this, 2);
        this.f20367i0 = edgeEffectA;
        if (this.f20315A) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void Q0() {
        if (this.f20332I0 || !this.f20339M) {
            return;
        }
        C1382f0.f0(this, this.f20348Q0);
        this.f20332I0 = true;
    }

    void R() {
        if (this.f20366h0 != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.f20364f0.a(this, 1);
        this.f20366h0 = edgeEffectA;
        if (this.f20315A) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    String S() {
        return " " + super.toString() + ", adapter:" + this.f20325F + ", layout:" + this.f20327G + ", context:" + getContext();
    }

    final void T(B b10) {
        if (getScrollState() != 2) {
            b10.f20422p = 0;
            b10.f20423q = 0;
        } else {
            OverScroller overScroller = this.f20391z0.f20426v;
            b10.f20422p = overScroller.getFinalX() - overScroller.getCurrX();
            b10.f20423q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    void T0(boolean z10) {
        this.f20361c0 = z10 | this.f20361c0;
        this.f20360b0 = true;
        B0();
    }

    public View U(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public F V(View view) {
        View viewU = U(view);
        if (viewU == null) {
            return null;
        }
        return h0(viewU);
    }

    void V0(F f10, m.c cVar) {
        f10.F(0, 8192);
        if (this.f20320C0.f20415i && f10.y() && !f10.v() && !f10.J()) {
            this.f20390z.c(f0(f10), f10);
        }
        this.f20390z.e(f10, cVar);
    }

    void a(int i10, int i11) {
        if (i10 < 0) {
            P();
            if (this.f20365g0.isFinished()) {
                this.f20365g0.onAbsorb(-i10);
            }
        } else if (i10 > 0) {
            Q();
            if (this.f20367i0.isFinished()) {
                this.f20367i0.onAbsorb(i10);
            }
        }
        if (i11 < 0) {
            R();
            if (this.f20366h0.isFinished()) {
                this.f20366h0.onAbsorb(-i11);
            }
        } else if (i11 > 0) {
            O();
            if (this.f20368j0.isFinished()) {
                this.f20368j0.onAbsorb(i11);
            }
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        C1382f0.e0(this);
    }

    public F a0(int i10) {
        F f10 = null;
        if (this.f20360b0) {
            return null;
        }
        int iJ = this.f20388y.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            F fI0 = i0(this.f20388y.i(i11));
            if (fI0 != null && !fI0.v() && e0(fI0) == i10) {
                if (!this.f20388y.n(fI0.f20432a)) {
                    return fI0;
                }
                f10 = fI0;
            }
        }
        return f10;
    }

    void a1() {
        m mVar = this.f20369k0;
        if (mVar != null) {
            mVar.k();
        }
        p pVar = this.f20327G;
        if (pVar != null) {
            pVar.o1(this.f20382v);
            this.f20327G.p1(this.f20382v);
        }
        this.f20382v.c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        p pVar = this.f20327G;
        if (pVar == null || !pVar.J0(this, arrayList, i10, i11)) {
            super.addFocusables(arrayList, i10, i11);
        }
    }

    public F b0(long j10) {
        h hVar = this.f20325F;
        F f10 = null;
        if (hVar != null && hVar.h()) {
            int iJ = this.f20388y.j();
            for (int i10 = 0; i10 < iJ; i10++) {
                F fI0 = i0(this.f20388y.i(i10));
                if (fI0 != null && !fI0.v() && fI0.k() == j10) {
                    if (!this.f20388y.n(fI0.f20432a)) {
                        return fI0;
                    }
                    f10 = fI0;
                }
            }
        }
        return f10;
    }

    boolean b1(View view) {
        x1();
        boolean zR = this.f20388y.r(view);
        if (zR) {
            F fI0 = i0(view);
            this.f20382v.O(fI0);
            this.f20382v.H(fI0);
        }
        A1(!zR);
        return zR;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    F c0(int i10, boolean z10) {
        int iJ = this.f20388y.j();
        F f10 = null;
        for (int i11 = 0; i11 < iJ; i11++) {
            F fI0 = i0(this.f20388y.i(i11));
            if (fI0 != null && !fI0.v()) {
                if (z10) {
                    if (fI0.f20434c != i10) {
                        continue;
                    } else {
                        if (this.f20388y.n(fI0.f20432a)) {
                            return fI0;
                        }
                        f10 = fI0;
                    }
                } else if (fI0.m() != i10) {
                    continue;
                } else {
                    if (this.f20388y.n(fI0.f20432a)) {
                        return fI0;
                    }
                    f10 = fI0;
                }
            }
        }
        return f10;
    }

    public void c1(o oVar) {
        p pVar = this.f20327G;
        if (pVar != null) {
            pVar.l("Cannot remove item decoration during a scroll  or layout");
        }
        this.f20333J.remove(oVar);
        if (this.f20333J.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        A0();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof q) && this.f20327G.r((q) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        p pVar = this.f20327G;
        if (pVar != null && pVar.p()) {
            return this.f20327G.v(this.f20320C0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        p pVar = this.f20327G;
        if (pVar != null && pVar.p()) {
            return this.f20327G.w(this.f20320C0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        p pVar = this.f20327G;
        if (pVar != null && pVar.p()) {
            return this.f20327G.x(this.f20320C0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        p pVar = this.f20327G;
        if (pVar != null && pVar.q()) {
            return this.f20327G.y(this.f20320C0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        p pVar = this.f20327G;
        if (pVar != null && pVar.q()) {
            return this.f20327G.z(this.f20320C0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        p pVar = this.f20327G;
        if (pVar != null && pVar.q()) {
            return this.f20327G.A(this.f20320C0);
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean d0(int i10, int i11) {
        int iMax;
        int i12;
        p pVar = this.f20327G;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.f20351S) {
            return false;
        }
        int iP = pVar.p();
        boolean zQ = this.f20327G.q();
        if (iP == 0 || Math.abs(i10) < this.f20381u0) {
            i10 = 0;
        }
        if (!zQ || Math.abs(i11) < this.f20381u0) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return false;
        }
        if (i10 == 0) {
            iMax = 0;
        } else {
            EdgeEffect edgeEffect = this.f20365g0;
            if (edgeEffect == null || androidx.core.widget.d.b(edgeEffect) == 0.0f) {
                EdgeEffect edgeEffect2 = this.f20367i0;
                if (edgeEffect2 == null || androidx.core.widget.d.b(edgeEffect2) == 0.0f) {
                    iMax = 0;
                } else if (q1(this.f20367i0, i10, getWidth())) {
                    this.f20367i0.onAbsorb(i10);
                    i10 = 0;
                }
            } else {
                int i13 = -i10;
                if (q1(this.f20365g0, i13, getWidth())) {
                    this.f20365g0.onAbsorb(i13);
                    i10 = 0;
                }
            }
            iMax = i10;
            i10 = 0;
        }
        if (i11 == 0) {
            i12 = i11;
            i11 = 0;
        } else {
            EdgeEffect edgeEffect3 = this.f20366h0;
            if (edgeEffect3 == null || androidx.core.widget.d.b(edgeEffect3) == 0.0f) {
                EdgeEffect edgeEffect4 = this.f20368j0;
                if (edgeEffect4 == null || androidx.core.widget.d.b(edgeEffect4) == 0.0f) {
                    i12 = i11;
                    i11 = 0;
                } else if (q1(this.f20368j0, i11, getHeight())) {
                    this.f20368j0.onAbsorb(i11);
                    i11 = 0;
                }
            } else {
                int i14 = -i11;
                if (q1(this.f20366h0, i14, getHeight())) {
                    this.f20366h0.onAbsorb(i14);
                    i11 = 0;
                }
            }
            i12 = 0;
        }
        if (iMax != 0 || i11 != 0) {
            int i15 = this.f20383v0;
            iMax = Math.max(-i15, Math.min(iMax, i15));
            int i16 = this.f20383v0;
            i11 = Math.max(-i16, Math.min(i11, i16));
            this.f20391z0.b(iMax, i11);
        }
        if (i10 == 0 && i12 == 0) {
            return (iMax == 0 && i11 == 0) ? false : true;
        }
        float f10 = i10;
        float f11 = i12;
        if (!dispatchNestedPreFling(f10, f11)) {
            boolean z10 = iP != 0 || zQ;
            dispatchNestedFling(f10, f11, z10);
            s sVar = this.f20379t0;
            if (sVar != null && sVar.a(i10, i12)) {
                return true;
            }
            if (z10) {
                if (zQ) {
                    iP = (iP == true ? 1 : 0) | 2;
                }
                y1(iP, 1);
                int i17 = this.f20383v0;
                int iMax2 = Math.max(-i17, Math.min(i10, i17));
                int i18 = this.f20383v0;
                this.f20391z0.b(iMax2, Math.max(-i18, Math.min(i12, i18)));
                return true;
            }
        }
        return false;
    }

    public void d1(t tVar) {
        this.f20335K.remove(tVar);
        if (this.f20337L == tVar) {
            this.f20337L = null;
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return getScrollingChildHelper().a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return getScrollingChildHelper().b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return getScrollingChildHelper().f(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z10;
        super.draw(canvas);
        int size = this.f20333J.size();
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            this.f20333J.get(i10).i(canvas, this, this.f20320C0);
        }
        EdgeEffect edgeEffect = this.f20365g0;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z10 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f20315A ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f20365g0;
            z10 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f20366h0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f20315A) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f20366h0;
            z10 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f20367i0;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f20315A ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f20367i0;
            z10 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f20368j0;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f20315A) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f20368j0;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z11 = true;
            }
            z10 |= z11;
            canvas.restoreToCount(iSave4);
        }
        if ((z10 || this.f20369k0 == null || this.f20333J.size() <= 0 || !this.f20369k0.p()) ? z10 : true) {
            C1382f0.e0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    int e0(F f10) {
        if (f10.p(524) || !f10.s()) {
            return -1;
        }
        return this.f20386x.e(f10.f20434c);
    }

    public void e1(u uVar) {
        List<u> list = this.f20324E0;
        if (list != null) {
            list.remove(uVar);
        }
    }

    long f0(F f10) {
        return this.f20325F.h() ? f10.k() : f10.f20434c;
    }

    void f1() {
        F f10;
        int iG = this.f20388y.g();
        for (int i10 = 0; i10 < iG; i10++) {
            View viewF = this.f20388y.f(i10);
            F fH0 = h0(viewF);
            if (fH0 != null && (f10 = fH0.f20440i) != null) {
                View view = f10.f20432a;
                int left = viewF.getLeft();
                int top = viewF.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        View viewN0;
        boolean z10;
        View viewU0 = this.f20327G.U0(view, i10);
        if (viewU0 != null) {
            return viewU0;
        }
        boolean z11 = (this.f20325F == null || this.f20327G == null || x0() || this.f20351S) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z11 && (i10 == 2 || i10 == 1)) {
            if (this.f20327G.q()) {
                int i11 = i10 == 2 ? 130 : 33;
                z10 = focusFinder.findNextFocus(this, view, i11) == null;
                if (f20310b1) {
                    i10 = i11;
                }
            } else {
                z10 = false;
            }
            if (!z10 && this.f20327G.p()) {
                int i12 = (this.f20327G.d0() == 1) ^ (i10 == 2) ? 66 : 17;
                boolean z12 = focusFinder.findNextFocus(this, view, i12) == null;
                if (f20310b1) {
                    i10 = i12;
                }
                z10 = z12;
            }
            if (z10) {
                x();
                if (U(view) == null) {
                    return null;
                }
                x1();
                this.f20327G.N0(view, i10, this.f20382v, this.f20320C0);
                A1(false);
            }
            viewN0 = focusFinder.findNextFocus(this, view, i10);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i10);
            if (viewFindNextFocus == null && z11) {
                x();
                if (U(view) == null) {
                    return null;
                }
                x1();
                viewN0 = this.f20327G.N0(view, i10, this.f20382v, this.f20320C0);
                A1(false);
            } else {
                viewN0 = viewFindNextFocus;
            }
        }
        if (viewN0 == null || viewN0.hasFocusable()) {
            return y0(view, viewN0, i10) ? viewN0 : super.focusSearch(view, i10);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i10);
        }
        g1(viewN0, null);
        return view;
    }

    public int g0(View view) {
        F fI0 = i0(view);
        if (fI0 != null) {
            return fI0.m();
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        p pVar = this.f20327G;
        if (pVar != null) {
            return pVar.I();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + S());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        p pVar = this.f20327G;
        if (pVar != null) {
            return pVar.J(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + S());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public h getAdapter() {
        return this.f20325F;
    }

    @Override // android.view.View
    public int getBaseline() {
        p pVar = this.f20327G;
        return pVar != null ? pVar.L() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        return super.getChildDrawingOrder(i10, i11);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f20315A;
    }

    public androidx.recyclerview.widget.k getCompatAccessibilityDelegate() {
        return this.f20334J0;
    }

    public l getEdgeEffectFactory() {
        return this.f20364f0;
    }

    public m getItemAnimator() {
        return this.f20369k0;
    }

    public int getItemDecorationCount() {
        return this.f20333J.size();
    }

    public p getLayoutManager() {
        return this.f20327G;
    }

    public int getMaxFlingVelocity() {
        return this.f20383v0;
    }

    public int getMinFlingVelocity() {
        return this.f20381u0;
    }

    long getNanoTime() {
        if (f20309a1) {
            return System.nanoTime();
        }
        return 0L;
    }

    public s getOnFlingListener() {
        return this.f20379t0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f20389y0;
    }

    public v getRecycledViewPool() {
        return this.f20382v.i();
    }

    public int getScrollState() {
        return this.f20370l0;
    }

    public void h(o oVar) {
        i(oVar, -1);
    }

    public F h0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return i0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().j();
    }

    public void i(o oVar, int i10) {
        p pVar = this.f20327G;
        if (pVar != null) {
            pVar.l("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f20333J.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i10 < 0) {
            this.f20333J.add(oVar);
        } else {
            this.f20333J.add(i10, oVar);
        }
        A0();
        requestLayout();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f20339M;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f20351S;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().l();
    }

    public void j(t tVar) {
        this.f20335K.add(tVar);
    }

    public void k(u uVar) {
        if (this.f20324E0 == null) {
            this.f20324E0 = new ArrayList();
        }
        this.f20324E0.add(uVar);
    }

    void k1() {
        int iJ = this.f20388y.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            F fI0 = i0(this.f20388y.i(i10));
            if (!fI0.J()) {
                fI0.E();
            }
        }
    }

    void l(F f10, m.c cVar, m.c cVar2) {
        f10.G(false);
        if (this.f20369k0.a(f10, cVar, cVar2)) {
            Q0();
        }
    }

    boolean l1(int i10, int i11, MotionEvent motionEvent, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        x();
        if (this.f20325F != null) {
            int[] iArr = this.f20344O0;
            iArr[0] = 0;
            iArr[1] = 0;
            m1(i10, i11, iArr);
            int[] iArr2 = this.f20344O0;
            int i17 = iArr2[0];
            int i18 = iArr2[1];
            i13 = i18;
            i14 = i17;
            i15 = i10 - i17;
            i16 = i11 - i18;
        } else {
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
        }
        if (!this.f20333J.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f20344O0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        J(i14, i13, i15, i16, this.f20340M0, i12, iArr3);
        int[] iArr4 = this.f20344O0;
        int i19 = iArr4[0];
        int i20 = i15 - i19;
        int i21 = iArr4[1];
        int i22 = i16 - i21;
        boolean z10 = (i19 == 0 && i21 == 0) ? false : true;
        int i23 = this.f20376q0;
        int[] iArr5 = this.f20340M0;
        int i24 = iArr5[0];
        this.f20376q0 = i23 - i24;
        int i25 = this.f20377r0;
        int i26 = iArr5[1];
        this.f20377r0 = i25 - i26;
        int[] iArr6 = this.f20342N0;
        iArr6[0] = iArr6[0] + i24;
        iArr6[1] = iArr6[1] + i26;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !G.a(motionEvent, 8194)) {
                U0(motionEvent.getX(), i20, motionEvent.getY(), i22);
            }
            t(i10, i11);
        }
        if (i14 != 0 || i13 != 0) {
            L(i14, i13);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z10 && i14 == 0 && i13 == 0) ? false : true;
    }

    Rect m0(View view) {
        q qVar = (q) view.getLayoutParams();
        if (!qVar.f20501c) {
            return qVar.f20500b;
        }
        if (this.f20320C0.e() && (qVar.b() || qVar.d())) {
            return qVar.f20500b;
        }
        Rect rect = qVar.f20500b;
        rect.set(0, 0, 0, 0);
        int size = this.f20333J.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f20319C.set(0, 0, 0, 0);
            this.f20333J.get(i10).e(this.f20319C, view, this, this.f20320C0);
            int i11 = rect.left;
            Rect rect2 = this.f20319C;
            rect.left = i11 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        qVar.f20501c = false;
        return rect;
    }

    void m1(int i10, int i11, int[] iArr) {
        x1();
        K0();
        androidx.core.os.l.a("RV Scroll");
        T(this.f20320C0);
        int iA1 = i10 != 0 ? this.f20327G.A1(i10, this.f20382v, this.f20320C0) : 0;
        int iC1 = i11 != 0 ? this.f20327G.C1(i11, this.f20382v, this.f20320C0) : 0;
        androidx.core.os.l.b();
        f1();
        L0();
        A1(false);
        if (iArr != null) {
            iArr[0] = iA1;
            iArr[1] = iC1;
        }
    }

    void n(F f10, m.c cVar, m.c cVar2) {
        g(f10);
        f10.G(false);
        if (this.f20369k0.c(f10, cVar, cVar2)) {
            Q0();
        }
    }

    public void n1(int i10) {
        if (this.f20351S) {
            return;
        }
        C1();
        p pVar = this.f20327G;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            pVar.B1(i10);
            awakenScrollBars();
        }
    }

    void o(String str) {
        if (x0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + S());
        }
        if (this.f20363e0 > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + S()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.f20362d0 = 0;
        this.f20339M = true;
        this.f20345P = this.f20345P && !isLayoutRequested();
        this.f20382v.z();
        p pVar = this.f20327G;
        if (pVar != null) {
            pVar.E(this);
        }
        this.f20332I0 = false;
        if (f20309a1) {
            ThreadLocal<e> threadLocal = e.f20680x;
            e eVar = threadLocal.get();
            this.f20316A0 = eVar;
            if (eVar == null) {
                this.f20316A0 = new e();
                Display displayT = C1382f0.t(this);
                if (isInEditMode() || displayT == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayT.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                e eVar2 = this.f20316A0;
                eVar2.f20684v = (long) (1.0E9f / refreshRate);
                threadLocal.set(eVar2);
            }
            this.f20316A0.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        e eVar;
        super.onDetachedFromWindow();
        m mVar = this.f20369k0;
        if (mVar != null) {
            mVar.k();
        }
        C1();
        this.f20339M = false;
        p pVar = this.f20327G;
        if (pVar != null) {
            pVar.F(this, this.f20382v);
        }
        this.f20346P0.clear();
        removeCallbacks(this.f20348Q0);
        this.f20390z.j();
        this.f20382v.A();
        H0.a.b(this);
        if (!f20309a1 || (eVar = this.f20316A0) == null) {
            return;
        }
        eVar.j(this);
        this.f20316A0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f20333J.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f20333J.get(i10).g(canvas, this, this.f20320C0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f10;
        float axisValue;
        if (this.f20327G != null && !this.f20351S && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f10 = this.f20327G.q() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f20327G.p() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f20327G.q()) {
                    f10 = -axisValue2;
                } else if (this.f20327G.p()) {
                    axisValue = axisValue2;
                    f10 = 0.0f;
                } else {
                    f10 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f10 = 0.0f;
                axisValue = 0.0f;
            }
            if (f10 != 0.0f || axisValue != 0.0f) {
                C0((int) (axisValue * this.f20385w0), (int) (f10 * this.f20387x0), motionEvent, 1);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.f20351S) {
            return false;
        }
        this.f20337L = null;
        if (W(motionEvent)) {
            q();
            return true;
        }
        p pVar = this.f20327G;
        if (pVar == null) {
            return false;
        }
        boolean zP = pVar.p();
        boolean zQ = this.f20327G.q();
        if (this.f20372n0 == null) {
            this.f20372n0 = VelocityTracker.obtain();
        }
        this.f20372n0.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f20353T) {
                this.f20353T = false;
            }
            this.f20371m0 = motionEvent.getPointerId(0);
            int x10 = (int) (motionEvent.getX() + 0.5f);
            this.f20376q0 = x10;
            this.f20373o0 = x10;
            int y10 = (int) (motionEvent.getY() + 0.5f);
            this.f20377r0 = y10;
            this.f20374p0 = y10;
            if (z1(motionEvent) || this.f20370l0 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                B1(1);
            }
            int[] iArr = this.f20342N0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i10 = zP;
            if (zQ) {
                i10 = (zP ? 1 : 0) | 2;
            }
            y1(i10, 0);
        } else if (actionMasked == 1) {
            this.f20372n0.clear();
            B1(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f20371m0);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f20371m0 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x11 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y11 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f20370l0 != 1) {
                int i11 = x11 - this.f20373o0;
                int i12 = y11 - this.f20374p0;
                if (!zP || Math.abs(i11) <= this.f20378s0) {
                    z10 = false;
                } else {
                    this.f20376q0 = x11;
                    z10 = true;
                }
                if (zQ && Math.abs(i12) > this.f20378s0) {
                    this.f20377r0 = y11;
                    z10 = true;
                }
                if (z10) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            q();
        } else if (actionMasked == 5) {
            this.f20371m0 = motionEvent.getPointerId(actionIndex);
            int x12 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f20376q0 = x12;
            this.f20373o0 = x12;
            int y12 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f20377r0 = y12;
            this.f20374p0 = y12;
        } else if (actionMasked == 6) {
            N0(motionEvent);
        }
        return this.f20370l0 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        androidx.core.os.l.a("RV OnLayout");
        E();
        androidx.core.os.l.b();
        this.f20345P = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        p pVar = this.f20327G;
        if (pVar == null) {
            z(i10, i11);
            return;
        }
        boolean z10 = false;
        if (pVar.w0()) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f20327G.d1(this.f20382v, this.f20320C0, i10, i11);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z10 = true;
            }
            this.f20350R0 = z10;
            if (z10 || this.f20325F == null) {
                return;
            }
            if (this.f20320C0.f20411e == 1) {
                F();
            }
            this.f20327G.E1(i10, i11);
            this.f20320C0.f20416j = true;
            G();
            this.f20327G.H1(i10, i11);
            if (this.f20327G.K1()) {
                this.f20327G.E1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f20320C0.f20416j = true;
                G();
                this.f20327G.H1(i10, i11);
            }
            this.f20352S0 = getMeasuredWidth();
            this.f20354T0 = getMeasuredHeight();
            return;
        }
        if (this.f20341N) {
            this.f20327G.d1(this.f20382v, this.f20320C0, i10, i11);
            return;
        }
        if (this.f20357V) {
            x1();
            K0();
            S0();
            L0();
            B b10 = this.f20320C0;
            if (b10.f20418l) {
                b10.f20414h = true;
            } else {
                this.f20386x.j();
                this.f20320C0.f20414h = false;
            }
            this.f20357V = false;
            A1(false);
        } else if (this.f20320C0.f20418l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        h hVar = this.f20325F;
        if (hVar != null) {
            this.f20320C0.f20412f = hVar.d();
        } else {
            this.f20320C0.f20412f = 0;
        }
        x1();
        this.f20327G.d1(this.f20382v, this.f20320C0, i10, i11);
        A1(false);
        this.f20320C0.f20414h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (x0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof z)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        z zVar = (z) parcelable;
        this.f20384w = zVar;
        super.onRestoreInstanceState(zVar.a());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        z zVar = new z(super.onSaveInstanceState());
        z zVar2 = this.f20384w;
        if (zVar2 != null) {
            zVar.b(zVar2);
        } else {
            p pVar = this.f20327G;
            if (pVar != null) {
                zVar.f20519v = pVar.h1();
            } else {
                zVar.f20519v = null;
            }
        }
        return zVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 == i12 && i11 == i13) {
            return;
        }
        v0();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00df A[PHI: r0
      0x00df: PHI (r0v37 int) = (r0v26 int), (r0v41 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i10;
        boolean z10;
        if (this.f20351S || this.f20353T) {
            return false;
        }
        if (N(motionEvent)) {
            q();
            return true;
        }
        p pVar = this.f20327G;
        if (pVar == null) {
            return false;
        }
        boolean zP = pVar.p();
        boolean zQ = this.f20327G.q();
        if (this.f20372n0 == null) {
            this.f20372n0 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f20342N0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.f20342N0;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f20372n0.addMovement(motionEventObtain);
                this.f20372n0.computeCurrentVelocity(1000, this.f20383v0);
                float f10 = zP ? -this.f20372n0.getXVelocity(this.f20371m0) : 0.0f;
                float f11 = zQ ? -this.f20372n0.getYVelocity(this.f20371m0) : 0.0f;
                if ((f10 == 0.0f && f11 == 0.0f) || !d0((int) f10, (int) f11)) {
                    setScrollState(0);
                }
                i1();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f20371m0);
                if (iFindPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f20371m0 + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x10 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y10 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.f20376q0 - x10;
                int iMax2 = this.f20377r0 - y10;
                if (this.f20370l0 != 1) {
                    if (zP) {
                        iMax = iMax > 0 ? Math.max(0, iMax - this.f20378s0) : Math.min(0, iMax + this.f20378s0);
                        if (iMax != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    if (zQ) {
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.f20378s0) : Math.min(0, iMax2 + this.f20378s0);
                        if (iMax2 != 0) {
                            z10 = true;
                        }
                    }
                    if (z10) {
                        setScrollState(1);
                    }
                }
                if (this.f20370l0 == 1) {
                    int[] iArr3 = this.f20344O0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    int iY0 = iMax - Y0(iMax, motionEvent.getY());
                    int iZ0 = iMax2 - Z0(iMax2, motionEvent.getX());
                    if (I(zP ? iY0 : 0, zQ ? iZ0 : 0, this.f20344O0, this.f20340M0, 0)) {
                        int[] iArr4 = this.f20344O0;
                        iY0 -= iArr4[0];
                        iZ0 -= iArr4[1];
                        int[] iArr5 = this.f20342N0;
                        int i11 = iArr5[0];
                        int[] iArr6 = this.f20340M0;
                        iArr5[0] = i11 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int i12 = iZ0;
                    int[] iArr7 = this.f20340M0;
                    this.f20376q0 = x10 - iArr7[0];
                    this.f20377r0 = y10 - iArr7[1];
                    if (l1(zP ? iY0 : 0, zQ ? i12 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    e eVar = this.f20316A0;
                    if (eVar != null && (iY0 != 0 || i12 != 0)) {
                        eVar.f(this, iY0, i12);
                    }
                }
            } else if (actionMasked == 3) {
                q();
            } else if (actionMasked == 5) {
                this.f20371m0 = motionEvent.getPointerId(actionIndex);
                int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.f20376q0 = x11;
                this.f20373o0 = x11;
                int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.f20377r0 = y11;
                this.f20374p0 = y11;
            } else if (actionMasked == 6) {
                N0(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.f20371m0 = motionEvent.getPointerId(0);
        int x12 = (int) (motionEvent.getX() + 0.5f);
        this.f20376q0 = x12;
        this.f20373o0 = x12;
        int y12 = (int) (motionEvent.getY() + 0.5f);
        this.f20377r0 = y12;
        this.f20374p0 = y12;
        if (zQ) {
            i10 = zP;
            i10 = (zP ? 1 : 0) | 2;
        }
        i10 = zP;
        y1(i10, 0);
        this.f20372n0.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    boolean p(F f10) {
        m mVar = this.f20369k0;
        return mVar == null || mVar.g(f10, f10.o());
    }

    public boolean p0() {
        return !this.f20345P || this.f20360b0 || this.f20386x.p();
    }

    boolean p1(F f10, int i10) {
        if (!x0()) {
            C1382f0.w0(f10.f20432a, i10);
            return true;
        }
        f10.f20448q = i10;
        this.f20346P0.add(f10);
        return false;
    }

    void r0() {
        this.f20386x = new a(new C1687f());
    }

    boolean r1(AccessibilityEvent accessibilityEvent) {
        if (!x0()) {
            return false;
        }
        int iA = accessibilityEvent != null ? p355x0.b.a(accessibilityEvent) : 0;
        this.f20355U |= iA != 0 ? iA : 0;
        return true;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z10) {
        F fI0 = i0(view);
        if (fI0 != null) {
            if (fI0.x()) {
                fI0.f();
            } else if (!fI0.J()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + fI0 + S());
            }
        }
        view.clearAnimation();
        C(view);
        super.removeDetachedView(view, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f20327G.f1(this, this.f20320C0, view, view2) && view2 != null) {
            g1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.f20327G.v1(this, view, rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        int size = this.f20335K.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f20335K.get(i10).c(z10);
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f20347Q != 0 || this.f20351S) {
            this.f20349R = true;
        } else {
            super.requestLayout();
        }
    }

    void s() {
        int iJ = this.f20388y.j();
        for (int i10 = 0; i10 < iJ; i10++) {
            F fI0 = i0(this.f20388y.i(i10));
            if (!fI0.J()) {
                fI0.c();
            }
        }
        this.f20382v.d();
    }

    public void s1(int i10, int i11) {
        t1(i10, i11, null);
    }

    @Override // android.view.View
    public void scrollBy(int i10, int i11) {
        p pVar = this.f20327G;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f20351S) {
            return;
        }
        boolean zP = pVar.p();
        boolean zQ = this.f20327G.q();
        if (zP || zQ) {
            if (!zP) {
                i10 = 0;
            }
            if (!zQ) {
                i11 = 0;
            }
            l1(i10, i11, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (r1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.k kVar) {
        this.f20334J0 = kVar;
        C1382f0.n0(this, kVar);
    }

    public void setAdapter(h hVar) {
        setLayoutFrozen(false);
        o1(hVar, false, true);
        T0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(k kVar) {
        if (kVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.f20315A) {
            v0();
        }
        this.f20315A = z10;
        super.setClipToPadding(z10);
        if (this.f20345P) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(l lVar) {
        p340w0.f.g(lVar);
        this.f20364f0 = lVar;
        v0();
    }

    public void setHasFixedSize(boolean z10) {
        this.f20341N = z10;
    }

    public void setItemAnimator(m mVar) {
        m mVar2 = this.f20369k0;
        if (mVar2 != null) {
            mVar2.k();
            this.f20369k0.v(null);
        }
        this.f20369k0 = mVar;
        if (mVar != null) {
            mVar.v(this.f20330H0);
        }
    }

    public void setItemViewCacheSize(int i10) {
        this.f20382v.L(i10);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(p pVar) {
        if (pVar == this.f20327G) {
            return;
        }
        C1();
        if (this.f20327G != null) {
            m mVar = this.f20369k0;
            if (mVar != null) {
                mVar.k();
            }
            this.f20327G.o1(this.f20382v);
            this.f20327G.p1(this.f20382v);
            this.f20382v.c();
            if (this.f20339M) {
                this.f20327G.F(this, this.f20382v);
            }
            this.f20327G.I1(null);
            this.f20327G = null;
        } else {
            this.f20382v.c();
        }
        this.f20388y.o();
        this.f20327G = pVar;
        if (pVar != null) {
            if (pVar.f20476b != null) {
                throw new IllegalArgumentException("LayoutManager " + pVar + " is already attached to a RecyclerView:" + pVar.f20476b.S());
            }
            pVar.I1(this);
            if (this.f20339M) {
                this.f20327G.E(this);
            }
        }
        this.f20382v.P();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        getScrollingChildHelper().m(z10);
    }

    public void setOnFlingListener(s sVar) {
        this.f20379t0 = sVar;
    }

    @Deprecated
    public void setOnScrollListener(u uVar) {
        this.f20322D0 = uVar;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.f20389y0 = z10;
    }

    public void setRecycledViewPool(v vVar) {
        this.f20382v.J(vVar);
    }

    @Deprecated
    public void setRecyclerListener(x xVar) {
        this.f20329H = xVar;
    }

    void setScrollState(int i10) {
        if (i10 == this.f20370l0) {
            return;
        }
        this.f20370l0 = i10;
        if (i10 != 2) {
            D1();
        }
        K(i10);
    }

    public void setScrollingTouchSlop(int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 != 0) {
            if (i10 == 1) {
                this.f20378s0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i10 + "; using default value");
        }
        this.f20378s0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(D d10) {
        this.f20382v.K(d10);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return getScrollingChildHelper().o(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        if (z10 != this.f20351S) {
            o("Do not suppressLayout in layout or scroll");
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f20351S = true;
                this.f20353T = true;
                C1();
                return;
            }
            this.f20351S = false;
            if (this.f20349R && this.f20327G != null && this.f20325F != null) {
                requestLayout();
            }
            this.f20349R = false;
        }
    }

    void t(int i10, int i11) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f20365g0;
        if (edgeEffect == null || edgeEffect.isFinished() || i10 <= 0) {
            zIsFinished = false;
        } else {
            this.f20365g0.onRelease();
            zIsFinished = this.f20365g0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f20367i0;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.f20367i0.onRelease();
            zIsFinished |= this.f20367i0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f20366h0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.f20366h0.onRelease();
            zIsFinished |= this.f20366h0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f20368j0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.f20368j0.onRelease();
            zIsFinished |= this.f20368j0.isFinished();
        }
        if (zIsFinished) {
            C1382f0.e0(this);
        }
    }

    public void t1(int i10, int i11, Interpolator interpolator) {
        u1(i10, i11, interpolator, Integer.MIN_VALUE);
    }

    int u(int i10) {
        return v(i10, this.f20365g0, this.f20367i0, getWidth());
    }

    void u0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new d(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(p282s2.b.f46089a), resources.getDimensionPixelSize(p282s2.b.f46091c), resources.getDimensionPixelOffset(p282s2.b.f46090b));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + S());
        }
    }

    public void u1(int i10, int i11, Interpolator interpolator, int i12) {
        v1(i10, i11, interpolator, i12, false);
    }

    void v0() {
        this.f20368j0 = null;
        this.f20366h0 = null;
        this.f20367i0 = null;
        this.f20365g0 = null;
    }

    void v1(int i10, int i11, Interpolator interpolator, int i12, boolean z10) {
        p pVar = this.f20327G;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f20351S) {
            return;
        }
        if (!pVar.p()) {
            i10 = 0;
        }
        if (!this.f20327G.q()) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        if (i12 != Integer.MIN_VALUE && i12 <= 0) {
            scrollBy(i10, i11);
            return;
        }
        if (z10) {
            int i13 = i10 != 0 ? 1 : 0;
            if (i11 != 0) {
                i13 |= 2;
            }
            y1(i13, 1);
        }
        this.f20391z0.e(i10, i11, i12, interpolator);
    }

    int w(int i10) {
        return v(i10, this.f20366h0, this.f20368j0, getHeight());
    }

    boolean w0() {
        AccessibilityManager accessibilityManager = this.f20358W;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public void w1(int i10) {
        if (this.f20351S) {
            return;
        }
        p pVar = this.f20327G;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            pVar.M1(this, this.f20320C0, i10);
        }
    }

    void x() {
        if (!this.f20345P || this.f20360b0) {
            androidx.core.os.l.a("RV FullInvalidate");
            E();
            androidx.core.os.l.b();
            return;
        }
        if (this.f20386x.p()) {
            if (!this.f20386x.o(4) || this.f20386x.o(11)) {
                if (this.f20386x.p()) {
                    androidx.core.os.l.a("RV FullInvalidate");
                    E();
                    androidx.core.os.l.b();
                    return;
                }
                return;
            }
            androidx.core.os.l.a("RV PartialInvalidate");
            x1();
            K0();
            this.f20386x.s();
            if (!this.f20349R) {
                if (q0()) {
                    E();
                } else {
                    this.f20386x.i();
                }
            }
            A1(true);
            L0();
            androidx.core.os.l.b();
        }
    }

    public boolean x0() {
        return this.f20362d0 > 0;
    }

    void x1() {
        int i10 = this.f20347Q + 1;
        this.f20347Q = i10;
        if (i10 != 1 || this.f20351S) {
            return;
        }
        this.f20349R = false;
    }

    public boolean y1(int i10, int i11) {
        return getScrollingChildHelper().p(i10, i11);
    }

    void z(int i10, int i11) {
        setMeasuredDimension(p.s(i10, getPaddingLeft() + getPaddingRight(), C1382f0.B(this)), p.s(i11, getPaddingTop() + getPaddingBottom(), C1382f0.A(this)));
    }

    void z0(int i10) {
        if (this.f20327G == null) {
            return;
        }
        setScrollState(2);
        this.f20327G.B1(i10);
        awakenScrollBars();
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f20380u = new y();
        this.f20382v = new w();
        this.f20390z = new androidx.recyclerview.widget.p();
        this.f20317B = new RunnableC1682a();
        this.f20319C = new Rect();
        this.f20321D = new Rect();
        this.f20323E = new RectF();
        this.f20331I = new ArrayList();
        this.f20333J = new ArrayList<>();
        this.f20335K = new ArrayList<>();
        this.f20347Q = 0;
        this.f20360b0 = false;
        this.f20361c0 = false;
        this.f20362d0 = 0;
        this.f20363e0 = 0;
        this.f20364f0 = f20314f1;
        this.f20369k0 = new c();
        this.f20370l0 = 0;
        this.f20371m0 = -1;
        this.f20385w0 = Float.MIN_VALUE;
        this.f20387x0 = Float.MIN_VALUE;
        this.f20389y0 = true;
        this.f20391z0 = new E();
        this.f20318B0 = f20309a1 ? new e.b() : null;
        this.f20320C0 = new B();
        this.f20326F0 = false;
        this.f20328G0 = false;
        this.f20330H0 = new n();
        this.f20332I0 = false;
        this.f20336K0 = new int[2];
        this.f20340M0 = new int[2];
        this.f20342N0 = new int[2];
        this.f20344O0 = new int[2];
        this.f20346P0 = new ArrayList();
        this.f20348Q0 = new RunnableC1683b();
        this.f20352S0 = 0;
        this.f20354T0 = 0;
        this.f20356U0 = new C1685d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f20378s0 = viewConfiguration.getScaledTouchSlop();
        this.f20385w0 = C1390j0.e(viewConfiguration, context);
        this.f20387x0 = C1390j0.h(viewConfiguration, context);
        this.f20381u0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f20383v0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f20375q = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.f20369k0.v(this.f20330H0);
        r0();
        t0();
        s0();
        if (C1382f0.x(this) == 0) {
            C1382f0.w0(this, 1);
        }
        this.f20358W = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.k(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p282s2.c.f46092a, i10, 0);
        C1382f0.l0(this, context, p282s2.c.f46092a, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        String string = typedArrayObtainStyledAttributes.getString(p282s2.c.f46101j);
        if (typedArrayObtainStyledAttributes.getInt(p282s2.c.f46095d, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f20315A = typedArrayObtainStyledAttributes.getBoolean(p282s2.c.f46094c, true);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(p282s2.c.f46096e, false);
        this.f20343O = z10;
        if (z10) {
            u0((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(p282s2.c.f46099h), typedArrayObtainStyledAttributes.getDrawable(p282s2.c.f46100i), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(p282s2.c.f46097f), typedArrayObtainStyledAttributes.getDrawable(p282s2.c.f46098g));
        }
        typedArrayObtainStyledAttributes.recycle();
        y(context, string, attributeSet, i10, 0);
        int[] iArr = f20304V0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        C1382f0.l0(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i10, 0);
        boolean z11 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z11);
        H0.a.d(this, true);
    }

    public static class z extends I0.a {
        public static final Parcelable.Creator<z> CREATOR = new a();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Parcelable f20519v;

        class a implements Parcelable.ClassLoaderCreator<z> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public z createFromParcel(Parcel parcel) {
                return new z(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public z createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new z(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public z[] newArray(int i10) {
                return new z[i10];
            }
        }

        z(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f20519v = parcel.readParcelable(classLoader == null ? p.class.getClassLoader() : classLoader);
        }

        void b(z zVar) {
            this.f20519v = zVar.f20519v;
        }

        @Override // I0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.f20519v, 0);
        }

        z(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class q extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        F f20499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Rect f20500b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f20501c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f20502d;

        public q(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f20500b = new Rect();
            this.f20501c = true;
            this.f20502d = false;
        }

        public int a() {
            return this.f20499a.m();
        }

        public boolean b() {
            return this.f20499a.y();
        }

        public boolean c() {
            return this.f20499a.v();
        }

        public boolean d() {
            return this.f20499a.t();
        }

        public q(int i10, int i11) {
            super(i10, i11);
            this.f20500b = new Rect();
            this.f20501c = true;
            this.f20502d = false;
        }

        public q(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f20500b = new Rect();
            this.f20501c = true;
            this.f20502d = false;
        }

        public q(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f20500b = new Rect();
            this.f20501c = true;
            this.f20502d = false;
        }

        public q(q qVar) {
            super((ViewGroup.LayoutParams) qVar);
            this.f20500b = new Rect();
            this.f20501c = true;
            this.f20502d = false;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        p pVar = this.f20327G;
        if (pVar != null) {
            return pVar.K(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + S());
    }

    public static abstract class j {
        public void a() {
        }
    }

    public static abstract class h<VH extends F> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f20457a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f20458b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a f20459c = a.ALLOW;

        public enum a {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(VH vh, int i10) {
            boolean z10 = vh.f20450s == null;
            if (z10) {
                vh.f20434c = i10;
                if (h()) {
                    vh.f20436e = e(i10);
                }
                vh.F(1, 519);
                androidx.core.os.l.a("RV OnBindView");
            }
            vh.f20450s = this;
            l(vh, i10, vh.o());
            if (z10) {
                vh.d();
                ViewGroup.LayoutParams layoutParams = vh.f20432a.getLayoutParams();
                if (layoutParams instanceof q) {
                    ((q) layoutParams).f20501c = true;
                }
                androidx.core.os.l.b();
            }
        }

        boolean b() {
            int i10 = g.f20456a[this.f20459c.ordinal()];
            if (i10 != 1) {
                return i10 != 2 || d() > 0;
            }
            return false;
        }

        public final VH c(ViewGroup viewGroup, int i10) {
            try {
                androidx.core.os.l.a("RV CreateView");
                VH vh = (VH) m(viewGroup, i10);
                if (vh.f20432a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh.f20437f = i10;
                androidx.core.os.l.b();
                return vh;
            } catch (Throwable th) {
                androidx.core.os.l.b();
                throw th;
            }
        }

        public abstract int d();

        public long e(int i10) {
            return -1L;
        }

        public int f(int i10) {
            return 0;
        }

        public final boolean g() {
            return this.f20457a.a();
        }

        public final boolean h() {
            return this.f20458b;
        }

        public final void i() {
            this.f20457a.b();
        }

        public abstract void k(VH vh, int i10);

        public void l(VH vh, int i10, List<Object> list) {
            k(vh, i10);
        }

        public abstract VH m(ViewGroup viewGroup, int i10);

        public boolean o(VH vh) {
            return false;
        }

        public void s(j jVar) {
            this.f20457a.registerObserver(jVar);
        }

        public void t(boolean z10) {
            if (g()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f20458b = z10;
        }

        public void u(j jVar) {
            this.f20457a.unregisterObserver(jVar);
        }

        public void j(RecyclerView recyclerView) {
        }

        public void n(RecyclerView recyclerView) {
        }

        public void p(VH vh) {
        }

        public void q(VH vh) {
        }

        public void r(VH vh) {
        }
    }

    public static abstract class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f20464a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList<a> f20465b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f20466c = 120;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f20467d = 120;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f20468e = 250;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f20469f = 250;

        public interface a {
            void a();
        }

        interface b {
            void a(F f10);
        }

        public static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f20470a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f20471b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f20472c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f20473d;

            public c a(F f10) {
                return b(f10, 0);
            }

            public c b(F f10, int i10) {
                View view = f10.f20432a;
                this.f20470a = view.getLeft();
                this.f20471b = view.getTop();
                this.f20472c = view.getRight();
                this.f20473d = view.getBottom();
                return this;
            }
        }

        static int e(F f10) {
            int i10 = f10.f20441j;
            int i11 = i10 & 14;
            if (f10.t()) {
                return 4;
            }
            if ((i10 & 4) != 0) {
                return i11;
            }
            int iN = f10.n();
            int iJ = f10.j();
            return (iN == -1 || iJ == -1 || iN == iJ) ? i11 : i11 | 2048;
        }

        public abstract boolean a(F f10, c cVar, c cVar2);

        public abstract boolean b(F f10, F f11, c cVar, c cVar2);

        public abstract boolean c(F f10, c cVar, c cVar2);

        public abstract boolean d(F f10, c cVar, c cVar2);

        public abstract boolean f(F f10);

        public boolean g(F f10, List<Object> list) {
            return f(f10);
        }

        public final void h(F f10) {
            r(f10);
            b bVar = this.f20464a;
            if (bVar != null) {
                bVar.a(f10);
            }
        }

        public final void i() {
            int size = this.f20465b.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f20465b.get(i10).a();
            }
            this.f20465b.clear();
        }

        public abstract void j(F f10);

        public abstract void k();

        public long l() {
            return this.f20466c;
        }

        public long m() {
            return this.f20469f;
        }

        public long n() {
            return this.f20468e;
        }

        public long o() {
            return this.f20467d;
        }

        public abstract boolean p();

        public c q() {
            return new c();
        }

        public c s(B b10, F f10) {
            return q().a(f10);
        }

        public c t(B b10, F f10, int i10, List<Object> list) {
            return q().a(f10);
        }

        public abstract void u();

        void v(b bVar) {
            this.f20464a = bVar;
        }

        public void r(F f10) {
        }
    }

    public static abstract class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.recyclerview.widget.b f20475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView f20476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.recyclerview.widget.o.b f20477c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.recyclerview.widget.o.b f20478d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        androidx.recyclerview.widget.o f20479e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        androidx.recyclerview.widget.o f20480f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        A f20481g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f20482h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f20483i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f20484j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f20485k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f20486l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f20487m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f20488n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f20489o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f20490p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f20491q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f20492r;

        class a implements androidx.recyclerview.widget.o.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.o.b
            public int a(View view) {
                return p.this.V(view) - ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.o.b
            public int b() {
                return p.this.i0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int c() {
                return p.this.s0() - p.this.j0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int d(View view) {
                return p.this.Y(view) + ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).rightMargin;
            }

            @Override // androidx.recyclerview.widget.o.b
            public View getChildAt(int i10) {
                return p.this.N(i10);
            }
        }

        class b implements androidx.recyclerview.widget.o.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.o.b
            public int a(View view) {
                return p.this.Z(view) - ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.o.b
            public int b() {
                return p.this.k0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int c() {
                return p.this.b0() - p.this.h0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int d(View view) {
                return p.this.T(view) + ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.o.b
            public View getChildAt(int i10) {
                return p.this.N(i10);
            }
        }

        public interface c {
            void a(int i10, int i11);
        }

        public static class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f20495a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f20496b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f20497c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f20498d;
        }

        public p() {
            a aVar = new a();
            this.f20477c = aVar;
            b bVar = new b();
            this.f20478d = bVar;
            this.f20479e = new androidx.recyclerview.widget.o(aVar);
            this.f20480f = new androidx.recyclerview.widget.o(bVar);
            this.f20482h = false;
            this.f20483i = false;
            this.f20484j = false;
            this.f20485k = true;
            this.f20486l = true;
        }

        private static boolean A0(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (i12 > 0 && i10 != i12) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i10;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i10;
            }
            return true;
        }

        private void D(int i10, View view) {
            this.f20475a.d(i10);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0022  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        public static int P(int i10, int i11, int i12, int i13, boolean z10) {
            int iMax = Math.max(0, i10 - i12);
            if (z10) {
                if (i13 >= 0) {
                    i11 = 1073741824;
                } else if (i13 != -1 || (i11 != Integer.MIN_VALUE && (i11 == 0 || i11 != 1073741824))) {
                    i11 = 0;
                    i13 = 0;
                } else {
                    i13 = iMax;
                }
            } else if (i13 >= 0) {
                i11 = 1073741824;
            } else if (i13 == -1) {
                i13 = iMax;
            } else if (i13 != -2) {
                i11 = 0;
                i13 = 0;
            } else if (i11 == Integer.MIN_VALUE || i11 == 1073741824) {
                i13 = iMax;
                i11 = Integer.MIN_VALUE;
            } else {
                i13 = iMax;
                i11 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i13, i11);
        }

        private int[] Q(View view, Rect rect) {
            int iI0 = i0();
            int iK0 = k0();
            int iS0 = s0() - j0();
            int iB0 = b0() - h0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i10 = left - iI0;
            int iMin = Math.min(0, i10);
            int i11 = top - iK0;
            int iMin2 = Math.min(0, i11);
            int i12 = iWidth - iS0;
            int iMax = Math.max(0, i12);
            int iMax2 = Math.max(0, iHeight - iB0);
            if (d0() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i10, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i12);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i11, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        private void k(View view, int i10, boolean z10) {
            F fI0 = RecyclerView.i0(view);
            if (z10 || fI0.v()) {
                this.f20476b.f20390z.b(fI0);
            } else {
                this.f20476b.f20390z.p(fI0);
            }
            q qVar = (q) view.getLayoutParams();
            if (fI0.L() || fI0.w()) {
                if (fI0.w()) {
                    fI0.K();
                } else {
                    fI0.e();
                }
                this.f20475a.c(view, i10, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f20476b) {
                int iM = this.f20475a.m(view);
                if (i10 == -1) {
                    i10 = this.f20475a.g();
                }
                if (iM == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f20476b.indexOfChild(view) + this.f20476b.S());
                }
                if (iM != i10) {
                    this.f20476b.f20327G.F0(iM, i10);
                }
            } else {
                this.f20475a.a(view, i10, false);
                qVar.f20501c = true;
                A a10 = this.f20481g;
                if (a10 != null && a10.h()) {
                    this.f20481g.k(view);
                }
            }
            if (qVar.f20502d) {
                fI0.f20432a.invalidate();
                qVar.f20502d = false;
            }
        }

        public static d m0(Context context, AttributeSet attributeSet, int i10, int i11) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p282s2.c.f46092a, i10, i11);
            dVar.f20495a = typedArrayObtainStyledAttributes.getInt(p282s2.c.f46093b, 1);
            dVar.f20496b = typedArrayObtainStyledAttributes.getInt(p282s2.c.f46103l, 1);
            dVar.f20497c = typedArrayObtainStyledAttributes.getBoolean(p282s2.c.f46102k, false);
            dVar.f20498d = typedArrayObtainStyledAttributes.getBoolean(p282s2.c.f46104m, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        public static int s(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i11, i12) : size;
            }
            return Math.min(size, Math.max(i11, i12));
        }

        private boolean x0(RecyclerView recyclerView, int i10, int i11) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iI0 = i0();
            int iK0 = k0();
            int iS0 = s0() - j0();
            int iB0 = b0() - h0();
            Rect rect = this.f20476b.f20319C;
            U(focusedChild, rect);
            return rect.left - i10 < iS0 && rect.right - i10 > iI0 && rect.top - i11 < iB0 && rect.bottom - i11 > iK0;
        }

        private void z1(w wVar, int i10, View view) {
            F fI0 = RecyclerView.i0(view);
            if (fI0.J()) {
                return;
            }
            if (fI0.t() && !fI0.v() && !this.f20476b.f20325F.h()) {
                u1(i10);
                wVar.H(fI0);
            } else {
                C(i10);
                wVar.I(view);
                this.f20476b.f20390z.k(fI0);
            }
        }

        public int A(B b10) {
            return 0;
        }

        @SuppressLint({"UnknownNullness"})
        public int A1(int i10, w wVar, B b10) {
            return 0;
        }

        public void B(w wVar) {
            for (int iO = O() - 1; iO >= 0; iO--) {
                z1(wVar, iO, N(iO));
            }
        }

        public boolean B0() {
            A a10 = this.f20481g;
            return a10 != null && a10.h();
        }

        public void C(int i10) {
            D(i10, N(i10));
        }

        public boolean C0(View view, boolean z10, boolean z11) {
            boolean z12 = this.f20479e.b(view, 24579) && this.f20480f.b(view, 24579);
            return z10 ? z12 : !z12;
        }

        @SuppressLint({"UnknownNullness"})
        public int C1(int i10, w wVar, B b10) {
            return 0;
        }

        public void D0(View view, int i10, int i11, int i12, int i13) {
            q qVar = (q) view.getLayoutParams();
            Rect rect = qVar.f20500b;
            view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) qVar).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) qVar).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) qVar).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) qVar).bottomMargin);
        }

        void D1(RecyclerView recyclerView) {
            E1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        void E(RecyclerView recyclerView) {
            this.f20483i = true;
            K0(recyclerView);
        }

        public void E0(View view, int i10, int i11) {
            q qVar = (q) view.getLayoutParams();
            Rect rectM0 = this.f20476b.m0(view);
            int i12 = i10 + rectM0.left + rectM0.right;
            int i13 = i11 + rectM0.top + rectM0.bottom;
            int iP = P(s0(), t0(), i0() + j0() + ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin + i12, ((ViewGroup.MarginLayoutParams) qVar).width, p());
            int iP2 = P(b0(), c0(), k0() + h0() + ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin + i13, ((ViewGroup.MarginLayoutParams) qVar).height, q());
            if (J1(view, iP, iP2, qVar)) {
                view.measure(iP, iP2);
            }
        }

        void E1(int i10, int i11) {
            this.f20491q = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.f20489o = mode;
            if (mode == 0 && !RecyclerView.f20307Y0) {
                this.f20491q = 0;
            }
            this.f20492r = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f20490p = mode2;
            if (mode2 != 0 || RecyclerView.f20307Y0) {
                return;
            }
            this.f20492r = 0;
        }

        void F(RecyclerView recyclerView, w wVar) {
            this.f20483i = false;
            M0(recyclerView, wVar);
        }

        public void F0(int i10, int i11) {
            View viewN = N(i10);
            if (viewN != null) {
                C(i10);
                m(viewN, i11);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i10 + this.f20476b.toString());
            }
        }

        public void F1(int i10, int i11) {
            this.f20476b.setMeasuredDimension(i10, i11);
        }

        public View G(View view) {
            View viewU;
            RecyclerView recyclerView = this.f20476b;
            if (recyclerView == null || (viewU = recyclerView.U(view)) == null || this.f20475a.n(viewU)) {
                return null;
            }
            return viewU;
        }

        public void G0(int i10) {
            RecyclerView recyclerView = this.f20476b;
            if (recyclerView != null) {
                recyclerView.D0(i10);
            }
        }

        public void G1(Rect rect, int i10, int i11) {
            F1(s(i10, rect.width() + i0() + j0(), g0()), s(i11, rect.height() + k0() + h0(), f0()));
        }

        public View H(int i10) {
            int iO = O();
            for (int i11 = 0; i11 < iO; i11++) {
                View viewN = N(i11);
                F fI0 = RecyclerView.i0(viewN);
                if (fI0 != null && fI0.m() == i10 && !fI0.J() && (this.f20476b.f20320C0.e() || !fI0.v())) {
                    return viewN;
                }
            }
            return null;
        }

        public void H0(int i10) {
            RecyclerView recyclerView = this.f20476b;
            if (recyclerView != null) {
                recyclerView.E0(i10);
            }
        }

        void H1(int i10, int i11) {
            int iO = O();
            if (iO == 0) {
                this.f20476b.z(i10, i11);
                return;
            }
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MIN_VALUE;
            int i15 = Integer.MAX_VALUE;
            for (int i16 = 0; i16 < iO; i16++) {
                View viewN = N(i16);
                Rect rect = this.f20476b.f20319C;
                U(viewN, rect);
                int i17 = rect.left;
                if (i17 < i15) {
                    i15 = i17;
                }
                int i18 = rect.right;
                if (i18 > i12) {
                    i12 = i18;
                }
                int i19 = rect.top;
                if (i19 < i13) {
                    i13 = i19;
                }
                int i20 = rect.bottom;
                if (i20 > i14) {
                    i14 = i20;
                }
            }
            this.f20476b.f20319C.set(i15, i13, i12, i14);
            G1(this.f20476b.f20319C, i10, i11);
        }

        @SuppressLint({"UnknownNullness"})
        public abstract q I();

        void I1(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f20476b = null;
                this.f20475a = null;
                this.f20491q = 0;
                this.f20492r = 0;
            } else {
                this.f20476b = recyclerView;
                this.f20475a = recyclerView.f20388y;
                this.f20491q = recyclerView.getWidth();
                this.f20492r = recyclerView.getHeight();
            }
            this.f20489o = 1073741824;
            this.f20490p = 1073741824;
        }

        @SuppressLint({"UnknownNullness"})
        public q J(Context context, AttributeSet attributeSet) {
            return new q(context, attributeSet);
        }

        public boolean J0(RecyclerView recyclerView, ArrayList<View> arrayList, int i10, int i11) {
            return false;
        }

        boolean J1(View view, int i10, int i11, q qVar) {
            return (!view.isLayoutRequested() && this.f20485k && A0(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) qVar).width) && A0(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) qVar).height)) ? false : true;
        }

        @SuppressLint({"UnknownNullness"})
        public q K(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof q) {
                return new q((q) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new q((ViewGroup.MarginLayoutParams) layoutParams) : new q(layoutParams);
        }

        boolean K1() {
            return false;
        }

        public int L() {
            return -1;
        }

        boolean L1(View view, int i10, int i11, q qVar) {
            return (this.f20485k && A0(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) qVar).width) && A0(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) qVar).height)) ? false : true;
        }

        public int M(View view) {
            return ((q) view.getLayoutParams()).f20500b.bottom;
        }

        @SuppressLint({"UnknownNullness"})
        public void M0(RecyclerView recyclerView, w wVar) {
            L0(recyclerView);
        }

        @SuppressLint({"UnknownNullness"})
        public void M1(RecyclerView recyclerView, B b10, int i10) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public View N(int i10) {
            androidx.recyclerview.widget.b bVar = this.f20475a;
            if (bVar != null) {
                return bVar.f(i10);
            }
            return null;
        }

        public View N0(View view, int i10, w wVar, B b10) {
            return null;
        }

        @SuppressLint({"UnknownNullness"})
        public void N1(A a10) {
            A a11 = this.f20481g;
            if (a11 != null && a10 != a11 && a11.h()) {
                this.f20481g.r();
            }
            this.f20481g = a10;
            a10.q(this.f20476b, this);
        }

        public int O() {
            androidx.recyclerview.widget.b bVar = this.f20475a;
            if (bVar != null) {
                return bVar.g();
            }
            return 0;
        }

        public void O0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f20476b;
            P0(recyclerView.f20382v, recyclerView.f20320C0, accessibilityEvent);
        }

        void O1() {
            A a10 = this.f20481g;
            if (a10 != null) {
                a10.r();
            }
        }

        public void P0(w wVar, B b10, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f20476b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z10 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f20476b.canScrollVertically(-1) && !this.f20476b.canScrollHorizontally(-1) && !this.f20476b.canScrollHorizontally(1)) {
                z10 = false;
            }
            accessibilityEvent.setScrollable(z10);
            h hVar = this.f20476b.f20325F;
            if (hVar != null) {
                accessibilityEvent.setItemCount(hVar.d());
            }
        }

        public boolean P1() {
            return false;
        }

        public void Q0(w wVar, B b10, p355x0.v vVar) {
            if (this.f20476b.canScrollVertically(-1) || this.f20476b.canScrollHorizontally(-1)) {
                vVar.a(8192);
                vVar.F0(true);
            }
            if (this.f20476b.canScrollVertically(1) || this.f20476b.canScrollHorizontally(1)) {
                vVar.a(4096);
                vVar.F0(true);
            }
            vVar.m0(x0.v.e.b(o0(wVar, b10), S(wVar, b10), z0(wVar, b10), p0(wVar, b10)));
        }

        public boolean R() {
            RecyclerView recyclerView = this.f20476b;
            return recyclerView != null && recyclerView.f20315A;
        }

        void R0(p355x0.v vVar) {
            RecyclerView recyclerView = this.f20476b;
            Q0(recyclerView.f20382v, recyclerView.f20320C0, vVar);
        }

        public int S(w wVar, B b10) {
            return -1;
        }

        void S0(View view, p355x0.v vVar) {
            F fI0 = RecyclerView.i0(view);
            if (fI0 == null || fI0.v() || this.f20475a.n(fI0.f20432a)) {
                return;
            }
            RecyclerView recyclerView = this.f20476b;
            T0(recyclerView.f20382v, recyclerView.f20320C0, view, vVar);
        }

        public int T(View view) {
            return view.getBottom() + M(view);
        }

        public void U(View view, Rect rect) {
            RecyclerView.j0(view, rect);
        }

        public View U0(View view, int i10) {
            return null;
        }

        public int V(View view) {
            return view.getLeft() - e0(view);
        }

        public int W(View view) {
            Rect rect = ((q) view.getLayoutParams()).f20500b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int X(View view) {
            Rect rect = ((q) view.getLayoutParams()).f20500b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int Y(View view) {
            return view.getRight() + n0(view);
        }

        public int Z(View view) {
            return view.getTop() - q0(view);
        }

        public View a0() {
            View focusedChild;
            RecyclerView recyclerView = this.f20476b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f20475a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public void a1(RecyclerView recyclerView, int i10, int i11, Object obj) {
            Z0(recyclerView, i10, i11);
        }

        public int b0() {
            return this.f20492r;
        }

        @SuppressLint({"UnknownNullness"})
        public void b1(w wVar, B b10) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public int c0() {
            return this.f20490p;
        }

        public int d0() {
            return C1382f0.z(this.f20476b);
        }

        public void d1(w wVar, B b10, int i10, int i11) {
            this.f20476b.z(i10, i11);
        }

        public int e() {
            RecyclerView recyclerView = this.f20476b;
            h adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.d();
            }
            return 0;
        }

        public int e0(View view) {
            return ((q) view.getLayoutParams()).f20500b.left;
        }

        @Deprecated
        public boolean e1(RecyclerView recyclerView, View view, View view2) {
            return B0() || recyclerView.x0();
        }

        public int f0() {
            return C1382f0.A(this.f20476b);
        }

        public boolean f1(RecyclerView recyclerView, B b10, View view, View view2) {
            return e1(recyclerView, view, view2);
        }

        @SuppressLint({"UnknownNullness"})
        public void g(View view) {
            h(view, -1);
        }

        public int g0() {
            return C1382f0.B(this.f20476b);
        }

        @SuppressLint({"UnknownNullness"})
        public void h(View view, int i10) {
            k(view, i10, true);
        }

        public int h0() {
            RecyclerView recyclerView = this.f20476b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public Parcelable h1() {
            return null;
        }

        @SuppressLint({"UnknownNullness"})
        public void i(View view) {
            j(view, -1);
        }

        public int i0() {
            RecyclerView recyclerView = this.f20476b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        @SuppressLint({"UnknownNullness"})
        public void j(View view, int i10) {
            k(view, i10, false);
        }

        public int j0() {
            RecyclerView recyclerView = this.f20476b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        void j1(A a10) {
            if (this.f20481g == a10) {
                this.f20481g = null;
            }
        }

        public int k0() {
            RecyclerView recyclerView = this.f20476b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        boolean k1(int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f20476b;
            return l1(recyclerView.f20382v, recyclerView.f20320C0, i10, bundle);
        }

        @SuppressLint({"UnknownNullness"})
        public void l(String str) {
            RecyclerView recyclerView = this.f20476b;
            if (recyclerView != null) {
                recyclerView.o(str);
            }
        }

        public int l0(View view) {
            return ((q) view.getLayoutParams()).a();
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0067 A[PHI: r9
          0x0067: PHI (r9v8 int) = (r9v5 int), (r9v11 int) binds: [B:29:0x0084, B:20:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
        public boolean l1(w wVar, B b10, int i10, Bundle bundle) {
            int iK0;
            int iI0;
            int i11;
            int i12;
            if (this.f20476b == null) {
                return false;
            }
            int iB0 = b0();
            int iS0 = s0();
            Rect rect = new Rect();
            if (this.f20476b.getMatrix().isIdentity() && this.f20476b.getGlobalVisibleRect(rect)) {
                iB0 = rect.height();
                iS0 = rect.width();
            }
            if (i10 == 4096) {
                iK0 = this.f20476b.canScrollVertically(1) ? (iB0 - k0()) - h0() : 0;
                if (this.f20476b.canScrollHorizontally(1)) {
                    iI0 = (iS0 - i0()) - j0();
                    i11 = iK0;
                    i12 = iI0;
                } else {
                    i11 = iK0;
                    i12 = 0;
                }
            } else if (i10 != 8192) {
                i12 = 0;
                i11 = 0;
            } else {
                iK0 = this.f20476b.canScrollVertically(-1) ? -((iB0 - k0()) - h0()) : 0;
                if (this.f20476b.canScrollHorizontally(-1)) {
                    iI0 = -((iS0 - i0()) - j0());
                    i11 = iK0;
                    i12 = iI0;
                } else {
                    i11 = iK0;
                    i12 = 0;
                }
            }
            if (i11 == 0 && i12 == 0) {
                return false;
            }
            this.f20476b.v1(i12, i11, null, Integer.MIN_VALUE, true);
            return true;
        }

        public void m(View view, int i10) {
            n(view, i10, (q) view.getLayoutParams());
        }

        boolean m1(View view, int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f20476b;
            return n1(recyclerView.f20382v, recyclerView.f20320C0, view, i10, bundle);
        }

        public void n(View view, int i10, q qVar) {
            F fI0 = RecyclerView.i0(view);
            if (fI0.v()) {
                this.f20476b.f20390z.b(fI0);
            } else {
                this.f20476b.f20390z.p(fI0);
            }
            this.f20475a.c(view, i10, qVar, fI0.v());
        }

        public int n0(View view) {
            return ((q) view.getLayoutParams()).f20500b.right;
        }

        public boolean n1(w wVar, B b10, View view, int i10, Bundle bundle) {
            return false;
        }

        public void o(View view, Rect rect) {
            RecyclerView recyclerView = this.f20476b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.m0(view));
            }
        }

        public int o0(w wVar, B b10) {
            return -1;
        }

        public void o1(w wVar) {
            for (int iO = O() - 1; iO >= 0; iO--) {
                if (!RecyclerView.i0(N(iO)).J()) {
                    r1(iO, wVar);
                }
            }
        }

        public boolean p() {
            return false;
        }

        public int p0(w wVar, B b10) {
            return 0;
        }

        void p1(w wVar) {
            int iJ = wVar.j();
            for (int i10 = iJ - 1; i10 >= 0; i10--) {
                View viewN = wVar.n(i10);
                F fI0 = RecyclerView.i0(viewN);
                if (!fI0.J()) {
                    fI0.G(false);
                    if (fI0.x()) {
                        this.f20476b.removeDetachedView(viewN, false);
                    }
                    m mVar = this.f20476b.f20369k0;
                    if (mVar != null) {
                        mVar.j(fI0);
                    }
                    fI0.G(true);
                    wVar.D(viewN);
                }
            }
            wVar.e();
            if (iJ > 0) {
                this.f20476b.invalidate();
            }
        }

        public boolean q() {
            return false;
        }

        public int q0(View view) {
            return ((q) view.getLayoutParams()).f20500b.top;
        }

        public void q1(View view, w wVar) {
            t1(view);
            wVar.G(view);
        }

        public boolean r(q qVar) {
            return qVar != null;
        }

        public void r0(View view, boolean z10, Rect rect) {
            Matrix matrix;
            if (z10) {
                Rect rect2 = ((q) view.getLayoutParams()).f20500b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f20476b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f20476b.f20323E;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void r1(int i10, w wVar) {
            View viewN = N(i10);
            u1(i10);
            wVar.G(viewN);
        }

        public int s0() {
            return this.f20491q;
        }

        public boolean s1(Runnable runnable) {
            RecyclerView recyclerView = this.f20476b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public int t0() {
            return this.f20489o;
        }

        @SuppressLint({"UnknownNullness"})
        public void t1(View view) {
            this.f20475a.p(view);
        }

        boolean u0() {
            int iO = O();
            for (int i10 = 0; i10 < iO; i10++) {
                ViewGroup.LayoutParams layoutParams = N(i10).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public void u1(int i10) {
            if (N(i10) != null) {
                this.f20475a.q(i10);
            }
        }

        public int v(B b10) {
            return 0;
        }

        public boolean v0() {
            return this.f20483i;
        }

        public boolean v1(RecyclerView recyclerView, View view, Rect rect, boolean z10) {
            return w1(recyclerView, view, rect, z10, false);
        }

        public int w(B b10) {
            return 0;
        }

        public boolean w0() {
            return this.f20484j;
        }

        public boolean w1(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            int[] iArrQ = Q(view, rect);
            int i10 = iArrQ[0];
            int i11 = iArrQ[1];
            if ((z11 && !x0(recyclerView, i10, i11)) || (i10 == 0 && i11 == 0)) {
                return false;
            }
            if (z10) {
                recyclerView.scrollBy(i10, i11);
            } else {
                recyclerView.s1(i10, i11);
            }
            return true;
        }

        public int x(B b10) {
            return 0;
        }

        public void x1() {
            RecyclerView recyclerView = this.f20476b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public int y(B b10) {
            return 0;
        }

        public final boolean y0() {
            return this.f20486l;
        }

        public void y1() {
            this.f20482h = true;
        }

        public int z(B b10) {
            return 0;
        }

        public boolean z0(w wVar, B b10) {
            return false;
        }

        public void B1(int i10) {
        }

        public void K0(RecyclerView recyclerView) {
        }

        @Deprecated
        public void L0(RecyclerView recyclerView) {
        }

        public void W0(RecyclerView recyclerView) {
        }

        @SuppressLint({"UnknownNullness"})
        public void c1(B b10) {
        }

        @SuppressLint({"UnknownNullness"})
        public void g1(Parcelable parcelable) {
        }

        public void i1(int i10) {
        }

        public void I0(h hVar, h hVar2) {
        }

        @SuppressLint({"UnknownNullness"})
        public void u(int i10, c cVar) {
        }

        public void V0(RecyclerView recyclerView, int i10, int i11) {
        }

        public void Y0(RecyclerView recyclerView, int i10, int i11) {
        }

        public void Z0(RecyclerView recyclerView, int i10, int i11) {
        }

        public void T0(w wVar, B b10, View view, p355x0.v vVar) {
        }

        public void X0(RecyclerView recyclerView, int i10, int i11, int i12) {
        }

        @SuppressLint({"UnknownNullness"})
        public void t(int i10, int i11, B b10, c cVar) {
        }
    }

    public final class w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ArrayList<F> f20510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<F> f20511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList<F> f20512c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<F> f20513d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f20514e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f20515f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        v f20516g;

        public w() {
            ArrayList<F> arrayList = new ArrayList<>();
            this.f20510a = arrayList;
            this.f20511b = null;
            this.f20512c = new ArrayList<>();
            this.f20513d = Collections.unmodifiableList(arrayList);
            this.f20514e = 2;
            this.f20515f = 2;
        }

        private void B(h<?> hVar) {
            C(hVar, false);
        }

        private void C(h<?> hVar, boolean z10) {
            v vVar = this.f20516g;
            if (vVar != null) {
                vVar.e(hVar, z10);
            }
        }

        private boolean M(F f10, int i10, int i11, long j10) {
            f10.f20450s = null;
            f10.f20449r = RecyclerView.this;
            int iL = f10.l();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j10 != Long.MAX_VALUE && !this.f20516g.m(iL, nanoTime, j10)) {
                return false;
            }
            RecyclerView.this.f20325F.a(f10, i10);
            this.f20516g.f(f10.l(), RecyclerView.this.getNanoTime() - nanoTime);
            b(f10);
            if (!RecyclerView.this.f20320C0.e()) {
                return true;
            }
            f10.f20438g = i11;
            return true;
        }

        private void b(F f10) {
            if (RecyclerView.this.w0()) {
                View view = f10.f20432a;
                if (C1382f0.x(view) == 0) {
                    C1382f0.w0(view, 1);
                }
                androidx.recyclerview.widget.k kVar = RecyclerView.this.f20334J0;
                if (kVar == null) {
                    return;
                }
                C1371a c1371aN = kVar.n();
                if (c1371aN instanceof androidx.recyclerview.widget.k.a) {
                    ((androidx.recyclerview.widget.k.a) c1371aN).o(view);
                }
                C1382f0.n0(view, c1371aN);
            }
        }

        private void q(ViewGroup viewGroup, boolean z10) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    q((ViewGroup) childAt, true);
                }
            }
            if (z10) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        private void r(F f10) {
            View view = f10.f20432a;
            if (view instanceof ViewGroup) {
                q((ViewGroup) view, false);
            }
        }

        private void u() {
            if (this.f20516g != null) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f20325F == null || !recyclerView.isAttachedToWindow()) {
                    return;
                }
                this.f20516g.b(RecyclerView.this.f20325F);
            }
        }

        void A() {
            for (int i10 = 0; i10 < this.f20512c.size(); i10++) {
                H0.a.a(this.f20512c.get(i10).f20432a);
            }
            B(RecyclerView.this.f20325F);
        }

        void D(View view) {
            F fI0 = RecyclerView.i0(view);
            fI0.f20445n = null;
            fI0.f20446o = false;
            fI0.e();
            H(fI0);
        }

        void E() {
            for (int size = this.f20512c.size() - 1; size >= 0; size--) {
                F(size);
            }
            this.f20512c.clear();
            if (RecyclerView.f20309a1) {
                RecyclerView.this.f20318B0.b();
            }
        }

        void F(int i10) {
            a(this.f20512c.get(i10), true);
            this.f20512c.remove(i10);
        }

        public void G(View view) {
            F fI0 = RecyclerView.i0(view);
            if (fI0.x()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (fI0.w()) {
                fI0.K();
            } else if (fI0.L()) {
                fI0.e();
            }
            H(fI0);
            if (RecyclerView.this.f20369k0 == null || fI0.u()) {
                return;
            }
            RecyclerView.this.f20369k0.j(fI0);
        }

        void H(F f10) {
            boolean z10;
            boolean z11 = false;
            boolean z12 = true;
            if (f10.w() || f10.f20432a.getParent() != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Scrapped or attached views may not be recycled. isScrap:");
                sb2.append(f10.w());
                sb2.append(" isAttached:");
                sb2.append(f10.f20432a.getParent() != null);
                sb2.append(RecyclerView.this.S());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (f10.x()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + f10 + RecyclerView.this.S());
            }
            if (f10.J()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.S());
            }
            boolean zH = f10.h();
            h hVar = RecyclerView.this.f20325F;
            if ((hVar != null && zH && hVar.o(f10)) || f10.u()) {
                if (this.f20515f <= 0 || f10.p(526)) {
                    z10 = false;
                } else {
                    int size = this.f20512c.size();
                    if (size >= this.f20515f && size > 0) {
                        F(0);
                        size--;
                    }
                    if (RecyclerView.f20309a1 && size > 0 && !RecyclerView.this.f20318B0.d(f10.f20434c)) {
                        int i10 = size - 1;
                        while (i10 >= 0) {
                            if (!RecyclerView.this.f20318B0.d(this.f20512c.get(i10).f20434c)) {
                                break;
                            } else {
                                i10--;
                            }
                        }
                        size = i10 + 1;
                    }
                    this.f20512c.add(size, f10);
                    z10 = true;
                }
                if (z10) {
                    z12 = false;
                } else {
                    a(f10, true);
                }
                z11 = z10;
            } else {
                z12 = false;
            }
            RecyclerView.this.f20390z.q(f10);
            if (z11 || z12 || !zH) {
                return;
            }
            H0.a.a(f10.f20432a);
            f10.f20450s = null;
            f10.f20449r = null;
        }

        void I(View view) {
            F fI0 = RecyclerView.i0(view);
            if (!fI0.p(12) && fI0.y() && !RecyclerView.this.p(fI0)) {
                if (this.f20511b == null) {
                    this.f20511b = new ArrayList<>();
                }
                fI0.H(this, true);
                this.f20511b.add(fI0);
                return;
            }
            if (!fI0.t() || fI0.v() || RecyclerView.this.f20325F.h()) {
                fI0.H(this, false);
                this.f20510a.add(fI0);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.S());
            }
        }

        void J(v vVar) {
            B(RecyclerView.this.f20325F);
            v vVar2 = this.f20516g;
            if (vVar2 != null) {
                vVar2.d();
            }
            this.f20516g = vVar;
            if (vVar != null && RecyclerView.this.getAdapter() != null) {
                this.f20516g.a();
            }
            u();
        }

        public void L(int i10) {
            this.f20514e = i10;
            P();
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x0039  */
        /* JADX WARN: Code duplicated, block: B:21:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0054  */
        /* JADX WARN: Code duplicated, block: B:27:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x005f  */
        /* JADX WARN: Code duplicated, block: B:58:0x00f5 A[PHI: r1 r4
          0x00f5: PHI (r1v12 androidx.recyclerview.widget.RecyclerView$F) = (r1v11 androidx.recyclerview.widget.RecyclerView$F), (r1v30 androidx.recyclerview.widget.RecyclerView$F) binds: [B:28:0x005d, B:45:0x00ad] A[DONT_GENERATE, DONT_INLINE]
          0x00f5: PHI (r4v3 boolean) = (r4v2 boolean), (r4v7 boolean) binds: [B:28:0x005d, B:45:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:68:0x014e  */
        /* JADX WARN: Code duplicated, block: B:74:0x017a  */
        /* JADX WARN: Code duplicated, block: B:76:0x0180  */
        /* JADX WARN: Code duplicated, block: B:85:0x01aa  */
        /* JADX WARN: Code duplicated, block: B:86:0x01b8  */
        /* JADX WARN: Code duplicated, block: B:88:0x01c0  */
        /* JADX WARN: Code duplicated, block: B:89:0x01ce  */
        /* JADX WARN: Code duplicated, block: B:92:0x01d4 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:94:0x01d7  */
        F N(int i10, boolean z10, long j10) {
            F fL;
            boolean z11;
            F f10;
            boolean z12;
            boolean zM;
            ViewGroup.LayoutParams layoutParams;
            q qVar;
            int iM;
            RecyclerView recyclerViewY;
            if (i10 < 0 || i10 >= RecyclerView.this.f20320C0.b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i10 + "(" + i10 + "). Item count:" + RecyclerView.this.f20320C0.b() + RecyclerView.this.S());
            }
            if (RecyclerView.this.f20320C0.e()) {
                fL = h(i10);
                if (fL != null) {
                    z11 = true;
                }
                if (fL == null && (fL = m(i10, z10)) != null) {
                    if (Q(fL)) {
                        z11 = true;
                    } else {
                        if (!z10) {
                            fL.b(4);
                            if (fL.w()) {
                                RecyclerView.this.removeDetachedView(fL.f20432a, false);
                                fL.K();
                            } else if (fL.L()) {
                                fL.e();
                            }
                            H(fL);
                        }
                        fL = null;
                    }
                }
                if (fL == null) {
                    f10 = fL;
                } else {
                    iM = RecyclerView.this.f20386x.m(i10);
                    if (iM >= 0 || iM >= RecyclerView.this.f20325F.d()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iM + ").state:" + RecyclerView.this.f20320C0.b() + RecyclerView.this.S());
                    }
                    int iF = RecyclerView.this.f20325F.f(iM);
                    if (RecyclerView.this.f20325F.h() && (fL = l(RecyclerView.this.f20325F.e(iM), iF, z10)) != null) {
                        fL.f20434c = iM;
                        z11 = true;
                    }
                    if (fL == null) {
                        F fH = i().h(iF);
                        if (fH != null) {
                            fH.D();
                            if (RecyclerView.f20306X0) {
                                r(fH);
                            }
                        }
                        fL = fH;
                    }
                    if (fL == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j10 != Long.MAX_VALUE && !this.f20516g.n(iF, nanoTime, j10)) {
                            return null;
                        }
                        RecyclerView recyclerView = RecyclerView.this;
                        F fC = recyclerView.f20325F.c(recyclerView, iF);
                        if (RecyclerView.f20309a1 && (recyclerViewY = RecyclerView.Y(fC.f20432a)) != null) {
                            fC.f20433b = new WeakReference<>(recyclerViewY);
                        }
                        this.f20516g.g(iF, RecyclerView.this.getNanoTime() - nanoTime);
                        f10 = fC;
                    } else {
                        f10 = fL;
                    }
                }
                z12 = z11;
                if (z12 && !RecyclerView.this.f20320C0.e() && f10.p(8192)) {
                    f10.F(0, 8192);
                    if (RecyclerView.this.f20320C0.f20417k) {
                        int iE = m.e(f10) | 4096;
                        RecyclerView recyclerView2 = RecyclerView.this;
                        RecyclerView.this.V0(f10, recyclerView2.f20369k0.t(recyclerView2.f20320C0, f10, iE, f10.o()));
                    }
                }
                if (RecyclerView.this.f20320C0.e() || !f10.s()) {
                    if (f10.s() || f10.z() || f10.t()) {
                        zM = M(f10, RecyclerView.this.f20386x.m(i10), i10, j10);
                    }
                    layoutParams = f10.f20432a.getLayoutParams();
                    if (layoutParams == null) {
                        qVar = (q) RecyclerView.this.generateDefaultLayoutParams();
                        f10.f20432a.setLayoutParams(qVar);
                    } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                        qVar = (q) layoutParams;
                    } else {
                        qVar = (q) RecyclerView.this.generateLayoutParams(layoutParams);
                        f10.f20432a.setLayoutParams(qVar);
                    }
                    qVar.f20499a = f10;
                    qVar.f20502d = !z12 && zM;
                    return f10;
                }
                f10.f20438g = i10;
                zM = false;
                layoutParams = f10.f20432a.getLayoutParams();
                if (layoutParams == null) {
                    qVar = (q) RecyclerView.this.generateDefaultLayoutParams();
                    f10.f20432a.setLayoutParams(qVar);
                } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                    qVar = (q) RecyclerView.this.generateLayoutParams(layoutParams);
                    f10.f20432a.setLayoutParams(qVar);
                } else {
                    qVar = (q) layoutParams;
                }
                qVar.f20499a = f10;
                qVar.f20502d = !z12 && zM;
                return f10;
            }
            fL = null;
            z11 = false;
            if (fL == null) {
                if (Q(fL)) {
                    if (!z10) {
                        fL.b(4);
                        if (fL.w()) {
                            RecyclerView.this.removeDetachedView(fL.f20432a, false);
                            fL.K();
                        } else if (fL.L()) {
                            fL.e();
                        }
                        H(fL);
                    }
                    fL = null;
                } else {
                    z11 = true;
                }
            }
            if (fL == null) {
                iM = RecyclerView.this.f20386x.m(i10);
                if (iM >= 0) {
                }
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iM + ").state:" + RecyclerView.this.f20320C0.b() + RecyclerView.this.S());
            }
            f10 = fL;
            z12 = z11;
            if (z12) {
                f10.F(0, 8192);
                if (RecyclerView.this.f20320C0.f20417k) {
                    int iE2 = m.e(f10) | 4096;
                    RecyclerView recyclerView3 = RecyclerView.this;
                    RecyclerView.this.V0(f10, recyclerView3.f20369k0.t(recyclerView3.f20320C0, f10, iE2, f10.o()));
                }
            }
            if (RecyclerView.this.f20320C0.e()) {
                if (f10.s()) {
                }
                zM = M(f10, RecyclerView.this.f20386x.m(i10), i10, j10);
            } else {
                if (f10.s()) {
                }
                zM = M(f10, RecyclerView.this.f20386x.m(i10), i10, j10);
            }
            layoutParams = f10.f20432a.getLayoutParams();
            if (layoutParams == null) {
                qVar = (q) RecyclerView.this.generateDefaultLayoutParams();
                f10.f20432a.setLayoutParams(qVar);
            } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                qVar = (q) RecyclerView.this.generateLayoutParams(layoutParams);
                f10.f20432a.setLayoutParams(qVar);
            } else {
                qVar = (q) layoutParams;
            }
            qVar.f20499a = f10;
            qVar.f20502d = !z12 && zM;
            return f10;
        }

        void O(F f10) {
            if (f10.f20446o) {
                this.f20511b.remove(f10);
            } else {
                this.f20510a.remove(f10);
            }
            f10.f20445n = null;
            f10.f20446o = false;
            f10.e();
        }

        void P() {
            p pVar = RecyclerView.this.f20327G;
            this.f20515f = this.f20514e + (pVar != null ? pVar.f20487m : 0);
            for (int size = this.f20512c.size() - 1; size >= 0 && this.f20512c.size() > this.f20515f; size--) {
                F(size);
            }
        }

        boolean Q(F f10) {
            if (f10.v()) {
                return RecyclerView.this.f20320C0.e();
            }
            int i10 = f10.f20434c;
            if (i10 >= 0 && i10 < RecyclerView.this.f20325F.d()) {
                if (RecyclerView.this.f20320C0.e() || RecyclerView.this.f20325F.f(f10.f20434c) == f10.l()) {
                    return !RecyclerView.this.f20325F.h() || f10.k() == RecyclerView.this.f20325F.e(f10.f20434c);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + f10 + RecyclerView.this.S());
        }

        void R(int i10, int i11) {
            int i12;
            int i13 = i11 + i10;
            for (int size = this.f20512c.size() - 1; size >= 0; size--) {
                F f10 = this.f20512c.get(size);
                if (f10 != null && (i12 = f10.f20434c) >= i10 && i12 < i13) {
                    f10.b(2);
                    F(size);
                }
            }
        }

        void a(F f10, boolean z10) {
            RecyclerView.r(f10);
            View view = f10.f20432a;
            androidx.recyclerview.widget.k kVar = RecyclerView.this.f20334J0;
            if (kVar != null) {
                C1371a c1371aN = kVar.n();
                C1382f0.n0(view, c1371aN instanceof androidx.recyclerview.widget.k.a ? ((androidx.recyclerview.widget.k.a) c1371aN).n(view) : null);
            }
            if (z10) {
                g(f10);
            }
            f10.f20450s = null;
            f10.f20449r = null;
            i().k(f10);
        }

        public void c() {
            this.f20510a.clear();
            E();
        }

        void d() {
            int size = this.f20512c.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f20512c.get(i10).c();
            }
            int size2 = this.f20510a.size();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f20510a.get(i11).c();
            }
            ArrayList<F> arrayList = this.f20511b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    this.f20511b.get(i12).c();
                }
            }
        }

        void e() {
            this.f20510a.clear();
            ArrayList<F> arrayList = this.f20511b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i10) {
            if (i10 >= 0 && i10 < RecyclerView.this.f20320C0.b()) {
                return !RecyclerView.this.f20320C0.e() ? i10 : RecyclerView.this.f20386x.m(i10);
            }
            throw new IndexOutOfBoundsException("invalid position " + i10 + ". State item count is " + RecyclerView.this.f20320C0.b() + RecyclerView.this.S());
        }

        void g(F f10) {
            x xVar = RecyclerView.this.f20329H;
            if (xVar != null) {
                xVar.a(f10);
            }
            int size = RecyclerView.this.f20331I.size();
            for (int i10 = 0; i10 < size; i10++) {
                RecyclerView.this.f20331I.get(i10).a(f10);
            }
            h hVar = RecyclerView.this.f20325F;
            if (hVar != null) {
                hVar.r(f10);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f20320C0 != null) {
                recyclerView.f20390z.q(f10);
            }
        }

        F h(int i10) {
            int size;
            int iM;
            ArrayList<F> arrayList = this.f20511b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    F f10 = this.f20511b.get(i11);
                    if (!f10.L() && f10.m() == i10) {
                        f10.b(32);
                        return f10;
                    }
                }
                if (RecyclerView.this.f20325F.h() && (iM = RecyclerView.this.f20386x.m(i10)) > 0 && iM < RecyclerView.this.f20325F.d()) {
                    long jE = RecyclerView.this.f20325F.e(iM);
                    for (int i12 = 0; i12 < size; i12++) {
                        F f11 = this.f20511b.get(i12);
                        if (!f11.L() && f11.k() == jE) {
                            f11.b(32);
                            return f11;
                        }
                    }
                }
            }
            return null;
        }

        v i() {
            if (this.f20516g == null) {
                this.f20516g = new v();
                u();
            }
            return this.f20516g;
        }

        int j() {
            return this.f20510a.size();
        }

        public List<F> k() {
            return this.f20513d;
        }

        F l(long j10, int i10, boolean z10) {
            for (int size = this.f20510a.size() - 1; size >= 0; size--) {
                F f10 = this.f20510a.get(size);
                if (f10.k() == j10 && !f10.L()) {
                    if (i10 == f10.l()) {
                        f10.b(32);
                        if (f10.v() && !RecyclerView.this.f20320C0.e()) {
                            f10.F(2, 14);
                        }
                        return f10;
                    }
                    if (!z10) {
                        this.f20510a.remove(size);
                        RecyclerView.this.removeDetachedView(f10.f20432a, false);
                        D(f10.f20432a);
                    }
                }
            }
            int size2 = this.f20512c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                F f11 = this.f20512c.get(size2);
                if (f11.k() == j10 && !f11.r()) {
                    if (i10 == f11.l()) {
                        if (!z10) {
                            this.f20512c.remove(size2);
                        }
                        return f11;
                    }
                    if (!z10) {
                        F(size2);
                        return null;
                    }
                }
            }
        }

        F m(int i10, boolean z10) {
            View viewE;
            int size = this.f20510a.size();
            for (int i11 = 0; i11 < size; i11++) {
                F f10 = this.f20510a.get(i11);
                if (!f10.L() && f10.m() == i10 && !f10.t() && (RecyclerView.this.f20320C0.f20414h || !f10.v())) {
                    f10.b(32);
                    return f10;
                }
            }
            if (z10 || (viewE = RecyclerView.this.f20388y.e(i10)) == null) {
                int size2 = this.f20512c.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    F f11 = this.f20512c.get(i12);
                    if (!f11.t() && f11.m() == i10 && !f11.r()) {
                        if (!z10) {
                            this.f20512c.remove(i12);
                        }
                        return f11;
                    }
                }
                return null;
            }
            F fI0 = RecyclerView.i0(viewE);
            RecyclerView.this.f20388y.s(viewE);
            int iM = RecyclerView.this.f20388y.m(viewE);
            if (iM != -1) {
                RecyclerView.this.f20388y.d(iM);
                I(viewE);
                fI0.b(8224);
                return fI0;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + fI0 + RecyclerView.this.S());
        }

        View n(int i10) {
            return this.f20510a.get(i10).f20432a;
        }

        public View o(int i10) {
            return p(i10, false);
        }

        View p(int i10, boolean z10) {
            return N(i10, z10, Long.MAX_VALUE).f20432a;
        }

        void s() {
            int size = this.f20512c.size();
            for (int i10 = 0; i10 < size; i10++) {
                q qVar = (q) this.f20512c.get(i10).f20432a.getLayoutParams();
                if (qVar != null) {
                    qVar.f20501c = true;
                }
            }
        }

        void t() {
            int size = this.f20512c.size();
            for (int i10 = 0; i10 < size; i10++) {
                F f10 = this.f20512c.get(i10);
                if (f10 != null) {
                    f10.b(6);
                    f10.a(null);
                }
            }
            h hVar = RecyclerView.this.f20325F;
            if (hVar == null || !hVar.h()) {
                E();
            }
        }

        void v(int i10, int i11) {
            int size = this.f20512c.size();
            for (int i12 = 0; i12 < size; i12++) {
                F f10 = this.f20512c.get(i12);
                if (f10 != null && f10.f20434c >= i10) {
                    f10.A(i11, false);
                }
            }
        }

        void w(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int i15;
            if (i10 < i11) {
                i12 = -1;
                i14 = i10;
                i13 = i11;
            } else {
                i12 = 1;
                i13 = i10;
                i14 = i11;
            }
            int size = this.f20512c.size();
            for (int i16 = 0; i16 < size; i16++) {
                F f10 = this.f20512c.get(i16);
                if (f10 != null && (i15 = f10.f20434c) >= i14 && i15 <= i13) {
                    if (i15 == i10) {
                        f10.A(i11 - i10, false);
                    } else {
                        f10.A(i12, false);
                    }
                }
            }
        }

        void x(int i10, int i11, boolean z10) {
            int i12 = i10 + i11;
            for (int size = this.f20512c.size() - 1; size >= 0; size--) {
                F f10 = this.f20512c.get(size);
                if (f10 != null) {
                    int i13 = f10.f20434c;
                    if (i13 >= i12) {
                        f10.A(-i11, z10);
                    } else if (i13 >= i10) {
                        f10.b(8);
                        F(size);
                    }
                }
            }
        }

        void y(h<?> hVar, h<?> hVar2, boolean z10) {
            c();
            C(hVar, true);
            i().j(hVar, hVar2, z10);
            u();
        }

        void z() {
            u();
        }

        void K(D d10) {
        }
    }

    public void I0(View view) {
    }

    public void J0(View view) {
    }

    public void O0(int i10) {
    }

    public static abstract class o {
        @Deprecated
        public void d(Rect rect, int i10, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void e(Rect rect, View view, RecyclerView recyclerView, B b10) {
            d(rect, ((q) view.getLayoutParams()).a(), recyclerView);
        }

        public void g(Canvas canvas, RecyclerView recyclerView, B b10) {
            f(canvas, recyclerView);
        }

        public void i(Canvas canvas, RecyclerView recyclerView, B b10) {
            h(canvas, recyclerView);
        }

        @Deprecated
        public void f(Canvas canvas, RecyclerView recyclerView) {
        }

        @Deprecated
        public void h(Canvas canvas, RecyclerView recyclerView) {
        }
    }

    public static abstract class u {
        public void a(RecyclerView recyclerView, int i10) {
        }

        public void b(RecyclerView recyclerView, int i10, int i11) {
        }
    }

    public void P0(int i10, int i11) {
    }
}
