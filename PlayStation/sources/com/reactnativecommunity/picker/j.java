package com.reactnativecommunity.picker;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.AdapterView;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerModule;

/* JADX INFO: compiled from: ReactPicker.java */
/* JADX INFO: loaded from: classes2.dex */
public class j extends com.reactnativecommunity.picker.a {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f29725C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Integer f29726D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private c f29727E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private b f29728F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Integer f29729G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f29730H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f29731I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f29732J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Runnable f29733K;

    /* JADX INFO: compiled from: ReactPicker.java */
    public interface b {
        void b();

        void c();
    }

    /* JADX INFO: compiled from: ReactPicker.java */
    public interface c {
        void a(int i10);
    }

    public j(Context context) {
        super(context);
        this.f29725C = 0;
        this.f29730H = Integer.MIN_VALUE;
        this.f29731I = false;
        this.f29732J = new a();
        this.f29733K = new Runnable() { // from class: com.reactnativecommunity.picker.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f29724q.g();
            }
        };
        f(context);
        i();
    }

    private void f(Context context) {
        if (com.facebook.react.modules.i18nmanager.a.f().i(context)) {
            setLayoutDirection(1);
            setTextDirection(4);
        } else {
            setLayoutDirection(0);
            setTextDirection(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
        layout(getLeft(), getTop(), getRight(), getBottom());
    }

    private ReactContext getReactContext() {
        Context context = getContext();
        if (!(context instanceof ReactContext) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return (ReactContext) context;
    }

    private void i() {
        setBackgroundResource(e.f29719a);
        setBackgroundColor(0);
    }

    private void setSelectionWithSuppressEvent(int i10) {
        if (i10 != getSelectedItemPosition()) {
            setOnItemSelectedListener(null);
            setSelection(i10, false);
            setOnItemSelectedListener(this.f29732J);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        super.setFocusableInTouchMode(true);
        super.setFocusable(true);
        super.onDetachedFromWindow();
    }

    public int getMode() {
        return this.f29725C;
    }

    public b getOnFocusListener() {
        return this.f29728F;
    }

    public c getOnSelectListener() {
        return this.f29727E;
    }

    public Integer getPrimaryColor() {
        return this.f29726D;
    }

    public void h(View view, int i10, int i11) {
        measureChild(view, i10, i11);
    }

    public void j() {
        Integer num = this.f29729G;
        if (num != null) {
            setSelectionWithSuppressEvent(num.intValue());
            this.f29729G = null;
        }
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (getOnItemSelectedListener() == null) {
            setOnItemSelectedListener(this.f29732J);
        }
    }

    @Override // androidx.appcompat.widget.A, android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i10, int i11) {
        int iApplyDimension;
        super.onMeasure(i10, i11);
        int selectedItemPosition = getSelectedItemPosition();
        if (selectedItemPosition < 0 || getAdapter() == null || selectedItemPosition >= getAdapter().getCount()) {
            iApplyDimension = (int) TypedValue.applyDimension(1, 50.0f, Resources.getSystem().getDisplayMetrics());
        } else {
            View view = getAdapter().getView(selectedItemPosition, null, this);
            measureChild(view, View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            iApplyDimension = view.getMeasuredHeight();
        }
        if (iApplyDimension != this.f29730H) {
            UIManagerModule uIManagerModule = (UIManagerModule) getReactContext().getNativeModule(UIManagerModule.class);
            if (uIManagerModule != null) {
                uIManagerModule.setViewLocalData(getId(), new k(iApplyDimension));
            }
            this.f29730H = iApplyDimension;
            setMeasuredHeight(iApplyDimension);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        if (this.f29731I && z10) {
            this.f29731I = false;
            b bVar = this.f29728F;
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    @Override // androidx.appcompat.widget.A, android.widget.Spinner, android.view.View
    public boolean performClick() {
        this.f29731I = true;
        b bVar = this.f29728F;
        if (bVar != null) {
            bVar.c();
        }
        return super.performClick();
    }

    @Override // android.widget.AbsSpinner, android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        post(this.f29733K);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        ((GradientDrawable) ((LayerDrawable) getBackground()).findDrawableByLayerId(f.f29720a)).setColor(i10);
    }

    public void setDropdownIconColor(int i10) {
        ((RippleDrawable) ((LayerDrawable) getBackground()).findDrawableByLayerId(f.f29721b)).setColorFilter(i10, PorterDuff.Mode.SRC_ATOP);
    }

    public void setDropdownIconRippleColor(int i10) {
        ((RippleDrawable) ((LayerDrawable) getBackground()).findDrawableByLayerId(f.f29721b)).setColor(ColorStateList.valueOf(i10));
    }

    public void setOnFocusListener(b bVar) {
        this.f29728F = bVar;
    }

    public void setOnSelectListener(c cVar) {
        this.f29727E = cVar;
    }

    public void setPrimaryColor(Integer num) {
        this.f29726D = num;
    }

    @Override // android.widget.AbsSpinner
    public void setSelection(int i10, boolean z10) {
        super.setSelection(i10, z10);
    }

    public void setStagedSelection(int i10) {
        this.f29729G = Integer.valueOf(i10);
    }

    @Override // android.widget.AbsSpinner, android.widget.AdapterView
    public void setSelection(int i10) {
        c cVar;
        super.setSelection(i10);
        if (!this.f29731I || (cVar = this.f29727E) == null) {
            return;
        }
        cVar.a(i10);
    }

    public j(Context context, int i10) {
        super(context, i10);
        this.f29725C = 0;
        this.f29730H = Integer.MIN_VALUE;
        this.f29731I = false;
        this.f29732J = new a();
        this.f29733K = new Runnable() { // from class: com.reactnativecommunity.picker.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f29724q.g();
            }
        };
        this.f29725C = i10;
        f(context);
        i();
    }

    /* JADX INFO: compiled from: ReactPicker.java */
    class a implements AdapterView.OnItemSelectedListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
            if (j.this.f29727E == null || !j.this.f29731I) {
                return;
            }
            j.this.f29727E.a(-1);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        }
    }
}
