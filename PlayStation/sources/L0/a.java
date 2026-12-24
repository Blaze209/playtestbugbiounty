package L0;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.C1371a;
import androidx.core.view.C1382f0;
import androidx.core.view.C1416x;
import androidx.core.view.H0;
import java.util.ArrayList;
import java.util.List;
import p355x0.v;
import p355x0.y;

/* JADX INFO: compiled from: DrawerLayout.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends ViewGroup {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final int[] f5375h0 = {R.attr.colorPrimaryDark};

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    static final int[] f5376i0 = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    static final boolean f5377j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final boolean f5378k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static boolean f5379l0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final J0.c f5380A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final h f5381B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final h f5382C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f5383D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f5384E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f5385F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f5386G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f5387H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f5388I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f5389J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f5390K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private e f5391L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private List<e> f5392M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private float f5393N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private float f5394O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private Drawable f5395P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private Drawable f5396Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private Drawable f5397R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private CharSequence f5398S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private CharSequence f5399T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private Object f5400U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f5401V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private Drawable f5402W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private Drawable f5403a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private Drawable f5404b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private Drawable f5405c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final ArrayList<View> f5406d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private Rect f5407e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Matrix f5408f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final y f5409g0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f5410q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f5411u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f5412v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f5413w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f5414x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Paint f5415y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final J0.c f5416z;

    /* JADX INFO: renamed from: L0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DrawerLayout.java */
    class C0070a implements y {
        C0070a() {
        }

        @Override // p355x0.y
        public boolean a(View view, y.a aVar) {
            if (!a.this.C(view) || a.this.r(view) == 2) {
                return false;
            }
            a.this.f(view);
            return true;
        }
    }

    /* JADX INFO: compiled from: DrawerLayout.java */
    class b implements View.OnApplyWindowInsetsListener {
        b() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((a) view).Q(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* JADX INFO: compiled from: DrawerLayout.java */
    class c extends C1371a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f5419d = new Rect();

        c() {
        }

        private void n(v vVar, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (a.A(childAt)) {
                    vVar.c(childAt);
                }
            }
        }

        private void o(v vVar, v vVar2) {
            Rect rect = this.f5419d;
            vVar2.l(rect);
            vVar.h0(rect);
            vVar.P0(vVar2.X());
            vVar.y0(vVar2.x());
            vVar.k0(vVar2.o());
            vVar.o0(vVar2.s());
            vVar.p0(vVar2.L());
            vVar.s0(vVar2.N());
            vVar.e0(vVar2.G());
            vVar.G0(vVar2.U());
            vVar.a(vVar2.i());
        }

        @Override // androidx.core.view.C1371a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.a(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View viewP = a.this.p();
            if (viewP == null) {
                return true;
            }
            CharSequence charSequenceS = a.this.s(a.this.t(viewP));
            if (charSequenceS == null) {
                return true;
            }
            text.add(charSequenceS);
            return true;
        }

        @Override // androidx.core.view.C1371a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            super.f(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // androidx.core.view.C1371a
        public void g(View view, v vVar) {
            if (a.f5377j0) {
                super.g(view, vVar);
            } else {
                v vVarA0 = v.a0(vVar);
                super.g(view, vVarA0);
                vVar.I0(view);
                Object objF = C1382f0.F(view);
                if (objF instanceof View) {
                    vVar.A0((View) objF);
                }
                o(vVar, vVarA0);
                vVarA0.c0();
                n(vVar, (ViewGroup) view);
            }
            vVar.k0("androidx.drawerlayout.widget.DrawerLayout");
            vVar.r0(false);
            vVar.s0(false);
            vVar.d0(v.a.f48744e);
            vVar.d0(v.a.f48745f);
        }

        @Override // androidx.core.view.C1371a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (a.f5377j0 || a.A(view)) {
                return super.i(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: DrawerLayout.java */
    static final class d extends C1371a {
        d() {
        }

        @Override // androidx.core.view.C1371a
        public void g(View view, v vVar) {
            super.g(view, vVar);
            if (a.A(view)) {
                return;
            }
            vVar.A0(null);
        }
    }

    /* JADX INFO: compiled from: DrawerLayout.java */
    public interface e {
        void a(View view);

        void b(View view);

        void c(int i10);

        void d(View view, float f10);
    }

    /* JADX INFO: compiled from: DrawerLayout.java */
    private class h extends J0.c.AbstractC0060c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private J0.c f5431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f5432c = new RunnableC0072a();

        /* JADX INFO: renamed from: L0.a$h$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DrawerLayout.java */
        class RunnableC0072a implements Runnable {
            RunnableC0072a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.o();
            }
        }

        h(int i10) {
            this.f5430a = i10;
        }

        private void n() {
            View viewN = a.this.n(this.f5430a == 3 ? 5 : 3);
            if (viewN != null) {
                a.this.f(viewN);
            }
        }

        @Override // J0.c.AbstractC0060c
        public int a(View view, int i10, int i11) {
            if (a.this.c(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i10, 0));
            }
            int width = a.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i10, width));
        }

        @Override // J0.c.AbstractC0060c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // J0.c.AbstractC0060c
        public int d(View view) {
            if (a.this.D(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // J0.c.AbstractC0060c
        public void f(int i10, int i11) {
            View viewN = (i10 & 1) == 1 ? a.this.n(3) : a.this.n(5);
            if (viewN == null || a.this.r(viewN) != 0) {
                return;
            }
            this.f5431b.b(viewN, i11);
        }

        @Override // J0.c.AbstractC0060c
        public boolean g(int i10) {
            return false;
        }

        @Override // J0.c.AbstractC0060c
        public void h(int i10, int i11) {
            a.this.postDelayed(this.f5432c, 160L);
        }

        @Override // J0.c.AbstractC0060c
        public void i(View view, int i10) {
            ((f) view.getLayoutParams()).f5423c = false;
            n();
        }

        @Override // J0.c.AbstractC0060c
        public void j(int i10) {
            a.this.V(i10, this.f5431b.v());
        }

        @Override // J0.c.AbstractC0060c
        public void k(View view, int i10, int i11, int i12, int i13) {
            int width = view.getWidth();
            float width2 = (a.this.c(view, 3) ? i10 + width : a.this.getWidth() - i10) / width;
            a.this.S(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            a.this.invalidate();
        }

        @Override // J0.c.AbstractC0060c
        public void l(View view, float f10, float f11) {
            int i10;
            float fU = a.this.u(view);
            int width = view.getWidth();
            if (a.this.c(view, 3)) {
                i10 = (f10 > 0.0f || (f10 == 0.0f && fU > 0.5f)) ? 0 : -width;
            } else {
                int width2 = a.this.getWidth();
                if (f10 < 0.0f || (f10 == 0.0f && fU > 0.5f)) {
                    width2 -= width;
                }
                i10 = width2;
            }
            this.f5431b.O(i10, view.getTop());
            a.this.invalidate();
        }

        @Override // J0.c.AbstractC0060c
        public boolean m(View view, int i10) {
            return a.this.D(view) && a.this.c(view, this.f5430a) && a.this.r(view) == 0;
        }

        void o() {
            View viewN;
            int width;
            int iX = this.f5431b.x();
            boolean z10 = this.f5430a == 3;
            if (z10) {
                viewN = a.this.n(3);
                width = (viewN != null ? -viewN.getWidth() : 0) + iX;
            } else {
                viewN = a.this.n(5);
                width = a.this.getWidth() - iX;
            }
            if (viewN != null) {
                if (((!z10 || viewN.getLeft() >= width) && (z10 || viewN.getLeft() <= width)) || a.this.r(viewN) != 0) {
                    return;
                }
                f fVar = (f) viewN.getLayoutParams();
                this.f5431b.Q(viewN, width, viewN.getTop());
                fVar.f5423c = true;
                a.this.invalidate();
                n();
                a.this.b();
            }
        }

        public void p() {
            a.this.removeCallbacks(this.f5432c);
        }

        public void q(J0.c cVar) {
            this.f5431b = cVar;
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        f5377j0 = true;
        f5378k0 = true;
        f5379l0 = i10 >= 29;
    }

    public a(Context context) {
        this(context, null);
    }

    static boolean A(View view) {
        return (C1382f0.x(view) == 4 || C1382f0.x(view) == 2) ? false : true;
    }

    private boolean F(float f10, float f11, View view) {
        if (this.f5407e0 == null) {
            this.f5407e0 = new Rect();
        }
        view.getHitRect(this.f5407e0);
        return this.f5407e0.contains((int) f10, (int) f11);
    }

    private void G(Drawable drawable, int i10) {
        if (drawable == null || !androidx.core.graphics.drawable.a.h(drawable)) {
            return;
        }
        androidx.core.graphics.drawable.a.m(drawable, i10);
    }

    private Drawable N() {
        int iZ = C1382f0.z(this);
        if (iZ == 0) {
            Drawable drawable = this.f5402W;
            if (drawable != null) {
                G(drawable, iZ);
                return this.f5402W;
            }
        } else {
            Drawable drawable2 = this.f5403a0;
            if (drawable2 != null) {
                G(drawable2, iZ);
                return this.f5403a0;
            }
        }
        return this.f5404b0;
    }

    private Drawable O() {
        int iZ = C1382f0.z(this);
        if (iZ == 0) {
            Drawable drawable = this.f5403a0;
            if (drawable != null) {
                G(drawable, iZ);
                return this.f5403a0;
            }
        } else {
            Drawable drawable2 = this.f5402W;
            if (drawable2 != null) {
                G(drawable2, iZ);
                return this.f5402W;
            }
        }
        return this.f5405c0;
    }

    private void P() {
        if (f5378k0) {
            return;
        }
        this.f5396Q = N();
        this.f5397R = O();
    }

    private void T(View view) {
        v.a aVar = v.a.f48764y;
        C1382f0.h0(view, aVar.b());
        if (!C(view) || r(view) == 2) {
            return;
        }
        C1382f0.j0(view, aVar, null, this.f5409g0);
    }

    private void U(View view, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((z10 || D(childAt)) && !(z10 && childAt == view)) {
                C1382f0.w0(childAt, 4);
            } else {
                C1382f0.w0(childAt, 1);
            }
        }
    }

    private boolean m(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent motionEventV = v(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(motionEventV);
            motionEventV.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    private MotionEvent v(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.f5408f0 == null) {
                this.f5408f0 = new Matrix();
            }
            matrix.invert(this.f5408f0);
            motionEventObtain.transform(this.f5408f0);
        }
        return motionEventObtain;
    }

    static String w(int i10) {
        if ((i10 & 3) == 3) {
            return "LEFT";
        }
        return (i10 & 5) == 5 ? "RIGHT" : Integer.toHexString(i10);
    }

    private static boolean x(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    private boolean y() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((f) getChildAt(i10).getLayoutParams()).f5423c) {
                return true;
            }
        }
        return false;
    }

    private boolean z() {
        return p() != null;
    }

    boolean B(View view) {
        return ((f) view.getLayoutParams()).f5421a == 0;
    }

    public boolean C(View view) {
        if (D(view)) {
            return (((f) view.getLayoutParams()).f5424d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    boolean D(View view) {
        int iB = C1416x.b(((f) view.getLayoutParams()).f5421a, C1382f0.z(view));
        return ((iB & 3) == 0 && (iB & 5) == 0) ? false : true;
    }

    public boolean E(View view) {
        if (D(view)) {
            return ((f) view.getLayoutParams()).f5422b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    void H(View view, float f10) {
        float fU = u(view);
        float width = view.getWidth();
        int i10 = ((int) (width * f10)) - ((int) (fU * width));
        if (!c(view, 3)) {
            i10 = -i10;
        }
        view.offsetLeftAndRight(i10);
        S(view, f10);
    }

    public void I(int i10) {
        J(i10, true);
    }

    public void J(int i10, boolean z10) {
        View viewN = n(i10);
        if (viewN != null) {
            L(viewN, z10);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + w(i10));
    }

    public void K(View view) {
        L(view, true);
    }

    public void L(View view, boolean z10) {
        if (!D(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        f fVar = (f) view.getLayoutParams();
        if (this.f5385F) {
            fVar.f5422b = 1.0f;
            fVar.f5424d = 1;
            U(view, true);
            T(view);
        } else if (z10) {
            fVar.f5424d |= 2;
            if (c(view, 3)) {
                this.f5416z.Q(view, 0, view.getTop());
            } else {
                this.f5380A.Q(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            H(view, 1.0f);
            V(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public void M(e eVar) {
        List<e> list;
        if (eVar == null || (list = this.f5392M) == null) {
            return;
        }
        list.remove(eVar);
    }

    public void Q(Object obj, boolean z10) {
        this.f5400U = obj;
        this.f5401V = z10;
        setWillNotDraw(!z10 && getBackground() == null);
        requestLayout();
    }

    public void R(int i10, int i11) {
        View viewN;
        int iB = C1416x.b(i11, C1382f0.z(this));
        if (i11 == 3) {
            this.f5386G = i10;
        } else if (i11 == 5) {
            this.f5387H = i10;
        } else if (i11 == 8388611) {
            this.f5388I = i10;
        } else if (i11 == 8388613) {
            this.f5389J = i10;
        }
        if (i10 != 0) {
            (iB == 3 ? this.f5416z : this.f5380A).a();
        }
        if (i10 != 1) {
            if (i10 == 2 && (viewN = n(iB)) != null) {
                K(viewN);
                return;
            }
            return;
        }
        View viewN2 = n(iB);
        if (viewN2 != null) {
            f(viewN2);
        }
    }

    void S(View view, float f10) {
        f fVar = (f) view.getLayoutParams();
        if (f10 == fVar.f5422b) {
            return;
        }
        fVar.f5422b = f10;
        l(view, f10);
    }

    void V(int i10, View view) {
        int i11;
        int iA = this.f5416z.A();
        int iA2 = this.f5380A.A();
        if (iA == 1 || iA2 == 1) {
            i11 = 1;
        } else {
            i11 = 2;
            if (iA != 2 && iA2 != 2) {
                i11 = 0;
            }
        }
        if (view != null && i10 == 0) {
            float f10 = ((f) view.getLayoutParams()).f5422b;
            if (f10 == 0.0f) {
                j(view);
            } else if (f10 == 1.0f) {
                k(view);
            }
        }
        if (i11 != this.f5383D) {
            this.f5383D = i11;
            List<e> list = this.f5392M;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f5392M.get(size).c(i11);
                }
            }
        }
    }

    public void a(e eVar) {
        if (eVar == null) {
            return;
        }
        if (this.f5392M == null) {
            this.f5392M = new ArrayList();
        }
        this.f5392M.add(eVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (!D(childAt)) {
                this.f5406d0.add(childAt);
            } else if (C(childAt)) {
                childAt.addFocusables(arrayList, i10, i11);
                z10 = true;
            }
        }
        if (!z10) {
            int size = this.f5406d0.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view = this.f5406d0.get(i13);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i10, i11);
                }
            }
        }
        this.f5406d0.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (o() != null || D(view)) {
            C1382f0.w0(view, 4);
        } else {
            C1382f0.w0(view, 1);
        }
        if (f5377j0) {
            return;
        }
        C1382f0.n0(view, this.f5410q);
    }

    void b() {
        if (this.f5390K) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.f5390K = true;
    }

    boolean c(View view, int i10) {
        return (t(view) & i10) == i10;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            fMax = Math.max(fMax, ((f) getChildAt(i10).getLayoutParams()).f5422b);
        }
        this.f5414x = fMax;
        boolean zM = this.f5416z.m(true);
        boolean zM2 = this.f5380A.m(true);
        if (zM || zM2) {
            C1382f0.e0(this);
        }
    }

    public void d(int i10) {
        e(i10, true);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f5414x <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            View childAt = getChildAt(i10);
            if (F(x10, y10, childAt) && !B(childAt) && m(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        int height = getHeight();
        boolean zB = B(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i10 = 0;
        if (zB) {
            int childCount = getChildCount();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt != view && childAt.getVisibility() == 0 && x(childAt) && D(childAt) && childAt.getHeight() >= height) {
                    if (c(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i11) {
                            i11 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i11, 0, width, getHeight());
            i10 = i11;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(iSave);
        float f10 = this.f5414x;
        if (f10 > 0.0f && zB) {
            int i13 = this.f5413w;
            this.f5415y.setColor((i13 & 16777215) | (((int) ((((-16777216) & i13) >>> 24) * f10)) << 24));
            canvas.drawRect(i10, 0.0f, width, getHeight(), this.f5415y);
        } else if (this.f5396Q != null && c(view, 3)) {
            int intrinsicWidth = this.f5396Q.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.f5416z.x(), 1.0f));
            this.f5396Q.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f5396Q.setAlpha((int) (fMax * 255.0f));
            this.f5396Q.draw(canvas);
        } else if (this.f5397R != null && c(view, 5)) {
            int intrinsicWidth2 = this.f5397R.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f5380A.x(), 1.0f));
            this.f5397R.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f5397R.setAlpha((int) (fMax2 * 255.0f));
            this.f5397R.draw(canvas);
        }
        return zDrawChild;
    }

    public void e(int i10, boolean z10) {
        View viewN = n(i10);
        if (viewN != null) {
            g(viewN, z10);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + w(i10));
    }

    public void f(View view) {
        g(view, true);
    }

    public void g(View view, boolean z10) {
        if (!D(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        f fVar = (f) view.getLayoutParams();
        if (this.f5385F) {
            fVar.f5422b = 0.0f;
            fVar.f5424d = 0;
        } else if (z10) {
            fVar.f5424d |= 4;
            if (c(view, 3)) {
                this.f5416z.Q(view, -view.getWidth(), view.getTop());
            } else {
                this.f5380A.Q(view, getWidth(), view.getTop());
            }
        } else {
            H(view, 0.0f);
            V(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    public float getDrawerElevation() {
        if (f5378k0) {
            return this.f5411u;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f5395P;
    }

    public void h() {
        i(false);
    }

    void i(boolean z10) {
        int childCount = getChildCount();
        boolean zQ = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            f fVar = (f) childAt.getLayoutParams();
            if (D(childAt) && (!z10 || fVar.f5423c)) {
                zQ |= c(childAt, 3) ? this.f5416z.Q(childAt, -childAt.getWidth(), childAt.getTop()) : this.f5380A.Q(childAt, getWidth(), childAt.getTop());
                fVar.f5423c = false;
            }
        }
        this.f5381B.p();
        this.f5382C.p();
        if (zQ) {
            invalidate();
        }
    }

    void j(View view) {
        View rootView;
        f fVar = (f) view.getLayoutParams();
        if ((fVar.f5424d & 1) == 1) {
            fVar.f5424d = 0;
            List<e> list = this.f5392M;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f5392M.get(size).b(view);
                }
            }
            U(view, false);
            T(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    void k(View view) {
        f fVar = (f) view.getLayoutParams();
        if ((fVar.f5424d & 1) == 0) {
            fVar.f5424d = 1;
            List<e> list = this.f5392M;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f5392M.get(size).a(view);
                }
            }
            U(view, true);
            T(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    void l(View view, float f10) {
        List<e> list = this.f5392M;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f5392M.get(size).d(view, f10);
            }
        }
    }

    View n(int i10) {
        int iB = C1416x.b(i10, C1382f0.z(this)) & 7;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((t(childAt) & 7) == iB) {
                return childAt;
            }
        }
        return null;
    }

    View o() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((((f) childAt.getLayoutParams()).f5424d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5385F = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5385F = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f5401V || this.f5395P == null) {
            return;
        }
        Object obj = this.f5400U;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f5395P.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f5395P.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewT;
        int actionMasked = motionEvent.getActionMasked();
        boolean zP = this.f5416z.P(motionEvent) | this.f5380A.P(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                i(true);
                this.f5390K = false;
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    i(true);
                    this.f5390K = false;
                }
            } else if (this.f5416z.d(3)) {
                this.f5381B.p();
                this.f5382C.p();
            }
            z10 = false;
        } else {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f5393N = x10;
            this.f5394O = y10;
            z10 = this.f5414x > 0.0f && (viewT = this.f5416z.t((int) x10, (int) y10)) != null && B(viewT);
            this.f5390K = false;
        }
        return zP || z10 || y() || this.f5390K;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || !z()) {
            return super.onKeyDown(i10, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return super.onKeyUp(i10, keyEvent);
        }
        View viewP = p();
        if (viewP != null && r(viewP) == 0) {
            h();
        }
        return viewP != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        WindowInsets rootWindowInsets;
        float f10;
        int i14;
        boolean z11 = true;
        this.f5384E = true;
        int i15 = i12 - i10;
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (B(childAt)) {
                    int i17 = ((ViewGroup.MarginLayoutParams) fVar).leftMargin;
                    childAt.layout(i17, ((ViewGroup.MarginLayoutParams) fVar).topMargin, childAt.getMeasuredWidth() + i17, ((ViewGroup.MarginLayoutParams) fVar).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (c(childAt, 3)) {
                        float f11 = measuredWidth;
                        i14 = (-measuredWidth) + ((int) (fVar.f5422b * f11));
                        f10 = (measuredWidth + i14) / f11;
                    } else {
                        float f12 = measuredWidth;
                        int i18 = i15 - ((int) (fVar.f5422b * f12));
                        f10 = (i15 - i18) / f12;
                        i14 = i18;
                    }
                    boolean z12 = f10 != fVar.f5422b ? z11 : false;
                    int i19 = fVar.f5421a & 112;
                    if (i19 == 16) {
                        int i20 = i13 - i11;
                        int i21 = (i20 - measuredHeight) / 2;
                        int i22 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
                        if (i21 < i22) {
                            i21 = i22;
                        } else {
                            int i23 = i21 + measuredHeight;
                            int i24 = ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
                            if (i23 > i20 - i24) {
                                i21 = (i20 - i24) - measuredHeight;
                            }
                        }
                        childAt.layout(i14, i21, measuredWidth + i14, measuredHeight + i21);
                    } else if (i19 != 80) {
                        int i25 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
                        childAt.layout(i14, i25, measuredWidth + i14, measuredHeight + i25);
                    } else {
                        int i26 = i13 - i11;
                        childAt.layout(i14, (i26 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i14, i26 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    }
                    if (z12) {
                        S(childAt, f10);
                    }
                    int i27 = fVar.f5422b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i27) {
                        childAt.setVisibility(i27);
                    }
                }
            }
            i16++;
            z11 = true;
        }
        if (f5379l0 && (rootWindowInsets = getRootWindowInsets()) != null) {
            androidx.core.graphics.d dVarI = H0.x(rootWindowInsets).i();
            J0.c cVar = this.f5416z;
            cVar.L(Math.max(cVar.w(), dVarI.f16211a));
            J0.c cVar2 = this.f5380A;
            cVar2.L(Math.max(cVar2.w(), dVarI.f16213c));
        }
        this.f5384E = false;
        this.f5385F = false;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z10 = this.f5400U != null && C1382f0.w(this);
        int iZ = C1382f0.z(this);
        int childCount = getChildCount();
        boolean z11 = false;
        boolean z12 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (z10) {
                    int iB = C1416x.b(fVar.f5421a, iZ);
                    if (C1382f0.w(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.f5400U;
                        if (iB == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (iB == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.f5400U;
                        if (iB == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (iB == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) fVar).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (B(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin, 1073741824));
                } else {
                    if (!D(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i12 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (f5378k0) {
                        float fU = C1382f0.u(childAt);
                        float f10 = this.f5411u;
                        if (fU != f10) {
                            C1382f0.v0(childAt, f10);
                        }
                    }
                    int iT = t(childAt) & 7;
                    boolean z13 = iT == 3;
                    if ((z13 && z11) || (!z13 && z12)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + w(iT) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z13) {
                        z11 = true;
                    } else {
                        z12 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i10, this.f5412v + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((ViewGroup.MarginLayoutParams) fVar).width), ViewGroup.getChildMeasureSpec(i11, ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin, ((ViewGroup.MarginLayoutParams) fVar).height));
                }
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View viewN;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.a());
        int i10 = gVar.f5425v;
        if (i10 != 0 && (viewN = n(i10)) != null) {
            K(viewN);
        }
        int i11 = gVar.f5426w;
        if (i11 != 3) {
            R(i11, 3);
        }
        int i12 = gVar.f5427x;
        if (i12 != 3) {
            R(i12, 5);
        }
        int i13 = gVar.f5428y;
        if (i13 != 3) {
            R(i13, 8388611);
        }
        int i14 = gVar.f5429z;
        if (i14 != 3) {
            R(i14, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        P();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        g gVar = new g(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            f fVar = (f) getChildAt(i10).getLayoutParams();
            int i11 = fVar.f5424d;
            boolean z10 = i11 == 1;
            boolean z11 = i11 == 2;
            if (z10 || z11) {
                gVar.f5425v = fVar.f5421a;
                break;
            }
        }
        gVar.f5426w = this.f5386G;
        gVar.f5427x = this.f5387H;
        gVar.f5428y = this.f5388I;
        gVar.f5429z = this.f5389J;
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewO;
        this.f5416z.F(motionEvent);
        this.f5380A.F(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f5393N = x10;
            this.f5394O = y10;
            this.f5390K = false;
        } else if (action == 1) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            View viewT = this.f5416z.t((int) x11, (int) y11);
            if (viewT != null && B(viewT)) {
                float f10 = x11 - this.f5393N;
                float f11 = y11 - this.f5394O;
                int iZ = this.f5416z.z();
                z10 = (f10 * f10) + (f11 * f11) >= ((float) (iZ * iZ)) || (viewO = o()) == null || r(viewO) == 2;
            }
            i(z10);
        } else if (action == 3) {
            i(true);
            this.f5390K = false;
        }
        return true;
    }

    View p() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (D(childAt) && E(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public int q(int i10) {
        int iZ = C1382f0.z(this);
        if (i10 == 3) {
            int i11 = this.f5386G;
            if (i11 != 3) {
                return i11;
            }
            int i12 = iZ == 0 ? this.f5388I : this.f5389J;
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
        if (i10 == 5) {
            int i13 = this.f5387H;
            if (i13 != 3) {
                return i13;
            }
            int i14 = iZ == 0 ? this.f5389J : this.f5388I;
            if (i14 != 3) {
                return i14;
            }
            return 0;
        }
        if (i10 == 8388611) {
            int i15 = this.f5388I;
            if (i15 != 3) {
                return i15;
            }
            int i16 = iZ == 0 ? this.f5386G : this.f5387H;
            if (i16 != 3) {
                return i16;
            }
            return 0;
        }
        if (i10 != 8388613) {
            return 0;
        }
        int i17 = this.f5389J;
        if (i17 != 3) {
            return i17;
        }
        int i18 = iZ == 0 ? this.f5387H : this.f5386G;
        if (i18 != 3) {
            return i18;
        }
        return 0;
    }

    public int r(View view) {
        if (D(view)) {
            return q(((f) view.getLayoutParams()).f5421a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10) {
            i(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f5384E) {
            return;
        }
        super.requestLayout();
    }

    public CharSequence s(int i10) {
        int iB = C1416x.b(i10, C1382f0.z(this));
        if (iB == 3) {
            return this.f5398S;
        }
        if (iB == 5) {
            return this.f5399T;
        }
        return null;
    }

    public void setDrawerElevation(float f10) {
        this.f5411u = f10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (D(childAt)) {
                C1382f0.v0(childAt, this.f5411u);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(e eVar) {
        e eVar2 = this.f5391L;
        if (eVar2 != null) {
            M(eVar2);
        }
        if (eVar != null) {
            a(eVar);
        }
        this.f5391L = eVar;
    }

    public void setDrawerLockMode(int i10) {
        R(i10, 3);
        R(i10, 5);
    }

    public void setScrimColor(int i10) {
        this.f5413w = i10;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f5395P = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i10) {
        this.f5395P = new ColorDrawable(i10);
        invalidate();
    }

    int t(View view) {
        return C1416x.b(((f) view.getLayoutParams()).f5421a, C1382f0.z(this));
    }

    float u(View view) {
        return ((f) view.getLayoutParams()).f5422b;
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, K0.a.f4511a);
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5410q = new d();
        this.f5413w = -1728053248;
        this.f5415y = new Paint();
        this.f5385F = true;
        this.f5386G = 3;
        this.f5387H = 3;
        this.f5388I = 3;
        this.f5389J = 3;
        this.f5402W = null;
        this.f5403a0 = null;
        this.f5404b0 = null;
        this.f5405c0 = null;
        this.f5409g0 = new C0070a();
        setDescendantFocusability(262144);
        float f10 = getResources().getDisplayMetrics().density;
        this.f5412v = (int) ((64.0f * f10) + 0.5f);
        float f11 = f10 * 400.0f;
        h hVar = new h(3);
        this.f5381B = hVar;
        h hVar2 = new h(5);
        this.f5382C = hVar2;
        J0.c cVarN = J0.c.n(this, 1.0f, hVar);
        this.f5416z = cVarN;
        cVarN.M(1);
        cVarN.N(f11);
        hVar.q(cVarN);
        J0.c cVarN2 = J0.c.n(this, 1.0f, hVar2);
        this.f5380A = cVarN2;
        cVarN2.M(2);
        cVarN2.N(f11);
        hVar2.q(cVarN2);
        setFocusableInTouchMode(true);
        C1382f0.w0(this, 1);
        C1382f0.n0(this, new c());
        setMotionEventSplittingEnabled(false);
        if (C1382f0.w(this)) {
            setOnApplyWindowInsetsListener(new b());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f5375h0);
            try {
                this.f5395P = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, K0.c.f4514b, i10, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(K0.c.f4515c)) {
                this.f5411u = typedArrayObtainStyledAttributes2.getDimension(K0.c.f4515c, 0.0f);
            } else {
                this.f5411u = getResources().getDimension(K0.b.f4512a);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.f5406d0 = new ArrayList<>();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public void setStatusBarBackground(int i10) {
        this.f5395P = i10 != 0 ? androidx.core.content.b.e(getContext(), i10) : null;
        invalidate();
    }

    /* JADX INFO: compiled from: DrawerLayout.java */
    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f5422b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f5423c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5424d;

        public f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5421a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f5376i0);
            this.f5421a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public f(int i10, int i11) {
            super(i10, i11);
            this.f5421a = 0;
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f5421a = 0;
            this.f5421a = fVar.f5421a;
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5421a = 0;
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5421a = 0;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    /* JADX INFO: compiled from: DrawerLayout.java */
    protected static class g extends I0.a {
        public static final Parcelable.Creator<g> CREATOR = new C0071a();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f5425v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f5426w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f5427x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f5428y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f5429z;

        /* JADX INFO: renamed from: L0.a$g$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DrawerLayout.java */
        class C0071a implements Parcelable.ClassLoaderCreator<g> {
            C0071a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, null);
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
            this.f5425v = 0;
            this.f5425v = parcel.readInt();
            this.f5426w = parcel.readInt();
            this.f5427x = parcel.readInt();
            this.f5428y = parcel.readInt();
            this.f5429z = parcel.readInt();
        }

        @Override // I0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f5425v);
            parcel.writeInt(this.f5426w);
            parcel.writeInt(this.f5427x);
            parcel.writeInt(this.f5428y);
            parcel.writeInt(this.f5429z);
        }

        public g(Parcelable parcelable) {
            super(parcelable);
            this.f5425v = 0;
        }
    }
}
