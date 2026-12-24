package com.google.android.material.button;

import J8.h;
import J8.n;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.C1351f;
import androidx.core.view.C1382f0;
import androidx.core.widget.i;
import com.google.android.material.internal.r;
import com.google.android.material.internal.u;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p243p8.k;
import p243p8.l;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialButton extends C1351f implements Checkable, n {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final int[] f27267K = {R.attr.state_checkable};

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final int[] f27268L = {R.attr.state_checked};

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final int f27269M = k.f42752s;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ColorStateList f27270A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Drawable f27271B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private String f27272C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f27273D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f27274E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f27275F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f27276G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f27277H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f27278I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f27279J;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.google.android.material.button.a f27280w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final LinkedHashSet<a> f27281x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private b f27282y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private PorterDuff.Mode f27283z;

    public interface a {
        void a(MaterialButton materialButton, boolean z10);
    }

    interface b {
        void a(MaterialButton materialButton, boolean z10);
    }

    static class c extends I0.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f27284v;

        class a implements Parcelable.ClassLoaderCreator<c> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public c[] newArray(int i10) {
                return new c[i10];
            }
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        private void b(Parcel parcel) {
            this.f27284v = parcel.readInt() == 1;
        }

        @Override // I0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f27284v ? 1 : 0);
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            b(parcel);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p243p8.b.f42474B);
    }

    private boolean b() {
        int i10 = this.f27279J;
        return i10 == 3 || i10 == 4;
    }

    private boolean c() {
        int i10 = this.f27279J;
        return i10 == 1 || i10 == 2;
    }

    private boolean d() {
        int i10 = this.f27279J;
        return i10 == 16 || i10 == 32;
    }

    private boolean e() {
        return C1382f0.z(this) == 1;
    }

    private boolean f() {
        com.google.android.material.button.a aVar = this.f27280w;
        return (aVar == null || aVar.o()) ? false : true;
    }

    private void g() {
        if (c()) {
            i.i(this, this.f27271B, null, null, null);
        } else if (b()) {
            i.i(this, null, null, this.f27271B, null);
        } else if (d()) {
            i.i(this, null, this.f27271B, null, null);
        }
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < lineCount; i10++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i10));
        }
        return (int) Math.ceil(fMax);
    }

    private void h(boolean z10) {
        Drawable drawable = this.f27271B;
        if (drawable != null) {
            Drawable drawableMutate = androidx.core.graphics.drawable.a.r(drawable).mutate();
            this.f27271B = drawableMutate;
            androidx.core.graphics.drawable.a.o(drawableMutate, this.f27270A);
            PorterDuff.Mode mode = this.f27283z;
            if (mode != null) {
                androidx.core.graphics.drawable.a.p(this.f27271B, mode);
            }
            int intrinsicWidth = this.f27273D;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f27271B.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f27273D;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f27271B.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f27271B;
            int i10 = this.f27274E;
            int i11 = this.f27275F;
            drawable2.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
            this.f27271B.setVisible(true, z10);
        }
        if (z10) {
            g();
            return;
        }
        Drawable[] drawableArrA = i.a(this);
        Drawable drawable3 = drawableArrA[0];
        Drawable drawable4 = drawableArrA[1];
        Drawable drawable5 = drawableArrA[2];
        if ((!c() || drawable3 == this.f27271B) && ((!b() || drawable5 == this.f27271B) && (!d() || drawable4 == this.f27271B))) {
            return;
        }
        g();
    }

    private void i(int i10, int i11) {
        if (this.f27271B == null || getLayout() == null) {
            return;
        }
        if (!c() && !b()) {
            if (d()) {
                this.f27274E = 0;
                if (this.f27279J == 16) {
                    this.f27275F = 0;
                    h(false);
                    return;
                }
                int intrinsicHeight = this.f27273D;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f27271B.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i11 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f27276G) - getPaddingBottom()) / 2);
                if (this.f27275F != iMax) {
                    this.f27275F = iMax;
                    h(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f27275F = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i12 = this.f27279J;
        if (i12 == 1 || i12 == 3 || ((i12 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i12 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f27274E = 0;
            h(false);
            return;
        }
        int intrinsicWidth = this.f27273D;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f27271B.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i10 - getTextLayoutWidth()) - C1382f0.D(this)) - intrinsicWidth) - this.f27276G) - C1382f0.E(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (e() != (this.f27279J == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.f27274E != textLayoutWidth) {
            this.f27274E = textLayoutWidth;
            h(false);
        }
    }

    public boolean a() {
        com.google.android.material.button.a aVar = this.f27280w;
        return aVar != null && aVar.p();
    }

    String getA11yClassName() {
        if (TextUtils.isEmpty(this.f27272C)) {
            return (a() ? CompoundButton.class : Button.class).getName();
        }
        return this.f27272C;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (f()) {
            return this.f27280w.b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f27271B;
    }

    public int getIconGravity() {
        return this.f27279J;
    }

    public int getIconPadding() {
        return this.f27276G;
    }

    public int getIconSize() {
        return this.f27273D;
    }

    public ColorStateList getIconTint() {
        return this.f27270A;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f27283z;
    }

    public int getInsetBottom() {
        return this.f27280w.c();
    }

    public int getInsetTop() {
        return this.f27280w.d();
    }

    public ColorStateList getRippleColor() {
        if (f()) {
            return this.f27280w.h();
        }
        return null;
    }

    public J8.k getShapeAppearanceModel() {
        if (f()) {
            return this.f27280w.i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (f()) {
            return this.f27280w.j();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (f()) {
            return this.f27280w.k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.C1351f
    public ColorStateList getSupportBackgroundTintList() {
        return f() ? this.f27280w.l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.C1351f
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return f() ? this.f27280w.m() : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f27277H;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (f()) {
            h.f(this, this.f27280w.f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f27267K);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f27268L);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.C1351f, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.C1351f, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.C1351f, android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.a());
        setChecked(cVar.f27284v);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f27284v = this.f27277H;
        return cVar;
    }

    @Override // androidx.appcompat.widget.C1351f, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f27280w.q()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f27271B != null) {
            if (this.f27271B.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    void setA11yClassName(String str) {
        this.f27272C = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (f()) {
            this.f27280w.s(i10);
        } else {
            super.setBackgroundColor(i10);
        }
    }

    @Override // androidx.appcompat.widget.C1351f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!f()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.f27280w.t();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.C1351f, android.view.View
    public void setBackgroundResource(int i10) {
        setBackgroundDrawable(i10 != 0 ? p083f.a.b(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z10) {
        if (f()) {
            this.f27280w.u(z10);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (a() && isEnabled() && this.f27277H != z10) {
            this.f27277H = z10;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).m(this, this.f27277H);
            }
            if (this.f27278I) {
                return;
            }
            this.f27278I = true;
            Iterator<a> it = this.f27281x.iterator();
            while (it.hasNext()) {
                it.next().a(this, this.f27277H);
            }
            this.f27278I = false;
        }
    }

    public void setCornerRadius(int i10) {
        if (f()) {
            this.f27280w.v(i10);
        }
    }

    public void setCornerRadiusResource(int i10) {
        if (f()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (f()) {
            this.f27280w.f().Y(f10);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f27271B != drawable) {
            this.f27271B = drawable;
            h(true);
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i10) {
        if (this.f27279J != i10) {
            this.f27279J = i10;
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i10) {
        if (this.f27276G != i10) {
            this.f27276G = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public void setIconResource(int i10) {
        setIcon(i10 != 0 ? p083f.a.b(getContext(), i10) : null);
    }

    public void setIconSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f27273D != i10) {
            this.f27273D = i10;
            h(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f27270A != colorStateList) {
            this.f27270A = colorStateList;
            h(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f27283z != mode) {
            this.f27283z = mode;
            h(false);
        }
    }

    public void setIconTintResource(int i10) {
        setIconTint(p083f.a.a(getContext(), i10));
    }

    public void setInsetBottom(int i10) {
        this.f27280w.w(i10);
    }

    public void setInsetTop(int i10) {
        this.f27280w.x(i10);
    }

    void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    void setOnPressedChangeListenerInternal(b bVar) {
        this.f27282y = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        b bVar = this.f27282y;
        if (bVar != null) {
            bVar.a(this, z10);
        }
        super.setPressed(z10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (f()) {
            this.f27280w.y(colorStateList);
        }
    }

    public void setRippleColorResource(int i10) {
        if (f()) {
            setRippleColor(p083f.a.a(getContext(), i10));
        }
    }

    @Override // J8.n
    public void setShapeAppearanceModel(J8.k kVar) {
        if (!f()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f27280w.z(kVar);
    }

    void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (f()) {
            this.f27280w.A(z10);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (f()) {
            this.f27280w.B(colorStateList);
        }
    }

    public void setStrokeColorResource(int i10) {
        if (f()) {
            setStrokeColor(p083f.a.a(getContext(), i10));
        }
    }

    public void setStrokeWidth(int i10) {
        if (f()) {
            this.f27280w.C(i10);
        }
    }

    public void setStrokeWidthResource(int i10) {
        if (f()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // androidx.appcompat.widget.C1351f
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (f()) {
            this.f27280w.D(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.C1351f
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (f()) {
            this.f27280w.E(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i10) {
        super.setTextAlignment(i10);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z10) {
        this.f27280w.F(z10);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f27277H);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f27269M;
        super(N8.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f27281x = new LinkedHashSet<>();
        this.f27277H = false;
        this.f27278I = false;
        Context context2 = getContext();
        TypedArray typedArrayI = r.i(context2, attributeSet, l.f42907Q2, i10, i11, new int[0]);
        this.f27276G = typedArrayI.getDimensionPixelSize(l.f43028d3, 0);
        this.f27283z = u.i(typedArrayI.getInt(l.f43057g3, -1), PorterDuff.Mode.SRC_IN);
        this.f27270A = G8.c.a(getContext(), typedArrayI, l.f43048f3);
        this.f27271B = G8.c.e(getContext(), typedArrayI, l.f43008b3);
        this.f27279J = typedArrayI.getInteger(l.f43018c3, 1);
        this.f27273D = typedArrayI.getDimensionPixelSize(l.f43038e3, 0);
        com.google.android.material.button.a aVar = new com.google.android.material.button.a(this, J8.k.e(context2, attributeSet, i10, i11).m());
        this.f27280w = aVar;
        aVar.r(typedArrayI);
        typedArrayI.recycle();
        setCompoundDrawablePadding(this.f27276G);
        h(this.f27271B != null);
    }
}
