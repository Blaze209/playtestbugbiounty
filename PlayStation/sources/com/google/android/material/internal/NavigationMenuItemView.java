package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.T;
import androidx.appcompat.widget.m0;
import androidx.core.view.C1371a;
import androidx.core.view.C1382f0;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationMenuItemView extends h implements androidx.appcompat.view.menu.k.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final int[] f27765c0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f27766O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f27767P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    boolean f27768Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    boolean f27769R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final CheckedTextView f27770S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private FrameLayout f27771T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private androidx.appcompat.view.menu.g f27772U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private ColorStateList f27773V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f27774W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private Drawable f27775a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final C1371a f27776b0;

    class a extends C1371a {
        a() {
        }

        @Override // androidx.core.view.C1371a
        public void g(View view, p355x0.v vVar) {
            super.g(view, vVar);
            vVar.i0(NavigationMenuItemView.this.f27768Q);
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void B() {
        if (D()) {
            this.f27770S.setVisibility(8);
            FrameLayout frameLayout = this.f27771T;
            if (frameLayout != null) {
                T.a aVar = (T.a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) aVar).width = -1;
                this.f27771T.setLayoutParams(aVar);
                return;
            }
            return;
        }
        this.f27770S.setVisibility(0);
        FrameLayout frameLayout2 = this.f27771T;
        if (frameLayout2 != null) {
            T.a aVar2 = (T.a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) aVar2).width = -2;
            this.f27771T.setLayoutParams(aVar2);
        }
    }

    private StateListDrawable C() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(p067e.a.f31270w, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f27765c0, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    private boolean D() {
        return this.f27772U.getTitle() == null && this.f27772U.getIcon() == null && this.f27772U.getActionView() != null;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f27771T == null) {
                this.f27771T = (FrameLayout) ((ViewStub) findViewById(p243p8.f.f42658e)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f27771T.removeAllViews();
            this.f27771T.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void e(androidx.appcompat.view.menu.g gVar, int i10) {
        this.f27772U = gVar;
        if (gVar.getItemId() > 0) {
            setId(gVar.getItemId());
        }
        setVisibility(gVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            C1382f0.r0(this, C());
        }
        setCheckable(gVar.isCheckable());
        setChecked(gVar.isChecked());
        setEnabled(gVar.isEnabled());
        setTitle(gVar.getTitle());
        setIcon(gVar.getIcon());
        setActionView(gVar.getActionView());
        setContentDescription(gVar.getContentDescription());
        m0.a(this, gVar.getTooltipText());
        B();
    }

    @Override // androidx.appcompat.view.menu.k.a
    public androidx.appcompat.view.menu.g getItemData() {
        return this.f27772U;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        androidx.appcompat.view.menu.g gVar = this.f27772U;
        if (gVar != null && gVar.isCheckable() && this.f27772U.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f27765c0);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
        if (this.f27768Q != z10) {
            this.f27768Q = z10;
            this.f27776b0.l(this.f27770S, 2048);
        }
    }

    public void setChecked(boolean z10) {
        refreshDrawableState();
        this.f27770S.setChecked(z10);
        CheckedTextView checkedTextView = this.f27770S;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z10 && this.f27769R) ? 1 : 0);
    }

    public void setHorizontalPadding(int i10) {
        setPadding(i10, getPaddingTop(), i10, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f27774W) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
                androidx.core.graphics.drawable.a.o(drawable, this.f27773V);
            }
            int i10 = this.f27766O;
            drawable.setBounds(0, 0, i10, i10);
        } else if (this.f27767P) {
            if (this.f27775a0 == null) {
                Drawable drawableF = androidx.core.content.res.h.f(getResources(), p243p8.e.f42627m, getContext().getTheme());
                this.f27775a0 = drawableF;
                if (drawableF != null) {
                    int i11 = this.f27766O;
                    drawableF.setBounds(0, 0, i11, i11);
                }
            }
            drawable = this.f27775a0;
        }
        androidx.core.widget.i.i(this.f27770S, drawable, null, null, null);
    }

    public void setIconPadding(int i10) {
        this.f27770S.setCompoundDrawablePadding(i10);
    }

    public void setIconSize(int i10) {
        this.f27766O = i10;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.f27773V = colorStateList;
        this.f27774W = colorStateList != null;
        androidx.appcompat.view.menu.g gVar = this.f27772U;
        if (gVar != null) {
            setIcon(gVar.getIcon());
        }
    }

    public void setMaxLines(int i10) {
        this.f27770S.setMaxLines(i10);
    }

    public void setNeedsEmptyIcon(boolean z10) {
        this.f27767P = z10;
    }

    public void setTextAppearance(int i10) {
        androidx.core.widget.i.o(this.f27770S, i10);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f27770S.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f27770S.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f27769R = true;
        a aVar = new a();
        this.f27776b0 = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(p243p8.h.f42684b, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(p243p8.d.f42588l));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(p243p8.f.f42659f);
        this.f27770S = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        C1382f0.n0(checkedTextView, aVar);
    }
}
