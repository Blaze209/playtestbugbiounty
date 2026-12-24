package com.google.android.material.search;

import J8.h;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C1382f0;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.e;
import com.google.android.material.internal.s;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p243p8.d;
import p243p8.k;

/* JADX INFO: loaded from: classes2.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final int f28016P = k.f42748o;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final TouchObserverFrameLayout f28017A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final boolean f28018B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final boolean f28019C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final B8.a f28020D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Set<b> f28021E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private SearchBar f28022F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f28023G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f28024H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f28025I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f28026J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final int f28027K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f28028L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f28029M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private c f28030N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private Map<View, Integer> f28031O;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final ClippableRoundedCornerLayout f28032q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final View f28033u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final View f28034v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final FrameLayout f28035w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final MaterialToolbar f28036x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final TextView f28037y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final EditText f28038z;

    public static class Behavior extends CoordinatorLayout.c<SearchView> {
        public Behavior() {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public boolean h(CoordinatorLayout coordinatorLayout, SearchView searchView, View view) {
            if (searchView.b() || !(view instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view);
            return false;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    static class a extends I0.a {
        public static final Parcelable.Creator<a> CREATOR = new C0337a();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        String f28039v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f28040w;

        /* JADX INFO: renamed from: com.google.android.material.search.SearchView$a$a, reason: collision with other inner class name */
        class C0337a implements Parcelable.ClassLoaderCreator<a> {
            C0337a() {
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
            parcel.writeString(this.f28039v);
            parcel.writeInt(this.f28040w);
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f28039v = parcel.readString();
            this.f28040w = parcel.readInt();
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public interface b {
        void a(SearchView searchView, c cVar, c cVar2);
    }

    public enum c {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    private void c(c cVar, boolean z10) {
        if (this.f28030N.equals(cVar)) {
            return;
        }
        if (z10) {
            if (cVar == c.SHOWN) {
                setModalForAccessibility(true);
            } else if (cVar == c.HIDDEN) {
                setModalForAccessibility(false);
            }
        }
        c cVar2 = this.f28030N;
        this.f28030N = cVar;
        Iterator it = new LinkedHashSet(this.f28021E).iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(this, cVar2, cVar);
        }
        e(cVar);
    }

    @SuppressLint({"InlinedApi"})
    private void d(ViewGroup viewGroup, boolean z10) {
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != this) {
                if (childAt.findViewById(this.f28032q.getId()) != null) {
                    d((ViewGroup) childAt, z10);
                } else if (z10) {
                    this.f28031O.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    C1382f0.w0(childAt, 4);
                } else {
                    Map<View, Integer> map = this.f28031O;
                    if (map != null && map.containsKey(childAt)) {
                        C1382f0.w0(childAt, this.f28031O.get(childAt).intValue());
                    }
                }
            }
        }
    }

    private void e(c cVar) {
        if (this.f28022F == null || !this.f28019C) {
            return;
        }
        if (cVar.equals(c.SHOWN) || cVar.equals(c.HIDDEN)) {
            throw null;
        }
    }

    private void f() {
        ImageButton imageButtonD = s.d(this.f28036x);
        if (imageButtonD == null) {
            return;
        }
        int i10 = this.f28032q.getVisibility() == 0 ? 1 : 0;
        Drawable drawableQ = androidx.core.graphics.drawable.a.q(imageButtonD.getDrawable());
        if (drawableQ instanceof p099g.b) {
            ((p099g.b) drawableQ).b(i10);
        }
        if (drawableQ instanceof e) {
            ((e) drawableQ).a(i10);
        }
    }

    private Window getActivityWindow() {
        Activity activityA = com.google.android.material.internal.b.a(getContext());
        if (activityA == null) {
            return null;
        }
        return activityA.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.f28022F;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(d.f42546G);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z10) {
        this.f28034v.setVisibility(z10 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f10) {
        B8.a aVar = this.f28020D;
        if (aVar == null || this.f28033u == null) {
            return;
        }
        this.f28033u.setBackgroundColor(aVar.c(this.f28027K, f10));
    }

    private void setUpHeaderLayout(int i10) {
        if (i10 != -1) {
            a(LayoutInflater.from(getContext()).inflate(i10, (ViewGroup) this.f28035w, false));
        }
    }

    private void setUpStatusBarSpacer(int i10) {
        if (this.f28034v.getLayoutParams().height != i10) {
            this.f28034v.getLayoutParams().height = i10;
            this.f28034v.requestLayout();
        }
    }

    public void a(View view) {
        this.f28035w.addView(view);
        this.f28035w.setVisibility(0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f28018B) {
            this.f28017A.addView(view, i10, layoutParams);
        } else {
            super.addView(view, i10, layoutParams);
        }
    }

    public boolean b() {
        return this.f28022F != null;
    }

    public void g() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.f28023G = activityWindow.getAttributes().softInputMode;
        }
    }

    E8.c getBackHelper() {
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<SearchView> getBehavior() {
        return new Behavior();
    }

    public c getCurrentTransitionState() {
        return this.f28030N;
    }

    protected int getDefaultNavigationIconResource() {
        return p243p8.e.f42616b;
    }

    public EditText getEditText() {
        return this.f28038z;
    }

    public CharSequence getHint() {
        return this.f28038z.getHint();
    }

    public TextView getSearchPrefix() {
        return this.f28037y;
    }

    public CharSequence getSearchPrefixText() {
        return this.f28037y.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.f28023G;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.f28038z.getText();
    }

    public Toolbar getToolbar() {
        return this.f28036x;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.e(this);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        g();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.a());
        setText(aVar.f28039v);
        setVisible(aVar.f28040w == 0);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        Editable text = getText();
        aVar.f28039v = text == null ? null : text.toString();
        aVar.f28040w = this.f28032q.getVisibility();
        return aVar;
    }

    public void setAnimatedNavigationIcon(boolean z10) {
        this.f28024H = z10;
    }

    public void setAutoShowKeyboard(boolean z10) {
        this.f28026J = z10;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        setUpBackgroundViewElevationOverlay(f10);
    }

    public void setHint(CharSequence charSequence) {
        this.f28038z.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z10) {
        this.f28025I = z10;
    }

    public void setModalForAccessibility(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z10) {
            this.f28031O = new HashMap(viewGroup.getChildCount());
        }
        d(viewGroup, z10);
        if (z10) {
            return;
        }
        this.f28031O = null;
    }

    public void setOnMenuItemClickListener(Toolbar.h hVar) {
        this.f28036x.setOnMenuItemClickListener(hVar);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        this.f28037y.setText(charSequence);
        this.f28037y.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z10) {
        this.f28029M = true;
        setStatusBarSpacerEnabledInternal(z10);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(CharSequence charSequence) {
        this.f28038z.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z10) {
        this.f28036x.setTouchscreenBlocksFocus(z10);
    }

    void setTransitionState(c cVar) {
        c(cVar, true);
    }

    public void setUseWindowInsetsController(boolean z10) {
        this.f28028L = z10;
    }

    public void setVisible(boolean z10) {
        boolean z11 = this.f28032q.getVisibility() == 0;
        this.f28032q.setVisibility(z10 ? 0 : 8);
        f();
        c(z10 ? c.SHOWN : c.HIDDEN, z11 != z10);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.f28022F = searchBar;
        throw null;
    }

    public void setHint(int i10) {
        this.f28038z.setHint(i10);
    }

    public void setText(int i10) {
        this.f28038z.setText(i10);
    }
}
