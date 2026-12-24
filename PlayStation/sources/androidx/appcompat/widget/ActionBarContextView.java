package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.C1382f0;
import androidx.core.view.C1402p0;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends AbstractC1346a {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private CharSequence f14282B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private CharSequence f14283C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private View f14284D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private View f14285E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private View f14286F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private LinearLayout f14287G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private TextView f14288H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private TextView f14289I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f14290J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f14291K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f14292L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f14293M;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.view.b f14294q;

        a(androidx.appcompat.view.b bVar) {
            this.f14294q = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f14294q.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    private void i() {
        if (this.f14287G == null) {
            LayoutInflater.from(getContext()).inflate(p067e.g.f31381a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f14287G = linearLayout;
            this.f14288H = (TextView) linearLayout.findViewById(p067e.f.f31360f);
            this.f14289I = (TextView) this.f14287G.findViewById(p067e.f.f31359e);
            if (this.f14290J != 0) {
                this.f14288H.setTextAppearance(getContext(), this.f14290J);
            }
            if (this.f14291K != 0) {
                this.f14289I.setTextAppearance(getContext(), this.f14291K);
            }
        }
        this.f14288H.setText(this.f14282B);
        this.f14289I.setText(this.f14283C);
        boolean zIsEmpty = TextUtils.isEmpty(this.f14282B);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f14283C);
        this.f14289I.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f14287G.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f14287G.getParent() == null) {
            addView(this.f14287G);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC1346a
    public /* bridge */ /* synthetic */ C1402p0 f(int i10, long j10) {
        return super.f(i10, j10);
    }

    public void g() {
        if (this.f14284D == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbstractC1346a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC1346a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f14283C;
    }

    public CharSequence getTitle() {
        return this.f14282B;
    }

    public void h(androidx.appcompat.view.b bVar) {
        View view = this.f14284D;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f14293M, (ViewGroup) this, false);
            this.f14284D = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f14284D);
        }
        View viewFindViewById = this.f14284D.findViewById(p067e.f.f31364j);
        this.f14285E = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) bVar.e();
        C1348c c1348c = this.f14723w;
        if (c1348c != null) {
            c1348c.A();
        }
        C1348c c1348c2 = new C1348c(getContext());
        this.f14723w = c1348c2;
        c1348c2.L(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        eVar.c(this.f14723w, this.f14721u);
        ActionMenuView actionMenuView = (ActionMenuView) this.f14723w.q(this);
        this.f14722v = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f14722v, layoutParams);
    }

    public boolean j() {
        return this.f14292L;
    }

    public void k() {
        removeAllViews();
        this.f14286F = null;
        this.f14722v = null;
        this.f14723w = null;
        View view = this.f14285E;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        C1348c c1348c = this.f14723w;
        if (c1348c != null) {
            return c1348c.M();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1348c c1348c = this.f14723w;
        if (c1348c != null) {
            c1348c.D();
            this.f14723w.E();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC1346a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean zB = o0.b(this);
        int paddingRight = zB ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f14284D;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14284D.getLayoutParams();
            int i14 = zB ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = zB ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iD = AbstractC1346a.d(paddingRight, i14, zB);
            paddingRight = AbstractC1346a.d(iD + e(this.f14284D, iD, paddingTop, paddingTop2, zB), i15, zB);
        }
        int iE = paddingRight;
        LinearLayout linearLayout = this.f14287G;
        if (linearLayout != null && this.f14286F == null && linearLayout.getVisibility() != 8) {
            iE += e(this.f14287G, iE, paddingTop, paddingTop2, zB);
        }
        int i16 = iE;
        View view2 = this.f14286F;
        if (view2 != null) {
            e(view2, i16, paddingTop, paddingTop2, zB);
        }
        int paddingLeft = zB ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.f14722v;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zB);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i11) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = this.f14724x;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i11);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f14284D;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14284D.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f14722v;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f14722v, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f14287G;
        if (linearLayout != null && this.f14286F == null) {
            if (this.f14292L) {
                this.f14287G.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f14287G.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.f14287G.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f14286F;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i12 = layoutParams.width;
            int i13 = i12 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i12 >= 0) {
                paddingLeft = Math.min(i12, paddingLeft);
            }
            int i14 = layoutParams.height;
            int i15 = i14 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i14 >= 0) {
                iMin = Math.min(i14, iMin);
            }
            this.f14286F.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i13), View.MeasureSpec.makeMeasureSpec(iMin, i15));
        }
        if (this.f14724x > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            int measuredHeight = getChildAt(i17).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i16) {
                i16 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i16);
    }

    @Override // androidx.appcompat.widget.AbstractC1346a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC1346a
    public void setContentHeight(int i10) {
        this.f14724x = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f14286F;
        if (view2 != null) {
            removeView(view2);
        }
        this.f14286F = view;
        if (view != null && (linearLayout = this.f14287G) != null) {
            removeView(linearLayout);
            this.f14287G = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f14283C = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f14282B = charSequence;
        i();
        C1382f0.q0(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f14292L) {
            requestLayout();
        }
        this.f14292L = z10;
    }

    @Override // androidx.appcompat.widget.AbstractC1346a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p067e.a.f31257j);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        h0 h0VarV = h0.v(context, attributeSet, p067e.j.f31659y, i10, 0);
        setBackground(h0VarV.g(p067e.j.f31664z));
        this.f14290J = h0VarV.n(p067e.j.f31432D, 0);
        this.f14291K = h0VarV.n(p067e.j.f31427C, 0);
        this.f14724x = h0VarV.m(p067e.j.f31422B, 0);
        this.f14293M = h0VarV.n(p067e.j.f31417A, p067e.g.f31384d);
        h0VarV.x();
    }
}
