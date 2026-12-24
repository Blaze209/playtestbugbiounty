package com.google.android.material.search;

import J8.g;
import J8.h;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C1382f0;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.s;
import p243p8.b;
import p243p8.d;
import p243p8.e;
import p243p8.k;

/* JADX INFO: loaded from: classes2.dex */
public class SearchBar extends Toolbar {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private static final int f28001C0 = k.f42747n;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private boolean f28002A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private g f28003B0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final TextView f28004q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final boolean f28005r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final boolean f28006s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final Drawable f28007t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final boolean f28008u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final boolean f28009v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private View f28010w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private Integer f28011x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private Drawable f28012y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f28013z0;

    static class a extends I0.a {
        public static final Parcelable.Creator<a> CREATOR = new C0336a();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        String f28015v;

        /* JADX INFO: renamed from: com.google.android.material.search.SearchBar$a$a, reason: collision with other inner class name */
        class C0336a implements Parcelable.ClassLoaderCreator<a> {
            C0336a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a(Parcel parcel) {
            this(parcel, null);
        }

        @Override // I0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f28015v);
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f28015v = parcel.readString();
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    private int U(int i10, int i11) {
        return i10 == 0 ? i11 : i10;
    }

    private void V() {
        View view = this.f28010w0;
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i10 = measuredWidth2 + measuredWidth;
        int measuredHeight = this.f28010w0.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        W(this.f28010w0, measuredWidth2, measuredHeight2, i10, measuredHeight2 + measuredHeight);
    }

    private void W(View view, int i10, int i11, int i12, int i13) {
        if (C1382f0.z(this) == 1) {
            view.layout(getMeasuredWidth() - i12, i11, getMeasuredWidth() - i10, i13);
        } else {
            view.layout(i10, i11, i12, i13);
        }
    }

    private Drawable X(Drawable drawable) {
        int iD;
        if (!this.f28008u0 || drawable == null) {
            return drawable;
        }
        Integer num = this.f28011x0;
        if (num != null) {
            iD = num.intValue();
        } else {
            iD = p393z8.a.d(this, drawable == this.f28007t0 ? b.f42520n : b.f42519m);
        }
        Drawable drawableR = androidx.core.graphics.drawable.a.r(drawable.mutate());
        androidx.core.graphics.drawable.a.n(drawableR, iD);
        return drawableR;
    }

    private void Y(int i10, int i11) {
        View view = this.f28010w0;
        if (view != null) {
            view.measure(i10, i11);
        }
    }

    private void Z() {
        if (this.f28006s0 && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(d.f42544E);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.leftMargin = U(marginLayoutParams.leftMargin, dimensionPixelSize);
            marginLayoutParams.topMargin = U(marginLayoutParams.topMargin, dimensionPixelSize2);
            marginLayoutParams.rightMargin = U(marginLayoutParams.rightMargin, dimensionPixelSize);
            marginLayoutParams.bottomMargin = U(marginLayoutParams.bottomMargin, dimensionPixelSize2);
        }
    }

    private void a0() {
        int width;
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        int right = 0;
        boolean z10 = getLayoutDirection() == 1;
        ImageButton imageButtonD = s.d(this);
        if (imageButtonD == null || !imageButtonD.isClickable()) {
            width = 0;
        } else {
            width = z10 ? getWidth() - imageButtonD.getLeft() : imageButtonD.getRight();
        }
        ActionMenuView actionMenuViewA = s.a(this);
        if (actionMenuViewA != null) {
            right = z10 ? actionMenuViewA.getRight() : getWidth() - actionMenuViewA.getLeft();
        }
        float f10 = -(z10 ? right : width);
        if (!z10) {
            width = right;
        }
        setHandwritingBoundsOffsets(f10, 0.0f, -width, 0.0f);
    }

    private void b0() {
        if (getLayoutParams() instanceof AppBarLayout.e) {
            AppBarLayout.e eVar = (AppBarLayout.e) getLayoutParams();
            if (this.f28002A0) {
                if (eVar.c() == 0) {
                    eVar.g(53);
                }
            } else if (eVar.c() == 53) {
                eVar.g(0);
            }
        }
    }

