package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.core.view.C1382f0;
import androidx.core.view.C1416x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements androidx.core.view.B {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    ImageButton f14593A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    View f14594B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Context f14595C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f14596D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f14597E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f14598F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    int f14599G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f14600H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f14601I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f14602J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f14603K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f14604L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private Z f14605M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f14606N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f14607O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f14608P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private CharSequence f14609Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private CharSequence f14610R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private ColorStateList f14611S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private ColorStateList f14612T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f14613U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f14614V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final ArrayList<View> f14615W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final ArrayList<View> f14616a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final int[] f14617b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    final androidx.core.view.C f14618c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private ArrayList<MenuItem> f14619d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    h f14620e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ActionMenuView.e f14621f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private l0 f14622g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private C1348c f14623h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private f f14624i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private androidx.appcompat.view.menu.j.a f14625j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    androidx.appcompat.view.menu.e.a f14626k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f14627l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private OnBackInvokedCallback f14628m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private OnBackInvokedDispatcher f14629n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f14630o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final Runnable f14631p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ActionMenuView f14632q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private TextView f14633u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f14634v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ImageButton f14635w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ImageView f14636x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f14637y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CharSequence f14638z;

    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.f14618c0.d(menuItem)) {
                return true;
            }
            h hVar = Toolbar.this.f14620e0;
            if (hVar != null) {
                return hVar.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.S();
        }
    }

    class c implements androidx.appcompat.view.menu.e.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            androidx.appcompat.view.menu.e.a aVar = Toolbar.this.f14626k0;
            return aVar != null && aVar.a(eVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (!Toolbar.this.f14632q.J()) {
                Toolbar.this.f14618c0.e(eVar);
            }
            androidx.appcompat.view.menu.e.a aVar = Toolbar.this.f14626k0;
            if (aVar != null) {
                aVar.b(eVar);
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.f();
        }
    }

    static class e {
        static OnBackInvokedDispatcher a(View view) {
            return view.findOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.k0
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        static void d(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    public interface h {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(Context context) {
        this(context, null);
    }

    private boolean B(View view) {
        return view.getParent() == this || this.f14616a0.contains(view);
    }

    private int E(View view, int i10, int[] iArr, int i11) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int iMax = i10 + Math.max(0, i12);
        iArr[0] = Math.max(0, -i12);
        int iR = r(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iR, iMax + measuredWidth, view.getMeasuredHeight() + iR);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
    }

    private int F(View view, int i10, int[] iArr, int i11) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int iMax = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int iR = r(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iR, iMax, view.getMeasuredHeight() + iR);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    private int G(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i14) + Math.max(0, i15);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + iMax + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void H(View view, int i10, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i14 >= 0) {
            if (mode != 0) {
                i14 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i14);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void I() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f14618c0.b(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f14619d0 = currentMenuItems2;
    }

    private void J() {
        removeCallbacks(this.f14631p0);
        post(this.f14631p0);
    }

    private boolean Q() {
        if (!this.f14627l0) {
            return false;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (R(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean R(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List<View> list, int i10) {
        boolean z10 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int iB = C1416x.b(i10, getLayoutDirection());
        list.clear();
        if (!z10) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f14646b == 0 && R(childAt) && q(gVar.f13766a) == iB) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i12 = childCount - 1; i12 >= 0; i12--) {
            View childAt2 = getChildAt(i12);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f14646b == 0 && R(childAt2) && q(gVar2.f13766a) == iB) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z10) {
        g gVarGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            gVarGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            gVarGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (g) layoutParams;
        }
        gVarGenerateLayoutParams.f14646b = 1;
        if (!z10 || this.f14594B == null) {
            addView(view, gVarGenerateLayoutParams);
        } else {
            view.setLayoutParams(gVarGenerateLayoutParams);
            this.f14616a0.add(view);
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i10 = 0; i10 < menu.size(); i10++) {
            arrayList.add(menu.getItem(i10));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.g(getContext());
    }

    private void i() {
        if (this.f14605M == null) {
            this.f14605M = new Z();
        }
    }

    private void j() {
        if (this.f14636x == null) {
            this.f14636x = new r(getContext());
        }
    }

    private void k() {
        l();
        if (this.f14632q.N() == null) {
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) this.f14632q.getMenu();
            if (this.f14624i0 == null) {
                this.f14624i0 = new f();
            }
            this.f14632q.setExpandedActionViewsExclusive(true);
            eVar.c(this.f14624i0, this.f14595C);
            T();
        }
    }

    private void l() {
        if (this.f14632q == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f14632q = actionMenuView;
            actionMenuView.setPopupTheme(this.f14596D);
            this.f14632q.setOnMenuItemClickListener(this.f14621f0);
            this.f14632q.O(this.f14625j0, new c());
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f13766a = (this.f14599G & 112) | 8388613;
            this.f14632q.setLayoutParams(gVarGenerateDefaultLayoutParams);
            c(this.f14632q, false);
        }
    }

    private void m() {
        if (this.f14635w == null) {
            this.f14635w = new C1361p(getContext(), null, p067e.a.f31246O);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f13766a = (this.f14599G & 112) | 8388611;
            this.f14635w.setLayoutParams(gVarGenerateDefaultLayoutParams);
        }
    }

    private int q(int i10) {
        int layoutDirection = getLayoutDirection();
        int iB = C1416x.b(i10, layoutDirection) & 7;
        if (iB == 1 || iB == 3 || iB == 5) {
            return iB;
        }
        return layoutDirection == 1 ? 5 : 3;
    }

    private int r(View view, int i10) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i10 > 0 ? (measuredHeight - i10) / 2 : 0;
        int iS = s(gVar.f13766a);
        if (iS == 48) {
            return getPaddingTop() - i11;
        }
        if (iS == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i11;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        if (iMax < i12) {
            iMax = i12;
        } else {
            int i13 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i14 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            if (i13 < i14) {
                iMax = Math.max(0, iMax - (i14 - i13));
            }
        }
        return paddingTop + iMax;
    }

    private int s(int i10) {
        int i11 = i10 & 112;
        return (i11 == 16 || i11 == 48 || i11 == 80) ? i11 : this.f14608P & 112;
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    private int u(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int v(List<View> list, int[] iArr) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int size = list.size();
        int i12 = 0;
        int measuredWidth = 0;
        while (i12 < size) {
            View view = list.get(i12);
            g gVar = (g) view.getLayoutParams();
            int i13 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - i10;
            int i14 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - i11;
            int iMax = Math.max(0, i13);
            int iMax2 = Math.max(0, i14);
            int iMax3 = Math.max(0, -i13);
            int iMax4 = Math.max(0, -i14);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i12++;
            i11 = iMax4;
            i10 = iMax3;
        }
        return measuredWidth;
    }

    public void A() {
        Iterator<MenuItem> it = this.f14619d0.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        I();
    }

    public boolean C() {
        ActionMenuView actionMenuView = this.f14632q;
        return actionMenuView != null && actionMenuView.I();
    }

    public boolean D() {
        ActionMenuView actionMenuView = this.f14632q;
        return actionMenuView != null && actionMenuView.J();
    }

    void K() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((g) childAt.getLayoutParams()).f14646b != 2 && childAt != this.f14632q) {
                removeViewAt(childCount);
                this.f14616a0.add(childAt);
            }
        }
    }

    public void L(int i10, int i11) {
        i();
        this.f14605M.g(i10, i11);
    }

    public void M(androidx.appcompat.view.menu.e eVar, C1348c c1348c) {
        if (eVar == null && this.f14632q == null) {
            return;
        }
        l();
        androidx.appcompat.view.menu.e eVarN = this.f14632q.N();
        if (eVarN == eVar) {
            return;
        }
        if (eVarN != null) {
            eVarN.R(this.f14623h0);
            eVarN.R(this.f14624i0);
        }
        if (this.f14624i0 == null) {
            this.f14624i0 = new f();
        }
        c1348c.I(true);
        if (eVar != null) {
            eVar.c(c1348c, this.f14595C);
            eVar.c(this.f14624i0, this.f14595C);
        } else {
            c1348c.i(this.f14595C, null);
            this.f14624i0.i(this.f14595C, null);
            c1348c.d(true);
            this.f14624i0.d(true);
        }
        this.f14632q.setPopupTheme(this.f14596D);
        this.f14632q.setPresenter(c1348c);
        this.f14623h0 = c1348c;
        T();
    }

    public void N(androidx.appcompat.view.menu.j.a aVar, androidx.appcompat.view.menu.e.a aVar2) {
        this.f14625j0 = aVar;
        this.f14626k0 = aVar2;
        ActionMenuView actionMenuView = this.f14632q;
        if (actionMenuView != null) {
            actionMenuView.O(aVar, aVar2);
        }
    }

    public void O(Context context, int i10) {
        this.f14598F = i10;
        TextView textView = this.f14634v;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    public void P(Context context, int i10) {
        this.f14597E = i10;
        TextView textView = this.f14633u;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    public boolean S() {
        ActionMenuView actionMenuView = this.f14632q;
        return actionMenuView != null && actionMenuView.P();
    }

    void T() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = e.a(this);
            boolean z10 = x() && onBackInvokedDispatcherA != null && isAttachedToWindow() && this.f14630o0;
            if (z10 && this.f14629n0 == null) {
                if (this.f14628m0 == null) {
                    this.f14628m0 = e.b(new Runnable() { // from class: androidx.appcompat.widget.i0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f14849q.f();
                        }
                    });
                }
                e.c(onBackInvokedDispatcherA, this.f14628m0);
                this.f14629n0 = onBackInvokedDispatcherA;
                return;
            }
            if (z10 || (onBackInvokedDispatcher = this.f14629n0) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.f14628m0);
            this.f14629n0 = null;
        }
    }

    void a() {
        for (int size = this.f14616a0.size() - 1; size >= 0; size--) {
            addView(this.f14616a0.get(size));
        }
        this.f14616a0.clear();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f14632q) != null && actionMenuView.K();
    }

    @Override // androidx.core.view.B
    public void e(androidx.core.view.F f10) {
        this.f14618c0.f(f10);
    }

    public void f() {
        f fVar = this.f14624i0;
        androidx.appcompat.view.menu.g gVar = fVar == null ? null : fVar.f14644u;
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    public void g() {
        ActionMenuView actionMenuView = this.f14632q;
        if (actionMenuView != null) {
            actionMenuView.B();
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f14593A;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f14593A;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        Z z10 = this.f14605M;
        if (z10 != null) {
            return z10.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.f14607O;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        Z z10 = this.f14605M;
        if (z10 != null) {
            return z10.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        Z z10 = this.f14605M;
        if (z10 != null) {
            return z10.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        Z z10 = this.f14605M;
        if (z10 != null) {
            return z10.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.f14606N;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.e eVarN;
        ActionMenuView actionMenuView = this.f14632q;
        return (actionMenuView == null || (eVarN = actionMenuView.N()) == null || !eVarN.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f14607O, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f14606N, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f14636x;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f14636x;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        k();
        return this.f14632q.getMenu();
    }

    View getNavButtonView() {
        return this.f14635w;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f14635w;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f14635w;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    C1348c getOuterActionMenuPresenter() {
        return this.f14623h0;
    }

    public Drawable getOverflowIcon() {
        k();
        return this.f14632q.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f14595C;
    }

    public int getPopupTheme() {
        return this.f14596D;
    }

    public CharSequence getSubtitle() {
        return this.f14610R;
    }

    final TextView getSubtitleTextView() {
        return this.f14634v;
    }

    public CharSequence getTitle() {
        return this.f14609Q;
    }

    public int getTitleMarginBottom() {
        return this.f14604L;
    }

    public int getTitleMarginEnd() {
        return this.f14602J;
    }

    public int getTitleMarginStart() {
        return this.f14601I;
    }

    public int getTitleMarginTop() {
        return this.f14603K;
    }

    final TextView getTitleTextView() {
        return this.f14633u;
    }

    public J getWrapper() {
        if (this.f14622g0 == null) {
            this.f14622g0 = new l0(this, true);
        }
        return this.f14622g0;
    }

    void h() {
        if (this.f14593A == null) {
            C1361p c1361p = new C1361p(getContext(), null, p067e.a.f31246O);
            this.f14593A = c1361p;
            c1361p.setImageDrawable(this.f14637y);
            this.f14593A.setContentDescription(this.f14638z);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f13766a = (this.f14599G & 112) | 8388611;
            gVarGenerateDefaultLayoutParams.f14646b = 2;
            this.f14593A.setLayoutParams(gVarGenerateDefaultLayoutParams);
            this.f14593A.setOnClickListener(new d());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public g generateDefaultLayoutParams() {
        return new g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        T();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f14631p0);
        T();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f14614V = false;
        }
        if (!this.f14614V) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f14614V = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f14614V = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0268  */
    /* JADX WARN: Code duplicated, block: B:102:0x028a  */
    /* JADX WARN: Code duplicated, block: B:104:0x028d  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a1 A[LOOP:0: B:106:0x029f->B:107:0x02a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x02c3 A[LOOP:1: B:109:0x02c1->B:110:0x02c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x02ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:116:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:119:0x02fc A[LOOP:2: B:118:0x02fa->B:119:0x02fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x011c  */
    /* JADX WARN: Code duplicated, block: B:49:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:51:0x012f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133  */
    /* JADX WARN: Code duplicated, block: B:54:0x0136  */
    /* JADX WARN: Code duplicated, block: B:57:0x0146  */
    /* JADX WARN: Code duplicated, block: B:59:0x014e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x0167  */
    /* JADX WARN: Code duplicated, block: B:68:0x016b  */
    /* JADX WARN: Code duplicated, block: B:70:0x017d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0180  */
    /* JADX WARN: Code duplicated, block: B:73:0x018b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0197  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:88:0x021b  */
    /* JADX WARN: Code duplicated, block: B:90:0x021e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0227 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0229  */
    /* JADX WARN: Code duplicated, block: B:95:0x022e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0242  */
    /* JADX WARN: Code duplicated, block: B:99:0x0265  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iE;
        int iF;
        int iMax;
        int iMin;
        boolean zR;
        boolean zR2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        g gVar;
        g gVar2;
        boolean z11;
        int i14;
        int i15;
        int paddingTop;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int iMax2;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int size;
        int iE2;
        int i28;
        int i29;
        int size2;
        int i30;
        int i31;
        int i32;
        int size3;
        boolean z12 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i33 = width - paddingRight;
        int[] iArr = this.f14617b0;
        iArr[1] = 0;
        iArr[0] = 0;
        int iA = C1382f0.A(this);
        int iMin2 = iA >= 0 ? Math.min(iA, i13 - i11) : 0;
        if (R(this.f14635w)) {
            if (z12) {
                iF = F(this.f14635w, i33, iArr, iMin2);
                iE = paddingLeft;
            } else {
                iE = E(this.f14635w, paddingLeft, iArr, iMin2);
            }
            if (R(this.f14593A)) {
                if (z12) {
                    iF = F(this.f14593A, iF, iArr, iMin2);
                } else {
                    iE = E(this.f14593A, iE, iArr, iMin2);
                }
            }
            if (R(this.f14632q)) {
                if (z12) {
                    iE = E(this.f14632q, iE, iArr, iMin2);
                } else {
                    iF = F(this.f14632q, iF, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iE);
            iArr[1] = Math.max(0, currentContentInsetRight - (i33 - iF));
            iMax = Math.max(iE, currentContentInsetLeft);
            iMin = Math.min(iF, i33 - currentContentInsetRight);
            if (R(this.f14594B)) {
                if (z12) {
                    iMin = F(this.f14594B, iMin, iArr, iMin2);
                } else {
                    iMax = E(this.f14594B, iMax, iArr, iMin2);
                }
            }
            if (R(this.f14636x)) {
                if (z12) {
                    iMin = F(this.f14636x, iMin, iArr, iMin2);
                } else {
                    iMax = E(this.f14636x, iMax, iArr, iMin2);
                }
            }
            zR = R(this.f14633u);
            zR2 = R(this.f14634v);
            if (zR) {
                g gVar3 = (g) this.f14633u.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) gVar3).topMargin + this.f14633u.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zR2) {
                g gVar4 = (g) this.f14634v.getLayoutParams();
                measuredHeight += ((ViewGroup.MarginLayoutParams) gVar4).topMargin + this.f14634v.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar4).bottomMargin;
            }
            if (!zR || zR2) {
                if (zR) {
                    textView = this.f14633u;
                } else {
                    textView = this.f14634v;
                }
                if (zR2) {
                    textView2 = this.f14634v;
                } else {
                    textView2 = this.f14633u;
                }
                gVar = (g) textView.getLayoutParams();
                gVar2 = (g) textView2.getLayoutParams();
                z11 = (!zR && this.f14633u.getMeasuredWidth() > 0) || (zR2 && this.f14634v.getMeasuredWidth() > 0);
                i14 = this.f14608P & 112;
                i15 = paddingLeft;
                if (i14 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f14603K;
                } else if (i14 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i23 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                    i24 = this.f14603K;
                    if (iMax2 < i23 + i24) {
                        iMax2 = i23 + i24;
                    } else {
                        i25 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                        i26 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                        i27 = this.f14604L;
                        if (i25 < i26 + i27) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i27) - i25));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f14604L) - measuredHeight;
                }
                if (z12) {
                    if (z11) {
                        i20 = this.f14601I;
                    } else {
                        i20 = 0;
                    }
                    int i34 = i20 - iArr[1];
                    iMin -= Math.max(0, i34);
                    iArr[1] = Math.max(0, -i34);
                    if (zR) {
                        g gVar5 = (g) this.f14633u.getLayoutParams();
                        int measuredWidth = iMin - this.f14633u.getMeasuredWidth();
                        int measuredHeight2 = this.f14633u.getMeasuredHeight() + paddingTop;
                        this.f14633u.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i21 = measuredWidth - this.f14602J;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) gVar5).bottomMargin;
                    } else {
                        i21 = iMin;
                    }
                    if (zR2) {
                        int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f14634v.getLayoutParams())).topMargin;
                        this.f14634v.layout(iMin - this.f14634v.getMeasuredWidth(), i35, iMin, this.f14634v.getMeasuredHeight() + i35);
                        i22 = iMin - this.f14602J;
                    } else {
                        i22 = iMin;
                    }
                    if (z11) {
                        iMin = Math.min(i21, i22);
                    }
                    iMax = iMax;
                } else {
                    if (z11) {
                        i16 = this.f14601I;
                    } else {
                        i16 = 0;
                    }
                    i17 = 0;
                    int i36 = i16 - iArr[0];
                    iMax += Math.max(0, i36);
                    iArr[0] = Math.max(0, -i36);
                    if (zR) {
                        g gVar6 = (g) this.f14633u.getLayoutParams();
                        int measuredWidth2 = this.f14633u.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f14633u.getMeasuredHeight() + paddingTop;
                        this.f14633u.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i18 = measuredWidth2 + this.f14602J;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) gVar6).bottomMargin;
                    } else {
                        i18 = iMax;
                    }
                    if (zR2) {
                        int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f14634v.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.f14634v.getMeasuredWidth() + iMax;
                        this.f14634v.layout(iMax, i37, measuredWidth3, this.f14634v.getMeasuredHeight() + i37);
                        i19 = measuredWidth3 + this.f14602J;
                    } else {
                        i19 = iMax;
                    }
                    if (z11) {
                        iMax = Math.max(i18, i19);
                    }
                }
                b(this.f14615W, 3);
                size = this.f14615W.size();
                iE2 = iMax;
                for (i28 = i17; i28 < size; i28++) {
                    iE2 = E(this.f14615W.get(i28), iE2, iArr, iMin2);
                }
                i29 = iMin2;
                b(this.f14615W, 5);
                size2 = this.f14615W.size();
                for (i30 = i17; i30 < size2; i30++) {
                    iMin = F(this.f14615W.get(i30), iMin, iArr, i29);
                }
                b(this.f14615W, 1);
                int iV = v(this.f14615W, iArr);
                i31 = (i15 + (((width - i15) - paddingRight) / 2)) - (iV / 2);
                i32 = iV + i31;
                if (i31 >= iE2) {
                    if (i32 > iMin) {
                        iE2 = i31 - (i32 - iMin);
                    } else {
                        iE2 = i31;
                    }
                }
                size3 = this.f14615W.size();
                while (i17 < size3) {
                    iE2 = E(this.f14615W.get(i17), iE2, iArr, i29);
                    i17++;
                }
                this.f14615W.clear();
            }
            i15 = paddingLeft;
            iMin2 = iMin2;
            i17 = 0;
            b(this.f14615W, 3);
            size = this.f14615W.size();
            iE2 = iMax;
            while (i28 < size) {
                iE2 = E(this.f14615W.get(i28), iE2, iArr, iMin2);
            }
            i29 = iMin2;
            b(this.f14615W, 5);
            size2 = this.f14615W.size();
            while (i30 < size2) {
                iMin = F(this.f14615W.get(i30), iMin, iArr, i29);
            }
            b(this.f14615W, 1);
            int iV2 = v(this.f14615W, iArr);
            i31 = (i15 + (((width - i15) - paddingRight) / 2)) - (iV2 / 2);
            i32 = iV2 + i31;
            if (i31 >= iE2) {
                if (i32 > iMin) {
                    iE2 = i31 - (i32 - iMin);
                } else {
                    iE2 = i31;
                }
            }
            size3 = this.f14615W.size();
            while (i17 < size3) {
                iE2 = E(this.f14615W.get(i17), iE2, iArr, i29);
                i17++;
            }
            this.f14615W.clear();
        }
        iE = paddingLeft;
        iF = i33;
        if (R(this.f14593A)) {
            if (z12) {
                iF = F(this.f14593A, iF, iArr, iMin2);
            } else {
                iE = E(this.f14593A, iE, iArr, iMin2);
            }
        }
        if (R(this.f14632q)) {
            if (z12) {
                iE = E(this.f14632q, iE, iArr, iMin2);
            } else {
                iF = F(this.f14632q, iF, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iE);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i33 - iF));
        iMax = Math.max(iE, currentContentInsetLeft2);
        iMin = Math.min(iF, i33 - currentContentInsetRight2);
        if (R(this.f14594B)) {
            if (z12) {
                iMin = F(this.f14594B, iMin, iArr, iMin2);
            } else {
                iMax = E(this.f14594B, iMax, iArr, iMin2);
            }
        }
        if (R(this.f14636x)) {
            if (z12) {
                iMin = F(this.f14636x, iMin, iArr, iMin2);
            } else {
                iMax = E(this.f14636x, iMax, iArr, iMin2);
            }
        }
        zR = R(this.f14633u);
        zR2 = R(this.f14634v);
        if (zR) {
            g gVar7 = (g) this.f14633u.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) gVar7).topMargin + this.f14633u.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar7).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zR2) {
            g gVar8 = (g) this.f14634v.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) gVar8).topMargin + this.f14634v.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar8).bottomMargin;
        }
        if (zR) {
            if (zR) {
                textView = this.f14633u;
            } else {
                textView = this.f14634v;
            }
            if (zR2) {
                textView2 = this.f14634v;
            } else {
                textView2 = this.f14633u;
            }
            gVar = (g) textView.getLayoutParams();
            gVar2 = (g) textView2.getLayoutParams();
            if (zR) {
            }
            i14 = this.f14608P & 112;
            i15 = paddingLeft;
            if (i14 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f14603K;
            } else if (i14 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i23 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                i24 = this.f14603K;
                if (iMax2 < i23 + i24) {
                    iMax2 = i23 + i24;
                } else {
                    i25 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i26 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i27 = this.f14604L;
                    if (i25 < i26 + i27) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i27) - i25));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f14604L) - measuredHeight;
            }
            if (z12) {
                if (z11) {
                    i20 = this.f14601I;
                } else {
                    i20 = 0;
                }
                int i38 = i20 - iArr[1];
                iMin -= Math.max(0, i38);
                iArr[1] = Math.max(0, -i38);
                if (zR) {
                    g gVar9 = (g) this.f14633u.getLayoutParams();
                    int measuredWidth4 = iMin - this.f14633u.getMeasuredWidth();
                    int measuredHeight4 = this.f14633u.getMeasuredHeight() + paddingTop;
                    this.f14633u.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i21 = measuredWidth4 - this.f14602J;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) gVar9).bottomMargin;
                } else {
                    i21 = iMin;
                }
                if (zR2) {
                    int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f14634v.getLayoutParams())).topMargin;
                    this.f14634v.layout(iMin - this.f14634v.getMeasuredWidth(), i39, iMin, this.f14634v.getMeasuredHeight() + i39);
                    i22 = iMin - this.f14602J;
                } else {
                    i22 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i21, i22);
                }
                iMax = iMax;
                i17 = 0;
            } else {
                if (z11) {
                    i16 = this.f14601I;
                } else {
                    i16 = 0;
                }
                i17 = 0;
                int i310 = i16 - iArr[0];
                iMax += Math.max(0, i310);
                iArr[0] = Math.max(0, -i310);
                if (zR) {
                    g gVar10 = (g) this.f14633u.getLayoutParams();
                    int measuredWidth5 = this.f14633u.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f14633u.getMeasuredHeight() + paddingTop;
                    this.f14633u.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i18 = measuredWidth5 + this.f14602J;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) gVar10).bottomMargin;
                } else {
                    i18 = iMax;
                }
                if (zR2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f14634v.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.f14634v.getMeasuredWidth() + iMax;
                    this.f14634v.layout(iMax, i311, measuredWidth6, this.f14634v.getMeasuredHeight() + i311);
                    i19 = measuredWidth6 + this.f14602J;
                } else {
                    i19 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i18, i19);
                }
            }
        } else {
            if (zR) {
                textView = this.f14633u;
            } else {
                textView = this.f14634v;
            }
            if (zR2) {
                textView2 = this.f14634v;
            } else {
                textView2 = this.f14633u;
            }
            gVar = (g) textView.getLayoutParams();
            gVar2 = (g) textView2.getLayoutParams();
            if (zR) {
            }
            i14 = this.f14608P & 112;
            i15 = paddingLeft;
            if (i14 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f14603K;
            } else if (i14 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i23 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                i24 = this.f14603K;
                if (iMax2 < i23 + i24) {
                    iMax2 = i23 + i24;
                } else {
                    i25 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i26 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i27 = this.f14604L;
                    if (i25 < i26 + i27) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i27) - i25));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f14604L) - measuredHeight;
            }
            if (z12) {
                if (z11) {
                    i20 = this.f14601I;
                } else {
                    i20 = 0;
                }
                int i312 = i20 - iArr[1];
                iMin -= Math.max(0, i312);
                iArr[1] = Math.max(0, -i312);
                if (zR) {
                    g gVar11 = (g) this.f14633u.getLayoutParams();
                    int measuredWidth7 = iMin - this.f14633u.getMeasuredWidth();
                    int measuredHeight6 = this.f14633u.getMeasuredHeight() + paddingTop;
                    this.f14633u.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i21 = measuredWidth7 - this.f14602J;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) gVar11).bottomMargin;
                } else {
                    i21 = iMin;
                }
                if (zR2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f14634v.getLayoutParams())).topMargin;
                    this.f14634v.layout(iMin - this.f14634v.getMeasuredWidth(), i313, iMin, this.f14634v.getMeasuredHeight() + i313);
                    i22 = iMin - this.f14602J;
                } else {
                    i22 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i21, i22);
                }
                iMax = iMax;
                i17 = 0;
            } else {
                if (z11) {
                    i16 = this.f14601I;
                } else {
                    i16 = 0;
                }
                i17 = 0;
                int i314 = i16 - iArr[0];
                iMax += Math.max(0, i314);
                iArr[0] = Math.max(0, -i314);
                if (zR) {
                    g gVar12 = (g) this.f14633u.getLayoutParams();
                    int measuredWidth8 = this.f14633u.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f14633u.getMeasuredHeight() + paddingTop;
                    this.f14633u.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i18 = measuredWidth8 + this.f14602J;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) gVar12).bottomMargin;
                } else {
                    i18 = iMax;
                }
                if (zR2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f14634v.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.f14634v.getMeasuredWidth() + iMax;
                    this.f14634v.layout(iMax, i315, measuredWidth9, this.f14634v.getMeasuredHeight() + i315);
                    i19 = measuredWidth9 + this.f14602J;
                } else {
                    i19 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i18, i19);
                }
            }
        }
        b(this.f14615W, 3);
        size = this.f14615W.size();
        iE2 = iMax;
        while (i28 < size) {
            iE2 = E(this.f14615W.get(i28), iE2, iArr, iMin2);
        }
        i29 = iMin2;
        b(this.f14615W, 5);
        size2 = this.f14615W.size();
        while (i30 < size2) {
            iMin = F(this.f14615W.get(i30), iMin, iArr, i29);
        }
        b(this.f14615W, 1);
        int iV3 = v(this.f14615W, iArr);
        i31 = (i15 + (((width - i15) - paddingRight) / 2)) - (iV3 / 2);
        i32 = iV3 + i31;
        if (i31 >= iE2) {
            if (i32 > iMin) {
                iE2 = i31 - (i32 - iMin);
            } else {
                iE2 = i31;
            }
        }
        size3 = this.f14615W.size();
        while (i17 < size3) {
            iE2 = E(this.f14615W.get(i17), iE2, iArr, i29);
            i17++;
        }
        this.f14615W.clear();
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int measuredHeight;
        int iCombineMeasuredStates2;
        int iMax2;
        int[] iArr = this.f14617b0;
        boolean zB = o0.b(this);
        int i12 = !zB ? 1 : 0;
        if (R(this.f14635w)) {
            H(this.f14635w, i10, 0, i11, 0, this.f14600H);
            measuredWidth = this.f14635w.getMeasuredWidth() + t(this.f14635w);
            iMax = Math.max(0, this.f14635w.getMeasuredHeight() + u(this.f14635w));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f14635w.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (R(this.f14593A)) {
            H(this.f14593A, i10, 0, i11, 0, this.f14600H);
            measuredWidth = this.f14593A.getMeasuredWidth() + t(this.f14593A);
            iMax = Math.max(iMax, this.f14593A.getMeasuredHeight() + u(this.f14593A));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f14593A.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (R(this.f14632q)) {
            H(this.f14632q, i10, iMax3, i11, 0, this.f14600H);
            measuredWidth2 = this.f14632q.getMeasuredWidth() + t(this.f14632q);
            iMax = Math.max(iMax, this.f14632q.getMeasuredHeight() + u(this.f14632q));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f14632q.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr[i12] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (R(this.f14594B)) {
            iMax4 += G(this.f14594B, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f14594B.getMeasuredHeight() + u(this.f14594B));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f14594B.getMeasuredState());
        }
        if (R(this.f14636x)) {
            iMax4 += G(this.f14636x, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f14636x.getMeasuredHeight() + u(this.f14636x));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f14636x.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (((g) childAt.getLayoutParams()).f14646b == 0 && R(childAt)) {
                iMax4 += G(childAt, i10, iMax4, i11, 0, iArr);
                iMax = Math.max(iMax, childAt.getMeasuredHeight() + u(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i14 = this.f14603K + this.f14604L;
        int i15 = this.f14601I + this.f14602J;
        if (R(this.f14633u)) {
            G(this.f14633u, i10, iMax4 + i15, i11, i14, iArr);
            int measuredWidth3 = this.f14633u.getMeasuredWidth() + t(this.f14633u);
            measuredHeight = this.f14633u.getMeasuredHeight() + u(this.f14633u);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f14633u.getMeasuredState());
            iMax2 = measuredWidth3;
        } else {
            measuredHeight = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (R(this.f14634v)) {
            iMax2 = Math.max(iMax2, G(this.f14634v, i10, iMax4 + i15, i11, measuredHeight + i14, iArr));
            measuredHeight += this.f14634v.getMeasuredHeight() + u(this.f14634v);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f14634v.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax4 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, (-16777216) & iCombineMeasuredStates2), Q() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.a());
        ActionMenuView actionMenuView = this.f14632q;
        androidx.appcompat.view.menu.e eVarN = actionMenuView != null ? actionMenuView.N() : null;
        int i10 = iVar.f14647v;
        if (i10 != 0 && this.f14624i0 != null && eVarN != null && (menuItemFindItem = eVarN.findItem(i10)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (iVar.f14648w) {
            J();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        i();
        this.f14605M.f(i10 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.g gVar;
        i iVar = new i(super.onSaveInstanceState());
        f fVar = this.f14624i0;
        if (fVar != null && (gVar = fVar.f14644u) != null) {
            iVar.f14647v = gVar.getItemId();
        }
        iVar.f14648w = D();
        return iVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f14613U = false;
        }
        if (!this.f14613U) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f14613U = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f14613U = false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof g) {
            return new g((g) layoutParams);
        }
        if (layoutParams instanceof androidx.appcompat.app.a.C0184a) {
            return new g((androidx.appcompat.app.a.C0184a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new g((ViewGroup.MarginLayoutParams) layoutParams) : new g(layoutParams);
    }

    public void setBackInvokedCallbackEnabled(boolean z10) {
        if (this.f14630o0 != z10) {
            this.f14630o0 = z10;
            T();
        }
    }

    public void setCollapseContentDescription(int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setCollapseIcon(int i10) {
        setCollapseIcon(p083f.a.b(getContext(), i10));
    }

    public void setCollapsible(boolean z10) {
        this.f14627l0 = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f14607O) {
            this.f14607O = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f14606N) {
            this.f14606N = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i10) {
        setLogo(p083f.a.b(getContext(), i10));
    }

    public void setLogoDescription(int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public void setNavigationContentDescription(int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setNavigationIcon(int i10) {
        setNavigationIcon(p083f.a.b(getContext(), i10));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m();
        this.f14635w.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
        this.f14620e0 = hVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        k();
        this.f14632q.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i10) {
        if (this.f14596D != i10) {
            this.f14596D = i10;
            if (i10 == 0) {
                this.f14595C = getContext();
            } else {
                this.f14595C = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setSubtitle(int i10) {
        setSubtitle(getContext().getText(i10));
    }

    public void setSubtitleTextColor(int i10) {
        setSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setTitle(int i10) {
        setTitle(getContext().getText(i10));
    }

    public void setTitleMarginBottom(int i10) {
        this.f14604L = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.f14602J = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.f14601I = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.f14603K = i10;
        requestLayout();
    }

    public void setTitleTextColor(int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    @Override // androidx.core.view.B
    public void w(androidx.core.view.F f10) {
        this.f14618c0.a(f10);
    }

    public boolean x() {
        f fVar = this.f14624i0;
        return (fVar == null || fVar.f14644u == null) ? false : true;
    }

    public boolean y() {
        ActionMenuView actionMenuView = this.f14632q;
        return actionMenuView != null && actionMenuView.H();
    }

    public void z(int i10) {
        getMenuInflater().inflate(i10, getMenu());
    }

    public static class g extends androidx.appcompat.app.a.C0184a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f14646b;

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f14646b = 0;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(int i10, int i11) {
            super(i10, i11);
            this.f14646b = 0;
            this.f13766a = 8388627;
        }

        public g(g gVar) {
            super((androidx.appcompat.app.a.C0184a) gVar);
            this.f14646b = 0;
            this.f14646b = gVar.f14646b;
        }

        public g(androidx.appcompat.app.a.C0184a c0184a) {
            super(c0184a);
            this.f14646b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f14646b = 0;
            a(marginLayoutParams);
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f14646b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p067e.a.f31247P);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            h();
        }
        ImageButton imageButton = this.f14593A;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            h();
            this.f14593A.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f14593A;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f14637y);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            j();
            if (!B(this.f14636x)) {
                c(this.f14636x, true);
            }
        } else {
            ImageView imageView = this.f14636x;
            if (imageView != null && B(imageView)) {
                removeView(this.f14636x);
                this.f14616a0.remove(this.f14636x);
            }
        }
        ImageView imageView2 = this.f14636x;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            j();
        }
        ImageView imageView = this.f14636x;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m();
        }
        ImageButton imageButton = this.f14635w;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            m0.a(this.f14635w, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m();
            if (!B(this.f14635w)) {
                c(this.f14635w, true);
            }
        } else {
            ImageButton imageButton = this.f14635w;
            if (imageButton != null && B(imageButton)) {
                removeView(this.f14635w);
                this.f14616a0.remove(this.f14635w);
            }
        }
        ImageButton imageButton2 = this.f14635w;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f14634v;
            if (textView != null && B(textView)) {
                removeView(this.f14634v);
                this.f14616a0.remove(this.f14634v);
            }
        } else {
            if (this.f14634v == null) {
                Context context = getContext();
                D d10 = new D(context);
                this.f14634v = d10;
                d10.setSingleLine();
                this.f14634v.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f14598F;
                if (i10 != 0) {
                    this.f14634v.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f14612T;
                if (colorStateList != null) {
                    this.f14634v.setTextColor(colorStateList);
                }
            }
            if (!B(this.f14634v)) {
                c(this.f14634v, true);
            }
        }
        TextView textView2 = this.f14634v;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f14610R = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f14612T = colorStateList;
        TextView textView = this.f14634v;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f14633u;
            if (textView != null && B(textView)) {
                removeView(this.f14633u);
                this.f14616a0.remove(this.f14633u);
            }
        } else {
            if (this.f14633u == null) {
                Context context = getContext();
                D d10 = new D(context);
                this.f14633u = d10;
                d10.setSingleLine();
                this.f14633u.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f14597E;
                if (i10 != 0) {
                    this.f14633u.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f14611S;
                if (colorStateList != null) {
                    this.f14633u.setTextColor(colorStateList);
                }
            }
            if (!B(this.f14633u)) {
                c(this.f14633u, true);
            }
        }
        TextView textView2 = this.f14633u;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f14609Q = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f14611S = colorStateList;
        TextView textView = this.f14633u;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public static class i extends I0.a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f14647v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f14648w;

        class a implements Parcelable.ClassLoaderCreator<i> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public i[] newArray(int i10) {
                return new i[i10];
            }
        }

        public i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f14647v = parcel.readInt();
            this.f14648w = parcel.readInt() != 0;
        }

        @Override // I0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f14647v);
            parcel.writeInt(this.f14648w ? 1 : 0);
        }

        public i(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14608P = 8388627;
        this.f14615W = new ArrayList<>();
        this.f14616a0 = new ArrayList<>();
        this.f14617b0 = new int[2];
        this.f14618c0 = new androidx.core.view.C(new Runnable() { // from class: androidx.appcompat.widget.j0
            @Override // java.lang.Runnable
            public final void run() {
                this.f14856q.A();
            }
        });
        this.f14619d0 = new ArrayList<>();
        this.f14621f0 = new a();
        this.f14631p0 = new b();
        h0 h0VarV = h0.v(getContext(), attributeSet, p067e.j.f31558d3, i10, 0);
        C1382f0.l0(this, context, p067e.j.f31558d3, attributeSet, h0VarV.r(), i10, 0);
        this.f14597E = h0VarV.n(p067e.j.f31446F3, 0);
        this.f14598F = h0VarV.n(p067e.j.f31653w3, 0);
        this.f14608P = h0VarV.l(p067e.j.f31563e3, this.f14608P);
        this.f14599G = h0VarV.l(p067e.j.f31568f3, 48);
        int iE = h0VarV.e(p067e.j.f31668z3, 0);
        iE = h0VarV.s(p067e.j.f31441E3) ? h0VarV.e(p067e.j.f31441E3, iE) : iE;
        this.f14604L = iE;
        this.f14603K = iE;
        this.f14602J = iE;
        this.f14601I = iE;
        int iE2 = h0VarV.e(p067e.j.f31431C3, -1);
        if (iE2 >= 0) {
            this.f14601I = iE2;
        }
        int iE3 = h0VarV.e(p067e.j.f31426B3, -1);
        if (iE3 >= 0) {
            this.f14602J = iE3;
        }
        int iE4 = h0VarV.e(p067e.j.f31436D3, -1);
        if (iE4 >= 0) {
            this.f14603K = iE4;
        }
        int iE5 = h0VarV.e(p067e.j.f31421A3, -1);
        if (iE5 >= 0) {
            this.f14604L = iE5;
        }
        this.f14600H = h0VarV.f(p067e.j.f31623q3, -1);
        int iE6 = h0VarV.e(p067e.j.f31603m3, Integer.MIN_VALUE);
        int iE7 = h0VarV.e(p067e.j.f31583i3, Integer.MIN_VALUE);
        int iF = h0VarV.f(p067e.j.f31593k3, 0);
        int iF2 = h0VarV.f(p067e.j.f31598l3, 0);
        i();
        this.f14605M.e(iF, iF2);
        if (iE6 != Integer.MIN_VALUE || iE7 != Integer.MIN_VALUE) {
            this.f14605M.g(iE6, iE7);
        }
        this.f14606N = h0VarV.e(p067e.j.f31608n3, Integer.MIN_VALUE);
        this.f14607O = h0VarV.e(p067e.j.f31588j3, Integer.MIN_VALUE);
        this.f14637y = h0VarV.g(p067e.j.f31578h3);
        this.f14638z = h0VarV.p(p067e.j.f31573g3);
        CharSequence charSequenceP = h0VarV.p(p067e.j.f31663y3);
        if (!TextUtils.isEmpty(charSequenceP)) {
            setTitle(charSequenceP);
        }
        CharSequence charSequenceP2 = h0VarV.p(p067e.j.f31648v3);
        if (!TextUtils.isEmpty(charSequenceP2)) {
            setSubtitle(charSequenceP2);
        }
        this.f14595C = getContext();
        setPopupTheme(h0VarV.n(p067e.j.f31643u3, 0));
        Drawable drawableG = h0VarV.g(p067e.j.f31638t3);
        if (drawableG != null) {
            setNavigationIcon(drawableG);
        }
        CharSequence charSequenceP3 = h0VarV.p(p067e.j.f31633s3);
        if (!TextUtils.isEmpty(charSequenceP3)) {
            setNavigationContentDescription(charSequenceP3);
        }
        Drawable drawableG2 = h0VarV.g(p067e.j.f31613o3);
        if (drawableG2 != null) {
            setLogo(drawableG2);
        }
        CharSequence charSequenceP4 = h0VarV.p(p067e.j.f31618p3);
        if (!TextUtils.isEmpty(charSequenceP4)) {
            setLogoDescription(charSequenceP4);
        }
        if (h0VarV.s(p067e.j.f31451G3)) {
            setTitleTextColor(h0VarV.c(p067e.j.f31451G3));
        }
        if (h0VarV.s(p067e.j.f31658x3)) {
            setSubtitleTextColor(h0VarV.c(p067e.j.f31658x3));
        }
        if (h0VarV.s(p067e.j.f31628r3)) {
            z(h0VarV.n(p067e.j.f31628r3, 0));
        }
        h0VarV.x();
    }

    private class f implements androidx.appcompat.view.menu.j {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        androidx.appcompat.view.menu.e f14643q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        androidx.appcompat.view.menu.g f14644u;

        f() {
        }

        @Override // androidx.appcompat.view.menu.j
        public void d(boolean z10) {
            if (this.f14644u != null) {
                androidx.appcompat.view.menu.e eVar = this.f14643q;
                if (eVar != null) {
                    int size = eVar.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f14643q.getItem(i10) == this.f14644u) {
                            return;
                        }
                    }
                }
                f(this.f14643q, this.f14644u);
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean e() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean f(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            KeyEvent.Callback callback = Toolbar.this.f14594B;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).f();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f14594B);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f14593A);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f14594B = null;
            toolbar3.a();
            this.f14644u = null;
            Toolbar.this.requestLayout();
            gVar.r(false);
            Toolbar.this.T();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean g(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            Toolbar.this.h();
            ViewParent parent = Toolbar.this.f14593A.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f14593A);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f14593A);
            }
            Toolbar.this.f14594B = gVar.getActionView();
            this.f14644u = gVar;
            ViewParent parent2 = Toolbar.this.f14594B.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f14594B);
                }
                g gVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                gVarGenerateDefaultLayoutParams.f13766a = (toolbar4.f14599G & 112) | 8388611;
                gVarGenerateDefaultLayoutParams.f14646b = 2;
                toolbar4.f14594B.setLayoutParams(gVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f14594B);
            }
            Toolbar.this.K();
            Toolbar.this.requestLayout();
            gVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.f14594B;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).c();
            }
            Toolbar.this.T();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.j
        public void i(Context context, androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.g gVar;
            androidx.appcompat.view.menu.e eVar2 = this.f14643q;
            if (eVar2 != null && (gVar = this.f14644u) != null) {
                eVar2.f(gVar);
            }
            this.f14643q = eVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean l(androidx.appcompat.view.menu.m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public Parcelable m() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.j
        public void j(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.j
        public void c(androidx.appcompat.view.menu.e eVar, boolean z10) {
        }
    }
}
