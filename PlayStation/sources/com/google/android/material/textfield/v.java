package com.google.android.material.textfield;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.C1349d;
import androidx.appcompat.widget.U;
import androidx.core.view.C1382f0;
import java.util.List;

/* JADX INFO: compiled from: MaterialAutoCompleteTextView.java */
/* JADX INFO: loaded from: classes2.dex */
public class v extends C1349d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final int f28353A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final float f28354B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private ColorStateList f28355C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f28356D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private ColorStateList f28357E;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final U f28358x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final AccessibilityManager f28359y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Rect f28360z;

    /* JADX INFO: compiled from: MaterialAutoCompleteTextView.java */
    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            v vVar = v.this;
            v.this.l(i10 < 0 ? vVar.f28358x.v() : vVar.getAdapter().getItem(i10));
            AdapterView.OnItemClickListener onItemClickListener = v.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i10 < 0) {
                    view = v.this.f28358x.y();
                    i10 = v.this.f28358x.x();
                    j10 = v.this.f28358x.w();
                }
                onItemClickListener.onItemClick(v.this.f28358x.k(), view, i10, j10);
            }
            v.this.f28358x.dismiss();
        }
    }

    /* JADX INFO: compiled from: MaterialAutoCompleteTextView.java */
    private class b<T> extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private ColorStateList f28362q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private ColorStateList f28363u;

        b(Context context, int i10, String[] strArr) {
            super(context, i10, strArr);
            f();
        }

        private ColorStateList a() {
            if (!c() || !d()) {
                return null;
            }
            int[] iArr = {R.attr.state_hovered, -16842919};
            int[] iArr2 = {R.attr.state_selected, -16842919};
            int colorForState = v.this.f28357E.getColorForState(iArr2, 0);
            int colorForState2 = v.this.f28357E.getColorForState(iArr, 0);
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{p393z8.a.i(v.this.f28356D, colorForState), p393z8.a.i(v.this.f28356D, colorForState2), v.this.f28356D});
        }

        private Drawable b() {
            if (!c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(v.this.f28356D);
            if (this.f28363u == null) {
                return colorDrawable;
            }
            androidx.core.graphics.drawable.a.o(colorDrawable, this.f28362q);
            return new RippleDrawable(this.f28363u, colorDrawable, null);
        }

        private boolean c() {
            return v.this.f28356D != 0;
        }

        private boolean d() {
            return v.this.f28357E != null;
        }

        private ColorStateList e() {
            if (!d()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{v.this.f28357E.getColorForState(iArr, 0), 0});
        }

        void f() {
            this.f28363u = e();
            this.f28362q = a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                C1382f0.r0(textView, v.this.getText().toString().contentEquals(textView.getText()) ? b() : null);
            }
            return view2;
        }
    }

    public v(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p243p8.b.f42501b);
    }

    private TextInputLayout f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    private boolean g() {
        return i() || h();
    }

    private boolean h() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f28359y;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = this.f28359y.getEnabledAccessibilityServiceList(16)) != null) {
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean i() {
        AccessibilityManager accessibilityManager = this.f28359y;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    private int j() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutF = f();
        int i10 = 0;
        if (adapter == null || textInputLayoutF == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.f28358x.x()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutF);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableI = this.f28358x.i();
        if (drawableI != null) {
            drawableI.getPadding(this.f28360z);
            Rect rect = this.f28360z;
            iMax += rect.left + rect.right;
        }
        return iMax + textInputLayoutF.getEndIconView().getMeasuredWidth();
    }

    private void k() {
        TextInputLayout textInputLayoutF = f();
        if (textInputLayoutF != null) {
            textInputLayoutF.r0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T extends ListAdapter & Filterable> void l(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (g()) {
            this.f28358x.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f28355C;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutF = f();
        return (textInputLayoutF == null || !textInputLayoutF.R()) ? super.getHint() : textInputLayoutF.getHint();
    }

    public float getPopupElevation() {
        return this.f28354B;
    }

    public int getSimpleItemSelectedColor() {
        return this.f28356D;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f28357E;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutF = f();
        if (textInputLayoutF != null && textInputLayoutF.R() && super.getHint() == null && com.google.android.material.internal.i.b()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f28358x.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), j()), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z10) {
        if (g()) {
            return;
        }
        super.onWindowFocusChanged(z10);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t10) {
        super.setAdapter(t10);
        this.f28358x.p(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        U u10 = this.f28358x;
        if (u10 != null) {
            u10.c(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i10) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i10));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f28355C = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof J8.g) {
            ((J8.g) dropDownBackground).Z(this.f28355C);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f28358x.M(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i10) {
        super.setRawInputType(i10);
        k();
    }

    public void setSimpleItemSelectedColor(int i10) {
        this.f28356D = i10;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f28357E = colorStateList;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItems(int i10) {
        setSimpleItems(getResources().getStringArray(i10));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (g()) {
            this.f28358x.b();
        } else {
            super.showDropDown();
        }
    }

    public v(Context context, AttributeSet attributeSet, int i10) {
        super(N8.a.c(context, attributeSet, i10, 0), attributeSet, i10);
        this.f28360z = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayI = com.google.android.material.internal.r.i(context2, attributeSet, p243p8.l.f42835I2, i10, p243p8.k.f42740g, new int[0]);
        if (typedArrayI.hasValue(p243p8.l.f42844J2) && typedArrayI.getInt(p243p8.l.f42844J2, 0) == 0) {
            setKeyListener(null);
        }
        this.f28353A = typedArrayI.getResourceId(p243p8.l.f42871M2, p243p8.h.f42693k);
        this.f28354B = typedArrayI.getDimensionPixelOffset(p243p8.l.f42853K2, p243p8.d.f42591m0);
        if (typedArrayI.hasValue(p243p8.l.f42862L2)) {
            this.f28355C = ColorStateList.valueOf(typedArrayI.getColor(p243p8.l.f42862L2, 0));
        }
        this.f28356D = typedArrayI.getColor(p243p8.l.f42880N2, 0);
        this.f28357E = G8.c.a(context2, typedArrayI, p243p8.l.f42889O2);
        this.f28359y = (AccessibilityManager) context2.getSystemService("accessibility");
        U u10 = new U(context2);
        this.f28358x = u10;
        u10.J(true);
        u10.D(this);
        u10.I(2);
        u10.p(getAdapter());
        u10.L(new a());
        if (typedArrayI.hasValue(p243p8.l.f42898P2)) {
            setSimpleItems(typedArrayI.getResourceId(p243p8.l.f42898P2, 0));
        }
        typedArrayI.recycle();
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new b(getContext(), this.f28353A, strArr));
    }
}