    private void setNavigationIconDecorative(boolean z10) {
        ImageButton imageButtonD = s.d(this);
        if (imageButtonD == null) {
            return;
        }
        imageButtonD.setClickable(!z10);
        imageButtonD.setFocusable(!z10);
        Drawable background = imageButtonD.getBackground();
        if (background != null) {
            this.f28012y0 = background;
        }
        imageButtonD.setBackgroundDrawable(z10 ? null : this.f28012y0);
        a0();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f28005r0 && this.f28010w0 == null && !(view instanceof ActionMenuView)) {
            this.f28010w0 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i10, layoutParams);
    }

    public View getCenterView() {
        return this.f28010w0;
    }

    float getCompatElevation() {
        g gVar = this.f28003B0;
        return gVar != null ? gVar.u() : C1382f0.u(this);
    }

    public float getCornerSize() {
        return this.f28003B0.H();
    }

    protected int getDefaultMarginVerticalResource() {
        return d.f42545F;
    }

    protected int getDefaultNavigationIconResource() {
        return e.f42617c;
    }

    public CharSequence getHint() {
        return this.f28004q0.getHint();
    }

    int getMenuResId() {
        return this.f28013z0;
    }

    public int getStrokeColor() {
        return this.f28003B0.D().getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.f28003B0.F();
    }

    public CharSequence getText() {
        return this.f28004q0.getText();
    }

    public TextView getTextView() {
        return this.f28004q0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.f(this, this.f28003B0);
        Z();
        b0();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        accessibilityNodeInfo.setHintText(getHint());
        accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        V();
        a0();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        Y(i10, i11);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.a());
        setText(aVar.f28015v);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        CharSequence text = getText();
        aVar.f28015v = text == null ? null : text.toString();
        return aVar;
    }

    public void setCenterView(View view) {
        View view2 = this.f28010w0;
        if (view2 != null) {
            removeView(view2);
            this.f28010w0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z10) {
        this.f28002A0 = z10;
        b0();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        g gVar = this.f28003B0;
        if (gVar != null) {
            gVar.Y(f10);
        }
    }

    public void setHint(CharSequence charSequence) {
        this.f28004q0.setHint(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(X(drawable));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.f28009v0) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z10) {
        throw null;
    }

    public void setStrokeColor(int i10) {
        if (getStrokeColor() != i10) {
            this.f28003B0.f0(ColorStateList.valueOf(i10));
        }
    }

    public void setStrokeWidth(float f10) {
        if (getStrokeWidth() != f10) {
            this.f28003B0.g0(f10);
        }
    }

    public void setText(CharSequence charSequence) {
        this.f28004q0.setText(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void z(int i10) {
        Menu menu = getMenu();
        boolean z10 = menu instanceof androidx.appcompat.view.menu.e;
        if (z10) {
            ((androidx.appcompat.view.menu.e) menu).i0();
        }
        super.z(i10);
        this.f28013z0 = i10;
        if (z10) {
            ((androidx.appcompat.view.menu.e) menu).h0();
        }
    }

    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f28014h;

        public ScrollingViewBehavior() {
            this.f28014h = false;
        }

        private void U(AppBarLayout appBarLayout) {
            appBarLayout.setBackgroundColor(0);
            appBarLayout.setTargetElevation(0.0f);
        }

        @Override // com.google.android.material.appbar.d
        protected boolean P() {
            return true;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            boolean zH = super.h(coordinatorLayout, view, view2);
            if (!this.f28014h && (view2 instanceof AppBarLayout)) {
                this.f28014h = true;
                U((AppBarLayout) view2);
            }
            return zH;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f28014h = false;
        }
    }

    public void setHint(int i10) {
        this.f28004q0.setHint(i10);
    }

    public void setText(int i10) {
        this.f28004q0.setText(i10);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
