package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.view.C1402p0;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: DropDownListView.java */
/* JADX INFO: loaded from: classes.dex */
class P extends ListView {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f14425A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f14426B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f14427C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private C1402p0 f14428D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private androidx.core.widget.f f14429E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    f f14430F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Rect f14431q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f14432u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f14433v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f14434w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f14435x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f14436y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private d f14437z;

    /* JADX INFO: compiled from: DropDownListView.java */
    static class a {
        static void a(View view, float f10, float f11) {
            view.drawableHotspotChanged(f10, f11);
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Method f14438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f14439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Method f14440c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static boolean f14441d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Boolean.TYPE;
                Class cls3 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
                f14438a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f14439b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f14440c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f14441d = true;
            } catch (NoSuchMethodException e10) {
                e10.printStackTrace();
            }
        }

        static boolean a() {
            return f14441d;
        }

        @SuppressLint({"BanUncheckedReflection"})
        static void b(P p10, int i10, View view) {
            try {
                f14438a.invoke(p10, Integer.valueOf(i10), view, Boolean.FALSE, -1, -1);
                f14439b.invoke(p10, Integer.valueOf(i10));
                f14440c.invoke(p10, Integer.valueOf(i10));
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
            } catch (InvocationTargetException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    static class c {
        static boolean a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        static void b(AbsListView absListView, boolean z10) {
            absListView.setSelectedChildViewEnabled(z10);
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    private static class d extends p099g.a {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f14442u;

        d(Drawable drawable) {
            super(drawable);
            this.f14442u = true;
        }

        void b(boolean z10) {
            this.f14442u = z10;
        }

        @Override // p099g.a, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f14442u) {
                super.draw(canvas);
            }
        }

        @Override // p099g.a, android.graphics.drawable.Drawable
        public void setHotspot(float f10, float f11) {
            if (this.f14442u) {
                super.setHotspot(f10, f11);
            }
        }

        @Override // p099g.a, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i10, int i11, int i12, int i13) {
            if (this.f14442u) {
                super.setHotspotBounds(i10, i11, i12, i13);
            }
        }

        @Override // p099g.a, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f14442u) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // p099g.a, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z10, boolean z11) {
            if (this.f14442u) {
                return super.setVisible(z10, z11);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Field f14443a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                e10.printStackTrace();
            }
            f14443a = declaredField;
        }

        static boolean a(AbsListView absListView) {
            Field field = f14443a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
                return false;
            }
        }

