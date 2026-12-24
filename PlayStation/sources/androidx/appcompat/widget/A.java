package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* JADX INFO: compiled from: AppCompatSpinner.java */
/* JADX INFO: loaded from: classes.dex */
public class A extends Spinner {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    @SuppressLint({"ResourceType"})
    private static final int[] f14243B = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final Rect f14244A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C1350e f14245q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Context f14246u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private S f14247v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private SpinnerAdapter f14248w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f14249x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private h f14250y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f14251z;

    /* JADX INFO: compiled from: AppCompatSpinner.java */
    class a extends S {

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        final /* synthetic */ f f14252C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, f fVar) {
            super(view);
            this.f14252C = fVar;
        }

        @Override // androidx.appcompat.widget.S
        public p144j.e b() {
            return this.f14252C;
        }

        @Override // androidx.appcompat.widget.S
        public boolean c() {
            if (A.this.getInternalPopup().a()) {
                return true;
            }
            A.this.b();
            return true;
        }
    }

    /* JADX INFO: compiled from: AppCompatSpinner.java */
    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!A.this.getInternalPopup().a()) {
                A.this.b();
            }
            ViewTreeObserver viewTreeObserver = A.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatSpinner.java */
    private static final class c {
        static void a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (p340w0.b.a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* JADX INFO: compiled from: AppCompatSpinner.java */
    class d implements h, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        androidx.appcompat.app.b f14255q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private ListAdapter f14256u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private CharSequence f14257v;

        d() {
        }

        @Override // androidx.appcompat.widget.A.h
        public boolean a() {
            androidx.appcompat.app.b bVar = this.f14255q;
            if (bVar != null) {
                return bVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.A.h
        public void c(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.A.h
        public int d() {
            return 0;
        }

        @Override // androidx.appcompat.widget.A.h
        public void dismiss() {
            androidx.appcompat.app.b bVar = this.f14255q;
            if (bVar != null) {
                bVar.dismiss();
                this.f14255q = null;
            }
        }

        @Override // androidx.appcompat.widget.A.h
        public void f(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.A.h
        public CharSequence g() {
            return this.f14257v;
        }

        @Override // androidx.appcompat.widget.A.h
        public Drawable i() {
            return null;
        }

        @Override // androidx.appcompat.widget.A.h
        public void j(CharSequence charSequence) {
            this.f14257v = charSequence;
        }

        @Override // androidx.appcompat.widget.A.h
        public void l(int i10) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.A.h
        public void m(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.A.h
        public void n(int i10, int i11) {
            if (this.f14256u == null) {
                return;
            }
            androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(A.this.getPopupContext());
            CharSequence charSequence = this.f14257v;
            if (charSequence != null) {
                aVar.setTitle(charSequence);
            }
            androidx.appcompat.app.b bVarCreate = aVar.j(this.f14256u, A.this.getSelectedItemPosition(), this).create();
            this.f14255q = bVarCreate;
            ListView listViewL = bVarCreate.l();
            listViewL.setTextDirection(i10);
            listViewL.setTextAlignment(i11);
            this.f14255q.show();
        }

        @Override // androidx.appcompat.widget.A.h
        public int o() {
            return 0;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            A.this.setSelection(i10);
            if (A.this.getOnItemClickListener() != null) {
                A.this.performItemClick(null, i10, this.f14256u.getItemId(i10));
            }
            dismiss();
        }

        @Override // androidx.appcompat.widget.A.h
        public void p(ListAdapter listAdapter) {
            this.f14256u = listAdapter;
        }
    }

    /* JADX INFO: compiled from: AppCompatSpinner.java */
    private static class e implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private SpinnerAdapter f14259q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private ListAdapter f14260u;

        public e(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f14259q = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f14260u = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                    c.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
                } else if (spinnerAdapter instanceof d0) {
                    d0 d0Var = (d0) spinnerAdapter;
                    if (d0Var.getDropDownViewTheme() == null) {
                        d0Var.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f14260u;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f14259q;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f14259q;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.f14259q;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.f14259q;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i10);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i10) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            return getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f14259q;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.f14260u;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f14259q;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f14259q;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatSpinner.java */
    class f extends U implements h {

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        private CharSequence f14261b0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        ListAdapter f14262c0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        private final Rect f14263d0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        private int f14264e0;

        /* JADX INFO: compiled from: AppCompatSpinner.java */
        class a implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ A f14266q;

            a(A a10) {
                this.f14266q = a10;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                A.this.setSelection(i10);
                if (A.this.getOnItemClickListener() != null) {
                    f fVar = f.this;
                    A.this.performItemClick(view, i10, fVar.f14262c0.getItemId(i10));
                }
                f.this.dismiss();
            }
        }

        /* JADX INFO: compiled from: AppCompatSpinner.java */
        class b implements ViewTreeObserver.OnGlobalLayoutListener {
            b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                f fVar = f.this;
                if (!fVar.V(A.this)) {
                    f.this.dismiss();
                } else {
                    f.this.T();
                    f.super.b();
                }
            }
        }

        /* JADX INFO: compiled from: AppCompatSpinner.java */
        class c implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f14269q;

            c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f14269q = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = A.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f14269q);
                }
            }
        }

        public f(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f14263d0 = new Rect();
            D(A.this);
            J(true);
            P(0);
            L(new a(A.this));
        }

        void T() {
            int i10;
            Drawable drawableI = i();
            if (drawableI != null) {
                drawableI.getPadding(A.this.f14244A);
                i10 = o0.b(A.this) ? A.this.f14244A.right : -A.this.f14244A.left;
            } else {
                Rect rect = A.this.f14244A;
                rect.right = 0;
                rect.left = 0;
                i10 = 0;
            }
            int paddingLeft = A.this.getPaddingLeft();
            int paddingRight = A.this.getPaddingRight();
            int width = A.this.getWidth();
            A a10 = A.this;
            int i11 = a10.f14251z;
            if (i11 == -2) {
                int iA = a10.a((SpinnerAdapter) this.f14262c0, i());
                int i12 = A.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = A.this.f14244A;
                int i13 = (i12 - rect2.left) - rect2.right;
                if (iA > i13) {
                    iA = i13;
                }
                F(Math.max(iA, (width - paddingLeft) - paddingRight));
            } else if (i11 == -1) {
                F((width - paddingLeft) - paddingRight);
            } else {
                F(i11);
            }
            f(o0.b(A.this) ? i10 + (((width - paddingRight) - z()) - U()) : i10 + paddingLeft + U());
        }

        public int U() {
            return this.f14264e0;
        }

        boolean V(View view) {
            return view.isAttachedToWindow() && view.getGlobalVisibleRect(this.f14263d0);
        }

        @Override // androidx.appcompat.widget.A.h
        public CharSequence g() {
            return this.f14261b0;
        }

        @Override // androidx.appcompat.widget.A.h
        public void j(CharSequence charSequence) {
            this.f14261b0 = charSequence;
        }

        @Override // androidx.appcompat.widget.A.h
        public void m(int i10) {
            this.f14264e0 = i10;
        }

        @Override // androidx.appcompat.widget.A.h
        public void n(int i10, int i11) {
            ViewTreeObserver viewTreeObserver;
            boolean zA = a();
            T();
            I(2);
            super.b();
            ListView listViewK = k();
            listViewK.setChoiceMode(1);
            listViewK.setTextDirection(i10);
            listViewK.setTextAlignment(i11);
            Q(A.this.getSelectedItemPosition());
            if (zA || (viewTreeObserver = A.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            K(new c(bVar));
        }

        @Override // androidx.appcompat.widget.U, androidx.appcompat.widget.A.h
        public void p(ListAdapter listAdapter) {
            super.p(listAdapter);
            this.f14262c0 = listAdapter;
        }
    }

    /* JADX INFO: compiled from: AppCompatSpinner.java */
    static class g extends View.BaseSavedState {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f14271q;

        /* JADX INFO: compiled from: AppCompatSpinner.java */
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

        g(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f14271q ? (byte) 1 : (byte) 0);
        }

        g(Parcel parcel) {
            super(parcel);
            this.f14271q = parcel.readByte() != 0;
        }
    }

    /* JADX INFO: compiled from: AppCompatSpinner.java */
    interface h {
        boolean a();

        void c(Drawable drawable);

        int d();

        void dismiss();

        void f(int i10);

        CharSequence g();

        Drawable i();

        void j(CharSequence charSequence);

        void l(int i10);

        void m(int i10);

        void n(int i10, int i11);

        int o();

        void p(ListAdapter listAdapter);
    }

    public A(Context context) {
        this(context, (AttributeSet) null);
    }

    int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i10 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.f14244A);
        Rect rect = this.f14244A;
        return iMax2 + rect.left + rect.right;
    }

    void b() {
        this.f14250y.n(getTextDirection(), getTextAlignment());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C1350e c1350e = this.f14245q;
        if (c1350e != null) {
            c1350e.b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        h hVar = this.f14250y;
        return hVar != null ? hVar.d() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        h hVar = this.f14250y;
        return hVar != null ? hVar.o() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f14250y != null ? this.f14251z : super.getDropDownWidth();
    }

    final h getInternalPopup() {
        return this.f14250y;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        h hVar = this.f14250y;
        return hVar != null ? hVar.i() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f14246u;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        h hVar = this.f14250y;
        return hVar != null ? hVar.g() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1350e c1350e = this.f14245q;
        if (c1350e != null) {
            return c1350e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1350e c1350e = this.f14245q;
        if (c1350e != null) {
            return c1350e.d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h hVar = this.f14250y;
        if (hVar == null || !hVar.a()) {
            return;
        }
        this.f14250y.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f14250y == null || View.MeasureSpec.getMode(i10) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.getSuperState());
        if (!gVar.f14271q || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        g gVar = new g(super.onSaveInstanceState());
        h hVar = this.f14250y;
        gVar.f14271q = hVar != null && hVar.a();
        return gVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        S s10 = this.f14247v;
        if (s10 == null || !s10.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        h hVar = this.f14250y;
        if (hVar == null) {
            return super.performClick();
        }
        if (hVar.a()) {
            return true;
        }
        b();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1350e c1350e = this.f14245q;
        if (c1350e != null) {
            c1350e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1350e c1350e = this.f14245q;
        if (c1350e != null) {
            c1350e.g(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i10) {
        h hVar = this.f14250y;
        if (hVar == null) {
            super.setDropDownHorizontalOffset(i10);
        } else {
            hVar.m(i10);
            this.f14250y.f(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i10) {
        h hVar = this.f14250y;
        if (hVar != null) {
            hVar.l(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i10) {
        if (this.f14250y != null) {
            this.f14251z = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        h hVar = this.f14250y;
        if (hVar != null) {
            hVar.c(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i10) {
        setPopupBackgroundDrawable(p083f.a.b(getPopupContext(), i10));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        h hVar = this.f14250y;
        if (hVar != null) {
            hVar.j(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1350e c1350e = this.f14245q;
        if (c1350e != null) {
            c1350e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1350e c1350e = this.f14245q;
        if (c1350e != null) {
            c1350e.j(mode);
        }
    }

    public A(Context context, int i10) {
        this(context, null, p067e.a.f31243L, i10);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f14249x) {
            this.f14248w = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f14250y != null) {
            Context context = this.f14246u;
            if (context == null) {
                context = getContext();
            }
            this.f14250y.p(new e(spinnerAdapter, context.getTheme()));
        }
    }

    public A(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p067e.a.f31243L);
    }

    public A(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    public A(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet, i10, i11, null);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
    /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, androidx.appcompat.widget.A] */
    public A(Context context, AttributeSet attributeSet, int i10, int i11, Resources.Theme theme) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] charSequenceArrQ;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i10);
        this.f14244A = new Rect();
        c0.a(this, getContext());
        h0 h0VarV = h0.v(context, attributeSet, p067e.j.f31657x2, i10, 0);
        this.f14245q = new C1350e(this);
        if (theme != null) {
            this.f14246u = new androidx.appcompat.view.d(context, theme);
        } else {
            int iN = h0VarV.n(p067e.j.f31430C2, 0);
            if (iN != 0) {
                this.f14246u = new androidx.appcompat.view.d(context, iN);
            } else {
                this.f14246u = context;
            }
        }
        ?? r11 = -1;
        ?? r10 = 0;
        try {
            if (i11 == -1) {
                try {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f14243B, i10, 0);
                    try {
                        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
                        r11 = typedArrayObtainStyledAttributes;
                        if (zHasValue) {
                            i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
                            r11 = typedArrayObtainStyledAttributes;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                        r11 = typedArrayObtainStyledAttributes;
                        if (typedArrayObtainStyledAttributes != null) {
                        }
                        if (i11 != 0) {
                            d dVar = new d();
                            this.f14250y = dVar;
                            dVar.j(h0VarV.o(p067e.j.f31420A2));
                        } else if (i11 == 1) {
                            f fVar = new f(this.f14246u, attributeSet, i10);
                            h0 h0VarV2 = h0.v(this.f14246u, attributeSet, p067e.j.f31657x2, i10, 0);
                            this.f14251z = h0VarV2.m(p067e.j.f31425B2, -2);
                            fVar.c(h0VarV2.g(p067e.j.f31667z2));
                            fVar.j(h0VarV.o(p067e.j.f31420A2));
                            h0VarV2.x();
                            this.f14250y = fVar;
                            this.f14247v = new a(this, fVar);
                        }
                        charSequenceArrQ = h0VarV.q(p067e.j.f31662y2);
                        if (charSequenceArrQ != null) {
                            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrQ);
                            arrayAdapter.setDropDownViewResource(p067e.g.f31399s);
                            setAdapter(arrayAdapter);
                        }
                        h0VarV.x();
                        this.f14249x = true;
                        spinnerAdapter = this.f14248w;
                        if (spinnerAdapter != null) {
                            setAdapter(spinnerAdapter);
                            this.f14248w = null;
                        }
                        this.f14245q.e(attributeSet, i10);
                    }
                } catch (Exception e11) {
                    e = e11;
                    typedArrayObtainStyledAttributes = null;
                } catch (Throwable th) {
                    th = th;
                    if (r10 != 0) {
                        r10.recycle();
                    }
                    throw th;
                }
                r11.recycle();
            }
            if (i11 != 0) {
                d dVar2 = new d();
                this.f14250y = dVar2;
                dVar2.j(h0VarV.o(p067e.j.f31420A2));
            } else if (i11 == 1) {
                f fVar2 = new f(this.f14246u, attributeSet, i10);
                h0 h0VarV3 = h0.v(this.f14246u, attributeSet, p067e.j.f31657x2, i10, 0);
                this.f14251z = h0VarV3.m(p067e.j.f31425B2, -2);
                fVar2.c(h0VarV3.g(p067e.j.f31667z2));
                fVar2.j(h0VarV.o(p067e.j.f31420A2));
                h0VarV3.x();
                this.f14250y = fVar2;
                this.f14247v = new a(this, fVar2);
            }
            charSequenceArrQ = h0VarV.q(p067e.j.f31662y2);
            if (charSequenceArrQ != null) {
                ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrQ);
                arrayAdapter2.setDropDownViewResource(p067e.g.f31399s);
                setAdapter(arrayAdapter2);
            }
            h0VarV.x();
            this.f14249x = true;
            spinnerAdapter = this.f14248w;
            if (spinnerAdapter != null) {
                setAdapter(spinnerAdapter);
                this.f14248w = null;
            }
            this.f14245q.e(attributeSet, i10);
        } catch (Throwable th2) {
            th = th2;
            r10 = r11;
        }
    }
}
