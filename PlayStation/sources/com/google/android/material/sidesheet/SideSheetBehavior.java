package com.google.android.material.sidesheet;

import J8.k;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C1382f0;
import androidx.core.view.C1416x;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p243p8.j;
import p243p8.l;
import p355x0.v;
import p355x0.y;

/* JADX INFO: loaded from: classes2.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f28048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f28049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private J8.g f28050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ColorStateList f28051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f28052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SideSheetBehavior<V>.c f28053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f28054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f28055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f28056i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f28057j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private J0.c f28058k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f28059l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f28060m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f28061n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f28062o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f28063p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f28064q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private WeakReference<V> f28065r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private WeakReference<View> f28066s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f28067t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private VelocityTracker f28068u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private E8.d f28069v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f28070w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Set<g> f28071x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final J0.c.AbstractC0060c f28072y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f28047z = j.f42704B;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int f28046A = p243p8.k.f42749p;

    class a extends J0.c.AbstractC0060c {
        a() {
        }

        @Override // J0.c.AbstractC0060c
        public int a(View view, int i10, int i11) {
            return p295t0.a.b(i10, SideSheetBehavior.this.f28048a.f(), SideSheetBehavior.this.f28048a.e());
        }

        @Override // J0.c.AbstractC0060c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // J0.c.AbstractC0060c
        public int d(View view) {
            return SideSheetBehavior.this.f28061n + SideSheetBehavior.this.d0();
        }

        @Override // J0.c.AbstractC0060c
        public void j(int i10) {
            if (i10 == 1 && SideSheetBehavior.this.f28055h) {
                SideSheetBehavior.this.B0(1);
            }
        }

        @Override // J0.c.AbstractC0060c
        public void k(View view, int i10, int i11, int i12, int i13) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewZ = SideSheetBehavior.this.Z();
            if (viewZ != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewZ.getLayoutParams()) != null) {
                SideSheetBehavior.this.f28048a.n(marginLayoutParams, view.getLeft(), view.getRight());
                viewZ.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.V(view, i10);
        }

        @Override // J0.c.AbstractC0060c
        public void l(View view, float f10, float f11) {
            int iR = SideSheetBehavior.this.R(view, f10, f11);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.G0(view, iR, sideSheetBehavior.F0());
        }

        @Override // J0.c.AbstractC0060c
        public boolean m(View view, int i10) {
            return (SideSheetBehavior.this.f28056i == 1 || SideSheetBehavior.this.f28065r == null || SideSheetBehavior.this.f28065r.get() != view) ? false : true;
        }
    }

    class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f28075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f28076b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f28077c = new Runnable() { // from class: com.google.android.material.sidesheet.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f28081q.c();
            }
        };

        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            this.f28076b = false;
            if (SideSheetBehavior.this.f28058k != null && SideSheetBehavior.this.f28058k.m(true)) {
                b(this.f28075a);
            } else if (SideSheetBehavior.this.f28056i == 2) {
                SideSheetBehavior.this.B0(this.f28075a);
            }
        }

        void b(int i10) {
            if (SideSheetBehavior.this.f28065r == null || SideSheetBehavior.this.f28065r.get() == null) {
                return;
            }
            this.f28075a = i10;
            if (this.f28076b) {
                return;
            }
            C1382f0.f0((View) SideSheetBehavior.this.f28065r.get(), this.f28077c);
            this.f28076b = true;
        }
    }

    public SideSheetBehavior() {
        this.f28053f = new c();
        this.f28055h = true;
        this.f28056i = 5;
        this.f28057j = 5;
        this.f28060m = 0.1f;
        this.f28067t = -1;
        this.f28071x = new LinkedHashSet();
        this.f28072y = new a();
    }

    private boolean C0() {
        return this.f28058k != null && (this.f28055h || this.f28056i == 1);
    }

    private boolean E0(V v10) {
        return (v10.isShown() || C1382f0.o(v10) != null) && this.f28055h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G0(View view, int i10, boolean z10) {
        if (!p0(view, i10, z10)) {
            B0(i10);
        } else {
            B0(2);
            this.f28053f.b(i10);
        }
    }

    private void H0() {
        V v10;
        WeakReference<V> weakReference = this.f28065r;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        C1382f0.h0(v10, 262144);
        C1382f0.h0(v10, 1048576);
        if (this.f28056i != 5) {
            t0(v10, v.a.f48764y, 5);
        }
        if (this.f28056i != 3) {
            t0(v10, v.a.f48762w, 3);
        }
    }

    private void I0(k kVar) {
        J8.g gVar = this.f28050c;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
    }

    private void J0(View view) {
        int i10 = this.f28056i == 5 ? 4 : 0;
        if (view.getVisibility() != i10) {
            view.setVisibility(i10);
        }
    }

    private int P(int i10, V v10) {
        int i11 = this.f28056i;
        if (i11 == 1 || i11 == 2) {
            return i10 - this.f28048a.g(v10);
        }
        if (i11 == 3) {
            return 0;
        }
        if (i11 == 5) {
            return this.f28048a.d();
        }
        throw new IllegalStateException("Unexpected value: " + this.f28056i);
    }

    private float Q(float f10, float f11) {
        return Math.abs(f10 - f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int R(View view, float f10, float f11) {
        if (n0(f10)) {
            return 3;
        }
        if (D0(view, f10)) {
            if (!this.f28048a.l(f10, f11) && !this.f28048a.k(view)) {
                return 3;
            }
        } else if (f10 == 0.0f || !e.a(f10, f11)) {
            int left = view.getLeft();
            if (Math.abs(left - a0()) < Math.abs(left - this.f28048a.d())) {
                return 3;
            }
        }
        return 5;
    }

    private void S() {
        WeakReference<View> weakReference = this.f28066s;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f28066s = null;
    }

    private y T(final int i10) {
        return new y() { // from class: K8.a
            @Override // p355x0.y
            public final boolean a(View view, y.a aVar) {
                return this.f5063a.q0(i10, view, aVar);
            }
        };
    }

    private void U(Context context) {
        if (this.f28052e == null) {
            return;
        }
        J8.g gVar = new J8.g(this.f28052e);
        this.f28050c = gVar;
        gVar.O(context);
        ColorStateList colorStateList = this.f28051d;
        if (colorStateList != null) {
            this.f28050c.Z(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f28050c.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(View view, int i10) {
        if (this.f28071x.isEmpty()) {
            return;
        }
        float fB = this.f28048a.b(i10);
        Iterator<g> it = this.f28071x.iterator();
        while (it.hasNext()) {
            it.next().b(view, fB);
        }
    }

    private void W(View view) {
        if (C1382f0.o(view) == null) {
            C1382f0.q0(view, view.getResources().getString(f28047z));
        }
    }

    private int X(int i10, int i11, int i12, int i13) {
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

    private CoordinatorLayout.f j0() {
        V v10;
        WeakReference<V> weakReference = this.f28065r;
        if (weakReference == null || (v10 = weakReference.get()) == null || !(v10.getLayoutParams() instanceof CoordinatorLayout.f)) {
            return null;
        }
        return (CoordinatorLayout.f) v10.getLayoutParams();
    }

    private boolean k0() {
        CoordinatorLayout.f fVarJ0 = j0();
        return fVarJ0 != null && ((ViewGroup.MarginLayoutParams) fVarJ0).leftMargin > 0;
    }

    private boolean l0() {
        CoordinatorLayout.f fVarJ0 = j0();
        return fVarJ0 != null && ((ViewGroup.MarginLayoutParams) fVarJ0).rightMargin > 0;
    }

    private boolean m0(MotionEvent motionEvent) {
        return C0() && Q((float) this.f28070w, motionEvent.getX()) > ((float) this.f28058k.z());
    }

    private boolean n0(float f10) {
        return this.f28048a.j(f10);
    }

    private boolean o0(V v10) {
        ViewParent parent = v10.getParent();
        return parent != null && parent.isLayoutRequested() && C1382f0.Q(v10);
    }

    private boolean p0(View view, int i10, boolean z10) {
        int iE0 = e0(i10);
        J0.c cVarI0 = i0();
        return cVarI0 != null && (!z10 ? !cVarI0.Q(view, iE0, view.getTop()) : !cVarI0.O(iE0, view.getTop()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean q0(int i10, View view, y.a aVar) {
        A0(i10);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(int i10) {
        V v10 = this.f28065r.get();
        if (v10 != null) {
            G0(v10, i10, false);
        }
    }

    private void s0(CoordinatorLayout coordinatorLayout) {
        int i10;
        View viewFindViewById;
        if (this.f28066s != null || (i10 = this.f28067t) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i10)) == null) {
            return;
        }
        this.f28066s = new WeakReference<>(viewFindViewById);
    }

    private void t0(V v10, v.a aVar, int i10) {
        C1382f0.j0(v10, aVar, null, T(i10));
    }

    private void u0() {
        VelocityTracker velocityTracker = this.f28068u;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f28068u = null;
        }
    }

    private void v0(V v10, Runnable runnable) {
        if (o0(v10)) {
            v10.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void y0(int i10) {
        d dVar = this.f28048a;
        if (dVar == null || dVar.i() != i10) {
            if (i10 == 0) {
                this.f28048a = new com.google.android.material.sidesheet.b(this);
                if (this.f28052e == null || l0()) {
                    return;
                }
                k.b bVarV = this.f28052e.v();
                bVarV.G(0.0f).w(0.0f);
                I0(bVarV.m());
                return;
            }
            if (i10 == 1) {
                this.f28048a = new com.google.android.material.sidesheet.a(this);
                if (this.f28052e == null || k0()) {
                    return;
                }
                k.b bVarV2 = this.f28052e.v();
                bVarV2.B(0.0f).s(0.0f);
                I0(bVarV2.m());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i10 + ". Must be 0 or 1.");
        }
    }

    private void z0(V v10, int i10) {
        y0(C1416x.b(((CoordinatorLayout.f) v10.getLayoutParams()).f15887c, i10) == 3 ? 1 : 0);
    }

    public void A0(final int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        WeakReference<V> weakReference = this.f28065r;
        if (weakReference == null || weakReference.get() == null) {
            B0(i10);
        } else {
            v0(this.f28065r.get(), new Runnable() { // from class: K8.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5065q.r0(i10);
                }
            });
        }
    }

    void B0(int i10) {
        V v10;
        if (this.f28056i == i10) {
            return;
        }
        this.f28056i = i10;
        if (i10 == 3 || i10 == 5) {
            this.f28057j = i10;
        }
        WeakReference<V> weakReference = this.f28065r;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        J0(v10);
        Iterator<g> it = this.f28071x.iterator();
        while (it.hasNext()) {
            it.next().a(v10, i10);
        }
        H0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (!v10.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f28056i == 1 && actionMasked == 0) {
            return true;
        }
        if (C0()) {
            this.f28058k.F(motionEvent);
        }
        if (actionMasked == 0) {
            u0();
        }
        if (this.f28068u == null) {
            this.f28068u = VelocityTracker.obtain();
        }
        this.f28068u.addMovement(motionEvent);
        if (C0() && actionMasked == 2 && !this.f28059l && m0(motionEvent)) {
            this.f28058k.b(v10, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f28059l;
    }

    boolean D0(View view, float f10) {
        return this.f28048a.m(view, f10);
    }

    public boolean F0() {
        return true;
    }

    int Y() {
        return this.f28061n;
    }

    public View Z() {
        WeakReference<View> weakReference = this.f28066s;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int a0() {
        return this.f28048a.c();
    }

    public float b0() {
        return this.f28060m;
    }

    float c0() {
        return 0.5f;
    }

    int d0() {
        return this.f28064q;
    }

    int e0(int i10) {
        if (i10 == 3) {
            return a0();
        }
        if (i10 == 5) {
            return this.f28048a.d();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i10);
    }

    int f0() {
        return this.f28063p;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        super.g(fVar);
        this.f28065r = null;
        this.f28058k = null;
        this.f28069v = null;
    }

    int g0() {
        return this.f28062o;
    }

    int h0() {
        return 500;
    }

    J0.c i0() {
        return this.f28058k;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void j() {
        super.j();
        this.f28065r = null;
        this.f28058k = null;
        this.f28069v = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        J0.c cVar;
        if (!E0(v10)) {
            this.f28059l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            u0();
        }
        if (this.f28068u == null) {
            this.f28068u = VelocityTracker.obtain();
        }
        this.f28068u.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f28070w = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f28059l) {
            this.f28059l = false;
            return false;
        }
        return (this.f28059l || (cVar = this.f28058k) == null || !cVar.P(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        if (C1382f0.w(coordinatorLayout) && !C1382f0.w(v10)) {
            v10.setFitsSystemWindows(true);
        }
        if (this.f28065r == null) {
            this.f28065r = new WeakReference<>(v10);
            this.f28069v = new E8.d(v10);
            J8.g gVar = this.f28050c;
            if (gVar != null) {
                C1382f0.r0(v10, gVar);
                J8.g gVar2 = this.f28050c;
                float fU = this.f28054g;
                if (fU == -1.0f) {
                    fU = C1382f0.u(v10);
                }
                gVar2.Y(fU);
            } else {
                ColorStateList colorStateList = this.f28051d;
                if (colorStateList != null) {
                    C1382f0.s0(v10, colorStateList);
                }
            }
            J0(v10);
            H0();
            if (C1382f0.x(v10) == 0) {
                C1382f0.w0(v10, 1);
            }
            W(v10);
        }
        z0(v10, i10);
        if (this.f28058k == null) {
            this.f28058k = J0.c.o(coordinatorLayout, this.f28072y);
        }
        int iG = this.f28048a.g(v10);
        coordinatorLayout.K(v10, i10);
        this.f28062o = coordinatorLayout.getWidth();
        this.f28063p = this.f28048a.h(coordinatorLayout);
        this.f28061n = v10.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        this.f28064q = marginLayoutParams != null ? this.f28048a.a(marginLayoutParams) : 0;
        C1382f0.X(v10, P(iG, v10));
        s0(coordinatorLayout);
        for (g gVar3 : this.f28071x) {
            if (gVar3 instanceof g) {
                gVar3.c(v10);
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        v10.measure(X(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, -1, marginLayoutParams.width), X(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, -1, marginLayoutParams.height));
        return true;
    }

    public void w0(int i10) {
        this.f28067t = i10;
        S();
        WeakReference<V> weakReference = this.f28065r;
        if (weakReference != null) {
            V v10 = weakReference.get();
            if (i10 == -1 || !C1382f0.R(v10)) {
                return;
            }
            v10.requestLayout();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, V v10, Parcelable parcelable) {
        b bVar = (b) parcelable;
        if (bVar.a() != null) {
            super.x(coordinatorLayout, v10, bVar.a());
        }
        int i10 = bVar.f28074v;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.f28056i = i10;
        this.f28057j = i10;
    }

    public void x0(boolean z10) {
        this.f28055h = z10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout coordinatorLayout, V v10) {
        return new b(super.y(coordinatorLayout, v10), (SideSheetBehavior<?>) this);
    }

    protected static class b extends I0.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final int f28074v;

        class a implements Parcelable.ClassLoaderCreator<b> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f28074v = parcel.readInt();
        }

        @Override // I0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f28074v);
        }

        public b(Parcelable parcelable, SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.f28074v = ((SideSheetBehavior) sideSheetBehavior).f28056i;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f28053f = new c();
        this.f28055h = true;
        this.f28056i = 5;
        this.f28057j = 5;
        this.f28060m = 0.1f;
        this.f28067t = -1;
        this.f28071x = new LinkedHashSet();
        this.f28072y = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f42811F5);
        if (typedArrayObtainStyledAttributes.hasValue(l.f42829H5)) {
            this.f28051d = G8.c.a(context, typedArrayObtainStyledAttributes, l.f42829H5);
        }
        if (typedArrayObtainStyledAttributes.hasValue(l.f42856K5)) {
            this.f28052e = k.e(context, attributeSet, 0, f28046A).m();
        }
        if (typedArrayObtainStyledAttributes.hasValue(l.f42847J5)) {
            w0(typedArrayObtainStyledAttributes.getResourceId(l.f42847J5, -1));
        }
        U(context);
        this.f28054g = typedArrayObtainStyledAttributes.getDimension(l.f42820G5, -1.0f);
        x0(typedArrayObtainStyledAttributes.getBoolean(l.f42838I5, true));
        typedArrayObtainStyledAttributes.recycle();
        this.f28049b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
