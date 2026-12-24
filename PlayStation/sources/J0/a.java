package J0;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.C1371a;
import androidx.core.view.C1382f0;
import java.util.ArrayList;
import java.util.List;
import p145j0.l;
import p355x0.v;
import p355x0.w;
import p355x0.x;

/* JADX INFO: compiled from: ExploreByTouchHelper.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends C1371a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Rect f4097n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final J0.b.a<v> f4098o = new C0058a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final J0.b.InterfaceC0059b<l<v>, v> f4099p = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AccessibilityManager f4104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View f4105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f4106j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f4100d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f4101e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Rect f4102f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f4103g = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f4107k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f4108l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f4109m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: J0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    class C0058a implements J0.b.a<v> {
        C0058a() {
        }

        @Override // J0.b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v vVar, Rect rect) {
            vVar.k(rect);
        }
    }

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    class b implements J0.b.InterfaceC0059b<l<v>, v> {
        b() {
        }

        @Override // J0.b.InterfaceC0059b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public v a(l<v> lVar, int i10) {
            return lVar.m(i10);
        }

        @Override // J0.b.InterfaceC0059b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(l<v> lVar) {
            return lVar.l();
        }
    }

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    private class c extends w {
        c() {
        }

        @Override // p355x0.w
        public v b(int i10) {
            return v.a0(a.this.H(i10));
        }

        @Override // p355x0.w
        public v d(int i10) {
            int i11 = i10 == 2 ? a.this.f4107k : a.this.f4108l;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i11);
        }

        @Override // p355x0.w
        public boolean f(int i10, int i11, Bundle bundle) {
            return a.this.P(i10, i11, bundle);
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f4105i = view;
        this.f4104h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (C1382f0.x(view) == 0) {
            C1382f0.w0(view, 1);
        }
    }

    private static Rect D(View view, int i10, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i10 == 17) {
            rect.set(width, 0, width, height);
        } else if (i10 == 33) {
            rect.set(0, height, width, height);
        } else if (i10 == 66) {
            rect.set(-1, 0, -1, height);
        } else {
            if (i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect.set(0, -1, width, -1);
        }
        return rect;
    }

    private boolean E(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f4105i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f4105i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int F(int i10) {
        if (i10 == 19) {
            return 33;
        }
        if (i10 != 21) {
            return i10 != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean G(int i10, Rect rect) {
        v vVar;
        l<v> lVarY = y();
        int i11 = this.f4108l;
        v vVarG = i11 == Integer.MIN_VALUE ? null : lVarY.g(i11);
        if (i10 == 1 || i10 == 2) {
            vVar = (v) J0.b.d(lVarY, f4099p, f4098o, vVarG, i10, C1382f0.z(this.f4105i) == 1, false);
        } else {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i12 = this.f4108l;
            if (i12 != Integer.MIN_VALUE) {
                z(i12, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                D(this.f4105i, i10, rect2);
            }
            vVar = (v) J0.b.c(lVarY, f4099p, f4098o, vVarG, rect2, i10);
        }
        return T(vVar != null ? lVarY.j(lVarY.i(vVar)) : Integer.MIN_VALUE);
    }

    private boolean Q(int i10, int i11, Bundle bundle) {
        if (i11 == 1) {
            return T(i10);
        }
        if (i11 == 2) {
            return o(i10);
        }
        if (i11 != 64) {
            return i11 != 128 ? J(i10, i11, bundle) : n(i10);
        }
        return S(i10);
    }

    private boolean R(int i10, Bundle bundle) {
        return C1382f0.c0(this.f4105i, i10, bundle);
    }

    private boolean S(int i10) {
        int i11;
        if (!this.f4104h.isEnabled() || !this.f4104h.isTouchExplorationEnabled() || (i11 = this.f4107k) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            n(i11);
        }
        this.f4107k = i10;
        this.f4105i.invalidate();
        U(i10, 32768);
        return true;
    }

    private void V(int i10) {
        int i11 = this.f4109m;
        if (i11 == i10) {
            return;
        }
        this.f4109m = i10;
        U(i10, 128);
        U(i11, 256);
    }

    private boolean n(int i10) {
        if (this.f4107k != i10) {
            return false;
        }
        this.f4107k = Integer.MIN_VALUE;
        this.f4105i.invalidate();
        U(i10, 65536);
        return true;
    }

    private boolean p() {
        int i10 = this.f4108l;
        return i10 != Integer.MIN_VALUE && J(i10, 16, null);
    }

    private AccessibilityEvent q(int i10, int i11) {
        return i10 != -1 ? r(i10, i11) : s(i11);
    }

    private AccessibilityEvent r(int i10, int i11) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        v vVarH = H(i10);
        accessibilityEventObtain.getText().add(vVarH.A());
        accessibilityEventObtain.setContentDescription(vVarH.s());
        accessibilityEventObtain.setScrollable(vVarH.T());
        accessibilityEventObtain.setPassword(vVarH.R());
        accessibilityEventObtain.setEnabled(vVarH.L());
        accessibilityEventObtain.setChecked(vVarH.I());
        L(i10, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(vVarH.o());
        x.c(accessibilityEventObtain, this.f4105i, i10);
        accessibilityEventObtain.setPackageName(this.f4105i.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    private AccessibilityEvent s(int i10) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i10);
        this.f4105i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    private v t(int i10) {
        v vVarY = v.Y();
        vVarY.p0(true);
        vVarY.r0(true);
        vVarY.k0("android.view.View");
        Rect rect = f4097n;
        vVarY.g0(rect);
        vVarY.h0(rect);
        vVarY.A0(this.f4105i);
        N(i10, vVarY);
        if (vVarY.A() == null && vVarY.s() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        vVarY.k(this.f4101e);
        if (this.f4101e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int i11 = vVarY.i();
        if ((i11 & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((i11 & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        vVarY.y0(this.f4105i.getContext().getPackageName());
        vVarY.J0(this.f4105i, i10);
        if (this.f4107k == i10) {
            vVarY.e0(true);
            vVarY.a(128);
        } else {
            vVarY.e0(false);
            vVarY.a(64);
        }
        boolean z10 = this.f4108l == i10;
        if (z10) {
            vVarY.a(2);
        } else if (vVarY.M()) {
            vVarY.a(1);
        }
        vVarY.s0(z10);
        this.f4105i.getLocationOnScreen(this.f4103g);
        vVarY.l(this.f4100d);
        if (this.f4100d.equals(rect)) {
            vVarY.k(this.f4100d);
            if (vVarY.f48720b != -1) {
                v vVarY2 = v.Y();
                for (int i12 = vVarY.f48720b; i12 != -1; i12 = vVarY2.f48720b) {
                    vVarY2.B0(this.f4105i, -1);
                    vVarY2.g0(f4097n);
                    N(i12, vVarY2);
                    vVarY2.k(this.f4101e);
                    Rect rect2 = this.f4100d;
                    Rect rect3 = this.f4101e;
                    rect2.offset(rect3.left, rect3.top);
                }
                vVarY2.c0();
            }
            this.f4100d.offset(this.f4103g[0] - this.f4105i.getScrollX(), this.f4103g[1] - this.f4105i.getScrollY());
        }
        if (this.f4105i.getLocalVisibleRect(this.f4102f)) {
            this.f4102f.offset(this.f4103g[0] - this.f4105i.getScrollX(), this.f4103g[1] - this.f4105i.getScrollY());
            if (this.f4100d.intersect(this.f4102f)) {
                vVarY.h0(this.f4100d);
                if (E(this.f4100d)) {
                    vVarY.P0(true);
                }
            }
        }
        return vVarY;
    }

    private v u() {
        v vVarZ = v.Z(this.f4105i);
        C1382f0.a0(this.f4105i, vVarZ);
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        if (vVarZ.n() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            vVarZ.d(this.f4105i, ((Integer) arrayList.get(i10)).intValue());
        }
        return vVarZ;
    }

    private l<v> y() {
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        l<v> lVar = new l<>();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            lVar.k(arrayList.get(i10).intValue(), t(arrayList.get(i10).intValue()));
        }
        return lVar;
    }

    private void z(int i10, Rect rect) {
        H(i10).k(rect);
    }

    public final int A() {
        return this.f4108l;
    }

    protected abstract int B(float f10, float f11);

    protected abstract void C(List<Integer> list);

    v H(int i10) {
        return i10 == -1 ? u() : t(i10);
    }

    public final void I(boolean z10, int i10, Rect rect) {
        int i11 = this.f4108l;
        if (i11 != Integer.MIN_VALUE) {
            o(i11);
        }
        if (z10) {
            G(i10, rect);
        }
    }

    protected abstract boolean J(int i10, int i11, Bundle bundle);

    protected abstract void N(int i10, v vVar);

    boolean P(int i10, int i11, Bundle bundle) {
        return i10 != -1 ? Q(i10, i11, bundle) : R(i11, bundle);
    }

    public final boolean T(int i10) {
        int i11;
        if ((!this.f4105i.isFocused() && !this.f4105i.requestFocus()) || (i11 = this.f4108l) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            o(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.f4108l = i10;
        O(i10, true);
        U(i10, 8);
        return true;
    }

    public final boolean U(int i10, int i11) {
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f4104h.isEnabled() || (parent = this.f4105i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f4105i, q(i10, i11));
    }

    @Override // androidx.core.view.C1371a
    public w b(View view) {
        if (this.f4106j == null) {
            this.f4106j = new c();
        }
        return this.f4106j;
    }

    @Override // androidx.core.view.C1371a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        K(accessibilityEvent);
    }

    @Override // androidx.core.view.C1371a
    public void g(View view, v vVar) {
        super.g(view, vVar);
        M(vVar);
    }

    public final boolean o(int i10) {
        if (this.f4108l != i10) {
            return false;
        }
        this.f4108l = Integer.MIN_VALUE;
        O(i10, false);
        U(i10, 8);
        return true;
    }

    public final boolean v(MotionEvent motionEvent) {
        if (!this.f4104h.isEnabled() || !this.f4104h.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iB = B(motionEvent.getX(), motionEvent.getY());
            V(iB);
            return iB != Integer.MIN_VALUE;
        }
        if (action != 10 || this.f4109m == Integer.MIN_VALUE) {
            return false;
        }
        V(Integer.MIN_VALUE);
        return true;
    }

    public final boolean w(KeyEvent keyEvent) {
        int i10 = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 61) {
            if (keyEvent.hasNoModifiers()) {
                return G(2, null);
            }
            if (keyEvent.hasModifiers(1)) {
                return G(1, null);
            }
            return false;
        }
        if (keyCode != 66) {
            switch (keyCode) {
                case 19:
                case 20:
                case 21:
                case 22:
                    if (!keyEvent.hasNoModifiers()) {
                        return false;
                    }
                    int iF = F(keyCode);
                    int repeatCount = keyEvent.getRepeatCount() + 1;
                    boolean z10 = false;
                    while (i10 < repeatCount && G(iF, null)) {
                        i10++;
                        z10 = true;
                    }
                    return z10;
                case 23:
                    break;
                default:
                    return false;
            }
        }
        if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
            return false;
        }
        p();
        return true;
    }

    public final int x() {
        return this.f4107k;
    }

    protected void K(AccessibilityEvent accessibilityEvent) {
    }

    protected void M(v vVar) {
    }

    protected void L(int i10, AccessibilityEvent accessibilityEvent) {
    }

    protected void O(int i10, boolean z10) {
    }
}
