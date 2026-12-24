package com.google.android.material.appbar;

import J8.h;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.C1382f0;
import com.google.android.material.internal.r;
import com.google.android.material.internal.s;
import p243p8.k;
import p243p8.l;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final int f27051v0 = k.f42733C;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final ImageView.ScaleType[] f27052w0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private Integer f27053q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f27054r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f27055s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private ImageView.ScaleType f27056t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private Boolean f27057u0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p243p8.b.f42514h0);
    }

    private Pair<Integer, Integer> U(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i10 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i10 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i10 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair<>(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    private void V(Context context) {
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : com.google.android.material.drawable.d.f(background);
        if (colorStateListValueOf != null) {
            J8.g gVar = new J8.g();
            gVar.Z(colorStateListValueOf);
            gVar.O(context);
            gVar.Y(C1382f0.u(this));
            C1382f0.r0(this, gVar);
        }
    }

    private void W(View view, Pair<Integer, Integer> pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i10 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i11 = measuredWidth2 + i10;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i10, 0), Math.max(i11 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i10 += iMax;
            i11 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i11 - i10, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i10, view.getTop(), i11, view.getBottom());
    }

    private void X() {
        if (this.f27054r0 || this.f27055s0) {
            TextView textViewG = s.g(this);
            TextView textViewE = s.e(this);
            if (textViewG == null && textViewE == null) {
                return;
            }
            Pair<Integer, Integer> pairU = U(textViewG, textViewE);
            if (this.f27054r0 && textViewG != null) {
                W(textViewG, pairU);
            }
            if (!this.f27055s0 || textViewE == null) {
                return;
            }
            W(textViewE, pairU);
        }
    }

    private Drawable Y(Drawable drawable) {
        if (drawable == null || this.f27053q0 == null) {
            return drawable;
        }
        Drawable drawableR = androidx.core.graphics.drawable.a.r(drawable.mutate());
        androidx.core.graphics.drawable.a.n(drawableR, this.f27053q0.intValue());
        return drawableR;
    }

    private void Z() {
        ImageView imageViewC = s.c(this);
        if (imageViewC != null) {
            Boolean bool = this.f27057u0;
            if (bool != null) {
                imageViewC.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f27056t0;
            if (scaleType != null) {
                imageViewC.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f27056t0;
    }

    public Integer getNavigationIconTint() {
        return this.f27053q0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        X();
        Z();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        h.d(this, f10);
    }

    public void setLogoAdjustViewBounds(boolean z10) {
        Boolean bool = this.f27057u0;
        if (bool == null || bool.booleanValue() != z10) {
            this.f27057u0 = Boolean.valueOf(z10);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f27056t0 != scaleType) {
            this.f27056t0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(Y(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.f27053q0 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z10) {
        if (this.f27055s0 != z10) {
            this.f27055s0 = z10;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z10) {
        if (this.f27054r0 != z10) {
            this.f27054r0 = z10;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void z(int i10) {
        Menu menu = getMenu();
        boolean z10 = menu instanceof androidx.appcompat.view.menu.e;
        if (z10) {
            ((androidx.appcompat.view.menu.e) menu).i0();
        }
        super.z(i10);
        if (z10) {
            ((androidx.appcompat.view.menu.e) menu).h0();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f27051v0;
        super(N8.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayI = r.i(context2, attributeSet, l.f43139p4, i10, i11, new int[0]);
        if (typedArrayI.hasValue(l.f43166s4)) {
            setNavigationIconTint(typedArrayI.getColor(l.f43166s4, -1));
        }
        this.f27054r0 = typedArrayI.getBoolean(l.f43184u4, false);
        this.f27055s0 = typedArrayI.getBoolean(l.f43175t4, false);
        int i12 = typedArrayI.getInt(l.f43157r4, -1);
        if (i12 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f27052w0;
            if (i12 < scaleTypeArr.length) {
                this.f27056t0 = scaleTypeArr[i12];
            }
        }
        if (typedArrayI.hasValue(l.f43148q4)) {
            this.f27057u0 = Boolean.valueOf(typedArrayI.getBoolean(l.f43148q4, false));
        }
        typedArrayI.recycle();
        V(context2);
    }
}