        static void b(AbsListView absListView, boolean z10) {
            Field field = f14443a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z10));
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    private class f implements Runnable {
        f() {
        }

        public void a() {
            P p10 = P.this;
            p10.f14430F = null;
            p10.removeCallbacks(this);
        }

        public void b() {
            P.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            P p10 = P.this;
            p10.f14430F = null;
            p10.drawableStateChanged();
        }
    }

    P(Context context, boolean z10) {
        super(context, null, p067e.a.f31233B);
        this.f14431q = new Rect();
        this.f14432u = 0;
        this.f14433v = 0;
        this.f14434w = 0;
        this.f14435x = 0;
        this.f14426B = z10;
        setCacheColorHint(0);
    }

    private void a() {
        this.f14427C = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f14436y - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        C1402p0 c1402p0 = this.f14428D;
        if (c1402p0 != null) {
            c1402p0.c();
            this.f14428D = null;
        }
    }

    private void b(View view, int i10) {
        performItemClick(view, i10, getItemIdAtPosition(i10));
    }

    private void c(Canvas canvas) {
        Drawable selector;
        if (this.f14431q.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f14431q);
        selector.draw(canvas);
    }

    private void f(int i10, View view) {
        Rect rect = this.f14431q;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f14432u;
        rect.top -= this.f14433v;
        rect.right += this.f14434w;
        rect.bottom += this.f14435x;
        boolean zJ = j();
        if (view.isEnabled() != zJ) {
            k(!zJ);
            if (i10 != -1) {
                refreshDrawableState();
            }
        }
    }

    private void g(int i10, View view) {
        Drawable selector = getSelector();
        boolean z10 = (selector == null || i10 == -1) ? false : true;
        if (z10) {
            selector.setVisible(false, false);
        }
        f(i10, view);
        if (z10) {
            Rect rect = this.f14431q;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            androidx.core.graphics.drawable.a.k(selector, fExactCenterX, fExactCenterY);
        }
    }

    private void h(int i10, View view, float f10, float f11) {
        g(i10, view);
        Drawable selector = getSelector();
        if (selector == null || i10 == -1) {
            return;
        }
        androidx.core.graphics.drawable.a.k(selector, f10, f11);
    }

    private void i(View view, int i10, float f10, float f11) {
        View childAt;
        this.f14427C = true;
        a.a(this, f10, f11);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i11 = this.f14436y;
        if (i11 != -1 && (childAt = getChildAt(i11 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f14436y = i10;
        a.a(view, f10 - view.getLeft(), f11 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        h(i10, view, f10, f11);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    private boolean j() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this) : e.a(this);
    }

    private void k(boolean z10) {
        if (Build.VERSION.SDK_INT >= 33) {
            c.b(this, z10);
        } else {
            e.b(this, z10);
        }
    }

    private boolean l() {
        return this.f14427C;
    }

    private void m() {
        Drawable selector = getSelector();
        if (selector != null && l() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    private void setSelectorEnabled(boolean z10) {
        d dVar = this.f14437z;
        if (dVar != null) {
            dVar.b(z10);
        }
    }

    public int d(int i10, int i11, int i12, int i13, int i14) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        View view = null;
        while (i15 < count) {
            int itemViewType = adapter.getItemViewType(i15);
            if (itemViewType != i16) {
                view = null;
                i16 = itemViewType;
            }
            view = adapter.getView(i15, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i18 = layoutParams.height;
            view.measure(i10, i18 > 0 ? View.MeasureSpec.makeMeasureSpec(i18, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i15 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i13) {
                return (i14 < 0 || i15 <= i14 || i17 <= 0 || measuredHeight == i13) ? i13 : i17;
            }
            if (i14 >= 0 && i15 >= i14) {
                i17 = measuredHeight;
            }
            i15++;
        }
        return measuredHeight;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f14430F != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        m();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    public boolean e(MotionEvent motionEvent, int i10) {
        boolean z10;
        boolean z11;
        androidx.core.widget.f fVar;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z10 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z10 = true;
                    z11 = false;
                } else {
                    z11 = false;
                    z10 = false;
                }
                if (z10 || z11) {
                    a();
                }
                if (z10) {
                    if (this.f14429E == null) {
                        this.f14429E = new androidx.core.widget.f(this);
                    }
                    this.f14429E.m(true);
                    this.f14429E.onTouch(this, motionEvent);
                } else {
                    fVar = this.f14429E;
                    if (fVar != null) {
                        fVar.m(false);
                    }
                }
                return z10;
            }
            z10 = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        if (iFindPointerIndex < 0) {
            z11 = false;
            z10 = false;
        } else {
            int x10 = (int) motionEvent.getX(iFindPointerIndex);
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x10, y10);
            if (iPointToPosition == -1) {
                z11 = true;
            } else {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                i(childAt, iPointToPosition, x10, y10);
                if (actionMasked == 1) {
                    b(childAt, iPointToPosition);
                }
                z10 = true;
                z11 = false;
            }
        }
        if (z10) {
            a();
        } else {
            a();
        }
        if (z10) {
            if (this.f14429E == null) {
                this.f14429E = new androidx.core.widget.f(this);
            }
            this.f14429E.m(true);
            this.f14429E.onTouch(this, motionEvent);
        } else {
            fVar = this.f14429E;
            if (fVar != null) {
                fVar.m(false);
            }
        }
        return z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f14426B || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f14426B || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f14426B || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f14426B && this.f14425A) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f14430F = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i10 = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f14430F == null) {
            f fVar = new f();
            this.f14430F = fVar;
            fVar.b();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i10 < 30 || !b.a()) {
                        setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                    } else {
                        b.b(this, iPointToPosition, childAt);
                    }
                }
                m();
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f14436y = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f14430F;
        if (fVar != null) {
            fVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }

    void setListSelectionHidden(boolean z10) {
        this.f14425A = z10;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar = drawable != null ? new d(drawable) : null;
        this.f14437z = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f14432u = rect.left;
        this.f14433v = rect.top;
        this.f14434w = rect.right;
        this.f14435x = rect.bottom;
    }
}
