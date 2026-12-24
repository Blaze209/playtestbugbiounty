package com.facebook.react.views.scroll;

import K6.o;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.OverScroller;
import androidx.core.view.C1382f0;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.C1941a;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.C1960j0;
import com.facebook.react.uimanager.EnumC1952f0;
import com.facebook.react.uimanager.InterfaceC1958i0;
import com.facebook.react.uimanager.InterfaceC1968n0;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.W;
import com.facebook.react.uimanager.Y;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ReactHorizontalScrollView.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends HorizontalScrollView implements InterfaceC1958i0, ViewGroup.OnHierarchyChangeListener, View.OnLayoutChangeListener, InterfaceC1968n0, i.c, i.e, i.a, i.b, i.d {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static boolean f25696f0 = false;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static String f25697g0 = "e";

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static int f25698h0 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static Field f25699i0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static boolean f25700j0 = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private o f25701A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f25702B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f25703C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Runnable f25704D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f25705E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f25706F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f25707G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private String f25708H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Drawable f25709I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f25710J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f25711K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f25712L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private List<Integer> f25713M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f25714N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f25715O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f25716P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f25717Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f25718R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f25719S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private C0 f25720T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final i.h f25721U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final ValueAnimator f25722V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private EnumC1952f0 f25723W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private long f25724a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f25725b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private View f25726c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private com.facebook.react.views.scroll.b f25727d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final Rect f25728e0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f25729q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final c f25730u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final OverScroller f25731v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final l f25732w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Rect f25733x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f25734y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Rect f25735z;

    /* JADX INFO: compiled from: ReactHorizontalScrollView.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f25736q = false;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f25737u = 0;

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeAnimatedModule nativeAnimatedModule;
            if (e.this.f25734y) {
                e.this.f25734y = false;
                this.f25737u = 0;
                C1382f0.g0(e.this, this, 20L);
                return;
            }
            i.s(e.this);
            int i10 = this.f25737u + 1;
            this.f25737u = i10;
            if (i10 < 3) {
                if (e.this.f25703C && !this.f25736q) {
                    this.f25736q = true;
                    e.this.s(0);
                }
                C1382f0.g0(e.this, this, 20L);
                return;
            }
            e.this.f25704D = null;
            if (e.this.f25707G) {
                i.j(e.this);
            }
            ReactContext reactContext = (ReactContext) e.this.getContext();
            if (reactContext != null && (nativeAnimatedModule = (NativeAnimatedModule) reactContext.getNativeModule(NativeAnimatedModule.class)) != null) {
                nativeAnimatedModule.userDrivenScrollEnded(e.this.getId());
            }
            e.this.n();
        }
    }

    /* JADX INFO: compiled from: ReactHorizontalScrollView.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25739a;

        static {
            int[] iArr = new int[o.values().length];
            f25739a = iArr;
            try {
                iArr[o.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25739a[o.SCROLL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25739a[o.VISIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public e(Context context, com.facebook.react.views.scroll.a aVar) {
        super(context);
        this.f25729q = f25698h0;
        this.f25730u = new c();
        this.f25732w = new l();
        this.f25733x = new Rect();
        this.f25701A = o.SCROLL;
        this.f25703C = false;
        this.f25706F = true;
        this.f25710J = 0;
        this.f25711K = false;
        this.f25712L = 0;
        this.f25714N = true;
        this.f25715O = true;
        this.f25716P = 0;
        this.f25717Q = false;
        this.f25718R = -1;
        this.f25719S = -1;
        this.f25720T = null;
        this.f25722V = ObjectAnimator.ofInt(this, "scrollX", 0, 0);
        this.f25723W = EnumC1952f0.AUTO;
        this.f25724a0 = 0L;
        this.f25725b0 = 0;
        this.f25728e0 = new Rect();
        C1382f0.n0(this, new g());
        this.f25731v = getOverScrollerFromParent();
        this.f25721U = new i.h();
        setOnHierarchyChangeListener(this);
        setClipChildren(false);
    }

    private boolean B() {
        return false;
    }

    private boolean C(View view) {
        return v(view) == 0;
    }

    private int D(int i10) {
        int iMax = Math.max(0, computeHorizontalScrollRange() - getWidth());
        if (getFlingAnimator() == this.f25722V) {
            return i.p(this, i10, 0, iMax, 0).x;
        }
        return t(i10) + i.m(this, getScrollX(), getReactScrollViewScrollState().getFinalAnimatedPositionScroll().x, i10);
    }

    private void E(int i10, int i11) {
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().cancel();
        }
        OverScroller overScroller = this.f25731v;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        int currX = this.f25731v.getCurrX();
        boolean zComputeScrollOffset = this.f25731v.computeScrollOffset();
        this.f25731v.forceFinished(true);
        if (!zComputeScrollOffset) {
            scrollTo(i10 + (this.f25731v.getCurrX() - currX), getScrollY());
            return;
        }
        this.f25731v.fling(i10, getScrollY(), (int) (this.f25731v.getCurrVelocity() * Math.signum(this.f25731v.getFinalX() - this.f25731v.getStartX())), 0, 0, i11, 0, 0);
    }

    private void F(View view) {
        int iV = v(view);
        if (iV != 0) {
            scrollBy(iV, 0);
        }
    }

    private void H(int i10, int i11) {
        if (f25696f0) {
            M4.a.u(f25697g0, "setPendingContentOffsets[%d] x %d y %d", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11));
        }
        if (y()) {
            this.f25718R = -1;
            this.f25719S = -1;
        } else {
            this.f25718R = i10;
            this.f25719S = i11;
        }
    }

    private void I(int i10) {
        if (f25696f0) {
            M4.a.t(f25697g0, "smoothScrollAndSnap[%d] velocity %d", Integer.valueOf(getId()), Integer.valueOf(i10));
        }
        double snapInterval = getSnapInterval();
        double dM = i.m(this, getScrollX(), getReactScrollViewScrollState().getFinalAnimatedPositionScroll().x, i10);
        double D10 = D(i10);
        double d10 = dM / snapInterval;
        int iFloor = (int) Math.floor(d10);
        int iCeil = (int) Math.ceil(d10);
        int iRound = (int) Math.round(d10);
        int iRound2 = (int) Math.round(D10 / snapInterval);
        if (i10 > 0 && iCeil == iFloor) {
            iCeil++;
        } else if (i10 < 0 && iFloor == iCeil) {
            iFloor--;
        }
        if (i10 > 0 && iRound < iCeil && iRound2 > iFloor) {
            iRound = iCeil;
        } else if (i10 < 0 && iRound > iFloor && iRound2 < iCeil) {
            iRound = iFloor;
        }
        double d11 = ((double) iRound) * snapInterval;
        if (d11 != dM) {
            this.f25734y = true;
            c((int) d11, getScrollY());
        }
    }

    private void J(int i10) {
        if (f25696f0) {
            M4.a.t(f25697g0, "smoothScrollToNextPage[%d] direction %d", Integer.valueOf(getId()), Integer.valueOf(i10));
        }
        int width = getWidth();
        int scrollX = getScrollX();
        int i11 = scrollX / width;
        if (scrollX % width != 0) {
            i11++;
        }
        int i12 = i10 == 17 ? i11 - 1 : i11 + 1;
        if (i12 < 0) {
            i12 = 0;
        }
        c(i12 * width, getScrollY());
        x(0, 0);
    }

    private View getContentView() {
        return getChildAt(0);
    }

    private OverScroller getOverScrollerFromParent() {
        if (!f25700j0) {
            f25700j0 = true;
            try {
                Field declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
                f25699i0 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                M4.a.J(f25697g0, "Failed to get mScroller field for HorizontalScrollView! This app will exhibit the bounce-back scrolling bug :(");
            }
        }
        Field field = f25699i0;
        OverScroller overScroller = null;
        if (field != null) {
            try {
                Object obj = field.get(this);
                if (obj instanceof OverScroller) {
                    overScroller = (OverScroller) obj;
                } else {
                    M4.a.J(f25697g0, "Failed to cast mScroller field in HorizontalScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :(");
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Failed to get mScroller from HorizontalScrollView!", e10);
            }
        }
        return overScroller;
    }

    private int getSnapInterval() {
        int i10 = this.f25712L;
        return i10 != 0 ? i10 : getWidth();
    }

    private void l(int i10, int i11, int i12, int i13) {
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().end();
        }
        int i14 = i11 - i10;
        int scrollX = i14 - (i13 - getScrollX());
        scrollTo(scrollX, getScrollY());
        E(scrollX, i14 - getWidth());
    }

    private void m() {
        Runnable runnable = this.f25704D;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f25704D = null;
            getFlingAnimator().cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        if (B()) {
            p009a6.a.c(null);
            p009a6.a.c(this.f25708H);
            throw null;
        }
    }

    private void o() {
        if (B()) {
            p009a6.a.c(null);
            p009a6.a.c(this.f25708H);
            throw null;
        }
    }

    private static HorizontalScrollView p(View view, MotionEvent motionEvent) {
        return q(view, motionEvent, true);
    }

    private static HorizontalScrollView q(View view, MotionEvent motionEvent, boolean z10) {
        if (view == null) {
            return null;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return null;
        }
        if (!z10 && (view instanceof HorizontalScrollView) && C1382f0.S(view) && (view instanceof e) && ((e) view).f25706F) {
            return (HorizontalScrollView) view;
        }
        if (view instanceof ViewGroup) {
            int i10 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i10 >= viewGroup.getChildCount()) {
                    break;
                }
                HorizontalScrollView horizontalScrollViewQ = q(viewGroup.getChildAt(i10), motionEvent, false);
                if (horizontalScrollViewQ != null) {
                    return horizontalScrollViewQ;
                }
                i10++;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(int i10) {
        int i11;
        int iMin;
        int iMax;
        int iIntValue;
        OverScroller overScroller;
        if (f25696f0) {
            M4.a.t(f25697g0, "smoothScrollAndSnap[%d] velocityX %d", Integer.valueOf(getId()), Integer.valueOf(i10));
        }
        if (getChildCount() <= 0) {
            return;
        }
        if (this.f25712L == 0 && this.f25713M == null && this.f25716P == 0) {
            I(i10);
            return;
        }
        boolean z10 = getFlingAnimator() != this.f25722V;
        int iMax2 = Math.max(0, computeHorizontalScrollRange() - getWidth());
        int iD = D(i10);
        if (this.f25711K) {
            iD = getScrollX();
        }
        int width = (getWidth() - C1382f0.E(this)) - C1382f0.D(this);
        if (getLayoutDirection() == 1) {
            iD = iMax2 - iD;
            i11 = -i10;
        } else {
            i11 = i10;
        }
        List<Integer> list = this.f25713M;
        if (list == null || list.isEmpty()) {
            int i12 = this.f25716P;
            if (i12 != 0) {
                int i13 = this.f25712L;
                if (i13 > 0) {
                    double d10 = ((double) iD) / ((double) i13);
                    double dFloor = Math.floor(d10);
                    int i14 = this.f25712L;
                    int iMax3 = Math.max(u(i12, (int) (dFloor * ((double) i14)), i14, width), 0);
                    int i15 = this.f25716P;
                    double dCeil = Math.ceil(d10);
                    int i16 = this.f25712L;
                    iMin = Math.min(u(i15, (int) (dCeil * ((double) i16)), i16, width), iMax2);
                    iMax2 = iMax2;
                    iMax = iMax3;
                    iIntValue = 0;
                } else {
                    ViewGroup viewGroup = (ViewGroup) getContentView();
                    int iMin2 = iMax2;
                    int i17 = iMin2;
                    int i18 = 0;
                    int iMax4 = 0;
                    for (int i19 = 0; i19 < viewGroup.getChildCount(); i19++) {
                        View childAt = viewGroup.getChildAt(i19);
                        int iU = u(this.f25716P, childAt.getLeft(), childAt.getWidth(), width);
                        if (iU <= iD && iD - iU < iD - i18) {
                            i18 = iU;
                        }
                        if (iU >= iD && iU - iD < i17 - iD) {
                            i17 = iU;
                        }
                        iMin2 = Math.min(iMin2, iU);
                        iMax4 = Math.max(iMax4, iU);
                    }
                    iMax = Math.max(i18, iMin2);
                    iMin = Math.min(i17, iMax4);
                }
            } else {
                double snapInterval = getSnapInterval();
                double d11 = ((double) iD) / snapInterval;
                int iFloor = (int) (Math.floor(d11) * snapInterval);
                iMin = Math.min((int) (Math.ceil(d11) * snapInterval), iMax2);
                iMax = iFloor;
            }
            iIntValue = 0;
        } else {
            iIntValue = this.f25713M.get(0).intValue();
            List<Integer> list2 = this.f25713M;
            iMax2 = list2.get(list2.size() - 1).intValue();
            iMin = iMax2;
            iMax = 0;
            for (int i20 = 0; i20 < this.f25713M.size(); i20++) {
                int iIntValue2 = this.f25713M.get(i20).intValue();
                if (iIntValue2 <= iD && iD - iIntValue2 < iD - iMax) {
                    iMax = iIntValue2;
                }
                if (iIntValue2 >= iD && iIntValue2 - iD < iMin - iD) {
                    iMin = iIntValue2;
                }
            }
        }
        int i21 = iD - iMax;
        int i22 = iMin - iD;
        int i23 = Math.abs(i21) < Math.abs(i22) ? iMax : iMin;
        int scrollX = getScrollX();
        if (getLayoutDirection() == 1) {
            scrollX = iMax2 - scrollX;
        }
        if (this.f25715O || iD < iMax2) {
            if (this.f25714N || iD > iIntValue) {
                if (i11 > 0) {
                    if (!z10) {
                        i11 += (int) (((double) i22) * 10.0d);
                    }
                    iD = iMin;
                } else if (i11 < 0) {
                    if (!z10) {
                        i11 -= (int) (((double) i21) * 10.0d);
                    }
                    iD = iMax;
                } else {
                    iD = i23;
                }
            } else if (scrollX > iIntValue) {
                iD = iIntValue;
            }
        } else if (scrollX < iMax2) {
            iD = iMax2;
        }
        int iMin3 = Math.min(Math.max(0, iD), iMax2);
        if (getLayoutDirection() == 1) {
            iMin3 = iMax2 - iMin3;
            i11 = -i11;
        }
        int i24 = iMin3;
        if (z10 || (overScroller = this.f25731v) == null) {
            c(i24, getScrollY());
            return;
        }
        this.f25734y = true;
        overScroller.fling(getScrollX(), getScrollY(), i11 != 0 ? i11 : i24 - getScrollX(), 0, i24, i24, 0, 0, (i24 == 0 || i24 == iMax2) ? width / 2 : 0, 0);
        postInvalidateOnAnimation();
    }

    private int u(int i10, int i11, int i12, int i13) {
        int i14;
        if (i10 == 1) {
            return i11;
        }
        if (i10 == 2) {
            i14 = (i13 - i12) / 2;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("Invalid SnapToAlignment value: " + this.f25716P);
            }
            i14 = i13 - i12;
        }
        return i11 - i14;
    }

    private int v(View view) {
        view.getDrawingRect(this.f25728e0);
        offsetDescendantRectToMyCoords(view, this.f25728e0);
        return computeScrollDeltaToGetChildRectOnScreen(this.f25728e0);
    }

    private void x(int i10, int i11) {
        if (f25696f0) {
            M4.a.u(f25697g0, "handlePostTouchScrolling[%d] velocityX %d velocityY %d", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11));
        }
        if (this.f25704D != null) {
            return;
        }
        if (this.f25707G) {
            i.i(this, i10, i11);
        }
        this.f25734y = false;
        a aVar = new a();
        this.f25704D = aVar;
        C1382f0.g0(this, aVar, 20L);
    }

    private boolean y() {
        View contentView = getContentView();
        return (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) ? false : true;
    }

    private boolean z(View view) {
        int iV = v(view);
        view.getDrawingRect(this.f25728e0);
        return iV != 0 && Math.abs(iV) < this.f25728e0.width() / 2;
    }

    public boolean A(View view) {
        int iV = v(view);
        view.getDrawingRect(this.f25728e0);
        return iV != 0 && Math.abs(iV) < this.f25728e0.width();
    }

    public void G(float f10, int i10) {
        C1941a.r(this, K6.d.values()[i10], Float.isNaN(f10) ? null : new LengthPercentage(C1950e0.f(f10), W.POINT));
    }

    @Override // com.facebook.react.views.scroll.i.a
    public void a(int i10, int i11) {
        this.f25722V.cancel();
        int iL = i.l(getContext());
        this.f25722V.setDuration(iL).setIntValues(i10, i11);
        this.f25722V.start();
        if (this.f25707G) {
            i.i(this, iL > 0 ? (i11 - i10) / iL : 0, 0);
            i.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        if (!this.f25703C || this.f25717Q) {
            super.addFocusables(arrayList, i10, i11);
            return;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        super.addFocusables(arrayList2, i10, i11);
        for (View view : arrayList2) {
            if (C(view) || A(view) || view.isFocused()) {
                arrayList.add(view);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView
    public boolean arrowScroll(int i10) {
        if (!this.f25703C) {
            return super.arrowScroll(i10);
        }
        boolean z10 = true;
        this.f25717Q = true;
        if (getChildCount() > 0) {
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus(), i10);
            View contentView = getContentView();
            if (contentView == null || viewFindNextFocus == null || viewFindNextFocus.getParent() != contentView) {
                J(i10);
            } else {
                if (!C(viewFindNextFocus) && !z(viewFindNextFocus)) {
                    J(i10);
                }
                viewFindNextFocus.requestFocus();
            }
        } else {
            z10 = false;
        }
        this.f25717Q = false;
        return z10;
    }

    @Override // com.facebook.react.views.scroll.i.d
    public void b(int i10, int i11) {
        scrollTo(i10, i11);
        E(i10, Integer.MAX_VALUE);
    }

    @Override // com.facebook.react.views.scroll.i.d
    public void c(int i10, int i11) {
        i.r(this, i10, i11);
        H(i10, i11);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        return this.f25706F && super.canScrollHorizontally(i10);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (EnumC1952f0.e(this.f25723W)) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void draw(Canvas canvas) {
        if (this.f25710J != 0) {
            View contentView = getContentView();
            if (this.f25709I != null && contentView != null && contentView.getRight() < getWidth()) {
                this.f25709I.setBounds(contentView.getRight(), 0, getWidth(), getHeight());
                this.f25709I.draw(canvas);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.HorizontalScrollView
    public boolean executeKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.f25706F || !(keyCode == 21 || keyCode == 22)) {
            return super.executeKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView
    public void fling(int i10) {
        if (f25696f0) {
            M4.a.t(f25697g0, "fling[%d] velocityX %d", Integer.valueOf(getId()), Integer.valueOf(i10));
        }
        if (Build.VERSION.SDK_INT == 28) {
            i10 = (int) (Math.abs(i10) * Math.signum(this.f25730u.getXFlingVelocity()));
        }
        if (this.f25703C) {
            s(i10);
        } else if (this.f25731v != null) {
            this.f25731v.fling(getScrollX(), getScrollY(), i10, 0, 0, Integer.MAX_VALUE, 0, 0, ((getWidth() - C1382f0.E(this)) - C1382f0.D(this)) / 2, 0);
            C1382f0.e0(this);
        } else {
            super.fling(i10);
        }
        x(i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean getChildVisibleRect(View view, Rect rect, Point point) {
        return super.getChildVisibleRect(view, rect, point);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1958i0
    public void getClippingRect(Rect rect) {
        rect.set((Rect) p009a6.a.c(this.f25735z));
    }

    @Override // com.facebook.react.views.scroll.i.a
    public ValueAnimator getFlingAnimator() {
        return this.f25722V;
    }

    @Override // com.facebook.react.views.scroll.i.b
    public long getLastScrollDispatchTime() {
        return this.f25724a0;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1966m0
    public String getOverflow() {
        int i10 = b.f25739a[this.f25701A.ordinal()];
        if (i10 == 1) {
            return "hidden";
        }
        if (i10 == 2) {
            return "scroll";
        }
        if (i10 != 3) {
            return null;
        }
        return "visible";
    }

    @Override // com.facebook.react.uimanager.InterfaceC1968n0
    public Rect getOverflowInset() {
        return this.f25733x;
    }

    public EnumC1952f0 getPointerEvents() {
        return this.f25723W;
    }

    @Override // com.facebook.react.views.scroll.i.c
    public i.h getReactScrollViewScrollState() {
        return this.f25721U;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1958i0
    public boolean getRemoveClippedSubviews() {
        return this.f25705E;
    }

    public boolean getScrollEnabled() {
        return this.f25706F;
    }

    @Override // com.facebook.react.views.scroll.i.b
    public int getScrollEventThrottle() {
        return this.f25725b0;
    }

    @Override // com.facebook.react.views.scroll.i.e
    public C0 getStateWrapper() {
        return this.f25720T;
    }

    public void k() {
        OverScroller overScroller = this.f25731v;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        this.f25731v.abortAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f25705E) {
            updateClippingRect();
        }
        com.facebook.react.views.scroll.b bVar = this.f25727d0;
        if (bVar != null) {
            bVar.f();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        this.f25726c0 = view2;
        view2.addOnLayoutChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        View view3 = this.f25726c0;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
        }
        this.f25726c0 = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.facebook.react.views.scroll.b bVar = this.f25727d0;
        if (bVar != null) {
            bVar.g();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f25701A != o.VISIBLE) {
            C1941a.a(this, canvas);
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f25706F) {
            return false;
        }
        if (motionEvent.getAction() == 0 && p(this, motionEvent) != null) {
            return false;
        }
        if (!EnumC1952f0.e(this.f25723W)) {
            return true;
        }
        try {
            if (super.onInterceptTouchEvent(motionEvent)) {
                w(motionEvent);
                return true;
            }
        } catch (IllegalArgumentException e10) {
            M4.a.K("ReactNative", "Error intercepting touch event.", e10);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        OverScroller overScroller;
        if (f25696f0) {
            M4.a.v(f25697g0, "onLayout[%d] l %d t %d r %d b %d", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
        }
        int i14 = this.f25729q;
        if (i14 != f25698h0 && (overScroller = this.f25731v) != null && i14 != overScroller.getFinalX() && !this.f25731v.isFinished()) {
            if (f25696f0) {
                M4.a.t(f25697g0, "onLayout[%d] scroll hack enabled: reset to previous scrollX position of %d", Integer.valueOf(getId()), Integer.valueOf(this.f25729q));
            }
            OverScroller overScroller2 = this.f25731v;
            overScroller2.startScroll(this.f25729q, overScroller2.getFinalY(), 0, 0);
            this.f25731v.forceFinished(true);
            this.f25729q = f25698h0;
        }
        if (y()) {
            int scrollX = this.f25718R;
            if (scrollX == -1) {
                scrollX = getScrollX();
            }
            int scrollY = this.f25719S;
            if (scrollY == -1) {
                scrollY = getScrollY();
            }
            scrollTo(scrollX, scrollY);
        }
        i.c(this);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (this.f25726c0 == null) {
            return;
        }
        if (view.getLayoutDirection() == 1) {
            l(i10, i12, i14, i16);
        } else {
            com.facebook.react.views.scroll.b bVar = this.f25727d0;
            if (bVar != null) {
                bVar.h();
            }
        }
        i.b(this);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        OverScroller overScroller;
        Y.a(i10, i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (f25696f0) {
            M4.a.u(f25697g0, "onMeasure[%d] measured width: %d measured height: %d", Integer.valueOf(getId()), Integer.valueOf(size), Integer.valueOf(size2));
        }
        boolean z10 = getMeasuredHeight() != size2;
        setMeasuredDimension(size, size2);
        if (!z10 || (overScroller = this.f25731v) == null) {
            return;
        }
        this.f25729q = overScroller.getCurrX();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        int iMax;
        if (f25696f0) {
            M4.a.v(f25697g0, "onOverScrolled[%d] scrollX %d scrollY %d clampedX %b clampedY %b", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10), Boolean.valueOf(z11));
        }
        OverScroller overScroller = this.f25731v;
        if (overScroller != null && !overScroller.isFinished() && this.f25731v.getCurrX() != this.f25731v.getFinalX() && i10 >= (iMax = Math.max(computeHorizontalScrollRange() - getWidth(), 0))) {
            this.f25731v.abortAnimation();
            i10 = iMax;
        }
        super.onOverScrolled(i10, i11, z10, z11);
    }

    @Override // android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        if (f25696f0) {
            M4.a.v(f25697g0, "onScrollChanged[%d] x %d y %d oldx %d oldy %d", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
        }
        X6.a.c(0L, "ReactHorizontalScrollView.onScrollChanged");
        try {
            super.onScrollChanged(i10, i11, i12, i13);
            this.f25734y = true;
            if (this.f25730u.c(i10, i11)) {
                if (this.f25705E) {
                    updateClippingRect();
                }
                i.u(this, this.f25730u.getXFlingVelocity(), this.f25730u.getYFlingVelocity());
            }
        } finally {
            X6.a.i(0L);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f25705E) {
            updateClippingRect();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f25706F || !EnumC1952f0.d(this.f25723W)) {
            return false;
        }
        this.f25732w.a(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 && this.f25702B) {
            i.s(this);
            float xVelocity = this.f25732w.getXVelocity();
            float yVelocity = this.f25732w.getYVelocity();
            i.e(this, xVelocity, yVelocity);
            com.facebook.react.uimanager.events.k.a(this, motionEvent);
            this.f25702B = false;
            x(Math.round(xVelocity), Math.round(yVelocity));
        }
        if (actionMasked == 0) {
            m();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.HorizontalScrollView
    public boolean pageScroll(int i10) {
        boolean zPageScroll = super.pageScroll(i10);
        if (this.f25703C && zPageScroll) {
            x(0, 0);
        }
        return zPageScroll;
    }

    public void r() {
        awakenScrollBars();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (view2 != null && !this.f25703C) {
            F(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void scrollTo(int i10, int i11) {
        if (f25696f0) {
            M4.a.u(f25697g0, "scrollTo[%d] x %d y %d", Integer.valueOf(getId()), Integer.valueOf(i10), Integer.valueOf(i11));
        }
        super.scrollTo(i10, i11);
        i.s(this);
        H(i10, i11);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C1941a.o(this, Integer.valueOf(i10));
    }

    public void setBorderRadius(float f10) {
        G(f10, K6.d.BORDER_RADIUS.ordinal());
    }

    public void setBorderStyle(String str) {
        C1941a.s(this, str == null ? null : K6.f.d(str));
    }

    public void setDecelerationRate(float f10) {
        getReactScrollViewScrollState().h(f10);
        OverScroller overScroller = this.f25731v;
        if (overScroller != null) {
            overScroller.setFriction(1.0f - f10);
        }
    }

    public void setDisableIntervalMomentum(boolean z10) {
        this.f25711K = z10;
    }

    public void setEndFillColor(int i10) {
        if (i10 != this.f25710J) {
            this.f25710J = i10;
            this.f25709I = new ColorDrawable(this.f25710J);
        }
    }

    @Override // com.facebook.react.views.scroll.i.b
    public void setLastScrollDispatchTime(long j10) {
        this.f25724a0 = j10;
    }

    public void setMaintainVisibleContentPosition(com.facebook.react.views.scroll.b.C0319b c0319b) {
        com.facebook.react.views.scroll.b bVar;
        if (c0319b != null && this.f25727d0 == null) {
            com.facebook.react.views.scroll.b bVar2 = new com.facebook.react.views.scroll.b(this, true);
            this.f25727d0 = bVar2;
            bVar2.f();
        } else if (c0319b == null && (bVar = this.f25727d0) != null) {
            bVar.g();
            this.f25727d0 = null;
        }
        com.facebook.react.views.scroll.b bVar3 = this.f25727d0;
        if (bVar3 != null) {
            bVar3.e(c0319b);
        }
    }

    public void setOverflow(String str) {
        if (str == null) {
            this.f25701A = o.SCROLL;
        } else {
            o oVarD = o.d(str);
            if (oVarD == null) {
                oVarD = o.SCROLL;
            }
            this.f25701A = oVarD;
        }
        invalidate();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1968n0
    public void setOverflowInset(int i10, int i11, int i12, int i13) {
        this.f25733x.set(i10, i11, i12, i13);
    }

    public void setPagingEnabled(boolean z10) {
        this.f25703C = z10;
    }

    public void setPointerEvents(EnumC1952f0 enumC1952f0) {
        this.f25723W = enumC1952f0;
    }

    public void setRemoveClippedSubviews(boolean z10) {
        if (z10 && this.f25735z == null) {
            this.f25735z = new Rect();
        }
        this.f25705E = z10;
        updateClippingRect();
    }

    public void setScrollEnabled(boolean z10) {
        this.f25706F = z10;
    }

    public void setScrollEventThrottle(int i10) {
        this.f25725b0 = i10;
    }

    public void setScrollPerfTag(String str) {
        this.f25708H = str;
    }

    public void setSendMomentumEvents(boolean z10) {
        this.f25707G = z10;
    }

    public void setSnapInterval(int i10) {
        this.f25712L = i10;
    }

    public void setSnapOffsets(List<Integer> list) {
        this.f25713M = list;
    }

    public void setSnapToAlignment(int i10) {
        this.f25716P = i10;
    }

    public void setSnapToEnd(boolean z10) {
        this.f25715O = z10;
    }

    public void setSnapToStart(boolean z10) {
        this.f25714N = z10;
    }

    public void setStateWrapper(C0 c10) {
        this.f25720T = c10;
    }

    public int t(int i10) {
        return i.p(this, i10, 0, Math.max(0, computeHorizontalScrollRange() - getWidth()), 0).x;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1958i0
    public void updateClippingRect() {
        if (this.f25705E) {
            X6.a.c(0L, "ReactHorizontalScrollView.updateClippingRect");
            try {
                p009a6.a.c(this.f25735z);
                C1960j0.a(this, this.f25735z);
                KeyEvent.Callback contentView = getContentView();
                if (contentView instanceof InterfaceC1958i0) {
                    ((InterfaceC1958i0) contentView).updateClippingRect();
                }
            } finally {
                X6.a.i(0L);
            }
        }
    }

    protected void w(MotionEvent motionEvent) {
        com.facebook.react.uimanager.events.k.b(this, motionEvent);
        i.d(this);
        this.f25702B = true;
        o();
        getFlingAnimator().cancel();
    }
}
