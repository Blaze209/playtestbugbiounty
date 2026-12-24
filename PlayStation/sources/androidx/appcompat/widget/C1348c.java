package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.core.view.AbstractC1373b;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.widget.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActionMenuPresenter.java */
/* JADX INFO: loaded from: classes.dex */
class C1348c extends androidx.appcompat.view.menu.a implements AbstractC1373b.a {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    d f14770D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Drawable f14771E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f14772F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f14773G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f14774H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f14775I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f14776J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f14777K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f14778L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f14779M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f14780N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f14781O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f14782P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final SparseBooleanArray f14783Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    e f14784R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    a f14785S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    RunnableC0188c f14786T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private b f14787U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    final f f14788V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    int f14789W;

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$a */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class a extends androidx.appcompat.view.menu.i {
        public a(Context context, androidx.appcompat.view.menu.m mVar, View view) {
            super(context, mVar, view, false, p067e.a.f31259l);
            if (!((androidx.appcompat.view.menu.g) mVar.getItem()).l()) {
                View view2 = C1348c.this.f14770D;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.a) C1348c.this).f14077B : view2);
            }
            j(C1348c.this.f14788V);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            C1348c c1348c = C1348c.this;
            c1348c.f14785S = null;
            c1348c.f14789W = 0;
            super.e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$b */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public p144j.e a() {
            a aVar = C1348c.this.f14785S;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class RunnableC0188c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private e f14792q;

        public RunnableC0188c(e eVar) {
            this.f14792q = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.a) C1348c.this).f14081v != null) {
                ((androidx.appcompat.view.menu.a) C1348c.this).f14081v.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.a) C1348c.this).f14077B;
            if (view != null && view.getWindowToken() != null && this.f14792q.m()) {
                C1348c.this.f14784R = this.f14792q;
            }
            C1348c.this.f14786T = null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$d */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class d extends r implements ActionMenuView.a {

        /* JADX INFO: renamed from: androidx.appcompat.widget.c$d$a */
        /* JADX INFO: compiled from: ActionMenuPresenter.java */
        class a extends S {

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            final /* synthetic */ C1348c f14795C;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, C1348c c1348c) {
                super(view);
                this.f14795C = c1348c;
            }

            @Override // androidx.appcompat.widget.S
            public p144j.e b() {
                e eVar = C1348c.this.f14784R;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.S
            public boolean c() {
                C1348c.this.M();
                return true;
            }

            @Override // androidx.appcompat.widget.S
            public boolean d() {
                C1348c c1348c = C1348c.this;
                if (c1348c.f14786T != null) {
                    return false;
                }
                c1348c.D();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, p067e.a.f31258k);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            m0.a(this, getContentDescription());
            setOnTouchListener(new a(this, C1348c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            C1348c.this.M();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                androidx.core.graphics.drawable.a.l(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$e */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class e extends androidx.appcompat.view.menu.i {
        public e(Context context, androidx.appcompat.view.menu.e eVar, View view, boolean z10) {
            super(context, eVar, view, z10, p067e.a.f31259l);
            h(8388613);
            j(C1348c.this.f14788V);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            if (((androidx.appcompat.view.menu.a) C1348c.this).f14081v != null) {
                ((androidx.appcompat.view.menu.a) C1348c.this).f14081v.close();
            }
            C1348c.this.f14784R = null;
            super.e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$f */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class f implements androidx.appcompat.view.menu.j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void c(androidx.appcompat.view.menu.e eVar, boolean z10) {
            if (eVar instanceof androidx.appcompat.view.menu.m) {
                eVar.F().e(false);
            }
            androidx.appcompat.view.menu.j.a aVarO = C1348c.this.o();
            if (aVarO != null) {
                aVarO.c(eVar, z10);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean d(androidx.appcompat.view.menu.e eVar) {
            if (eVar == ((androidx.appcompat.view.menu.a) C1348c.this).f14081v) {
                return false;
            }
            C1348c.this.f14789W = ((androidx.appcompat.view.menu.m) eVar).getItem().getItemId();
            androidx.appcompat.view.menu.j.a aVarO = C1348c.this.o();
            if (aVarO != null) {
                return aVarO.d(eVar);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$g */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    @SuppressLint({"BanParcelableUsage"})
    private static class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f14799q;

        /* JADX INFO: renamed from: androidx.appcompat.widget.c$g$a */
        /* JADX INFO: compiled from: ActionMenuPresenter.java */
        class a implements Parcelable.Creator<g> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        g() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f14799q);
        }

        g(Parcel parcel) {
            this.f14799q = parcel.readInt();
        }
    }

    public C1348c(Context context) {
        super(context, p067e.g.f31383c, p067e.g.f31382b);
        this.f14783Q = new SparseBooleanArray();
        this.f14788V = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View B(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f14077B;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof androidx.appcompat.view.menu.k.a) && ((androidx.appcompat.view.menu.k.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public boolean A() {
        return D() | E();
    }

    public Drawable C() {
        d dVar = this.f14770D;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f14772F) {
            return this.f14771E;
        }
        return null;
    }

    public boolean D() {
        Object obj;
        RunnableC0188c runnableC0188c = this.f14786T;
        if (runnableC0188c != null && (obj = this.f14077B) != null) {
            ((View) obj).removeCallbacks(runnableC0188c);
            this.f14786T = null;
            return true;
        }
        e eVar = this.f14784R;
        if (eVar == null) {
            return false;
        }
        eVar.b();
        return true;
    }

    public boolean E() {
        a aVar = this.f14785S;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean F() {
        return this.f14786T != null || G();
    }

    public boolean G() {
        e eVar = this.f14784R;
        return eVar != null && eVar.d();
    }

    public void H(Configuration configuration) {
        if (!this.f14778L) {
            this.f14777K = androidx.appcompat.view.a.b(this.f14080u).d();
        }
        androidx.appcompat.view.menu.e eVar = this.f14081v;
        if (eVar != null) {
            eVar.N(true);
        }
    }

    public void I(boolean z10) {
        this.f14781O = z10;
    }

    public void J(ActionMenuView actionMenuView) {
        this.f14077B = actionMenuView;
        actionMenuView.b(this.f14081v);
    }

    public void K(Drawable drawable) {
        d dVar = this.f14770D;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f14772F = true;
            this.f14771E = drawable;
        }
    }

    public void L(boolean z10) {
        this.f14773G = z10;
        this.f14774H = true;
    }

    public boolean M() {
        androidx.appcompat.view.menu.e eVar;
        if (!this.f14773G || G() || (eVar = this.f14081v) == null || this.f14077B == null || this.f14786T != null || eVar.B().isEmpty()) {
            return false;
        }
        RunnableC0188c runnableC0188c = new RunnableC0188c(new e(this.f14080u, this.f14081v, this.f14770D, true));
        this.f14786T = runnableC0188c;
        ((View) this.f14077B).post(runnableC0188c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a
    public void b(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.k.a aVar) {
        aVar.e(gVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f14077B);
        if (this.f14787U == null) {
            this.f14787U = new b();
        }
        actionMenuItemView.setPopupCallback(this.f14787U);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void c(androidx.appcompat.view.menu.e eVar, boolean z10) {
        A();
        super.c(eVar, z10);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void d(boolean z10) {
        super.d(z10);
        ((View) this.f14077B).requestLayout();
        androidx.appcompat.view.menu.e eVar = this.f14081v;
        boolean z11 = false;
        if (eVar != null) {
            ArrayList<androidx.appcompat.view.menu.g> arrayListU = eVar.u();
            int size = arrayListU.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC1373b abstractC1373bB = arrayListU.get(i10).b();
                if (abstractC1373bB != null) {
                    abstractC1373bB.i(this);
                }
            }
        }
        androidx.appcompat.view.menu.e eVar2 = this.f14081v;
        ArrayList<androidx.appcompat.view.menu.g> arrayListB = eVar2 != null ? eVar2.B() : null;
        if (this.f14773G && arrayListB != null) {
            int size2 = arrayListB.size();
            if (size2 == 1) {
                z11 = !arrayListB.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.f14770D == null) {
                this.f14770D = new d(this.f14079q);
            }
            ViewGroup viewGroup = (ViewGroup) this.f14770D.getParent();
            if (viewGroup != this.f14077B) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f14770D);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f14077B;
                actionMenuView.addView(this.f14770D, actionMenuView.F());
            }
        } else {
            d dVar = this.f14770D;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f14077B;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f14770D);
                }
            }
        }
        ((ActionMenuView) this.f14077B).setOverflowReserved(this.f14773G);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.c] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.appcompat.view.menu.g] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.j
    public boolean e() {
        ArrayList<androidx.appcompat.view.menu.g> arrayListG;
        int size;
        int i10;
        int iL;
        ?? r10;
        C1348c c1348c = this;
        androidx.appcompat.view.menu.e eVar = c1348c.f14081v;
        View view = null;
        ?? r11 = 0;
        if (eVar != null) {
            arrayListG = eVar.G();
            size = arrayListG.size();
        } else {
            arrayListG = null;
            size = 0;
        }
        int i11 = c1348c.f14777K;
        int i12 = c1348c.f14776J;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c1348c.f14077B;
        boolean z10 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            androidx.appcompat.view.menu.g gVar = arrayListG.get(i15);
            if (gVar.o()) {
                i13++;
            } else if (gVar.n()) {
                i14++;
            } else {
                z10 = true;
            }
            if (c1348c.f14781O && gVar.isActionViewExpanded()) {
                i11 = 0;
            }
        }
        if (c1348c.f14773G && (z10 || i14 + i13 > i11)) {
            i11--;
        }
        int i16 = i11 - i13;
        SparseBooleanArray sparseBooleanArray = c1348c.f14783Q;
        sparseBooleanArray.clear();
        if (c1348c.f14779M) {
            int i17 = c1348c.f14782P;
            iL = i12 / i17;
            i10 = i17 + ((i12 % i17) / iL);
        } else {
            i10 = 0;
            iL = 0;
        }
        int i18 = 0;
        int i19 = 0;
        ?? r12 = c1348c;
        while (i18 < size) {
            androidx.appcompat.view.menu.g gVar2 = arrayListG.get(i18);
            if (gVar2.o()) {
                View viewP = r12.p(gVar2, view, viewGroup);
                if (r12.f14779M) {
                    iL -= ActionMenuView.L(viewP, i10, iL, iMakeMeasureSpec, r11);
                } else {
                    viewP.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewP.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i19 == 0) {
                    i19 = measuredWidth;
                }
                int groupId = gVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                gVar2.u(true);
                r10 = r11;
            } else if (gVar2.n()) {
                int groupId2 = gVar2.getGroupId();
                boolean z11 = sparseBooleanArray.get(groupId2);
                boolean z12 = (i16 > 0 || z11) && i12 > 0 && (!r12.f14779M || iL > 0);
                boolean z13 = z12;
                if (z12) {
                    View viewP2 = r12.p(gVar2, null, viewGroup);
                    if (r12.f14779M) {
                        int iL2 = ActionMenuView.L(viewP2, i10, iL, iMakeMeasureSpec, 0);
                        iL -= iL2;
                        if (iL2 == 0) {
                            z13 = false;
                        }
                    } else {
                        viewP2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z14 = z13;
                    int measuredWidth2 = viewP2.getMeasuredWidth();
                    i12 -= measuredWidth2;
                    if (i19 == 0) {
                        i19 = measuredWidth2;
                    }
                    z12 = z14 & (!r12.f14779M ? i12 + i19 <= 0 : i12 < 0);
                }
                if (z12 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z11) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i20 = 0; i20 < i18; i20++) {
                        androidx.appcompat.view.menu.g gVar3 = arrayListG.get(i20);
                        if (gVar3.getGroupId() == groupId2) {
                            if (gVar3.l()) {
                                i16++;
                            }
                            gVar3.u(false);
                        }
                    }
                }
                if (z12) {
                    i16--;
                }
                gVar2.u(z12);
                r10 = 0;
            } else {
                r10 = r11;
                gVar2.u(r10);
            }
            i18++;
            r11 = r10;
            size = size;
            view = null;
            r12 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void i(Context context, androidx.appcompat.view.menu.e eVar) {
        super.i(context, eVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(context);
        if (!this.f14774H) {
            this.f14773G = aVarB.h();
        }
        if (!this.f14780N) {
            this.f14775I = aVarB.c();
        }
        if (!this.f14778L) {
            this.f14777K = aVarB.d();
        }
        int measuredWidth = this.f14775I;
        if (this.f14773G) {
            if (this.f14770D == null) {
                d dVar = new d(this.f14079q);
                this.f14770D = dVar;
                if (this.f14772F) {
                    dVar.setImageDrawable(this.f14771E);
                    this.f14771E = null;
                    this.f14772F = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f14770D.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f14770D.getMeasuredWidth();
        } else {
            this.f14770D = null;
        }
        this.f14776J = measuredWidth;
        this.f14782P = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.j
    public void j(Parcelable parcelable) {
        int i10;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof g) && (i10 = ((g) parcelable).f14799q) > 0 && (menuItemFindItem = this.f14081v.findItem(i10)) != null) {
            l((androidx.appcompat.view.menu.m) menuItemFindItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public boolean l(androidx.appcompat.view.menu.m mVar) {
        boolean z10 = false;
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.m mVar2 = mVar;
        while (mVar2.j0() != this.f14081v) {
            mVar2 = (androidx.appcompat.view.menu.m) mVar2.j0();
        }
        View viewB = B(mVar2.getItem());
        if (viewB == null) {
            return false;
        }
        this.f14789W = mVar.getItem().getItemId();
        int size = mVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = mVar.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                z10 = true;
                break;
            }
        }
        a aVar = new a(this.f14080u, mVar, viewB);
        this.f14785S = aVar;
        aVar.g(z10);
        this.f14785S.k();
        super.l(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public Parcelable m() {
        g gVar = new g();
        gVar.f14799q = this.f14789W;
        return gVar;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean n(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.f14770D) {
            return false;
        }
        return super.n(viewGroup, i10);
    }

    @Override // androidx.appcompat.view.menu.a
    public View p(androidx.appcompat.view.menu.g gVar, View view, ViewGroup viewGroup) {
        View actionView = gVar.getActionView();
        if (actionView == null || gVar.j()) {
            actionView = super.p(gVar, view, viewGroup);
        }
        actionView.setVisibility(gVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.a
    public androidx.appcompat.view.menu.k q(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.k kVar = this.f14077B;
        androidx.appcompat.view.menu.k kVarQ = super.q(viewGroup);
        if (kVar != kVarQ) {
            ((ActionMenuView) kVarQ).setPresenter(this);
        }
        return kVarQ;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean s(int i10, androidx.appcompat.view.menu.g gVar) {
        return gVar.l();
    }
}
