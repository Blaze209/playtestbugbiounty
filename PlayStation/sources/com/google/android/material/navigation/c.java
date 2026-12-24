package com.google.android.material.navigation;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.k;
import androidx.core.view.C1382f0;
import androidx.transition.C1688a;
import androidx.transition.r;
import androidx.transition.t;
import com.google.android.material.internal.p;
import java.util.HashSet;
import p355x0.v;

/* JADX INFO: compiled from: NavigationBarMenuView.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends ViewGroup implements k {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final int[] f27954b0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final int[] f27955c0 = {-16842910};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f27956A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private ColorStateList f27957B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f27958C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private ColorStateList f27959D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final ColorStateList f27960E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f27961F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f27962G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f27963H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Drawable f27964I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private ColorStateList f27965J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f27966K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final SparseArray<p273r8.a> f27967L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f27968M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f27969N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f27970O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f27971P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f27972Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f27973R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f27974S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private J8.k f27975T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f27976U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private ColorStateList f27977V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private d f27978W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f27979a0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final t f27980q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final View.OnClickListener f27981u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p340w0.d<com.google.android.material.navigation.a> f27982v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final SparseArray<View.OnTouchListener> f27983w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f27984x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.google.android.material.navigation.a[] f27985y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f27986z;

    /* JADX INFO: compiled from: NavigationBarMenuView.java */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g itemData = ((com.google.android.material.navigation.a) view).getItemData();
            if (c.this.f27979a0.P(itemData, c.this.f27978W, 0)) {
                return;
            }
            itemData.setChecked(true);
        }
    }

    public c(Context context) {
        super(context);
        this.f27982v = new p340w0.e(5);
        this.f27983w = new SparseArray<>(5);
        this.f27986z = 0;
        this.f27956A = 0;
        this.f27967L = new SparseArray<>(5);
        this.f27968M = -1;
        this.f27969N = -1;
        this.f27970O = -1;
        this.f27976U = false;
        this.f27960E = e(R.attr.textColorSecondary);
        if (isInEditMode()) {
            this.f27980q = null;
        } else {
            C1688a c1688a = new C1688a();
            this.f27980q = c1688a;
            c1688a.u0(0);
            c1688a.c0(E8.e.f(getContext(), p243p8.b.f42482J, getResources().getInteger(p243p8.g.f42681b)));
            c1688a.e0(E8.e.g(getContext(), p243p8.b.f42490R, p258q8.a.f45175b));
            c1688a.m0(new p());
        }
        this.f27981u = new a();
        C1382f0.w0(this, 1);
    }

    private Drawable f() {
        if (this.f27975T == null || this.f27977V == null) {
            return null;
        }
        J8.g gVar = new J8.g(this.f27975T);
        gVar.Z(this.f27977V);
        return gVar;
    }

    private com.google.android.material.navigation.a getNewItem() {
        com.google.android.material.navigation.a aVarB = this.f27982v.b();
        return aVarB == null ? g(getContext()) : aVarB;
    }

    private boolean l(int i10) {
        return i10 != -1;
    }

    private void m() {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < this.f27979a0.size(); i10++) {
            hashSet.add(Integer.valueOf(this.f27979a0.getItem(i10).getItemId()));
        }
        for (int i11 = 0; i11 < this.f27967L.size(); i11++) {
            int iKeyAt = this.f27967L.keyAt(i11);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.f27967L.delete(iKeyAt);
            }
        }
    }

    private void q(int i10) {
        if (l(i10)) {
            return;
        }
        throw new IllegalArgumentException(i10 + " is not a valid view id");
    }

    private void setBadgeIfNeeded(com.google.android.material.navigation.a aVar) {
        p273r8.a aVar2;
        int id2 = aVar.getId();
        if (l(id2) && (aVar2 = this.f27967L.get(id2)) != null) {
            aVar.setBadge(aVar2);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(androidx.appcompat.view.menu.e eVar) {
        this.f27979a0 = eVar;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void d() {
        removeAllViews();
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                if (aVar != null) {
                    this.f27982v.a(aVar);
                    aVar.h();
                }
            }
        }
        if (this.f27979a0.size() == 0) {
            this.f27986z = 0;
            this.f27956A = 0;
            this.f27985y = null;
            return;
        }
        m();
        this.f27985y = new com.google.android.material.navigation.a[this.f27979a0.size()];
        boolean zK = k(this.f27984x, this.f27979a0.G().size());
        for (int i10 = 0; i10 < this.f27979a0.size(); i10++) {
            this.f27978W.k(true);
            this.f27979a0.getItem(i10).setCheckable(true);
            this.f27978W.k(false);
            com.google.android.material.navigation.a newItem = getNewItem();
            this.f27985y[i10] = newItem;
            newItem.setIconTintList(this.f27957B);
            newItem.setIconSize(this.f27958C);
            newItem.setTextColor(this.f27960E);
            newItem.setTextAppearanceInactive(this.f27961F);
            newItem.setTextAppearanceActive(this.f27962G);
            newItem.setTextAppearanceActiveBoldEnabled(this.f27963H);
            newItem.setTextColor(this.f27959D);
            int i11 = this.f27968M;
            if (i11 != -1) {
                newItem.setItemPaddingTop(i11);
            }
            int i12 = this.f27969N;
            if (i12 != -1) {
                newItem.setItemPaddingBottom(i12);
            }
            int i13 = this.f27970O;
            if (i13 != -1) {
                newItem.setActiveIndicatorLabelPadding(i13);
            }
            newItem.setActiveIndicatorWidth(this.f27972Q);
            newItem.setActiveIndicatorHeight(this.f27973R);
            newItem.setActiveIndicatorMarginHorizontal(this.f27974S);
            newItem.setActiveIndicatorDrawable(f());
            newItem.setActiveIndicatorResizeable(this.f27976U);
            newItem.setActiveIndicatorEnabled(this.f27971P);
            Drawable drawable = this.f27964I;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f27966K);
            }
            newItem.setItemRippleColor(this.f27965J);
            newItem.setShifting(zK);
            newItem.setLabelVisibilityMode(this.f27984x);
            g gVar = (g) this.f27979a0.getItem(i10);
            newItem.e(gVar, 0);
            newItem.setItemPosition(i10);
            int itemId = gVar.getItemId();
            newItem.setOnTouchListener(this.f27983w.get(itemId));
            newItem.setOnClickListener(this.f27981u);
            int i14 = this.f27986z;
            if (i14 != 0 && itemId == i14) {
                this.f27956A = i10;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.f27979a0.size() - 1, this.f27956A);
        this.f27956A = iMin;
        this.f27979a0.getItem(iMin).setChecked(true);
    }

    public ColorStateList e(int i10) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListA = p083f.a.a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(p067e.a.f31272y, typedValue, true)) {
            return null;
        }
        int i11 = typedValue.data;
        int defaultColor = colorStateListA.getDefaultColor();
        int[] iArr = f27955c0;
        return new ColorStateList(new int[][]{iArr, f27954b0, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListA.getColorForState(iArr, defaultColor), i11, defaultColor});
    }

    protected abstract com.google.android.material.navigation.a g(Context context);

    public int getActiveIndicatorLabelPadding() {
        return this.f27970O;
    }

    SparseArray<p273r8.a> getBadgeDrawables() {
        return this.f27967L;
    }

    public ColorStateList getIconTintList() {
        return this.f27957B;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f27977V;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f27971P;
    }

    public int getItemActiveIndicatorHeight() {
        return this.f27973R;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f27974S;
    }

    public J8.k getItemActiveIndicatorShapeAppearance() {
        return this.f27975T;
    }

    public int getItemActiveIndicatorWidth() {
        return this.f27972Q;
    }

    public Drawable getItemBackground() {
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        return (aVarArr == null || aVarArr.length <= 0) ? this.f27964I : aVarArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f27966K;
    }

    public int getItemIconSize() {
        return this.f27958C;
    }

    public int getItemPaddingBottom() {
        return this.f27969N;
    }

    public int getItemPaddingTop() {
        return this.f27968M;
    }

    public ColorStateList getItemRippleColor() {
        return this.f27965J;
    }

    public int getItemTextAppearanceActive() {
        return this.f27962G;
    }

    public int getItemTextAppearanceInactive() {
        return this.f27961F;
    }

    public ColorStateList getItemTextColor() {
        return this.f27959D;
    }

    public int getLabelVisibilityMode() {
        return this.f27984x;
    }

    protected androidx.appcompat.view.menu.e getMenu() {
        return this.f27979a0;
    }

    public int getSelectedItemId() {
        return this.f27986z;
    }

    protected int getSelectedItemPosition() {
        return this.f27956A;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public com.google.android.material.navigation.a h(int i10) {
        q(i10);
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr == null) {
            return null;
        }
        for (com.google.android.material.navigation.a aVar : aVarArr) {
            if (aVar.getId() == i10) {
                return aVar;
            }
        }
        return null;
    }

    public p273r8.a i(int i10) {
        return this.f27967L.get(i10);
    }

    p273r8.a j(int i10) {
        q(i10);
        p273r8.a aVarF = this.f27967L.get(i10);
        if (aVarF == null) {
            aVarF = p273r8.a.f(getContext());
            this.f27967L.put(i10, aVarF);
        }
        com.google.android.material.navigation.a aVarH = h(i10);
        if (aVarH != null) {
            aVarH.setBadge(aVarF);
        }
        return aVarF;
    }

    protected boolean k(int i10, int i11) {
        if (i10 == -1) {
            if (i11 <= 3) {
                return false;
            }
        } else if (i10 != 0) {
            return false;
        }
        return true;
    }

    void n(SparseArray<p273r8.a> sparseArray) {
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            if (this.f27967L.indexOfKey(iKeyAt) < 0) {
                this.f27967L.append(iKeyAt, sparseArray.get(iKeyAt));
            }
        }
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                p273r8.a aVar2 = this.f27967L.get(aVar.getId());
                if (aVar2 != null) {
                    aVar.setBadge(aVar2);
                }
            }
        }
    }

    void o(int i10) {
        int size = this.f27979a0.size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = this.f27979a0.getItem(i11);
            if (i10 == item.getItemId()) {
                this.f27986z = i10;
                this.f27956A = i11;
                item.setChecked(true);
                return;
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        v.R0(accessibilityNodeInfo).m0(v.e.b(1, this.f27979a0.G().size(), false, 1));
    }

    public void p() {
        t tVar;
        androidx.appcompat.view.menu.e eVar = this.f27979a0;
        if (eVar == null || this.f27985y == null) {
            return;
        }
        int size = eVar.size();
        if (size != this.f27985y.length) {
            d();
            return;
        }
        int i10 = this.f27986z;
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = this.f27979a0.getItem(i11);
            if (item.isChecked()) {
                this.f27986z = item.getItemId();
                this.f27956A = i11;
            }
        }
        if (i10 != this.f27986z && (tVar = this.f27980q) != null) {
            r.a(this, tVar);
        }
        boolean zK = k(this.f27984x, this.f27979a0.G().size());
        for (int i12 = 0; i12 < size; i12++) {
            this.f27978W.k(true);
            this.f27985y[i12].setLabelVisibilityMode(this.f27984x);
            this.f27985y[i12].setShifting(zK);
            this.f27985y[i12].e((g) this.f27979a0.getItem(i12), 0);
            this.f27978W.k(false);
        }
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        this.f27970O = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setActiveIndicatorLabelPadding(i10);
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f27957B = colorStateList;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f27977V = colorStateList;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setActiveIndicatorDrawable(f());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f27971P = z10;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setActiveIndicatorEnabled(z10);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i10) {
        this.f27973R = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setActiveIndicatorHeight(i10);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i10) {
        this.f27974S = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setActiveIndicatorMarginHorizontal(i10);
            }
        }
    }

    protected void setItemActiveIndicatorResizeable(boolean z10) {
        this.f27976U = z10;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setActiveIndicatorResizeable(z10);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(J8.k kVar) {
        this.f27975T = kVar;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setActiveIndicatorDrawable(f());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i10) {
        this.f27972Q = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setActiveIndicatorWidth(i10);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f27964I = drawable;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i10) {
        this.f27966K = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setItemBackground(i10);
            }
        }
    }

    public void setItemIconSize(int i10) {
        this.f27958C = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setIconSize(i10);
            }
        }
    }

    public void setItemPaddingBottom(int i10) {
        this.f27969N = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setItemPaddingBottom(i10);
            }
        }
    }

    public void setItemPaddingTop(int i10) {
        this.f27968M = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setItemPaddingTop(i10);
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f27965J = colorStateList;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(int i10) {
        this.f27962G = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setTextAppearanceActive(i10);
                ColorStateList colorStateList = this.f27959D;
                if (colorStateList != null) {
                    aVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.f27963H = z10;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setTextAppearanceActiveBoldEnabled(z10);
            }
        }
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.f27961F = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setTextAppearanceInactive(i10);
                ColorStateList colorStateList = this.f27959D;
                if (colorStateList != null) {
                    aVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f27959D = colorStateList;
        com.google.android.material.navigation.a[] aVarArr = this.f27985y;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i10) {
        this.f27984x = i10;
    }

    public void setPresenter(d dVar) {
        this.f27978W = dVar;
    }
}
