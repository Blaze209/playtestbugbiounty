package com.google.android.material.navigation;

import J8.g;
import J8.h;
import J8.k;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import androidx.appcompat.widget.h0;
import androidx.core.view.C1382f0;
import com.google.android.material.internal.r;
import p243p8.l;

/* JADX INFO: compiled from: NavigationBarView.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends FrameLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.material.navigation.b f27994q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.material.navigation.c f27995u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.material.navigation.d f27996v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private MenuInflater f27997w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private c f27998x;

    /* JADX INFO: compiled from: NavigationBarView.java */
    public interface b {
    }

    /* JADX INFO: compiled from: NavigationBarView.java */
    public interface c {
        boolean a(MenuItem menuItem);
    }

    /* JADX INFO: compiled from: NavigationBarView.java */
    static class d extends I0.a {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Bundle f28000v;

        /* JADX INFO: compiled from: NavigationBarView.java */
        class a implements Parcelable.ClassLoaderCreator<d> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new d(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d(Parcelable parcelable) {
            super(parcelable);
        }

        private void b(Parcel parcel, ClassLoader classLoader) {
            this.f28000v = parcel.readBundle(classLoader);
        }

        @Override // I0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.f28000v);
        }

        public d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            b(parcel, classLoader == null ? getClass().getClassLoader() : classLoader);
        }
    }

    public e(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(N8.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        com.google.android.material.navigation.d dVar = new com.google.android.material.navigation.d();
        this.f27996v = dVar;
        Context context2 = getContext();
        h0 h0VarJ = r.j(context2, attributeSet, l.f42855K4, i10, i11, l.f42972X4, l.f42954V4);
        com.google.android.material.navigation.b bVar = new com.google.android.material.navigation.b(context2, getClass(), getMaxItemCount());
        this.f27994q = bVar;
        com.google.android.material.navigation.c cVarC = c(context2);
        this.f27995u = cVarC;
        dVar.b(cVarC);
        dVar.a(1);
        cVarC.setPresenter(dVar);
        bVar.b(dVar);
        dVar.i(getContext(), bVar);
        if (h0VarJ.s(l.f42918R4)) {
            cVarC.setIconTintList(h0VarJ.c(l.f42918R4));
        } else {
            cVarC.setIconTintList(cVarC.e(R.attr.textColorSecondary));
        }
        setItemIconSize(h0VarJ.f(l.f42909Q4, getResources().getDimensionPixelSize(p243p8.d.f42597p0)));
        if (h0VarJ.s(l.f42972X4)) {
            setItemTextAppearanceInactive(h0VarJ.n(l.f42972X4, 0));
        }
        if (h0VarJ.s(l.f42954V4)) {
            setItemTextAppearanceActive(h0VarJ.n(l.f42954V4, 0));
        }
        setItemTextAppearanceActiveBoldEnabled(h0VarJ.a(l.f42963W4, true));
        if (h0VarJ.s(l.f42981Y4)) {
            setItemTextColor(h0VarJ.c(l.f42981Y4));
        }
        Drawable background = getBackground();
        ColorStateList colorStateListF = com.google.android.material.drawable.d.f(background);
        if (background == null || colorStateListF != null) {
            g gVar = new g(k.e(context2, attributeSet, i10, i11).m());
            if (colorStateListF != null) {
                gVar.Z(colorStateListF);
            }
            gVar.O(context2);
            C1382f0.r0(this, gVar);
        }
        if (h0VarJ.s(l.f42936T4)) {
            setItemPaddingTop(h0VarJ.f(l.f42936T4, 0));
        }
        if (h0VarJ.s(l.f42927S4)) {
            setItemPaddingBottom(h0VarJ.f(l.f42927S4, 0));
        }
        if (h0VarJ.s(l.f42864L4)) {
            setActiveIndicatorLabelPadding(h0VarJ.f(l.f42864L4, 0));
        }
        if (h0VarJ.s(l.f42882N4)) {
            setElevation(h0VarJ.f(l.f42882N4, 0));
        }
        androidx.core.graphics.drawable.a.o(getBackground().mutate(), G8.c.b(context2, h0VarJ, l.f42873M4));
        setLabelVisibilityMode(h0VarJ.l(l.f42990Z4, -1));
        int iN = h0VarJ.n(l.f42900P4, 0);
        if (iN != 0) {
            cVarC.setItemBackgroundRes(iN);
        } else {
            setItemRippleColor(G8.c.b(context2, h0VarJ, l.f42945U4));
        }
        int iN2 = h0VarJ.n(l.f42891O4, 0);
        if (iN2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iN2, l.f42801E4);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(l.f42819G4, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(l.f42810F4, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(l.f42837I4, 0));
            setItemActiveIndicatorColor(G8.c.a(context2, typedArrayObtainStyledAttributes, l.f42828H4));
            setItemActiveIndicatorShapeAppearance(k.b(context2, typedArrayObtainStyledAttributes.getResourceId(l.f42846J4, 0), 0).m());
            typedArrayObtainStyledAttributes.recycle();
        }
        if (h0VarJ.s(l.f43000a5)) {
            f(h0VarJ.n(l.f43000a5, 0));
        }
        h0VarJ.x();
        addView(cVarC);
        bVar.W(new a());
    }

    static /* synthetic */ b a(e eVar) {
        eVar.getClass();
        return null;
    }

    private MenuInflater getMenuInflater() {
        if (this.f27997w == null) {
            this.f27997w = new androidx.appcompat.view.g(getContext());
        }
        return this.f27997w;
    }

    protected abstract com.google.android.material.navigation.c c(Context context);

    public p273r8.a d(int i10) {
        return this.f27995u.i(i10);
    }

    public p273r8.a e(int i10) {
        return this.f27995u.j(i10);
    }

    public void f(int i10) {
        this.f27996v.k(true);
        getMenuInflater().inflate(i10, this.f27994q);
        this.f27996v.k(false);
        this.f27996v.d(true);
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f27995u.getActiveIndicatorLabelPadding();
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f27995u.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.f27995u.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f27995u.getItemActiveIndicatorMarginHorizontal();
    }

    public k getItemActiveIndicatorShapeAppearance() {
        return this.f27995u.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.f27995u.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.f27995u.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f27995u.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f27995u.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f27995u.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.f27995u.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.f27995u.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.f27995u.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.f27995u.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f27995u.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f27995u.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f27995u.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f27994q;
    }

    public androidx.appcompat.view.menu.k getMenuView() {
        return this.f27995u;
    }

    public com.google.android.material.navigation.d getPresenter() {
        return this.f27996v;
    }

    public int getSelectedItemId() {
        return this.f27995u.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.e(this);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.a());
        this.f27994q.T(dVar.f28000v);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        dVar.f28000v = bundle;
        this.f27994q.V(bundle);
        return dVar;
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        this.f27995u.setActiveIndicatorLabelPadding(i10);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        h.d(this, f10);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f27995u.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f27995u.setItemActiveIndicatorEnabled(z10);
    }

    public void setItemActiveIndicatorHeight(int i10) {
        this.f27995u.setItemActiveIndicatorHeight(i10);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i10) {
        this.f27995u.setItemActiveIndicatorMarginHorizontal(i10);
    }

    public void setItemActiveIndicatorShapeAppearance(k kVar) {
        this.f27995u.setItemActiveIndicatorShapeAppearance(kVar);
    }

    public void setItemActiveIndicatorWidth(int i10) {
        this.f27995u.setItemActiveIndicatorWidth(i10);
    }

    public void setItemBackground(Drawable drawable) {
        this.f27995u.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i10) {
        this.f27995u.setItemBackgroundRes(i10);
    }

    public void setItemIconSize(int i10) {
        this.f27995u.setItemIconSize(i10);
    }

    public void setItemIconSizeRes(int i10) {
        setItemIconSize(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f27995u.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i10) {
        this.f27995u.setItemPaddingBottom(i10);
    }

    public void setItemPaddingTop(int i10) {
        this.f27995u.setItemPaddingTop(i10);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f27995u.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i10) {
        this.f27995u.setItemTextAppearanceActive(i10);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.f27995u.setItemTextAppearanceActiveBoldEnabled(z10);
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.f27995u.setItemTextAppearanceInactive(i10);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f27995u.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.f27995u.getLabelVisibilityMode() != i10) {
            this.f27995u.setLabelVisibilityMode(i10);
            this.f27996v.d(false);
        }
    }

    public void setOnItemSelectedListener(c cVar) {
        this.f27998x = cVar;
    }

    public void setSelectedItemId(int i10) {
        MenuItem menuItemFindItem = this.f27994q.findItem(i10);
        if (menuItemFindItem == null || this.f27994q.P(menuItemFindItem, this.f27996v, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }

    /* JADX INFO: compiled from: NavigationBarView.java */
    class a implements androidx.appcompat.view.menu.e.a {
        a() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            e.a(e.this);
            return (e.this.f27998x == null || e.this.f27998x.a(menuItem)) ? false : true;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
        }
    }

    public void setOnItemReselectedListener(b bVar) {
    }
}
