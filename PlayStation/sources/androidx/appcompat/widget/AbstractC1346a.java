package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C1382f0;
import androidx.core.view.C1402p0;
import androidx.core.view.InterfaceC1404q0;

/* JADX INFO: renamed from: androidx.appcompat.widget.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbsActionBarView.java */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1346a extends ViewGroup {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f14719A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final C0187a f14720q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected final Context f14721u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected ActionMenuView f14722v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected C1348c f14723w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int f14724x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected C1402p0 f14725y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f14726z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbsActionBarView.java */
    protected class C0187a implements InterfaceC1404q0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f14727a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f14728b;

        protected C0187a() {
        }

        @Override // androidx.core.view.InterfaceC1404q0
        public void a(View view) {
            this.f14727a = true;
        }

        @Override // androidx.core.view.InterfaceC1404q0
        public void b(View view) {
            if (this.f14727a) {
                return;
            }
            AbstractC1346a abstractC1346a = AbstractC1346a.this;
            abstractC1346a.f14725y = null;
            AbstractC1346a.super.setVisibility(this.f14728b);
        }

        @Override // androidx.core.view.InterfaceC1404q0
        public void c(View view) {
            AbstractC1346a.super.setVisibility(0);
            this.f14727a = false;
        }

        public C0187a d(C1402p0 c1402p0, int i10) {
            AbstractC1346a.this.f14725y = c1402p0;
            this.f14728b = i10;
            return this;
        }
    }

    AbstractC1346a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected static int d(int i10, int i11, boolean z10) {
        return z10 ? i10 - i11 : i10 + i11;
    }

    protected int c(View view, int i10, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - i12);
    }

    protected int e(View view, int i10, int i11, int i12, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = i11 + ((i12 - measuredHeight) / 2);
        if (z10) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    public C1402p0 f(int i10, long j10) {
        C1402p0 c1402p0 = this.f14725y;
        if (c1402p0 != null) {
            c1402p0.c();
        }
        if (i10 != 0) {
            C1402p0 c1402p0B = C1382f0.e(this).b(0.0f);
            c1402p0B.f(j10);
            c1402p0B.h(this.f14720q.d(c1402p0B, i10));
            return c1402p0B;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C1402p0 c1402p0B2 = C1382f0.e(this).b(1.0f);
        c1402p0B2.f(j10);
        c1402p0B2.h(this.f14720q.d(c1402p0B2, i10));
        return c1402p0B2;
    }

    public int getAnimatedVisibility() {
        return this.f14725y != null ? this.f14720q.f14728b : getVisibility();
    }

    public int getContentHeight() {
        return this.f14724x;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, p067e.j.f31539a, p067e.a.f31250c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(p067e.j.f31584j, 0));
        typedArrayObtainStyledAttributes.recycle();
        C1348c c1348c = this.f14723w;
        if (c1348c != null) {
            c1348c.H(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f14719A = false;
        }
        if (!this.f14719A) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f14719A = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f14719A = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f14726z = false;
        }
        if (!this.f14726z) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f14726z = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f14726z = false;
        }
        return true;
    }

    public void setContentHeight(int i10) {
        this.f14724x = i10;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            C1402p0 c1402p0 = this.f14725y;
            if (c1402p0 != null) {
                c1402p0.c();
            }
            super.setVisibility(i10);
        }
    }

    AbstractC1346a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14720q = new C0187a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(p067e.a.f31248a, typedValue, true) || typedValue.resourceId == 0) {
            this.f14721u = context;
        } else {
            this.f14721u = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
