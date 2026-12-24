package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.core.view.C1382f0;
import androidx.core.view.C1416x;

/* JADX INFO: compiled from: LinearLayoutCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class T extends ViewGroup {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f14578A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int[] f14579B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int[] f14580C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Drawable f14581D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f14582E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f14583F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f14584G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f14585H;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f14586q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f14587u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f14588v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f14589w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f14590x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f14591y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f14592z;

    /* JADX INFO: compiled from: LinearLayoutCompat.java */
    public static class a extends LinearLayout.LayoutParams {
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(int i10, int i11) {
            super(i10, i11);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public T(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void A(View view, int i10, int i11, int i12, int i13) {
        view.layout(i10, i11, i12 + i10, i13 + i11);
    }

    private void k(int i10, int i11) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (int i12 = 0; i12 < i10; i12++) {
            View viewS = s(i12);
            if (viewS.getVisibility() != 8) {
                a aVar = (a) viewS.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).height == -1) {
                    int i13 = ((LinearLayout.LayoutParams) aVar).width;
                    ((LinearLayout.LayoutParams) aVar).width = viewS.getMeasuredWidth();
                    measureChildWithMargins(viewS, i11, 0, iMakeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) aVar).width = i13;
                }
            }
        }
    }

    private void l(int i10, int i11) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        for (int i12 = 0; i12 < i10; i12++) {
            View viewS = s(i12);
            if (viewS.getVisibility() != 8) {
                a aVar = (a) viewS.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).width == -1) {
                    int i13 = ((LinearLayout.LayoutParams) aVar).height;
                    ((LinearLayout.LayoutParams) aVar).height = viewS.getMeasuredHeight();
                    measureChildWithMargins(viewS, iMakeMeasureSpec, 0, i11, 0);
                    ((LinearLayout.LayoutParams) aVar).height = i13;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    void g(Canvas canvas) {
        int right;
        int left;
        int i10;
        int virtualChildCount = getVirtualChildCount();
        boolean zB = o0.b(this);
        for (int i11 = 0; i11 < virtualChildCount; i11++) {
            View viewS = s(i11);
            if (viewS != null && viewS.getVisibility() != 8 && t(i11)) {
                a aVar = (a) viewS.getLayoutParams();
                j(canvas, zB ? viewS.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin : (viewS.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.f14582E);
            }
        }
        if (t(virtualChildCount)) {
            View viewS2 = s(virtualChildCount - 1);
            if (viewS2 != null) {
                a aVar2 = (a) viewS2.getLayoutParams();
                if (zB) {
                    left = viewS2.getLeft() - ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    i10 = this.f14582E;
                    right = left - i10;
                } else {
                    right = viewS2.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                }
            } else if (zB) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i10 = this.f14582E;
                right = left - i10;
            }
            j(canvas, right);
        }
    }

    @Override // android.view.View
    public int getBaseline() {
        int i10;
        if (this.f14587u < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i11 = this.f14587u;
        if (childCount <= i11) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i11);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f14587u == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f14588v;
        if (this.f14589w == 1 && (i10 = this.f14590x & 112) != 48) {
            if (i10 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f14591y) / 2;
            } else if (i10 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f14591y;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f14587u;
    }

    public Drawable getDividerDrawable() {
        return this.f14581D;
    }

    public int getDividerPadding() {
        return this.f14585H;
    }

    public int getDividerWidth() {
        return this.f14582E;
    }

    public int getGravity() {
        return this.f14590x;
    }

    public int getOrientation() {
        return this.f14589w;
    }

    public int getShowDividers() {
        return this.f14584G;
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f14592z;
    }

    void h(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i10 = 0; i10 < virtualChildCount; i10++) {
            View viewS = s(i10);
            if (viewS != null && viewS.getVisibility() != 8 && t(i10)) {
                i(canvas, (viewS.getTop() - ((LinearLayout.LayoutParams) ((a) viewS.getLayoutParams())).topMargin) - this.f14583F);
            }
        }
        if (t(virtualChildCount)) {
            View viewS2 = s(virtualChildCount - 1);
            i(canvas, viewS2 == null ? (getHeight() - getPaddingBottom()) - this.f14583F : viewS2.getBottom() + ((LinearLayout.LayoutParams) ((a) viewS2.getLayoutParams())).bottomMargin);
        }
    }

    void i(Canvas canvas, int i10) {
        this.f14581D.setBounds(getPaddingLeft() + this.f14585H, i10, (getWidth() - getPaddingRight()) - this.f14585H, this.f14583F + i10);
        this.f14581D.draw(canvas);
    }

    void j(Canvas canvas, int i10) {
        this.f14581D.setBounds(i10, getPaddingTop() + this.f14585H, this.f14582E + i10, (getHeight() - getPaddingBottom()) - this.f14585H);
        this.f14581D.draw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        int i10 = this.f14589w;
        if (i10 == 0) {
            return new a(-2, -2);
        }
        if (i10 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof a) {
            return new a((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new a((ViewGroup.MarginLayoutParams) layoutParams) : new a(layoutParams);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f14581D == null) {
            return;
        }
        if (this.f14589w == 1) {
            h(canvas);
        } else {
            g(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.f14589w == 1) {
            v(i10, i11, i12, i13);
        } else {
            u(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f14589w == 1) {
            z(i10, i11);
        } else {
            x(i10, i11);
        }
    }

    int p(View view, int i10) {
        return 0;
    }

    int q(View view) {
        return 0;
    }

    int r(View view) {
        return 0;
    }

    View s(int i10) {
        return getChildAt(i10);
    }

    public void setBaselineAligned(boolean z10) {
        this.f14586q = z10;
    }

    public void setBaselineAlignedChildIndex(int i10) {
        if (i10 >= 0 && i10 < getChildCount()) {
            this.f14587u = i10;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f14581D) {
            return;
        }
        this.f14581D = drawable;
        if (drawable != null) {
            this.f14582E = drawable.getIntrinsicWidth();
            this.f14583F = drawable.getIntrinsicHeight();
        } else {
            this.f14582E = 0;
            this.f14583F = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i10) {
        this.f14585H = i10;
    }

    public void setGravity(int i10) {
        if (this.f14590x != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.f14590x = i10;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i10) {
        int i11 = i10 & 8388615;
        int i12 = this.f14590x;
        if ((8388615 & i12) != i11) {
            this.f14590x = i11 | ((-8388616) & i12);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z10) {
        this.f14578A = z10;
    }

    public void setOrientation(int i10) {
        if (this.f14589w != i10) {
            this.f14589w = i10;
            requestLayout();
        }
    }

    public void setShowDividers(int i10) {
        if (i10 != this.f14584G) {
            requestLayout();
        }
        this.f14584G = i10;
    }

    public void setVerticalGravity(int i10) {
        int i11 = i10 & 112;
        int i12 = this.f14590x;
        if ((i12 & 112) != i11) {
            this.f14590x = i11 | (i12 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f10) {
        this.f14592z = Math.max(0.0f, f10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    protected boolean t(int i10) {
        if (i10 == 0) {
            return (this.f14584G & 1) != 0;
        }
        if (i10 == getChildCount()) {
            return (this.f14584G & 4) != 0;
        }
        if ((this.f14584G & 2) == 0) {
            return false;
        }
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            if (getChildAt(i11).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    void u(int i10, int i11, int i12, int i13) {
        int paddingLeft;
        int i14;
        int i15;
        boolean z10;
        int baseline;
        int i16;
        int i17;
        int measuredHeight;
        boolean zB = o0.b(this);
        int paddingTop = getPaddingTop();
        int i18 = i13 - i11;
        int paddingBottom = i18 - getPaddingBottom();
        int paddingBottom2 = (i18 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i19 = this.f14590x;
        int i20 = i19 & 112;
        boolean z11 = this.f14586q;
        int[] iArr = this.f14579B;
        int[] iArr2 = this.f14580C;
        int iB = C1416x.b(8388615 & i19, getLayoutDirection());
        boolean z12 = true;
        if (iB != 1) {
            paddingLeft = iB != 5 ? getPaddingLeft() : ((getPaddingLeft() + i12) - i10) - this.f14591y;
        } else {
            paddingLeft = getPaddingLeft() + (((i12 - i10) - this.f14591y) / 2);
        }
        if (zB) {
            i14 = virtualChildCount - 1;
            i15 = -1;
        } else {
            i14 = 0;
            i15 = 1;
        }
        int iP = 0;
        while (iP < virtualChildCount) {
            int i21 = i14 + (i15 * iP);
            View viewS = s(i21);
            if (viewS == null) {
                paddingLeft += y(i21);
                z10 = z12;
            } else {
                if (viewS.getVisibility() != 8) {
                    int measuredWidth = viewS.getMeasuredWidth();
                    int measuredHeight2 = viewS.getMeasuredHeight();
                    a aVar = (a) viewS.getLayoutParams();
                    int i22 = iP;
                    if (z11) {
                        virtualChildCount = virtualChildCount;
                        baseline = ((LinearLayout.LayoutParams) aVar).height != -1 ? viewS.getBaseline() : -1;
                        i16 = ((LinearLayout.LayoutParams) aVar).gravity;
                        if (i16 < 0) {
                            i16 = i20;
                        }
                        i17 = i16 & 112;
                        i20 = i20;
                        if (i17 != 16) {
                            if (i17 != 48) {
                                measuredHeight = ((LinearLayout.LayoutParams) aVar).topMargin + paddingTop;
                                if (baseline != -1) {
                                    z10 = true;
                                    measuredHeight += iArr[1] - baseline;
                                }
                            } else if (i17 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                measuredHeight = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight -= iArr2[2] - (viewS.getMeasuredHeight() - baseline);
                                }
                            }
                            z10 = true;
                        } else {
                            z10 = true;
                            measuredHeight = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop) + ((LinearLayout.LayoutParams) aVar).topMargin) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                        }
                        if (t(i21)) {
                            paddingLeft += this.f14582E;
                        }
                        int i23 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft;
                        paddingTop = paddingTop;
                        A(viewS, i23 + q(viewS), measuredHeight, measuredWidth, measuredHeight2);
                        int iR = i23 + measuredWidth + ((LinearLayout.LayoutParams) aVar).rightMargin + r(viewS);
                        iP = i22 + p(viewS, i21);
                        paddingLeft = iR;
                    } else {
                        virtualChildCount = virtualChildCount;
                    }
                    i16 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i16 < 0) {
                        i16 = i20;
                    }
                    i17 = i16 & 112;
                    i20 = i20;
                    if (i17 != 16) {
                        if (i17 != 48) {
                            measuredHeight = ((LinearLayout.LayoutParams) aVar).topMargin + paddingTop;
                            if (baseline != -1) {
                                z10 = true;
                                measuredHeight += iArr[1] - baseline;
                            }
                        } else if (i17 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            measuredHeight = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight -= iArr2[2] - (viewS.getMeasuredHeight() - baseline);
                            }
                        }
                        z10 = true;
                    } else {
                        z10 = true;
                        measuredHeight = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop) + ((LinearLayout.LayoutParams) aVar).topMargin) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                    }
                    if (t(i21)) {
                        paddingLeft += this.f14582E;
                    }
                    int i24 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft;
                    paddingTop = paddingTop;
                    A(viewS, i24 + q(viewS), measuredHeight, measuredWidth, measuredHeight2);
                    int iR2 = i24 + measuredWidth + ((LinearLayout.LayoutParams) aVar).rightMargin + r(viewS);
                    iP = i22 + p(viewS, i21);
                    paddingLeft = iR2;
                } else {
                    z10 = true;
                }
                iP++;
                virtualChildCount = virtualChildCount;
                i20 = i20;
                z12 = z10;
                paddingTop = paddingTop;
            }
            iP++;
            virtualChildCount = virtualChildCount;
            i20 = i20;
            z12 = z10;
            paddingTop = paddingTop;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    void v(int i10, int i11, int i12, int i13) {
        int paddingTop;
        int i14;
        int i15;
        int i16;
        int i17;
        int paddingLeft = getPaddingLeft();
        int i18 = i12 - i10;
        int paddingRight = i18 - getPaddingRight();
        int paddingRight2 = (i18 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i19 = this.f14590x;
        int i20 = i19 & 112;
        int i21 = i19 & 8388615;
        if (i20 != 16) {
            paddingTop = i20 != 80 ? getPaddingTop() : ((getPaddingTop() + i13) - i11) - this.f14591y;
        } else {
            paddingTop = getPaddingTop() + (((i13 - i11) - this.f14591y) / 2);
        }
        int iP = 0;
        while (iP < virtualChildCount) {
            View viewS = s(iP);
            if (viewS == null) {
                paddingTop += y(iP);
            } else {
                if (viewS.getVisibility() != 8) {
                    int measuredWidth = viewS.getMeasuredWidth();
                    int measuredHeight = viewS.getMeasuredHeight();
                    a aVar = (a) viewS.getLayoutParams();
                    int i22 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i22 < 0) {
                        i22 = i21;
                    }
                    int iB = C1416x.b(i22, getLayoutDirection()) & 7;
                    if (iB != 1) {
                        if (iB != 5) {
                            i16 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft;
                        } else {
                            i14 = paddingRight - measuredWidth;
                            i15 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                        }
                        int i23 = i16;
                        if (t(iP)) {
                            paddingTop += this.f14583F;
                        }
                        int i24 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                        A(viewS, i23, i24 + q(viewS), measuredWidth, measuredHeight);
                        int iR = i24 + measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + r(viewS);
                        iP += p(viewS, iP);
                        paddingTop = iR;
                        i17 = 1;
                    } else {
                        i14 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) aVar).leftMargin;
                        i15 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                    }
                    i16 = i14 - i15;
                    int i25 = i16;
                    if (t(iP)) {
                        paddingTop += this.f14583F;
                    }
                    int i26 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                    A(viewS, i25, i26 + q(viewS), measuredWidth, measuredHeight);
                    int iR2 = i26 + measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + r(viewS);
                    iP += p(viewS, iP);
                    paddingTop = iR2;
                    i17 = 1;
                }
                iP += i17;
            }
            i17 = 1;
            iP += i17;
        }
    }

    void w(View view, int i10, int i11, int i12, int i13, int i14) {
        measureChildWithMargins(view, i11, i12, i13, i14);
    }

    /* JADX WARN: Code duplicated, block: B:200:0x045b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0175  */
    /* JADX WARN: Code duplicated, block: B:67:0x0197  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e0  */
    void x(int i10, int i11) {
        int[] iArr;
        int iCombineMeasuredStates;
        int i12;
        int iMax;
        int i13;
        int i14;
        int baseline;
        int i15;
        int i16;
        byte b10;
        int i17;
        int i18;
        boolean z10;
        boolean z11;
        View view;
        int i19;
        boolean z12;
        int i20;
        int measuredHeight;
        int iP;
        int baseline2;
        int i21;
        this.f14591y = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        if (this.f14579B == null || this.f14580C == null) {
            this.f14579B = new int[4];
            this.f14580C = new int[4];
        }
        int[] iArr2 = this.f14579B;
        int[] iArr3 = this.f14580C;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        boolean z13 = this.f14586q;
        boolean z14 = this.f14578A;
        int i22 = 1073741824;
        boolean z15 = mode == 1073741824;
        int iP2 = 0;
        int iMax2 = 0;
        int iMax3 = 0;
        int iMax4 = 0;
        int iMax5 = 0;
        boolean z16 = false;
        int iCombineMeasuredStates2 = 0;
        boolean z17 = false;
        boolean z18 = true;
        float f10 = 0.0f;
        while (true) {
            iArr = iArr3;
            if (iP2 >= virtualChildCount) {
                break;
            }
            View viewS = s(iP2);
            if (viewS == null) {
                this.f14591y += y(iP2);
            } else {
                if (viewS.getVisibility() == 8) {
                    iP2 += p(viewS, iP2);
                } else {
                    if (t(iP2)) {
                        this.f14591y += this.f14582E;
                    }
                    a aVar = (a) viewS.getLayoutParams();
                    float f11 = ((LinearLayout.LayoutParams) aVar).weight;
                    float f12 = f10 + f11;
                    if (mode == i22 && ((LinearLayout.LayoutParams) aVar).width == 0 && f11 > 0.0f) {
                        if (z15) {
                            this.f14591y += ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin;
                        } else {
                            int i23 = this.f14591y;
                            this.f14591y = Math.max(i23, ((LinearLayout.LayoutParams) aVar).leftMargin + i23 + ((LinearLayout.LayoutParams) aVar).rightMargin);
                        }
                        if (z13) {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                            viewS.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                            i18 = iP2;
                            z10 = z14;
                            z11 = z13;
                            view = viewS;
                        } else {
                            i18 = iP2;
                            z10 = z14;
                            z11 = z13;
                            view = viewS;
                            z16 = true;
                            i19 = 1073741824;
                        }
                        if (mode2 == i19 && ((LinearLayout.LayoutParams) aVar).height == -1) {
                            z12 = true;
                            z17 = true;
                        } else {
                            z12 = false;
                        }
                        i20 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                        measuredHeight = view.getMeasuredHeight() + i20;
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, view.getMeasuredState());
                        if (z11 && (baseline2 = view.getBaseline()) != -1) {
                            i21 = ((LinearLayout.LayoutParams) aVar).gravity;
                            if (i21 < 0) {
                                i21 = this.f14590x;
                            }
                            int i24 = (((i21 & 112) >> 4) & (-2)) >> 1;
                            iArr2[i24] = Math.max(iArr2[i24], baseline2);
                            iArr[i24] = Math.max(iArr[i24], measuredHeight - baseline2);
                        }
                        iMax3 = Math.max(iMax3, measuredHeight);
                        if (z18 || ((LinearLayout.LayoutParams) aVar).height != -1) {
                            z18 = false;
                        } else {
                            z18 = true;
                        }
                        if (((LinearLayout.LayoutParams) aVar).weight > 0.0f) {
                            if (!z12) {
                                i20 = measuredHeight;
                            }
                            iMax5 = Math.max(iMax5, i20);
                        } else {
                            int i25 = iMax5;
                            if (!z12) {
                                i20 = measuredHeight;
                            }
                            iMax4 = Math.max(iMax4, i20);
                            iMax5 = i25;
                        }
                        int i26 = i18;
                        iP = p(view, i26) + i26;
                        f10 = f12;
                    } else {
                        if (((LinearLayout.LayoutParams) aVar).width != 0 || f11 <= 0.0f) {
                            b10 = -2;
                            i17 = Integer.MIN_VALUE;
                        } else {
                            b10 = -2;
                            ((LinearLayout.LayoutParams) aVar).width = -2;
                            i17 = 0;
                        }
                        i18 = iP2;
                        int i27 = i17;
                        z10 = z14;
                        z11 = z13;
                        w(viewS, i18, i10, f12 == 0.0f ? this.f14591y : 0, i11, 0);
                        if (i27 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) aVar).width = i27;
                        }
                        int measuredWidth = viewS.getMeasuredWidth();
                        if (z15) {
                            view = viewS;
                            this.f14591y += ((LinearLayout.LayoutParams) aVar).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) aVar).rightMargin + r(view);
                        } else {
                            view = viewS;
                            int i28 = this.f14591y;
                            this.f14591y = Math.max(i28, i28 + measuredWidth + ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin + r(view));
                        }
                        if (z10) {
                            iMax2 = Math.max(measuredWidth, iMax2);
                        }
                    }
                    i19 = 1073741824;
                    if (mode2 == i19) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    i20 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                    measuredHeight = view.getMeasuredHeight() + i20;
                    iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, view.getMeasuredState());
                    if (z11) {
                        i21 = ((LinearLayout.LayoutParams) aVar).gravity;
                        if (i21 < 0) {
                            i21 = this.f14590x;
                        }
                        int i29 = (((i21 & 112) >> 4) & (-2)) >> 1;
                        iArr2[i29] = Math.max(iArr2[i29], baseline2);
                        iArr[i29] = Math.max(iArr[i29], measuredHeight - baseline2);
                    }
                    iMax3 = Math.max(iMax3, measuredHeight);
                    if (z18) {
                        z18 = false;
                    } else {
                        z18 = false;
                    }
                    if (((LinearLayout.LayoutParams) aVar).weight > 0.0f) {
                        if (!z12) {
                            i20 = measuredHeight;
                        }
                        iMax5 = Math.max(iMax5, i20);
                    } else {
                        int i210 = iMax5;
                        if (!z12) {
                            i20 = measuredHeight;
                        }
                        iMax4 = Math.max(iMax4, i20);
                        iMax5 = i210;
                    }
                    int i211 = i18;
                    iP = p(view, i211) + i211;
                    f10 = f12;
                }
                int i30 = iP + 1;
                iArr3 = iArr;
                z14 = z10;
                z13 = z11;
                i22 = i19;
                iP2 = i30;
            }
            z10 = z14;
            z11 = z13;
            int i31 = i22;
            iP = iP2;
            i19 = i31;
            int i32 = iP + 1;
            iArr3 = iArr;
            z14 = z10;
            z13 = z11;
            i22 = i19;
            iP2 = i32;
        }
        boolean z19 = z14;
        boolean z20 = z13;
        int i33 = iMax3;
        int i34 = iMax4;
        int i35 = iMax5;
        int i36 = iCombineMeasuredStates2;
        if (this.f14591y > 0 && t(virtualChildCount)) {
            this.f14591y += this.f14582E;
        }
        int i37 = iArr2[1];
        int iMax6 = (i37 == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) ? i33 : Math.max(i33, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(i37, iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        if (z19 && (mode == Integer.MIN_VALUE || mode == 0)) {
            this.f14591y = 0;
            int iP3 = 0;
            while (iP3 < virtualChildCount) {
                View viewS2 = s(iP3);
                if (viewS2 == null) {
                    this.f14591y += y(iP3);
                } else if (viewS2.getVisibility() == 8) {
                    iP3 += p(viewS2, iP3);
                } else {
                    a aVar2 = (a) viewS2.getLayoutParams();
                    if (z15) {
                        this.f14591y += ((LinearLayout.LayoutParams) aVar2).leftMargin + iMax2 + ((LinearLayout.LayoutParams) aVar2).rightMargin + r(viewS2);
                    } else {
                        int i38 = this.f14591y;
                        this.f14591y = Math.max(i38, i38 + iMax2 + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin + r(viewS2));
                    }
                    iP3++;
                    iMax6 = iMax6;
                }
                iP3++;
                iMax6 = iMax6;
            }
        }
        int iMax7 = iMax6;
        int paddingLeft = this.f14591y + getPaddingLeft() + getPaddingRight();
        this.f14591y = paddingLeft;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i10, 0);
        int i39 = (16777215 & iResolveSizeAndState) - this.f14591y;
        if (z16 || (i39 != 0 && f10 > 0.0f)) {
            float f13 = this.f14592z;
            if (f13 > 0.0f) {
                f10 = f13;
            }
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            this.f14591y = 0;
            int i40 = i34;
            int iMax8 = -1;
            iCombineMeasuredStates = i36;
            int i41 = 0;
            while (i41 < virtualChildCount) {
                View viewS3 = s(i41);
                if (viewS3 == null || viewS3.getVisibility() == 8) {
                    i13 = i39;
                    virtualChildCount = virtualChildCount;
                } else {
                    a aVar3 = (a) viewS3.getLayoutParams();
                    float f14 = ((LinearLayout.LayoutParams) aVar3).weight;
                    if (f14 > 0.0f) {
                        int i42 = (int) ((i39 * f14) / f10);
                        float f15 = f10 - f14;
                        int i43 = i39 - i42;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, getPaddingTop() + getPaddingBottom() + ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin, ((LinearLayout.LayoutParams) aVar3).height);
                        if (((LinearLayout.LayoutParams) aVar3).width == 0) {
                            i16 = 1073741824;
                            if (mode == 1073741824) {
                                if (i42 <= 0) {
                                    i42 = 0;
                                }
                                viewS3.measure(View.MeasureSpec.makeMeasureSpec(i42, 1073741824), childMeasureSpec);
                            }
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewS3.getMeasuredState() & (-16777216));
                            f10 = f15;
                            i13 = i43;
                        } else {
                            i16 = 1073741824;
                        }
                        int measuredWidth2 = viewS3.getMeasuredWidth() + i42;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        viewS3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i16), childMeasureSpec);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewS3.getMeasuredState() & (-16777216));
                        f10 = f15;
                        i13 = i43;
                    } else {
                        i13 = i39;
                    }
                    if (z15) {
                        this.f14591y += viewS3.getMeasuredWidth() + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + r(viewS3);
                    } else {
                        int i44 = this.f14591y;
                        this.f14591y = Math.max(i44, viewS3.getMeasuredWidth() + i44 + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + r(viewS3));
                    }
                    boolean z21 = mode2 != 1073741824 && ((LinearLayout.LayoutParams) aVar3).height == -1;
                    int i45 = ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin;
                    int measuredHeight2 = viewS3.getMeasuredHeight() + i45;
                    iMax8 = Math.max(iMax8, measuredHeight2);
                    if (!z21) {
                        i45 = measuredHeight2;
                    }
                    int iMax9 = Math.max(i40, i45);
                    if (z18) {
                        i14 = -1;
                        boolean z22 = ((LinearLayout.LayoutParams) aVar3).height == -1;
                        if (z20 && (baseline = viewS3.getBaseline()) != i14) {
                            i15 = ((LinearLayout.LayoutParams) aVar3).gravity;
                            if (i15 < 0) {
                                i15 = this.f14590x;
                            }
                            int i46 = (((i15 & 112) >> 4) & (-2)) >> 1;
                            iArr2[i46] = Math.max(iArr2[i46], baseline);
                            iArr[i46] = Math.max(iArr[i46], measuredHeight2 - baseline);
                        }
                        z18 = z22;
                        i40 = iMax9;
                        f10 = f10;
                    } else {
                        i14 = -1;
                    }
                    if (z20) {
                        i15 = ((LinearLayout.LayoutParams) aVar3).gravity;
                        if (i15 < 0) {
                            i15 = this.f14590x;
                        }
                        int i47 = (((i15 & 112) >> 4) & (-2)) >> 1;
                        iArr2[i47] = Math.max(iArr2[i47], baseline);
                        iArr[i47] = Math.max(iArr[i47], measuredHeight2 - baseline);
                    }
                    z18 = z22;
                    i40 = iMax9;
                    f10 = f10;
                }
                i41++;
                i39 = i13;
                virtualChildCount = virtualChildCount;
            }
            i12 = virtualChildCount;
            this.f14591y += getPaddingLeft() + getPaddingRight();
            int i48 = iArr2[1];
            iMax7 = (i48 == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) ? iMax8 : Math.max(iMax8, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(i48, iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
            iMax = i40;
        } else {
            iMax = Math.max(i34, i35);
            if (z19 && mode != 1073741824) {
                for (int i49 = 0; i49 < virtualChildCount; i49++) {
                    View viewS4 = s(i49);
                    if (viewS4 != null && viewS4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) viewS4.getLayoutParams())).weight > 0.0f) {
                        viewS4.measure(View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824), View.MeasureSpec.makeMeasureSpec(viewS4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i12 = virtualChildCount;
            iCombineMeasuredStates = i36;
        }
        if (z18 || mode2 == 1073741824) {
            iMax = iMax7;
        }
        setMeasuredDimension(iResolveSizeAndState | ((-16777216) & iCombineMeasuredStates), View.resolveSizeAndState(Math.max(iMax + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates << 16));
        if (z17) {
            k(i12, i10);
        }
    }

    int y(int i10) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:152:0x032f  */
    void z(int i10, int i11) {
        int i12;
        int iCombineMeasuredStates;
        int iMax;
        int i13;
        int i14;
        int i15;
        boolean z10;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int iMax2;
        int i23;
        View view;
        int iMax3;
        boolean z11;
        this.f14591y = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int i24 = this.f14587u;
        boolean z12 = this.f14578A;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int iMax4 = 0;
        int i28 = 0;
        int iP = 0;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = true;
        float f10 = 0.0f;
        while (true) {
            int i29 = 8;
            int i30 = iMax4;
            if (iP >= virtualChildCount) {
                int i31 = i25;
                int i32 = i27;
                int i33 = i28;
                int i34 = mode2;
                int iMax5 = i26;
                int i35 = virtualChildCount;
                if (this.f14591y > 0) {
                    i12 = i35;
                    if (t(i12)) {
                        this.f14591y += this.f14583F;
                    }
                } else {
                    i12 = i35;
                }
                if (z12 && (i34 == Integer.MIN_VALUE || i34 == 0)) {
                    this.f14591y = 0;
                    int iP2 = 0;
                    while (iP2 < i12) {
                        View viewS = s(iP2);
                        if (viewS == null) {
                            this.f14591y += y(iP2);
                        } else if (viewS.getVisibility() == i29) {
                            iP2 += p(viewS, iP2);
                        } else {
                            a aVar = (a) viewS.getLayoutParams();
                            int i36 = this.f14591y;
                            this.f14591y = Math.max(i36, i36 + i32 + ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin + r(viewS));
                        }
                        iP2++;
                        i29 = 8;
                    }
                }
                int paddingTop = this.f14591y + getPaddingTop() + getPaddingBottom();
                this.f14591y = paddingTop;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i11, 0);
                int i37 = (16777215 & iResolveSizeAndState) - this.f14591y;
                if (z13 || (i37 != 0 && f10 > 0.0f)) {
                    float f11 = this.f14592z;
                    if (f11 > 0.0f) {
                        f10 = f11;
                    }
                    this.f14591y = 0;
                    int i38 = i37;
                    int i39 = i33;
                    iCombineMeasuredStates = i31;
                    int i40 = 0;
                    while (i40 < i12) {
                        View viewS2 = s(i40);
                        if (viewS2.getVisibility() == 8) {
                            i13 = i38;
                        } else {
                            a aVar2 = (a) viewS2.getLayoutParams();
                            float f12 = ((LinearLayout.LayoutParams) aVar2).weight;
                            if (f12 > 0.0f) {
                                int i41 = (int) ((i38 * f12) / f10);
                                float f13 = f10 - f12;
                                i13 = i38 - i41;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin, ((LinearLayout.LayoutParams) aVar2).width);
                                if (((LinearLayout.LayoutParams) aVar2).height == 0) {
                                    i16 = 1073741824;
                                    if (i34 == 1073741824) {
                                        if (i41 <= 0) {
                                            i41 = 0;
                                        }
                                        viewS2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i41, 1073741824));
                                    }
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewS2.getMeasuredState() & (-256));
                                    f10 = f13;
                                } else {
                                    i16 = 1073741824;
                                }
                                int measuredHeight = viewS2.getMeasuredHeight() + i41;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                viewS2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i16));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewS2.getMeasuredState() & (-256));
                                f10 = f13;
                            } else {
                                i13 = i38;
                            }
                            int i42 = ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                            int measuredWidth = viewS2.getMeasuredWidth() + i42;
                            iMax5 = Math.max(iMax5, measuredWidth);
                            float f14 = f10;
                            if (mode != 1073741824) {
                                i14 = iCombineMeasuredStates;
                                i15 = -1;
                                if (((LinearLayout.LayoutParams) aVar2).width != -1) {
                                }
                                int iMax6 = Math.max(i39, i42);
                                if (z15 || ((LinearLayout.LayoutParams) aVar2).width != i15) {
                                    z10 = false;
                                } else {
                                    z10 = true;
                                }
                                int i43 = this.f14591y;
                                this.f14591y = Math.max(i43, viewS2.getMeasuredHeight() + i43 + ((LinearLayout.LayoutParams) aVar2).topMargin + ((LinearLayout.LayoutParams) aVar2).bottomMargin + r(viewS2));
                                z15 = z10;
                                iCombineMeasuredStates = i14;
                                i39 = iMax6;
                                f10 = f14;
                            } else {
                                i14 = iCombineMeasuredStates;
                                i15 = -1;
                            }
                            i42 = measuredWidth;
                            int iMax7 = Math.max(i39, i42);
                            if (z15) {
                                z10 = false;
                            } else {
                                z10 = false;
                            }
                            int i44 = this.f14591y;
                            this.f14591y = Math.max(i44, viewS2.getMeasuredHeight() + i44 + ((LinearLayout.LayoutParams) aVar2).topMargin + ((LinearLayout.LayoutParams) aVar2).bottomMargin + r(viewS2));
                            z15 = z10;
                            iCombineMeasuredStates = i14;
                            i39 = iMax7;
                            f10 = f14;
                        }
                        i40++;
                        i38 = i13;
                    }
                    this.f14591y += getPaddingTop() + getPaddingBottom();
                    iMax = i39;
                } else {
                    iMax = Math.max(i33, i30);
                    if (z12 && i34 != 1073741824) {
                        for (int i45 = 0; i45 < i12; i45++) {
                            View viewS3 = s(i45);
                            if (viewS3 != null && viewS3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) viewS3.getLayoutParams())).weight > 0.0f) {
                                viewS3.measure(View.MeasureSpec.makeMeasureSpec(viewS3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i32, 1073741824));
                            }
                        }
                    }
                    iCombineMeasuredStates = i31;
                }
                if (z15 || mode == 1073741824) {
                    iMax = iMax5;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, iCombineMeasuredStates), iResolveSizeAndState);
                if (z14) {
                    l(i12, i11);
                    return;
                }
                return;
            }
            View viewS4 = s(iP);
            if (viewS4 == null) {
                this.f14591y += y(iP);
                i20 = mode2;
                iMax4 = i30;
                i22 = virtualChildCount;
            } else {
                int i46 = i25;
                if (viewS4.getVisibility() == 8) {
                    iP += p(viewS4, iP);
                    iMax4 = i30;
                    i25 = i46;
                    i22 = virtualChildCount;
                    i20 = mode2;
                } else {
                    if (t(iP)) {
                        this.f14591y += this.f14583F;
                    }
                    a aVar3 = (a) viewS4.getLayoutParams();
                    float f15 = ((LinearLayout.LayoutParams) aVar3).weight;
                    float f16 = f10 + f15;
                    if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) aVar3).height == 0 && f15 > 0.0f) {
                        int i47 = this.f14591y;
                        this.f14591y = Math.max(i47, ((LinearLayout.LayoutParams) aVar3).topMargin + i47 + ((LinearLayout.LayoutParams) aVar3).bottomMargin);
                        iMax3 = i27;
                        view = viewS4;
                        iMax2 = i28;
                        z13 = true;
                        i18 = i46;
                        i19 = i26;
                        i20 = mode2;
                        i21 = i30;
                        i22 = virtualChildCount;
                        i23 = iP;
                    } else {
                        int i48 = i26;
                        if (((LinearLayout.LayoutParams) aVar3).height != 0 || f15 <= 0.0f) {
                            i17 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) aVar3).height = -2;
                            i17 = 0;
                        }
                        i18 = i46;
                        int i49 = i17;
                        i19 = i48;
                        int i50 = i27;
                        i20 = mode2;
                        i21 = i30;
                        i22 = virtualChildCount;
                        iMax2 = i28;
                        i23 = iP;
                        w(viewS4, iP, i10, 0, i11, f16 == 0.0f ? this.f14591y : 0);
                        if (i49 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) aVar3).height = i49;
                        }
                        int measuredHeight2 = viewS4.getMeasuredHeight();
                        int i51 = this.f14591y;
                        view = viewS4;
                        this.f14591y = Math.max(i51, i51 + measuredHeight2 + ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin + r(view));
                        iMax3 = z12 ? Math.max(measuredHeight2, i50) : i50;
                    }
                    if (i24 >= 0 && i24 == i23 + 1) {
                        this.f14588v = this.f14591y;
                    }
                    if (i23 < i24 && ((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (mode == 1073741824 || ((LinearLayout.LayoutParams) aVar3).width != -1) {
                        z11 = false;
                    } else {
                        z11 = true;
                        z14 = true;
                    }
                    int i52 = ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin;
                    int measuredWidth2 = view.getMeasuredWidth() + i52;
                    int iMax8 = Math.max(i19, measuredWidth2);
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(i18, view.getMeasuredState());
                    z15 = z15 && ((LinearLayout.LayoutParams) aVar3).width == -1;
                    if (((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                        if (!z11) {
                            i52 = measuredWidth2;
                        }
                        iMax4 = Math.max(i21, i52);
                    } else {
                        if (!z11) {
                            i52 = measuredWidth2;
                        }
                        iMax2 = Math.max(iMax2, i52);
                        iMax4 = i21;
                    }
                    int iP3 = p(view, i23) + i23;
                    i27 = iMax3;
                    i26 = iMax8;
                    f10 = f16;
                    i28 = iMax2;
                    iP = iP3;
                    i25 = iCombineMeasuredStates2;
                }
            }
            iP++;
            virtualChildCount = i22;
            mode2 = i20;
        }
    }

    public T(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14586q = true;
        this.f14587u = -1;
        this.f14588v = 0;
        this.f14590x = 8388659;
        h0 h0VarV = h0.v(context, attributeSet, p067e.j.f31541a1, i10, 0);
        C1382f0.l0(this, context, p067e.j.f31541a1, attributeSet, h0VarV.r(), i10, 0);
        int iK = h0VarV.k(p067e.j.f31551c1, -1);
        if (iK >= 0) {
            setOrientation(iK);
        }
        int iK2 = h0VarV.k(p067e.j.f31546b1, -1);
        if (iK2 >= 0) {
            setGravity(iK2);
        }
        boolean zA = h0VarV.a(p067e.j.f31556d1, true);
        if (!zA) {
            setBaselineAligned(zA);
        }
        this.f14592z = h0VarV.i(p067e.j.f31566f1, -1.0f);
        this.f14587u = h0VarV.k(p067e.j.f31561e1, -1);
        this.f14578A = h0VarV.a(p067e.j.f31581i1, false);
        setDividerDrawable(h0VarV.g(p067e.j.f31571g1));
        this.f14584G = h0VarV.k(p067e.j.f31586j1, 0);
        this.f14585H = h0VarV.f(p067e.j.f31576h1, 0);
        h0VarV.x();
    }
}
