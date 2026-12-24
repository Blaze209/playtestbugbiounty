package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ListPopupWindow.java */
/* JADX INFO: loaded from: classes.dex */
public class U implements p144j.e {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static Method f14649Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static Method f14650a0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f14651A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f14652B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f14653C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f14654D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f14655E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f14656F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f14657G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    int f14658H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private View f14659I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f14660J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private DataSetObserver f14661K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private View f14662L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private Drawable f14663M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private AdapterView.OnItemClickListener f14664N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f14665O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    final i f14666P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final h f14667Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final g f14668R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final e f14669S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private Runnable f14670T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    final Handler f14671U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final Rect f14672V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private Rect f14673W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f14674X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    PopupWindow f14675Y;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Context f14676q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ListAdapter f14677u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    P f14678v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f14679w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f14680x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f14681y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f14682z;

    /* JADX INFO: compiled from: ListPopupWindow.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewT = U.this.t();
            if (viewT == null || viewT.getWindowToken() == null) {
                return;
            }
            U.this.b();
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    static class c {
        static int a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    static class d {
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            U.this.r();
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (U.this.a()) {
                U.this.b();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            U.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = U.this.f14675Y) != null && popupWindow.isShowing() && x10 >= 0 && x10 < U.this.f14675Y.getWidth() && y10 >= 0 && y10 < U.this.f14675Y.getHeight()) {
                U u10 = U.this;
                u10.f14671U.postDelayed(u10.f14666P, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            U u11 = U.this;
            u11.f14671U.removeCallbacks(u11.f14666P);
            return false;
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            P p10 = U.this.f14678v;
            if (p10 == null || !p10.isAttachedToWindow() || U.this.f14678v.getCount() <= U.this.f14678v.getChildCount()) {
                return;
            }
            int childCount = U.this.f14678v.getChildCount();
            U u10 = U.this;
            if (childCount <= u10.f14658H) {
                u10.f14675Y.setInputMethodMode(2);
                U.this.b();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f14649Z = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f14650a0 = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public U(Context context) {
        this(context, null, p067e.a.f31237F);
    }

    private void C() {
        View view = this.f14659I;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f14659I);
            }
        }
    }

    private void O(boolean z10) {
        if (Build.VERSION.SDK_INT > 28) {
            d.b(this.f14675Y, z10);
            return;
        }
        Method method = f14649Z;
        if (method != null) {
            try {
                method.invoke(this.f14675Y, Boolean.valueOf(z10));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    private int q() {
        int measuredHeight;
        int i10;
        int iMakeMeasureSpec;
        View view;
        int i11;
        if (this.f14678v == null) {
            Context context = this.f14676q;
            this.f14670T = new a();
            P pS = s(context, !this.f14674X);
            this.f14678v = pS;
            Drawable drawable = this.f14663M;
            if (drawable != null) {
                pS.setSelector(drawable);
            }
            this.f14678v.setAdapter(this.f14677u);
            this.f14678v.setOnItemClickListener(this.f14664N);
            this.f14678v.setFocusable(true);
            this.f14678v.setFocusableInTouchMode(true);
            this.f14678v.setOnItemSelectedListener(new b());
            this.f14678v.setOnScrollListener(this.f14668R);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f14665O;
            if (onItemSelectedListener != null) {
                this.f14678v.setOnItemSelectedListener(onItemSelectedListener);
            }
            P p10 = this.f14678v;
            View view2 = this.f14659I;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i12 = this.f14660J;
                if (i12 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(p10, layoutParams);
                } else if (i12 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f14660J);
                } else {
                    linearLayout.addView(p10, layoutParams);
                    linearLayout.addView(view2);
                }
                int i13 = this.f14680x;
                if (i13 >= 0) {
                    i11 = Integer.MIN_VALUE;
                } else {
                    i13 = 0;
                    i11 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i13, i11), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = p10;
            }
            this.f14675Y.setContentView(view);
        } else {
            View view3 = this.f14659I;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f14675Y.getBackground();
        if (background != null) {
            background.getPadding(this.f14672V);
            Rect rect = this.f14672V;
            int i14 = rect.top;
            i10 = rect.bottom + i14;
            if (!this.f14652B) {
                this.f14682z = -i14;
            }
        } else {
            this.f14672V.setEmpty();
            i10 = 0;
        }
        int iU = u(t(), this.f14682z, this.f14675Y.getInputMethodMode() == 2);
        if (this.f14656F || this.f14679w == -1) {
            return iU + i10;
        }
        int i15 = this.f14680x;
        if (i15 == -2) {
            int i16 = this.f14676q.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f14672V;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i15 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
        } else {
            int i17 = this.f14676q.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f14672V;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - (rect3.left + rect3.right), 1073741824);
        }
        int iD = this.f14678v.d(iMakeMeasureSpec, 0, -1, iU - measuredHeight, -1);
        if (iD > 0) {
            measuredHeight += i10 + this.f14678v.getPaddingTop() + this.f14678v.getPaddingBottom();
        }
        return iD + measuredHeight;
    }

    private int u(View view, int i10, boolean z10) {
        return c.a(this.f14675Y, view, i10, z10);
    }

    public boolean A() {
        return this.f14675Y.getInputMethodMode() == 2;
    }

    public boolean B() {
        return this.f14674X;
    }

    public void D(View view) {
        this.f14662L = view;
    }

    public void E(int i10) {
        this.f14675Y.setAnimationStyle(i10);
    }

    public void F(int i10) {
        Drawable background = this.f14675Y.getBackground();
        if (background == null) {
            R(i10);
            return;
        }
        background.getPadding(this.f14672V);
        Rect rect = this.f14672V;
        this.f14680x = rect.left + rect.right + i10;
    }

    public void G(int i10) {
        this.f14655E = i10;
    }

    public void H(Rect rect) {
        this.f14673W = rect != null ? new Rect(rect) : null;
    }

    public void I(int i10) {
        this.f14675Y.setInputMethodMode(i10);
    }

    public void J(boolean z10) {
        this.f14674X = z10;
        this.f14675Y.setFocusable(z10);
    }

    public void K(PopupWindow.OnDismissListener onDismissListener) {
        this.f14675Y.setOnDismissListener(onDismissListener);
    }

    public void L(AdapterView.OnItemClickListener onItemClickListener) {
        this.f14664N = onItemClickListener;
    }

    public void M(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f14665O = onItemSelectedListener;
    }

    public void N(boolean z10) {
        this.f14654D = true;
        this.f14653C = z10;
    }

    public void P(int i10) {
        this.f14660J = i10;
    }

    public void Q(int i10) {
        P p10 = this.f14678v;
        if (!a() || p10 == null) {
            return;
        }
        p10.setListSelectionHidden(false);
        p10.setSelection(i10);
        if (p10.getChoiceMode() != 0) {
            p10.setItemChecked(i10, true);
        }
    }

    public void R(int i10) {
        this.f14680x = i10;
    }

    @Override // p144j.e
    public boolean a() {
        return this.f14675Y.isShowing();
    }

    @Override // p144j.e
    public void b() {
        int iQ = q();
        boolean zA = A();
        androidx.core.widget.h.b(this.f14675Y, this.f14651A);
        if (this.f14675Y.isShowing()) {
            if (t().isAttachedToWindow()) {
                int width = this.f14680x;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = t().getWidth();
                }
                int i10 = this.f14679w;
                if (i10 == -1) {
                    if (!zA) {
                        iQ = -1;
                    }
                    if (zA) {
                        this.f14675Y.setWidth(this.f14680x == -1 ? -1 : 0);
                        this.f14675Y.setHeight(0);
                    } else {
                        this.f14675Y.setWidth(this.f14680x == -1 ? -1 : 0);
                        this.f14675Y.setHeight(-1);
                    }
                } else if (i10 != -2) {
                    iQ = i10;
                }
                this.f14675Y.setOutsideTouchable((this.f14657G || this.f14656F) ? false : true);
                this.f14675Y.update(t(), this.f14681y, this.f14682z, width < 0 ? -1 : width, iQ < 0 ? -1 : iQ);
                return;
            }
            return;
        }
        int width2 = this.f14680x;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = t().getWidth();
        }
        int i11 = this.f14679w;
        if (i11 == -1) {
            iQ = -1;
        } else if (i11 != -2) {
            iQ = i11;
        }
        this.f14675Y.setWidth(width2);
        this.f14675Y.setHeight(iQ);
        O(true);
        this.f14675Y.setOutsideTouchable((this.f14657G || this.f14656F) ? false : true);
        this.f14675Y.setTouchInterceptor(this.f14667Q);
        if (this.f14654D) {
            androidx.core.widget.h.a(this.f14675Y, this.f14653C);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f14650a0;
            if (method != null) {
                try {
                    method.invoke(this.f14675Y, this.f14673W);
                } catch (Exception e10) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e10);
                }
            }
        } else {
            d.a(this.f14675Y, this.f14673W);
        }
        androidx.core.widget.h.c(this.f14675Y, t(), this.f14681y, this.f14682z, this.f14655E);
        this.f14678v.setSelection(-1);
        if (!this.f14674X || this.f14678v.isInTouchMode()) {
            r();
        }
        if (this.f14674X) {
            return;
        }
        this.f14671U.post(this.f14669S);
    }

    public void c(Drawable drawable) {
        this.f14675Y.setBackgroundDrawable(drawable);
    }

    public int d() {
        return this.f14681y;
    }

    @Override // p144j.e
    public void dismiss() {
        this.f14675Y.dismiss();
        C();
        this.f14675Y.setContentView(null);
        this.f14678v = null;
        this.f14671U.removeCallbacks(this.f14666P);
    }

    public void f(int i10) {
        this.f14681y = i10;
    }

    public Drawable i() {
        return this.f14675Y.getBackground();
    }

    @Override // p144j.e
    public ListView k() {
        return this.f14678v;
    }

    public void l(int i10) {
        this.f14682z = i10;
        this.f14652B = true;
    }

    public int o() {
        if (this.f14652B) {
            return this.f14682z;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f14661K;
        if (dataSetObserver == null) {
            this.f14661K = new f();
        } else {
            ListAdapter listAdapter2 = this.f14677u;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f14677u = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f14661K);
        }
        P p10 = this.f14678v;
        if (p10 != null) {
            p10.setAdapter(this.f14677u);
        }
    }

    public void r() {
        P p10 = this.f14678v;
        if (p10 != null) {
            p10.setListSelectionHidden(true);
            p10.requestLayout();
        }
    }

    P s(Context context, boolean z10) {
        return new P(context, z10);
    }

    public View t() {
        return this.f14662L;
    }

    public Object v() {
        if (a()) {
            return this.f14678v.getSelectedItem();
        }
        return null;
    }

    public long w() {
        if (a()) {
            return this.f14678v.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int x() {
        if (a()) {
            return this.f14678v.getSelectedItemPosition();
        }
        return -1;
    }

    public View y() {
        if (a()) {
            return this.f14678v.getSelectedView();
        }
        return null;
    }

    public int z() {
        return this.f14680x;
    }

    public U(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public U(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f14679w = -2;
        this.f14680x = -2;
        this.f14651A = 1002;
        this.f14655E = 0;
        this.f14656F = false;
        this.f14657G = false;
        this.f14658H = Integer.MAX_VALUE;
        this.f14660J = 0;
        this.f14666P = new i();
        this.f14667Q = new h();
        this.f14668R = new g();
        this.f14669S = new e();
        this.f14672V = new Rect();
        this.f14676q = context;
        this.f14671U = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p067e.j.f31596l1, i10, i11);
        this.f14681y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(p067e.j.f31601m1, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(p067e.j.f31606n1, 0);
        this.f14682z = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f14652B = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C1364t c1364t = new C1364t(context, attributeSet, i10, i11);
        this.f14675Y = c1364t;
        c1364t.setInputMethodMode(1);
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            P p10;
            if (i10 == -1 || (p10 = U.this.f14678v) == null) {
                return;
            }
            p10.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 != 1 || U.this.A() || U.this.f14675Y.getContentView() == null) {
                return;
            }
            U u10 = U.this;
            u10.f14671U.removeCallbacks(u10.f14666P);
            U.this.f14666P.run();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }
    }
}
