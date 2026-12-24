package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;

/* JADX INFO: compiled from: ScrollingTabContainerView.java */
/* JADX INFO: loaded from: classes.dex */
public class a0 extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final Interpolator f14730C = new DecelerateInterpolator();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f14731A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f14732B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Runnable f14733q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private c f14734u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    T f14735v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Spinner f14736w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f14737x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f14738y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f14739z;

    /* JADX INFO: compiled from: ScrollingTabContainerView.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f14740q;

        a(View view) {
            this.f14740q = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.smoothScrollTo(this.f14740q.getLeft() - ((a0.this.getWidth() - this.f14740q.getWidth()) / 2), 0);
            a0.this.f14733q = null;
        }
    }

    /* JADX INFO: compiled from: ScrollingTabContainerView.java */
    private class b extends BaseAdapter {
        b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return a0.this.f14735v.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return ((d) a0.this.f14735v.getChildAt(i10)).b();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                return a0.this.c((androidx.appcompat.app.a.c) getItem(i10), true);
            }
            ((d) view).a((androidx.appcompat.app.a.c) getItem(i10));
            return view;
        }
    }

    /* JADX INFO: compiled from: ScrollingTabContainerView.java */
    private class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((d) view).b().e();
            int childCount = a0.this.f14735v.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = a0.this.f14735v.getChildAt(i10);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* JADX INFO: compiled from: ScrollingTabContainerView.java */
    private class d extends LinearLayout {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int[] f14744q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private androidx.appcompat.app.a.c f14745u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private TextView f14746v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private ImageView f14747w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private View f14748x;

        public d(Context context, androidx.appcompat.app.a.c cVar, boolean z10) {
            super(context, null, p067e.a.f31251d);
            int[] iArr = {R.attr.background};
            this.f14744q = iArr;
            this.f14745u = cVar;
            h0 h0VarV = h0.v(context, null, iArr, p067e.a.f31251d, 0);
            if (h0VarV.s(0)) {
                setBackgroundDrawable(h0VarV.g(0));
            }
            h0VarV.x();
            if (z10) {
                setGravity(8388627);
            }
            c();
        }

        public void a(androidx.appcompat.app.a.c cVar) {
            this.f14745u = cVar;
            c();
        }

        public androidx.appcompat.app.a.c b() {
            return this.f14745u;
        }

        public void c() {
            androidx.appcompat.app.a.c cVar = this.f14745u;
            View viewB = cVar.b();
            if (viewB != null) {
                ViewParent parent = viewB.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewB);
                    }
                    addView(viewB);
                }
                this.f14748x = viewB;
                TextView textView = this.f14746v;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f14747w;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f14747w.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f14748x;
            if (view != null) {
                removeView(view);
                this.f14748x = null;
            }
            Drawable drawableC = cVar.c();
            CharSequence charSequenceD = cVar.d();
            if (drawableC != null) {
                if (this.f14747w == null) {
                    r rVar = new r(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    rVar.setLayoutParams(layoutParams);
                    addView(rVar, 0);
                    this.f14747w = rVar;
                }
                this.f14747w.setImageDrawable(drawableC);
                this.f14747w.setVisibility(0);
            } else {
                ImageView imageView2 = this.f14747w;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f14747w.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceD);
            if (zIsEmpty) {
                TextView textView2 = this.f14746v;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f14746v.setText((CharSequence) null);
                }
            } else {
                if (this.f14746v == null) {
                    D d10 = new D(getContext(), null, p067e.a.f31252e);
                    d10.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    d10.setLayoutParams(layoutParams2);
                    addView(d10);
                    this.f14746v = d10;
                }
                this.f14746v.setText(charSequenceD);
                this.f14746v.setVisibility(0);
            }
            ImageView imageView3 = this.f14747w;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.a());
            }
            m0.a(this, zIsEmpty ? cVar.a() : null);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (a0.this.f14738y > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = a0.this.f14738y;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            boolean z11 = isSelected() != z10;
            super.setSelected(z10);
            if (z11 && z10) {
                sendAccessibilityEvent(4);
            }
        }
    }

    private Spinner b() {
        A a10 = new A(getContext(), null, p067e.a.f31255h);
        a10.setLayoutParams(new T.a(-2, -1));
        a10.setOnItemSelectedListener(this);
        return a10;
    }

    private boolean d() {
        Spinner spinner = this.f14736w;
        return spinner != null && spinner.getParent() == this;
    }

    private void e() {
        if (d()) {
            return;
        }
        if (this.f14736w == null) {
            this.f14736w = b();
        }
        removeView(this.f14735v);
        addView(this.f14736w, new ViewGroup.LayoutParams(-2, -1));
        if (this.f14736w.getAdapter() == null) {
            this.f14736w.setAdapter((SpinnerAdapter) new b());
        }
        Runnable runnable = this.f14733q;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f14733q = null;
        }
        this.f14736w.setSelection(this.f14732B);
    }

    private boolean f() {
        if (!d()) {
            return false;
        }
        removeView(this.f14736w);
        addView(this.f14735v, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f14736w.getSelectedItemPosition());
        return false;
    }

    public void a(int i10) {
        View childAt = this.f14735v.getChildAt(i10);
        Runnable runnable = this.f14733q;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f14733q = aVar;
        post(aVar);
    }

    d c(androidx.appcompat.app.a.c cVar, boolean z10) {
        d dVar = new d(getContext(), cVar, z10);
        if (z10) {
            dVar.setBackgroundDrawable(null);
            dVar.setLayoutParams(new AbsListView.LayoutParams(-1, this.f14731A));
        } else {
            dVar.setFocusable(true);
            if (this.f14734u == null) {
                this.f14734u = new c();
            }
            dVar.setOnClickListener(this.f14734u);
        }
        return dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f14733q;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(getContext());
        setContentHeight(aVarB.f());
        this.f14739z = aVarB.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f14733q;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        ((d) view).b().e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        boolean z10 = mode == 1073741824;
        setFillViewport(z10);
        int childCount = this.f14735v.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f14738y = -1;
        } else {
            if (childCount > 2) {
                this.f14738y = (int) (View.MeasureSpec.getSize(i10) * 0.4f);
            } else {
                this.f14738y = View.MeasureSpec.getSize(i10) / 2;
            }
            this.f14738y = Math.min(this.f14738y, this.f14739z);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f14731A, 1073741824);
        if (z10 || !this.f14737x) {
            f();
        } else {
            this.f14735v.measure(0, iMakeMeasureSpec);
            if (this.f14735v.getMeasuredWidth() > View.MeasureSpec.getSize(i10)) {
                e();
            } else {
                f();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i10, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z10 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f14732B);
    }

    public void setAllowCollapse(boolean z10) {
        this.f14737x = z10;
    }

    public void setContentHeight(int i10) {
        this.f14731A = i10;
        requestLayout();
    }

    public void setTabSelected(int i10) {
        this.f14732B = i10;
        int childCount = this.f14735v.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = this.f14735v.getChildAt(i11);
            boolean z10 = i11 == i10;
            childAt.setSelected(z10);
            if (z10) {
                a(i10);
            }
            i11++;
        }
        Spinner spinner = this.f14736w;
        if (spinner == null || i10 < 0) {
            return;
        }
        spinner.setSelection(i10);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }
}
