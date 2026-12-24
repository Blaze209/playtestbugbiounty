package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C1382f0;
import androidx.core.view.H0;
import com.google.android.material.internal.u;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p243p8.j;
import p243p8.k;
import p243p8.l;
import p355x0.v;
import p355x0.y;

/* JADX INFO: loaded from: classes2.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final int f27182i0 = k.f42743j;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f27183A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final BottomSheetBehavior<V>.h f27184B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private ValueAnimator f27185C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f27186D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    int f27187E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    int f27188F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    float f27189G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    int f27190H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    float f27191I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    boolean f27192J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f27193K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f27194L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    int f27195M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    int f27196N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    J0.c f27197O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f27198P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f27199Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f27200R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private float f27201S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int f27202T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    int f27203U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    int f27204V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    WeakReference<V> f27205W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    WeakReference<View> f27206X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    WeakReference<View> f27207Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final ArrayList<f> f27208Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f27209a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private VelocityTracker f27210a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f27211b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    E8.b f27212b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27213c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    int f27214c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f27215d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f27216d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f27217e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    boolean f27218e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f27219f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Map<View, Integer> f27220f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f27221g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    final SparseIntArray f27222g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f27223h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final J0.c.AbstractC0060c f27224h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f27225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private J8.g f27226j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f27227k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f27228l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f27229m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f27230n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f27231o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f27232p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f27233q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f27234r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f27235s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f27236t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f27237u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f27238v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f27239w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f27240x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f27241y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private J8.k f27242z;

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f27243q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f27244u;

        a(View view, int i10) {
            this.f27243q = view;
            this.f27244u = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.a1(this.f27243q, this.f27244u, false);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f27226j != null) {
                BottomSheetBehavior.this.f27226j.a0(fFloatValue);
            }
        }
    }

    class c implements u.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f27247a;

        c(boolean z10) {
            this.f27247a = z10;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
        @Override // com.google.android.material.internal.u.c
        public H0 a(View view, H0 h10, u.d dVar) {
            boolean z10;
            androidx.core.graphics.d dVarF = h10.f(H0.m.g());
            androidx.core.graphics.d dVarF2 = h10.f(H0.m.d());
            BottomSheetBehavior.this.f27240x = dVarF.f16212b;
            boolean zG = u.g(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f27232p) {
                BottomSheetBehavior.this.f27239w = h10.j();
                paddingBottom = dVar.f27910d + BottomSheetBehavior.this.f27239w;
            }
            if (BottomSheetBehavior.this.f27233q) {
                paddingLeft = (zG ? dVar.f27909c : dVar.f27907a) + dVarF.f16211a;
            }
            if (BottomSheetBehavior.this.f27234r) {
                paddingRight = (zG ? dVar.f27907a : dVar.f27909c) + dVarF.f16213c;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z11 = true;
            if (BottomSheetBehavior.this.f27236t) {
                int i10 = marginLayoutParams.leftMargin;
                int i11 = dVarF.f16211a;
                if (i10 != i11) {
                    marginLayoutParams.leftMargin = i11;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (BottomSheetBehavior.this.f27237u) {
                int i12 = marginLayoutParams.rightMargin;
                int i13 = dVarF.f16213c;
                if (i12 != i13) {
                    marginLayoutParams.rightMargin = i13;
                    z10 = true;
                }
            }
            if (BottomSheetBehavior.this.f27238v) {
                int i14 = marginLayoutParams.topMargin;
                int i15 = dVarF.f16212b;
                if (i14 != i15) {
                    marginLayoutParams.topMargin = i15;
                } else {
                    z11 = z10;
                }
            } else {
                z11 = z10;
            }
            if (z11) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f27247a) {
                BottomSheetBehavior.this.f27230n = dVarF2.f16214d;
            }
            if (BottomSheetBehavior.this.f27232p || this.f27247a) {
                BottomSheetBehavior.this.f1(false);
            }
            return h10;
        }
    }

    class d extends J0.c.AbstractC0060c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f27249a;

        d() {
        }

        private boolean n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f27204V + bottomSheetBehavior.n0()) / 2;
        }

        @Override // J0.c.AbstractC0060c
        public int a(View view, int i10, int i11) {
            return view.getLeft();
        }

        @Override // J0.c.AbstractC0060c
        public int b(View view, int i10, int i11) {
            return p295t0.a.b(i10, BottomSheetBehavior.this.n0(), e(view));
        }

        @Override // J0.c.AbstractC0060c
        public int e(View view) {
            return BottomSheetBehavior.this.f0() ? BottomSheetBehavior.this.f27204V : BottomSheetBehavior.this.f27190H;
        }

        @Override // J0.c.AbstractC0060c
        public void j(int i10) {
            if (i10 == 1 && BottomSheetBehavior.this.f27194L) {
                BottomSheetBehavior.this.T0(1);
            }
        }

        @Override // J0.c.AbstractC0060c
        public void k(View view, int i10, int i11, int i12, int i13) {
            BottomSheetBehavior.this.k0(i11);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:6:0x0010  */
        @Override // J0.c.AbstractC0060c
        public void l(View view, float f10, float f11) {
            int i10 = 6;
            if (f11 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f27192J && bottomSheetBehavior.X0(view, f11)) {
                    if ((Math.abs(f10) < Math.abs(f11) && f11 > BottomSheetBehavior.this.f27217e) || n(view)) {
                        i10 = 5;
                    } else if (BottomSheetBehavior.this.f27211b || Math.abs(view.getTop() - BottomSheetBehavior.this.n0()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f27188F)) {
                        i10 = 3;
                    }
                } else if (f11 == 0.0f || Math.abs(f10) > Math.abs(f11)) {
                    int top = view.getTop();
                    if (!BottomSheetBehavior.this.f27211b) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i11 = bottomSheetBehavior2.f27188F;
                        if (top < i11) {
                            if (top < Math.abs(top - bottomSheetBehavior2.f27190H)) {
                                i10 = 3;
                            } else if (BottomSheetBehavior.this.Y0()) {
                                i10 = 4;
                            }
                        } else if (Math.abs(top - i11) >= Math.abs(top - BottomSheetBehavior.this.f27190H) || BottomSheetBehavior.this.Y0()) {
                            i10 = 4;
                        }
                    } else if (Math.abs(top - BottomSheetBehavior.this.f27187E) < Math.abs(top - BottomSheetBehavior.this.f27190H)) {
                        i10 = 3;
                    } else {
                        i10 = 4;
                    }
                } else if (BottomSheetBehavior.this.f27211b) {
                    i10 = 4;
                } else {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.f27188F) >= Math.abs(top2 - BottomSheetBehavior.this.f27190H) || BottomSheetBehavior.this.Y0()) {
                        i10 = 4;
                    }
                }
            } else if (BottomSheetBehavior.this.f27211b) {
                i10 = 3;
            } else {
                int top3 = view.getTop();
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f27249a;
                if (BottomSheetBehavior.this.Y0()) {
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior3.V0(jCurrentTimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.f27204V)) {
                        i10 = 4;
                    }
                } else if (top3 <= BottomSheetBehavior.this.f27188F) {
                }
                i10 = 3;
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.a1(view, i10, bottomSheetBehavior4.Z0());
        }

        @Override // J0.c.AbstractC0060c
        public boolean m(View view, int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.f27195M;
            if (i11 == 1 || bottomSheetBehavior.f27218e0) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.f27214c0 == i10) {
                WeakReference<View> weakReference = bottomSheetBehavior.f27207Y;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f27249a = System.currentTimeMillis();
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.f27205W;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    class e implements y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f27251a;

        e(int i10) {
            this.f27251a = i10;
        }

        @Override // p355x0.y
        public boolean a(View view, y.a aVar) {
            BottomSheetBehavior.this.S0(this.f27251a);
            return true;
        }
    }

    public BottomSheetBehavior() {
        this.f27209a = 0;
        this.f27211b = true;
        this.f27213c = false;
        this.f27228l = -1;
        this.f27229m = -1;
        this.f27184B = new h(this, null);
        this.f27189G = 0.5f;
        this.f27191I = -1.0f;
        this.f27194L = true;
        this.f27195M = 4;
        this.f27196N = 4;
        this.f27201S = 0.1f;
        this.f27208Z = new ArrayList<>();
        this.f27216d0 = -1;
        this.f27222g0 = new SparseIntArray();
        this.f27224h0 = new d();
    }

    private void B0(View view, v.a aVar, int i10) {
        C1382f0.j0(view, aVar, null, h0(i10));
    }

    private void C0() {
        this.f27214c0 = -1;
        this.f27216d0 = -1;
        VelocityTracker velocityTracker = this.f27210a0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f27210a0 = null;
        }
    }

    private void D0(g gVar) {
        int i10 = this.f27209a;
        if (i10 == 0) {
            return;
        }
        if (i10 == -1 || (i10 & 1) == 1) {
            this.f27219f = gVar.f27254w;
        }
        if (i10 == -1 || (i10 & 2) == 2) {
            this.f27211b = gVar.f27255x;
        }
        if (i10 == -1 || (i10 & 4) == 4) {
            this.f27192J = gVar.f27256y;
        }
        if (i10 == -1 || (i10 & 8) == 8) {
            this.f27193K = gVar.f27257z;
        }
    }

    private void E0(V v10, Runnable runnable) {
        if (y0(v10)) {
            v10.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void U0(View view) {
        boolean z10 = (Build.VERSION.SDK_INT < 29 || v0() || this.f27221g) ? false : true;
        if (this.f27232p || this.f27233q || this.f27234r || this.f27236t || this.f27237u || this.f27238v || z10) {
            u.b(view, new c(z10));
        }
    }

    private boolean W0() {
        return this.f27197O != null && (this.f27194L || this.f27195M == 1);
    }

    private int X(View view, int i10, int i11) {
        return C1382f0.c(view, view.getResources().getString(i10), h0(i11));
    }

    private void Z() {
        int iD0 = d0();
        if (this.f27211b) {
            this.f27190H = Math.max(this.f27204V - iD0, this.f27187E);
        } else {
            this.f27190H = this.f27204V - iD0;
        }
    }

    private float a0(float f10, RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f10 > 0.0f) {
                return radius / f10;
            }
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a1(View view, int i10, boolean z10) {
        int iR0 = r0(i10);
        J0.c cVar = this.f27197O;
        if (cVar == null || (!z10 ? cVar.Q(view, view.getLeft(), iR0) : cVar.O(view.getLeft(), iR0))) {
            T0(i10);
            return;
        }
        T0(2);
        d1(i10, true);
        this.f27184B.c(i10);
    }

    private void b0() {
        this.f27188F = (int) (this.f27204V * (1.0f - this.f27189G));
    }

    private void b1() {
        WeakReference<V> weakReference = this.f27205W;
        if (weakReference != null) {
            c1(weakReference.get(), 0);
        }
        WeakReference<View> weakReference2 = this.f27206X;
        if (weakReference2 != null) {
            c1(weakReference2.get(), 1);
        }
    }

    private float c0() {
        WeakReference<V> weakReference;
        WindowInsets rootWindowInsets;
        if (this.f27226j == null || (weakReference = this.f27205W) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        V v10 = this.f27205W.get();
        if (!t0() || (rootWindowInsets = v10.getRootWindowInsets()) == null) {
            return 0.0f;
        }
        return Math.max(a0(this.f27226j.H(), rootWindowInsets.getRoundedCorner(0)), a0(this.f27226j.I(), rootWindowInsets.getRoundedCorner(1)));
    }

    private void c1(View view, int i10) {
        if (view == null) {
            return;
        }
        g0(view, i10);
        if (!this.f27211b && this.f27195M != 6) {
            this.f27222g0.put(i10, X(view, j.f42705a, 6));
        }
        if (this.f27192J && x0() && this.f27195M != 5) {
            B0(view, v.a.f48764y, 5);
        }
        int i11 = this.f27195M;
        if (i11 == 3) {
            B0(view, v.a.f48763x, this.f27211b ? 4 : 6);
            return;
        }
        if (i11 == 4) {
            B0(view, v.a.f48762w, this.f27211b ? 3 : 6);
        } else {
            if (i11 != 6) {
                return;
            }
            B0(view, v.a.f48763x, 4);
            B0(view, v.a.f48762w, 3);
        }
    }

    private int d0() {
        int i10;
        if (this.f27221g) {
            return Math.min(Math.max(this.f27223h, this.f27204V - ((this.f27203U * 9) / 16)), this.f27202T) + this.f27239w;
        }
        return (this.f27231o || this.f27232p || (i10 = this.f27230n) <= 0) ? this.f27219f + this.f27239w : Math.max(this.f27219f, i10 + this.f27225i);
    }

    private void d1(int i10, boolean z10) {
        boolean zU0;
        ValueAnimator valueAnimator;
        if (i10 == 2 || this.f27183A == (zU0 = u0()) || this.f27226j == null) {
            return;
        }
        this.f27183A = zU0;
        if (!z10 || (valueAnimator = this.f27185C) == null) {
            ValueAnimator valueAnimator2 = this.f27185C;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f27185C.cancel();
            }
            this.f27226j.a0(this.f27183A ? c0() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f27185C.reverse();
        } else {
            this.f27185C.setFloatValues(this.f27226j.w(), zU0 ? c0() : 1.0f);
            this.f27185C.start();
        }
    }

    private float e0(int i10) {
        float f10;
        float fN0;
        int i11 = this.f27190H;
        if (i10 > i11 || i11 == n0()) {
            int i12 = this.f27190H;
            f10 = i12 - i10;
            fN0 = this.f27204V - i12;
        } else {
            int i13 = this.f27190H;
            f10 = i13 - i10;
            fN0 = i13 - n0();
        }
        return f10 / fN0;
    }

    private void e1(boolean z10) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.f27205W;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.f27220f0 != null) {
                    return;
                } else {
                    this.f27220f0 = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.f27205W.get()) {
                    if (z10) {
                        this.f27220f0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f27213c) {
                            C1382f0.w0(childAt, 4);
                        }
                    } else if (this.f27213c && (map = this.f27220f0) != null && map.containsKey(childAt)) {
                        C1382f0.w0(childAt, this.f27220f0.get(childAt).intValue());
                    }
                }
            }
            if (!z10) {
                this.f27220f0 = null;
            } else if (this.f27213c) {
                this.f27205W.get().sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f0() {
        return w0() && x0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f1(boolean z10) {
        V v10;
        if (this.f27205W != null) {
            Z();
            if (this.f27195M != 4 || (v10 = this.f27205W.get()) == null) {
                return;
            }
            if (z10) {
                S0(4);
            } else {
                v10.requestLayout();
            }
        }
    }

    private void g0(View view, int i10) {
        if (view == null) {
            return;
        }
        C1382f0.h0(view, 524288);
        C1382f0.h0(view, 262144);
        C1382f0.h0(view, 1048576);
        int i11 = this.f27222g0.get(i10, -1);
        if (i11 != -1) {
            C1382f0.h0(view, i11);
            this.f27222g0.delete(i10);
        }
    }

    private y h0(int i10) {
        return new e(i10);
    }

    private void i0(Context context) {
        if (this.f27242z == null) {
            return;
        }
        J8.g gVar = new J8.g(this.f27242z);
        this.f27226j = gVar;
        gVar.O(context);
        ColorStateList colorStateList = this.f27227k;
        if (colorStateList != null) {
            this.f27226j.Z(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f27226j.setTint(typedValue.data);
    }

    private void j0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(c0(), 1.0f);
        this.f27185C = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f27185C.addUpdateListener(new b());
    }

    private int m0(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
    }

    private int r0(int i10) {
        if (i10 == 3) {
            return n0();
        }
        if (i10 == 4) {
            return this.f27190H;
        }
        if (i10 == 5) {
            return this.f27204V;
        }
        if (i10 == 6) {
            return this.f27188F;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i10);
    }

    private float s0() {
        VelocityTracker velocityTracker = this.f27210a0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f27215d);
        return this.f27210a0.getYVelocity(this.f27214c0);
    }

    private boolean t0() {
        WeakReference<V> weakReference = this.f27205W;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        int[] iArr = new int[2];
        this.f27205W.get().getLocationOnScreen(iArr);
        return iArr[1] == 0;
    }

    private boolean u0() {
        return this.f27195M == 3 && (this.f27241y || t0());
    }

    private boolean y0(V v10) {
        ViewParent parent = v10.getParent();
        return parent != null && parent.isLayoutRequested() && C1382f0.Q(v10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, V v10, View view, View view2, int i10, int i11) {
        this.f27199Q = 0;
        this.f27200R = false;
        return (i10 & 2) != 0;
    }

    public void A0(f fVar) {
        this.f27208Z.remove(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void C(CoordinatorLayout coordinatorLayout, V v10, View view, int i10) {
        WeakReference<View> weakReference;
        int i11 = 3;
        if (v10.getTop() == n0()) {
            T0(3);
            return;
        }
        if (!z0() || ((weakReference = this.f27207Y) != null && view == weakReference.get() && this.f27200R)) {
            if (this.f27199Q > 0) {
                if (!this.f27211b && v10.getTop() > this.f27188F) {
                    i11 = 6;
                }
            } else if (this.f27192J && X0(v10, s0())) {
                i11 = 5;
            } else if (this.f27199Q == 0) {
                int top = v10.getTop();
                if (!this.f27211b) {
                    int i12 = this.f27188F;
                    if (top < i12) {
                        if (top >= Math.abs(top - this.f27190H)) {
                            if (Y0()) {
                                i11 = 4;
                            } else {
                                i11 = 6;
                            }
                        }
                    } else if (Math.abs(top - i12) < Math.abs(top - this.f27190H)) {
                        i11 = 6;
                    } else {
                        i11 = 4;
                    }
                } else if (Math.abs(top - this.f27187E) >= Math.abs(top - this.f27190H)) {
                    i11 = 4;
                }
            } else {
                if (!this.f27211b) {
                    int top2 = v10.getTop();
                    if (Math.abs(top2 - this.f27188F) < Math.abs(top2 - this.f27190H)) {
                        i11 = 6;
                    }
                }
                i11 = 4;
            }
            a1(v10, i11, false);
            this.f27200R = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (!v10.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f27195M == 1 && actionMasked == 0) {
            return true;
        }
        if (W0()) {
            this.f27197O.F(motionEvent);
        }
        if (actionMasked == 0) {
            C0();
        }
        if (this.f27210a0 == null) {
            this.f27210a0 = VelocityTracker.obtain();
        }
        this.f27210a0.addMovement(motionEvent);
        if (W0() && actionMasked == 2 && !this.f27198P && Math.abs(this.f27216d0 - motionEvent.getY()) > this.f27197O.z()) {
            this.f27197O.b(v10, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f27198P;
    }

    public void F0(boolean z10) {
        this.f27194L = z10;
    }

    public void G0(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f27186D = i10;
        d1(this.f27195M, true);
    }

    public void H0(boolean z10) {
        if (this.f27211b == z10) {
            return;
        }
        this.f27211b = z10;
        if (this.f27205W != null) {
            Z();
        }
        T0((this.f27211b && this.f27195M == 6) ? 3 : this.f27195M);
        d1(this.f27195M, true);
        b1();
    }

    public void I0(boolean z10) {
        this.f27231o = z10;
    }

    public void J0(float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f27189G = f10;
        if (this.f27205W != null) {
            b0();
        }
    }

    public void K0(boolean z10) {
        if (this.f27192J != z10) {
            this.f27192J = z10;
            if (!z10 && this.f27195M == 5) {
                S0(4);
            }
            b1();
        }
    }

    public void L0(int i10) {
        this.f27229m = i10;
    }

    public void M0(int i10) {
        this.f27228l = i10;
    }

    public void N0(int i10) {
        O0(i10, false);
    }

    public final void O0(int i10, boolean z10) {
        if (i10 == -1) {
            if (this.f27221g) {
                return;
            } else {
                this.f27221g = true;
            }
        } else {
            if (!this.f27221g && this.f27219f == i10) {
                return;
            }
            this.f27221g = false;
            this.f27219f = Math.max(0, i10);
        }
        f1(z10);
    }

    public void P0(int i10) {
        this.f27209a = i10;
    }

    public void Q0(int i10) {
        this.f27217e = i10;
    }

    public void R0(boolean z10) {
        this.f27193K = z10;
    }

    public void S0(int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!this.f27192J && i10 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i10);
            return;
        }
        int i11 = (i10 == 6 && this.f27211b && r0(i10) <= this.f27187E) ? 3 : i10;
        WeakReference<V> weakReference = this.f27205W;
        if (weakReference == null || weakReference.get() == null) {
            T0(i10);
        } else {
            V v10 = this.f27205W.get();
            E0(v10, new a(v10, i11));
        }
    }

    void T0(int i10) {
        V v10;
        if (this.f27195M == i10) {
            return;
        }
        this.f27195M = i10;
        if (i10 == 4 || i10 == 3 || i10 == 6 || (this.f27192J && i10 == 5)) {
            this.f27196N = i10;
        }
        WeakReference<V> weakReference = this.f27205W;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        if (i10 == 3) {
            e1(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            e1(false);
        }
        d1(i10, true);
        for (int i11 = 0; i11 < this.f27208Z.size(); i11++) {
            this.f27208Z.get(i11).c(v10, i10);
        }
        b1();
    }

    public boolean V0(long j10, float f10) {
        return false;
    }

    boolean X0(View view, float f10) {
        if (this.f27193K) {
            return true;
        }
        if (x0() && view.getTop() >= this.f27190H) {
            return Math.abs((((float) view.getTop()) + (f10 * this.f27201S)) - ((float) this.f27190H)) / ((float) d0()) > 0.5f;
        }
        return false;
    }

    public void Y(f fVar) {
        if (this.f27208Z.contains(fVar)) {
            return;
        }
        this.f27208Z.add(fVar);
    }

    public boolean Y0() {
        return false;
    }

    public boolean Z0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        super.g(fVar);
        this.f27205W = null;
        this.f27197O = null;
        this.f27212b0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void j() {
        super.j();
        this.f27205W = null;
        this.f27197O = null;
        this.f27212b0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        int i10;
        J0.c cVar;
        if (!v10.isShown() || !this.f27194L) {
            this.f27198P = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            C0();
        }
        if (this.f27210a0 == null) {
            this.f27210a0 = VelocityTracker.obtain();
        }
        this.f27210a0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x10 = (int) motionEvent.getX();
            this.f27216d0 = (int) motionEvent.getY();
            if (this.f27195M != 2) {
                WeakReference<View> weakReference = this.f27207Y;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.C(view, x10, this.f27216d0)) {
                    this.f27214c0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f27218e0 = true;
                }
            }
            this.f27198P = this.f27214c0 == -1 && !coordinatorLayout.C(v10, x10, this.f27216d0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f27218e0 = false;
            this.f27214c0 = -1;
            if (this.f27198P) {
                this.f27198P = false;
                return false;
            }
        }
        if (!this.f27198P && (cVar = this.f27197O) != null && cVar.P(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.f27207Y;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.f27198P || this.f27195M == 1 || coordinatorLayout.C(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f27197O == null || (i10 = this.f27216d0) == -1 || Math.abs(((float) i10) - motionEvent.getY()) <= ((float) this.f27197O.z())) ? false : true;
    }

    void k0(int i10) {
        V v10 = this.f27205W.get();
        if (v10 == null || this.f27208Z.isEmpty()) {
            return;
        }
        float fE0 = e0(i10);
        for (int i11 = 0; i11 < this.f27208Z.size(); i11++) {
            this.f27208Z.get(i11).b(v10, fE0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        if (C1382f0.w(coordinatorLayout) && !C1382f0.w(v10)) {
            v10.setFitsSystemWindows(true);
        }
        if (this.f27205W == null) {
            this.f27223h = coordinatorLayout.getResources().getDimensionPixelSize(p243p8.d.f42582i);
            U0(v10);
            C1382f0.J0(v10, new com.google.android.material.bottomsheet.a(v10));
            this.f27205W = new WeakReference<>(v10);
            this.f27212b0 = new E8.b(v10);
            J8.g gVar = this.f27226j;
            if (gVar != null) {
                C1382f0.r0(v10, gVar);
                J8.g gVar2 = this.f27226j;
                float fU = this.f27191I;
                if (fU == -1.0f) {
                    fU = C1382f0.u(v10);
                }
                gVar2.Y(fU);
            } else {
                ColorStateList colorStateList = this.f27227k;
                if (colorStateList != null) {
                    C1382f0.s0(v10, colorStateList);
                }
            }
            b1();
            if (C1382f0.x(v10) == 0) {
                C1382f0.w0(v10, 1);
            }
        }
        if (this.f27197O == null) {
            this.f27197O = J0.c.o(coordinatorLayout, this.f27224h0);
        }
        int top = v10.getTop();
        coordinatorLayout.K(v10, i10);
        this.f27203U = coordinatorLayout.getWidth();
        this.f27204V = coordinatorLayout.getHeight();
        int height = v10.getHeight();
        this.f27202T = height;
        int iMin = this.f27204V;
        int i11 = iMin - height;
        int i12 = this.f27240x;
        if (i11 < i12) {
            if (this.f27235s) {
                int i13 = this.f27229m;
                if (i13 != -1) {
                    iMin = Math.min(iMin, i13);
                }
                this.f27202T = iMin;
            } else {
                int iMin2 = iMin - i12;
                int i14 = this.f27229m;
                if (i14 != -1) {
                    iMin2 = Math.min(iMin2, i14);
                }
                this.f27202T = iMin2;
            }
        }
        this.f27187E = Math.max(0, this.f27204V - this.f27202T);
        b0();
        Z();
        int i15 = this.f27195M;
        if (i15 == 3) {
            C1382f0.Y(v10, n0());
        } else if (i15 == 6) {
            C1382f0.Y(v10, this.f27188F);
        } else if (this.f27192J && i15 == 5) {
            C1382f0.Y(v10, this.f27204V);
        } else if (i15 == 4) {
            C1382f0.Y(v10, this.f27190H);
        } else if (i15 == 1 || i15 == 2) {
            C1382f0.Y(v10, top - v10.getTop());
        }
        d1(this.f27195M, false);
        this.f27207Y = new WeakReference<>(l0(v10));
        for (int i16 = 0; i16 < this.f27208Z.size(); i16++) {
            this.f27208Z.get(i16).a(v10);
        }
        return true;
    }

    View l0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (C1382f0.S(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View viewL0 = l0(viewGroup.getChildAt(i10));
                if (viewL0 != null) {
                    return viewL0;
                }
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        v10.measure(m0(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f27228l, marginLayoutParams.width), m0(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, this.f27229m, marginLayoutParams.height));
        return true;
    }

    public int n0() {
        if (this.f27211b) {
            return this.f27187E;
        }
        return Math.max(this.f27186D, this.f27235s ? 0 : this.f27240x);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(CoordinatorLayout coordinatorLayout, V v10, View view, float f10, float f11) {
        WeakReference<View> weakReference;
        if (z0() && (weakReference = this.f27207Y) != null && view == weakReference.get()) {
            return this.f27195M != 3 || super.o(coordinatorLayout, v10, view, f10, f11);
        }
        return false;
    }

    public float o0() {
        return this.f27189G;
    }

    public int p0() {
        if (this.f27221g) {
            return -1;
        }
        return this.f27219f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void q(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.f27207Y;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (!z0() || view == view2) {
            int top = v10.getTop();
            int i13 = top - i11;
            if (i11 > 0) {
                if (i13 < n0()) {
                    int iN0 = top - n0();
                    iArr[1] = iN0;
                    C1382f0.Y(v10, -iN0);
                    T0(3);
                } else {
                    if (!this.f27194L) {
                        return;
                    }
                    iArr[1] = i11;
                    C1382f0.Y(v10, -i11);
                    T0(1);
                }
            } else if (i11 < 0 && !view.canScrollVertically(-1)) {
                if (i13 > this.f27190H && !f0()) {
                    int i14 = top - this.f27190H;
                    iArr[1] = i14;
                    C1382f0.Y(v10, -i14);
                    T0(4);
                } else {
                    if (!this.f27194L) {
                        return;
                    }
                    iArr[1] = i11;
                    C1382f0.Y(v10, -i11);
                    T0(1);
                }
            }
            k0(v10.getTop());
            this.f27199Q = i11;
            this.f27200R = true;
        }
    }

    public int q0() {
        return this.f27195M;
    }

    public boolean v0() {
        return this.f27231o;
    }

    public boolean w0() {
        return this.f27192J;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, V v10, Parcelable parcelable) {
        g gVar = (g) parcelable;
        super.x(coordinatorLayout, v10, gVar.a());
        D0(gVar);
        int i10 = gVar.f27253v;
        if (i10 == 1 || i10 == 2) {
            this.f27195M = 4;
            this.f27196N = 4;
        } else {
            this.f27195M = i10;
            this.f27196N = i10;
        }
    }

    public boolean x0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout coordinatorLayout, V v10) {
        return new g(super.y(coordinatorLayout, v10), (BottomSheetBehavior<?>) this);
    }

    public boolean z0() {
        return true;
    }

    private class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f27258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f27259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f27260c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.f27259b = false;
                J0.c cVar = BottomSheetBehavior.this.f27197O;
                if (cVar != null && cVar.m(true)) {
                    h hVar = h.this;
                    hVar.c(hVar.f27258a);
                    return;
                }
                h hVar2 = h.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f27195M == 2) {
                    bottomSheetBehavior.T0(hVar2.f27258a);
                }
            }
        }

        private h() {
            this.f27260c = new a();
        }

        void c(int i10) {
            WeakReference<V> weakReference = BottomSheetBehavior.this.f27205W;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f27258a = i10;
            if (this.f27259b) {
                return;
            }
            C1382f0.f0(BottomSheetBehavior.this.f27205W.get(), this.f27260c);
            this.f27259b = true;
        }

        /* synthetic */ h(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }
    }

    protected static class g extends I0.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final int f27253v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f27254w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        boolean f27255x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        boolean f27256y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        boolean f27257z;

        class a implements Parcelable.ClassLoaderCreator<g> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f27253v = parcel.readInt();
            this.f27254w = parcel.readInt();
            this.f27255x = parcel.readInt() == 1;
            this.f27256y = parcel.readInt() == 1;
            this.f27257z = parcel.readInt() == 1;
        }

        @Override // I0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f27253v);
            parcel.writeInt(this.f27254w);
            parcel.writeInt(this.f27255x ? 1 : 0);
            parcel.writeInt(this.f27256y ? 1 : 0);
            parcel.writeInt(this.f27257z ? 1 : 0);
        }

        public g(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f27253v = bottomSheetBehavior.f27195M;
            this.f27254w = ((BottomSheetBehavior) bottomSheetBehavior).f27219f;
            this.f27255x = ((BottomSheetBehavior) bottomSheetBehavior).f27211b;
            this.f27256y = bottomSheetBehavior.f27192J;
            this.f27257z = ((BottomSheetBehavior) bottomSheetBehavior).f27193K;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i10;
        super(context, attributeSet);
        this.f27209a = 0;
        this.f27211b = true;
        this.f27213c = false;
        this.f27228l = -1;
        this.f27229m = -1;
        this.f27184B = new h(this, null);
        this.f27189G = 0.5f;
        this.f27191I = -1.0f;
        this.f27194L = true;
        this.f27195M = 4;
        this.f27196N = 4;
        this.f27201S = 0.1f;
        this.f27208Z = new ArrayList<>();
        this.f27216d0 = -1;
        this.f27222g0 = new SparseIntArray();
        this.f27224h0 = new d();
        this.f27225i = context.getResources().getDimensionPixelSize(p243p8.d.f42595o0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f43117n0);
        if (typedArrayObtainStyledAttributes.hasValue(l.f43153r0)) {
            this.f27227k = G8.c.a(context, typedArrayObtainStyledAttributes, l.f43153r0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(l.f42842J0)) {
            this.f27242z = J8.k.e(context, attributeSet, p243p8.b.f42507e, f27182i0).m();
        }
        i0(context);
        j0();
        this.f27191I = typedArrayObtainStyledAttributes.getDimension(l.f43144q0, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(l.f43126o0)) {
            M0(typedArrayObtainStyledAttributes.getDimensionPixelSize(l.f43126o0, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(l.f43135p0)) {
            L0(typedArrayObtainStyledAttributes.getDimensionPixelSize(l.f43135p0, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(l.f43207x0);
        if (typedValuePeekValue != null && (i10 = typedValuePeekValue.data) == -1) {
            N0(i10);
        } else {
            N0(typedArrayObtainStyledAttributes.getDimensionPixelSize(l.f43207x0, -1));
        }
        K0(typedArrayObtainStyledAttributes.getBoolean(l.f43198w0, false));
        I0(typedArrayObtainStyledAttributes.getBoolean(l.f42770B0, false));
        H0(typedArrayObtainStyledAttributes.getBoolean(l.f43180u0, true));
        R0(typedArrayObtainStyledAttributes.getBoolean(l.f42761A0, false));
        F0(typedArrayObtainStyledAttributes.getBoolean(l.f43162s0, true));
        P0(typedArrayObtainStyledAttributes.getInt(l.f43216y0, 0));
        J0(typedArrayObtainStyledAttributes.getFloat(l.f43189v0, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(l.f43171t0);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            G0(typedValuePeekValue2.data);
        } else {
            G0(typedArrayObtainStyledAttributes.getDimensionPixelOffset(l.f43171t0, 0));
        }
        Q0(typedArrayObtainStyledAttributes.getInt(l.f43225z0, 500));
        this.f27232p = typedArrayObtainStyledAttributes.getBoolean(l.f42806F0, false);
        this.f27233q = typedArrayObtainStyledAttributes.getBoolean(l.f42815G0, false);
        this.f27234r = typedArrayObtainStyledAttributes.getBoolean(l.f42824H0, false);
        this.f27235s = typedArrayObtainStyledAttributes.getBoolean(l.f42833I0, true);
        this.f27236t = typedArrayObtainStyledAttributes.getBoolean(l.f42779C0, false);
        this.f27237u = typedArrayObtainStyledAttributes.getBoolean(l.f42788D0, false);
        this.f27238v = typedArrayObtainStyledAttributes.getBoolean(l.f42797E0, false);
        this.f27241y = typedArrayObtainStyledAttributes.getBoolean(l.f42851K0, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f27215d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static abstract class f {
        public abstract void b(View view, float f10);

        public abstract void c(View view, int i10);

        void a(View view) {
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
    }
}
