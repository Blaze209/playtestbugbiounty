package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f14272A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    boolean f14273B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f14274C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f14275q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View f14276u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f14277v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f14278w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Drawable f14279x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Drawable f14280y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    Drawable f14281z;

    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C1347b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p067e.j.f31539a);
        this.f14279x = typedArrayObtainStyledAttributes.getDrawable(p067e.j.f31544b);
        this.f14280y = typedArrayObtainStyledAttributes.getDrawable(p067e.j.f31554d);
        this.f14274C = typedArrayObtainStyledAttributes.getDimensionPixelSize(p067e.j.f31584j, -1);
        boolean z10 = true;
        if (getId() == p067e.f.f31346H) {
            this.f14272A = true;
            this.f14281z = typedArrayObtainStyledAttributes.getDrawable(p067e.j.f31549c);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f14272A ? this.f14279x != null || this.f14280y != null : this.f14281z != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f14279x;
        if (drawable != null && drawable.isStateful()) {
            this.f14279x.setState(getDrawableState());
        }
        Drawable drawable2 = this.f14280y;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f14280y.setState(getDrawableState());
        }
        Drawable drawable3 = this.f14281z;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f14281z.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f14276u;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f14279x;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f14280y;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f14281z;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f14277v = findViewById(p067e.f.f31355a);
        this.f14278w = findViewById(p067e.f.f31361g);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f14275q || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[PHI: r0
      0x0048: PHI (r0v8 boolean) = (r0v1 boolean), (r0v1 boolean), (r0v0 boolean) binds: [B:31:0x00a5, B:33:0x00a9, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.f14276u;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i14 = layoutParams.bottomMargin;
            view.layout(i10, measuredHeight2 - i14, i12, measuredHeight - i14);
        }
        if (this.f14272A) {
            Drawable drawable2 = this.f14281z;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = z12;
            }
        } else {
            if (this.f14279x != null) {
                if (this.f14277v.getVisibility() == 0) {
                    this.f14279x.setBounds(this.f14277v.getLeft(), this.f14277v.getTop(), this.f14277v.getRight(), this.f14277v.getBottom());
                } else {
                    View view2 = this.f14278w;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f14279x.setBounds(0, 0, 0, 0);
                    } else {
                        this.f14279x.setBounds(this.f14278w.getLeft(), this.f14278w.getTop(), this.f14278w.getRight(), this.f14278w.getBottom());
                    }
                }
                z12 = true;
            }
            this.f14273B = z13;
            if (!z13 || (drawable = this.f14280y) == null) {
                z11 = z12;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int iA;
        int i12;
        if (this.f14277v == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i12 = this.f14274C) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i12, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f14277v == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        View view = this.f14276u;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (b(this.f14277v)) {
            iA = !b(this.f14278w) ? a(this.f14278w) : 0;
        } else {
            iA = a(this.f14277v);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iA + a(this.f14276u), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f14279x;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f14279x);
        }
        this.f14279x = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f14277v;
            if (view != null) {
                this.f14279x.setBounds(view.getLeft(), this.f14277v.getTop(), this.f14277v.getRight(), this.f14277v.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f14272A ? !(this.f14279x != null || this.f14280y != null) : this.f14281z == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f14281z;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f14281z);
        }
        this.f14281z = drawable;
        boolean z10 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f14272A && (drawable2 = this.f14281z) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f14272A ? !(this.f14279x != null || this.f14280y != null) : this.f14281z == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f14280y;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f14280y);
        }
        this.f14280y = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f14273B && (drawable2 = this.f14280y) != null) {
                drawable2.setBounds(this.f14276u.getLeft(), this.f14276u.getTop(), this.f14276u.getRight(), this.f14276u.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f14272A ? !(this.f14279x != null || this.f14280y != null) : this.f14281z == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(a0 a0Var) {
        View view = this.f14276u;
        if (view != null) {
            removeView(view);
        }
        this.f14276u = a0Var;
        if (a0Var != null) {
            addView(a0Var);
            ViewGroup.LayoutParams layoutParams = a0Var.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            a0Var.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z10) {
        this.f14275q = z10;
        setDescendantFocusability(z10 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f14279x;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f14280y;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f14281z;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f14279x && !this.f14272A) || (drawable == this.f14280y && this.f14273B) || ((drawable == this.f14281z && this.f14272A) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }
}
