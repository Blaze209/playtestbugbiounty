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
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.C1382f0;
import com.facebook.react.C1934n;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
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
import java.util.List;

/* JADX INFO: compiled from: ReactScrollView.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends ScrollView implements InterfaceC1958i0, ViewGroup.OnHierarchyChangeListener, View.OnLayoutChangeListener, InterfaceC1968n0, i.c, i.e, i.a, i.b, i.d {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static Field f25740e0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static boolean f25741f0 = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private o f25742A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f25743B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f25744C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Runnable f25745D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f25746E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f25747F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f25748G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private String f25749H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Drawable f25750I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f25751J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f25752K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f25753L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private List<Integer> f25754M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f25755N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f25756O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f25757P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private View f25758Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private ReadableMap f25759R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f25760S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int f25761T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private C0 f25762U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final i.h f25763V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final ValueAnimator f25764W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private EnumC1952f0 f25765a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private long f25766b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f25767c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private com.facebook.react.views.scroll.b f25768d0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c f25769q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final OverScroller f25770u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final l f25771v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Rect f25772w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Rect f25773x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f25774y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Rect f25775z;

    /* JADX INFO: compiled from: ReactScrollView.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f25776q = false;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f25777u = 0;

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeAnimatedModule nativeAnimatedModule;
            if (f.this.f25774y) {
                f.this.f25774y = false;
                this.f25777u = 0;
                C1382f0.g0(f.this, this, 20L);
                return;
            }
            i.s(f.this);
            int i10 = this.f25777u + 1;
            this.f25777u = i10;
            if (i10 < 3) {
                if (f.this.f25744C && !this.f25776q) {
                    this.f25776q = true;
                    f.this.q(0);
                }
                C1382f0.g0(f.this, this, 20L);
                return;
            }
            f.this.f25745D = null;
            if (f.this.f25748G) {
                i.j(f.this);
            }
            ReactContext reactContext = (ReactContext) f.this.getContext();
            if (reactContext != null && (nativeAnimatedModule = (NativeAnimatedModule) reactContext.getNativeModule(NativeAnimatedModule.class)) != null) {
                nativeAnimatedModule.userDrivenScrollEnded(f.this.getId());
            }
            f.this.n();
        }
    }

    /* JADX INFO: compiled from: ReactScrollView.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25779a;

        static {
            int[] iArr = new int[o.values().length];
            f25779a = iArr;
            try {
                iArr[o.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25779a[o.SCROLL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25779a[o.VISIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public f(Context context, com.facebook.react.views.scroll.a aVar) {
        super(context);
        this.f25769q = new c();
        this.f25771v = new l();
        this.f25772w = new Rect();
        this.f25773x = new Rect();
        this.f25742A = o.SCROLL;
        this.f25744C = false;
        this.f25747F = true;
        this.f25751J = 0;
        this.f25752K = false;
        this.f25753L = 0;
        this.f25755N = true;
        this.f25756O = true;
        this.f25757P = 0;
        this.f25759R = null;
        this.f25760S = -1;
        this.f25761T = -1;
        this.f25762U = null;
        this.f25763V = new i.h();
        this.f25764W = ObjectAnimator.ofInt(this, "scrollY", 0, 0);
        this.f25765a0 = EnumC1952f0.AUTO;
        this.f25766b0 = 0L;
        this.f25767c0 = 0;
        this.f25768d0 = null;
        this.f25770u = getOverScrollerFromParent();
        setOnHierarchyChangeListener(this);
        setScrollBarStyle(33554432);
        setClipChildren(false);
        C1382f0.n0(this, new g());
    }

    private void A(int i10) {
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().cancel();
        }
        OverScroller overScroller = this.f25770u;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        int currY = this.f25770u.getCurrY();
        boolean zComputeScrollOffset = this.f25770u.computeScrollOffset();
        this.f25770u.forceFinished(true);
        if (!zComputeScrollOffset) {
            scrollTo(getScrollX(), i10 + (this.f25770u.getCurrX() - currY));
            return;
        }
        this.f25770u.fling(getScrollX(), i10, 0, (int) (this.f25770u.getCurrVelocity() * Math.signum(this.f25770u.getFinalY() - this.f25770u.getStartY())), 0, 0, 0, Integer.MAX_VALUE);
    }

    private void B(View view) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
            scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
        }
    }

    private void D(int i10, int i11) {
        if (w()) {
            this.f25760S = -1;
            this.f25761T = -1;
        } else {
            this.f25760S = i10;
            this.f25761T = i11;
        }
    }

    private void E(int i10) {
        double snapInterval = getSnapInterval();
        double dM = i.m(this, getScrollY(), getReactScrollViewScrollState().getFinalAnimatedPositionScroll().y, i10);
        double dZ = z(i10);
        double d10 = dM / snapInterval;
        int iFloor = (int) Math.floor(d10);
        int iCeil = (int) Math.ceil(d10);
        int iRound = (int) Math.round(d10);
        int iRound2 = (int) Math.round(dZ / snapInterval);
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
            this.f25774y = true;
            c(getScrollX(), (int) d11);
        }
    }

    private void F(int i10) {
        getReactScrollViewScrollState().l(i10);
        i.k(this);
    }

    private View getContentView() {
        return getChildAt(0);
    }

    private int getMaxScrollY() {
        View view = this.f25758Q;
        return Math.max(0, (view == null ? 0 : view.getHeight()) - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
    }

    private OverScroller getOverScrollerFromParent() {
        if (!f25741f0) {
            f25741f0 = true;
            try {
                Field declaredField = ScrollView.class.getDeclaredField("mScroller");
                f25740e0 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                M4.a.J("ReactNative", "Failed to get mScroller field for ScrollView! This app will exhibit the bounce-back scrolling bug :(");
            }
        }
        Field field = f25740e0;
        OverScroller overScroller = null;
        if (field != null) {
            try {
                Object obj = field.get(this);
                if (obj instanceof OverScroller) {
                    overScroller = (OverScroller) obj;
                } else {
                    M4.a.J("ReactNative", "Failed to cast mScroller field in ScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :(");
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Failed to get mScroller from ScrollView!", e10);
            }
        }
        return overScroller;
    }

    private int getSnapInterval() {
        int i10 = this.f25753L;
        return i10 != 0 ? i10 : getHeight();
    }

    private void l() {
        Runnable runnable = this.f25745D;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f25745D = null;
            getFlingAnimator().cancel();
        }
    }

    private int m(int i10) {
        if (Build.VERSION.SDK_INT != 28) {
            return i10;
        }
        float fSignum = Math.signum(this.f25769q.getYFlingVelocity());
        if (fSignum == 0.0f) {
            fSignum = Math.signum(i10);
        }
        return (int) (Math.abs(i10) * fSignum);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        if (y()) {
            p009a6.a.c(null);
            p009a6.a.c(this.f25749H);
            throw null;
        }
    }

    private void o() {
        if (y()) {
            p009a6.a.c(null);
            p009a6.a.c(this.f25749H);
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:82:0x0188  */
    public void q(int i10) {
        int iMin;
        int iMax;
        int iIntValue;
        int top;
        int top2;
        int height;
        int scrollY;
        OverScroller overScroller;
        if (getChildCount() <= 0) {
            return;
        }
        if (this.f25753L == 0 && this.f25754M == null && this.f25757P == 0) {
            E(i10);
            return;
        }
        int i11 = 1;
        boolean z10 = getFlingAnimator() != this.f25764W;
        int maxScrollY = getMaxScrollY();
        int iZ = z(i10);
        if (this.f25752K) {
            iZ = getScrollY();
        }
        int height2 = (getHeight() - getPaddingBottom()) - getPaddingTop();
        List<Integer> list = this.f25754M;
        if (list != null) {
            iIntValue = list.get(0).intValue();
            List<Integer> list2 = this.f25754M;
            maxScrollY = list2.get(list2.size() - 1).intValue();
            iMin = maxScrollY;
            iMax = 0;
            for (int i12 = 0; i12 < this.f25754M.size(); i12++) {
                int iIntValue2 = this.f25754M.get(i12).intValue();
                if (iIntValue2 <= iZ && iZ - iIntValue2 < iZ - iMax) {
                    iMax = iIntValue2;
                }
                if (iIntValue2 >= iZ && iIntValue2 - iZ < iMin - iZ) {
                    iMin = iIntValue2;
                }
            }
        } else {
            int i13 = this.f25757P;
            if (i13 != 0) {
                int i14 = this.f25753L;
                if (i14 > 0) {
                    double d10 = ((double) iZ) / ((double) i14);
                    double dFloor = Math.floor(d10);
                    int i15 = this.f25753L;
                    int iMax2 = Math.max(s(i13, (int) (dFloor * ((double) i15)), i15, height2), 0);
                    int i16 = this.f25757P;
                    double dCeil = Math.ceil(d10);
                    int i17 = this.f25753L;
                    iMin = Math.min(s(i16, (int) (dCeil * ((double) i17)), i17, height2), maxScrollY);
                    iMax = iMax2;
                } else {
                    ViewGroup viewGroup = (ViewGroup) getContentView();
                    int iMin2 = maxScrollY;
                    int i18 = iMin2;
                    int i19 = 0;
                    int i20 = 0;
                    int iMax3 = 0;
                    while (i19 < viewGroup.getChildCount()) {
                        View childAt = viewGroup.getChildAt(i19);
                        int i21 = this.f25757P;
                        if (i21 != i11) {
                            if (i21 == 2) {
                                top2 = childAt.getTop();
                                height = (height2 - childAt.getHeight()) / 2;
                            } else {
                                if (i21 != 3) {
                                    throw new IllegalStateException("Invalid SnapToAlignment value: " + this.f25757P);
                                }
                                top2 = childAt.getTop();
                                height = height2 - childAt.getHeight();
                            }
                            top = top2 - height;
                        } else {
                            top = childAt.getTop();
                        }
                        if (top <= iZ && iZ - top < iZ - i20) {
                            i20 = top;
                        }
                        if (top >= iZ && top - iZ < i18 - iZ) {
                            i18 = top;
                        }
                        iMin2 = Math.min(iMin2, top);
                        iMax3 = Math.max(iMax3, top);
                        i19++;
                        i11 = 1;
                    }
                    iMax = Math.max(i20, iMin2);
                    iMin = Math.min(i18, iMax3);
                }
            } else {
                double snapInterval = getSnapInterval();
                double d11 = ((double) iZ) / snapInterval;
                int iFloor = (int) (Math.floor(d11) * snapInterval);
                iMin = Math.min((int) (Math.ceil(d11) * snapInterval), maxScrollY);
                iMax = iFloor;
            }
            iIntValue = 0;
        }
        int i22 = iZ - iMax;
        int i23 = iMin - iZ;
        int i24 = Math.abs(i22) < Math.abs(i23) ? iMax : iMin;
        if (this.f25756O || iZ < maxScrollY) {
            if (this.f25755N || iZ > iIntValue) {
                if (i10 > 0) {
                    scrollY = !z10 ? i10 + ((int) (((double) i23) * 10.0d)) : i10;
                    iZ = iMin;
                } else if (i10 < 0) {
                    scrollY = !z10 ? i10 - ((int) (((double) i22) * 10.0d)) : i10;
                    iZ = iMax;
                } else {
                    scrollY = i10;
                    iZ = i24;
                }
            } else if (getScrollY() <= iIntValue) {
                scrollY = i10;
            } else {
                scrollY = i10;
                iZ = iIntValue;
            }
        } else if (getScrollY() >= maxScrollY) {
            scrollY = i10;
        } else {
            scrollY = i10;
            iZ = maxScrollY;
        }
        int iMin3 = Math.min(Math.max(0, iZ), maxScrollY);
        if (z10 || (overScroller = this.f25770u) == null) {
            c(getScrollX(), iMin3);
            return;
        }
        this.f25774y = true;
        int scrollX = getScrollX();
        int scrollY2 = getScrollY();
        if (scrollY == 0) {
            scrollY = iMin3 - getScrollY();
        }
        overScroller.fling(scrollX, scrollY2, 0, scrollY, 0, 0, iMin3, iMin3, 0, (iMin3 == 0 || iMin3 == maxScrollY) ? height2 / 2 : 0);
        postInvalidateOnAnimation();
    }

    private int s(int i10, int i11, int i12, int i13) {
        int i14;
        if (i10 == 1) {
            return i11;
        }
        if (i10 == 2) {
            i14 = (i13 - i12) / 2;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("Invalid SnapToAlignment value: " + this.f25757P);
            }
            i14 = i13 - i12;
        }
        return i11 - i14;
    }

    private int t(View view) {
        view.getDrawingRect(this.f25772w);
        offsetDescendantRectToMyCoords(view, this.f25772w);
        return computeScrollDeltaToGetChildRectOnScreen(this.f25772w);
    }

    private void v(int i10, int i11) {
        if (this.f25745D != null) {
            return;
        }
        if (this.f25748G) {
            o();
            i.i(this, i10, i11);
        }
        this.f25774y = false;
        a aVar = new a();
        this.f25745D = aVar;
        C1382f0.g0(this, aVar, 20L);
    }

    private boolean w() {
        View contentView = getContentView();
        return (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) ? false : true;
    }

    private boolean y() {
        return false;
    }

    private int z(int i10) {
        if (getFlingAnimator() == this.f25764W) {
            return i.p(this, 0, i10, 0, getMaxScrollY()).y;
        }
        return r(i10) + i.m(this, getScrollY(), getReactScrollViewScrollState().getFinalAnimatedPositionScroll().y, i10);
    }

    public void C(float f10, int i10) {
        C1941a.r(this, K6.d.values()[i10], Float.isNaN(f10) ? null : new LengthPercentage(C1950e0.f(f10), W.POINT));
    }

    @Override // com.facebook.react.views.scroll.i.a
    public void a(int i10, int i11) {
        this.f25764W.cancel();
        int iL = i.l(getContext());
        this.f25764W.setDuration(iL).setIntValues(i10, i11);
        this.f25764W.start();
        if (this.f25748G) {
            i.i(this, 0, iL > 0 ? (i11 - i10) / iL : 0);
            i.a(this);
        }
    }

    @Override // com.facebook.react.views.scroll.i.d
    public void b(int i10, int i11) {
        scrollTo(i10, i11);
        A(i11);
    }

    @Override // com.facebook.react.views.scroll.i.d
    public void c(int i10, int i11) {
        i.r(this, i10, i11);
        D(i10, i11);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (EnumC1952f0.e(this.f25765a0)) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return false;
    }

    @Override // android.widget.ScrollView, android.view.View
    public void draw(Canvas canvas) {
        if (this.f25751J != 0) {
            View contentView = getContentView();
            if (this.f25750I != null && contentView != null && contentView.getBottom() < getHeight()) {
                this.f25750I.setBounds(0, contentView.getBottom(), getWidth(), getHeight());
                this.f25750I.draw(canvas);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.ScrollView
    public boolean executeKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.f25747F || !(keyCode == 19 || keyCode == 20)) {
            return super.executeKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // android.widget.ScrollView
    public void fling(int i10) {
        int iM = m(i10);
        if (this.f25744C) {
            q(iM);
        } else if (this.f25770u != null) {
            this.f25770u.fling(getScrollX(), getScrollY(), 0, iM, 0, 0, 0, Integer.MAX_VALUE, 0, ((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
            C1382f0.e0(this);
        } else {
            super.fling(iM);
        }
        v(0, iM);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean getChildVisibleRect(View view, Rect rect, Point point) {
        return super.getChildVisibleRect(view, rect, point);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1958i0
    public void getClippingRect(Rect rect) {
        rect.set((Rect) p009a6.a.c(this.f25775z));
    }

    @Override // com.facebook.react.views.scroll.i.a
    public ValueAnimator getFlingAnimator() {
        return this.f25764W;
    }

    @Override // com.facebook.react.views.scroll.i.b
    public long getLastScrollDispatchTime() {
        return this.f25766b0;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1966m0
    public String getOverflow() {
        int i10 = b.f25779a[this.f25742A.ordinal()];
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
        return this.f25773x;
    }

    public EnumC1952f0 getPointerEvents() {
        return this.f25765a0;
    }

    @Override // com.facebook.react.views.scroll.i.c
    public i.h getReactScrollViewScrollState() {
        return this.f25763V;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1958i0
    public boolean getRemoveClippedSubviews() {
        return this.f25746E;
    }

    public boolean getScrollEnabled() {
        return this.f25747F;
    }

    @Override // com.facebook.react.views.scroll.i.b
    public int getScrollEventThrottle() {
        return this.f25767c0;
    }

    @Override // com.facebook.react.views.scroll.i.e
    public C0 getStateWrapper() {
        return this.f25762U;
    }

    public void k() {
        OverScroller overScroller = this.f25770u;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        this.f25770u.abortAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f25746E) {
            updateClippingRect();
        }
        com.facebook.react.views.scroll.b bVar = this.f25768d0;
        if (bVar != null) {
            bVar.f();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        this.f25758Q = view2;
        view2.addOnLayoutChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        View view3 = this.f25758Q;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
            this.f25758Q = null;
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.facebook.react.views.scroll.b bVar = this.f25768d0;
        if (bVar != null) {
            bVar.g();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f25742A != o.VISIBLE) {
            C1941a.a(this, canvas);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str = (String) getTag(C1934n.f24967r);
        if (str != null) {
            accessibilityNodeInfo.setViewIdResourceName(str);
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f25747F) {
            return false;
        }
        if (!EnumC1952f0.e(this.f25765a0)) {
            return true;
        }
        try {
            if (super.onInterceptTouchEvent(motionEvent)) {
                u(motionEvent);
                return true;
            }
        } catch (IllegalArgumentException e10) {
            M4.a.K("ReactNative", "Error intercepting touch event.", e10);
        }
        return false;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (w()) {
            int scrollX = this.f25760S;
            if (scrollX == -1) {
                scrollX = getScrollX();
            }
            int scrollY = this.f25761T;
            if (scrollY == -1) {
                scrollY = getScrollY();
            }
            scrollTo(scrollX, scrollY);
        }
        i.c(this);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (this.f25758Q == null) {
            return;
        }
        com.facebook.react.views.scroll.b bVar = this.f25768d0;
        if (bVar != null) {
            bVar.h();
        }
        if (isShown() && w()) {
            int scrollY = getScrollY();
            int maxScrollY = getMaxScrollY();
            if (scrollY > maxScrollY) {
                scrollTo(getScrollX(), maxScrollY);
            }
        }
        i.b(this);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        Y.a(i10, i11);
        setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
    }

    @Override // android.widget.ScrollView, android.view.View
    protected void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        int maxScrollY;
        OverScroller overScroller = this.f25770u;
        if (overScroller != null && this.f25758Q != null && !overScroller.isFinished() && this.f25770u.getCurrY() != this.f25770u.getFinalY() && i11 >= (maxScrollY = getMaxScrollY())) {
            this.f25770u.abortAnimation();
            i11 = maxScrollY;
        }
        super.onOverScrolled(i10, i11, z10, z11);
    }

    @Override // android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        X6.a.c(0L, "ReactScrollView.onScrollChanged");
        try {
            super.onScrollChanged(i10, i11, i12, i13);
            this.f25774y = true;
            if (this.f25769q.c(i10, i11)) {
                if (this.f25746E) {
                    updateClippingRect();
                }
                i.u(this, this.f25769q.getXFlingVelocity(), this.f25769q.getYFlingVelocity());
            }
        } finally {
            X6.a.i(0L);
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f25746E) {
            updateClippingRect();
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f25747F || !EnumC1952f0.d(this.f25765a0)) {
            return false;
        }
        this.f25771v.a(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 && this.f25743B) {
            i.s(this);
            float xVelocity = this.f25771v.getXVelocity();
            float yVelocity = this.f25771v.getYVelocity();
            i.e(this, xVelocity, yVelocity);
            com.facebook.react.uimanager.events.k.a(this, motionEvent);
            this.f25743B = false;
            v(Math.round(xVelocity), Math.round(yVelocity));
        }
        if (actionMasked == 0) {
            l();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void p() {
        awakenScrollBars();
    }

    public int r(int i10) {
        return i.p(this, 0, i10, 0, getMaxScrollY()).y;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (view2 != null) {
            B(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void scrollTo(int i10, int i11) {
        super.scrollTo(i10, i11);
        i.s(this);
        D(i10, i11);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C1941a.o(this, Integer.valueOf(i10));
    }

    public void setBorderRadius(float f10) {
        C(f10, K6.d.BORDER_RADIUS.ordinal());
    }

    public void setBorderStyle(String str) {
        C1941a.s(this, str == null ? null : K6.f.d(str));
    }

    public void setContentOffset(ReadableMap readableMap) {
        ReadableMap readableMap2 = this.f25759R;
        if (readableMap2 == null || !readableMap2.equals(readableMap)) {
            this.f25759R = readableMap;
            if (readableMap != null) {
                scrollTo((int) C1950e0.g(readableMap.hasKey("x") ? readableMap.getDouble("x") : 0.0d), (int) C1950e0.g(readableMap.hasKey("y") ? readableMap.getDouble("y") : 0.0d));
            } else {
                scrollTo(0, 0);
            }
        }
    }

    public void setDecelerationRate(float f10) {
        getReactScrollViewScrollState().h(f10);
        OverScroller overScroller = this.f25770u;
        if (overScroller != null) {
            overScroller.setFriction(1.0f - f10);
        }
    }

    public void setDisableIntervalMomentum(boolean z10) {
        this.f25752K = z10;
    }

    public void setEndFillColor(int i10) {
        if (i10 != this.f25751J) {
            this.f25751J = i10;
            this.f25750I = new ColorDrawable(this.f25751J);
        }
    }

    @Override // com.facebook.react.views.scroll.i.b
    public void setLastScrollDispatchTime(long j10) {
        this.f25766b0 = j10;
    }

    public void setMaintainVisibleContentPosition(com.facebook.react.views.scroll.b.C0319b c0319b) {
        com.facebook.react.views.scroll.b bVar;
        if (c0319b != null && this.f25768d0 == null) {
            com.facebook.react.views.scroll.b bVar2 = new com.facebook.react.views.scroll.b(this, false);
            this.f25768d0 = bVar2;
            bVar2.f();
        } else if (c0319b == null && (bVar = this.f25768d0) != null) {
            bVar.g();
            this.f25768d0 = null;
        }
        com.facebook.react.views.scroll.b bVar3 = this.f25768d0;
        if (bVar3 != null) {
            bVar3.e(c0319b);
        }
    }

    public void setOverflow(String str) {
        if (str == null) {
            this.f25742A = o.SCROLL;
        } else {
            o oVarD = o.d(str);
            if (oVarD == null) {
                oVarD = o.SCROLL;
            }
            this.f25742A = oVarD;
        }
        invalidate();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1968n0
    public void setOverflowInset(int i10, int i11, int i12, int i13) {
        this.f25773x.set(i10, i11, i12, i13);
    }

    public void setPagingEnabled(boolean z10) {
        this.f25744C = z10;
    }

    public void setPointerEvents(EnumC1952f0 enumC1952f0) {
        this.f25765a0 = enumC1952f0;
    }

    public void setRemoveClippedSubviews(boolean z10) {
        if (z10 && this.f25775z == null) {
            this.f25775z = new Rect();
        }
        this.f25746E = z10;
        updateClippingRect();
    }

    public void setScrollAwayTopPaddingEnabledUnstable(int i10) {
        int childCount = getChildCount();
        p009a6.a.b(childCount <= 1, "React Native ScrollView should not have more than one child, it should have exactly 1 child; a content View");
        if (childCount > 0) {
            for (int i11 = 0; i11 < childCount; i11++) {
                getChildAt(i11).setTranslationY(i10);
            }
            setPadding(0, 0, 0, i10);
        }
        F(i10);
        setRemoveClippedSubviews(this.f25746E);
    }

    public void setScrollEnabled(boolean z10) {
        this.f25747F = z10;
    }

    public void setScrollEventThrottle(int i10) {
        this.f25767c0 = i10;
    }

    public void setScrollPerfTag(String str) {
        this.f25749H = str;
    }

    public void setSendMomentumEvents(boolean z10) {
        this.f25748G = z10;
    }

    public void setSnapInterval(int i10) {
        this.f25753L = i10;
    }

    public void setSnapOffsets(List<Integer> list) {
        this.f25754M = list;
    }

    public void setSnapToAlignment(int i10) {
        this.f25757P = i10;
    }

    public void setSnapToEnd(boolean z10) {
        this.f25756O = z10;
    }

    public void setSnapToStart(boolean z10) {
        this.f25755N = z10;
    }

    public void setStateWrapper(C0 c10) {
        this.f25762U = c10;
    }

    protected void u(MotionEvent motionEvent) {
        com.facebook.react.uimanager.events.k.b(this, motionEvent);
        i.d(this);
        this.f25743B = true;
        o();
        getFlingAnimator().cancel();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1958i0
    public void updateClippingRect() {
        if (this.f25746E) {
            X6.a.c(0L, "ReactScrollView.updateClippingRect");
            try {
                p009a6.a.c(this.f25775z);
                C1960j0.a(this, this.f25775z);
                KeyEvent.Callback contentView = getContentView();
                if (contentView instanceof InterfaceC1958i0) {
                    ((InterfaceC1958i0) contentView).updateClippingRect();
                }
            } finally {
                X6.a.i(0L);
            }
        }
    }

    boolean x(View view) {
        int iT = t(view);
        view.getDrawingRect(this.f25772w);
        return iT != 0 && Math.abs(iT) < this.f25772w.width();
    }
}
