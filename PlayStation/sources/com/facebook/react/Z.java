package com.facebook.react;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.modules.appregistry.AppRegistry;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.C1974q0;
import com.facebook.react.uimanager.C1982v;
import com.facebook.react.uimanager.C1984w;
import com.facebook.react.uimanager.C1991z0;
import com.facebook.react.uimanager.InterfaceC1972p0;
import com.facebook.react.uimanager.InterfaceC1989y0;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ReactRootView.java */
/* JADX INFO: loaded from: classes2.dex */
public class Z extends FrameLayout implements InterfaceC1989y0, InterfaceC1972p0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private com.facebook.react.uimanager.Q f24206A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private com.facebook.react.uimanager.P f24207B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final C2000w f24208C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f24209D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f24210E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f24211F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f24212G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f24213H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f24214I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f24215J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f24216K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final AtomicInteger f24217L;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private I f24218q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f24219u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Bundle f24220v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a f24221w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f24222x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f24223y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f24224z;

    /* JADX INFO: compiled from: ReactRootView.java */
    private class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Rect f24225q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f24226u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f24227v = false;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f24228w = 0;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f24229x = 0;

        a() {
            C1984w.f(Z.this.getContext().getApplicationContext());
            this.f24225q = new Rect();
            this.f24226u = (int) C1950e0.h(60.0f);
        }

        private void a() {
            g();
        }

        private void b() {
            int rotation = ((WindowManager) Z.this.getContext().getSystemService("window")).getDefaultDisplay().getRotation();
            if (this.f24229x == rotation) {
                return;
            }
            this.f24229x = rotation;
            C1984w.e(Z.this.getContext().getApplicationContext());
            f(rotation);
        }

        private void c() {
            boolean zIsVisible;
            Z.this.getRootView().getWindowVisibleDisplayFrame(this.f24225q);
            WindowInsets rootWindowInsets = Z.this.getRootView().getRootWindowInsets();
            if (rootWindowInsets == null || (zIsVisible = rootWindowInsets.isVisible(WindowInsets.Type.ime())) == this.f24227v) {
                return;
            }
            this.f24227v = zIsVisible;
            if (!zIsVisible) {
                Z.this.r("keyboardDidHide", e(C1950e0.f(this.f24225q.height()), 0.0d, C1950e0.f(this.f24225q.width()), 0.0d));
                return;
            }
            int i10 = rootWindowInsets.getInsets(WindowInsets.Type.ime()).bottom - rootWindowInsets.getInsets(WindowInsets.Type.systemBars()).bottom;
            ViewGroup.LayoutParams layoutParams = Z.this.getRootView().getLayoutParams();
            p009a6.a.a(layoutParams instanceof WindowManager.LayoutParams);
            Z.this.r("keyboardDidShow", e(C1950e0.f(((WindowManager.LayoutParams) layoutParams).softInputMode == 48 ? this.f24225q.bottom - i10 : this.f24225q.bottom), C1950e0.f(this.f24225q.left), C1950e0.f(this.f24225q.width()), C1950e0.f(i10)));
        }

        private void d() {
            WindowInsets rootWindowInsets;
            DisplayCutout displayCutout;
            Z.this.getRootView().getWindowVisibleDisplayFrame(this.f24225q);
            int safeInsetTop = (Build.VERSION.SDK_INT < 28 || (rootWindowInsets = Z.this.getRootView().getRootWindowInsets()) == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) ? 0 : displayCutout.getSafeInsetTop();
            int i10 = C1984w.d().heightPixels;
            Rect rect = this.f24225q;
            int i11 = rect.bottom;
            int i12 = (i10 - i11) + safeInsetTop;
            int i13 = this.f24228w;
            if (i13 != i12 && i12 > this.f24226u) {
                this.f24228w = i12;
                this.f24227v = true;
                Z.this.r("keyboardDidShow", e(C1950e0.f(i11), C1950e0.f(this.f24225q.left), C1950e0.f(this.f24225q.width()), C1950e0.f(this.f24228w)));
            } else {
                if (i13 == 0 || i12 > this.f24226u) {
                    return;
                }
                this.f24228w = 0;
                this.f24227v = false;
                Z.this.r("keyboardDidHide", e(C1950e0.f(rect.height()), 0.0d, C1950e0.f(this.f24225q.width()), 0.0d));
            }
        }

        private WritableMap e(double d10, double d11, double d12, double d13) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putDouble(Snapshot.HEIGHT, d13);
            writableMapCreateMap2.putDouble("screenX", d11);
            writableMapCreateMap2.putDouble(Snapshot.WIDTH, d12);
            writableMapCreateMap2.putDouble("screenY", d10);
            writableMapCreateMap.putMap("endCoordinates", writableMapCreateMap2);
            writableMapCreateMap.putString("easing", "keyboard");
            writableMapCreateMap.putDouble("duration", 0.0d);
            return writableMapCreateMap;
        }

        private void f(int i10) {
            String str;
            double d10;
            boolean z10 = false;
            if (i10 != 0) {
                if (i10 == 1) {
                    str = "landscape-primary";
                    d10 = -90.0d;
                } else if (i10 == 2) {
                    str = "portrait-secondary";
                    d10 = 180.0d;
                } else {
                    if (i10 != 3) {
                        return;
                    }
                    str = "landscape-secondary";
                    d10 = 90.0d;
                }
                z10 = true;
            } else {
                str = "portrait-primary";
                d10 = 0.0d;
            }
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("name", str);
            writableMapCreateMap.putDouble("rotationDegrees", d10);
            writableMapCreateMap.putBoolean("isLandscape", z10);
            Z.this.r("namedOrientationDidChange", writableMapCreateMap);
        }

        private void g() {
            DeviceInfoModule deviceInfoModule;
            ReactContext currentReactContext = Z.this.getCurrentReactContext();
            if (currentReactContext == null || (deviceInfoModule = (DeviceInfoModule) currentReactContext.getNativeModule(DeviceInfoModule.class)) == null) {
                return;
            }
            deviceInfoModule.emitUpdateDimensionsEvent();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Z.this.i() && Z.this.o()) {
                if (Build.VERSION.SDK_INT >= 30) {
                    c();
                } else {
                    d();
                }
                b();
                a();
            }
        }
    }

    /* JADX INFO: compiled from: ReactRootView.java */
    public interface b {
    }

    public Z(Context context) {
        super(context);
        this.f24222x = 0;
        this.f24208C = new C2000w(this);
        this.f24209D = false;
        this.f24210E = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f24211F = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f24212G = 0;
        this.f24213H = 0;
        this.f24214I = Integer.MIN_VALUE;
        this.f24215J = Integer.MIN_VALUE;
        this.f24216K = 1;
        this.f24217L = new AtomicInteger(0);
        k();
    }

    private void e() {
        X6.a.c(0L, "attachToReactInstanceManager");
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_START);
        if (getId() != -1) {
            ReactSoftExceptionLogger.logSoftException("ReactRootView", new com.facebook.react.uimanager.O("Trying to attach a ReactRootView with an explicit id already set to [" + getId() + "]. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID."));
        }
        try {
            if (this.f24223y) {
                return;
            }
            this.f24223y = true;
            ((I) p009a6.a.c(this.f24218q)).s(this);
            getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_END);
            X6.a.i(0L);
        }
    }

    private a getCustomGlobalLayoutListener() {
        if (this.f24221w == null) {
            this.f24221w = new a();
        }
        return this.f24221w;
    }

    private void k() {
        setRootViewTag(C1974q0.a());
        setClipChildren(false);
    }

    private boolean l() {
        if (!i() || !o()) {
            M4.a.J("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return false;
        }
        if (this.f24206A == null) {
            M4.a.J("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
            return false;
        }
        if (!ReactFeatureFlags.dispatchPointerEvents || this.f24207B != null) {
            return true;
        }
        M4.a.J("ReactRootView", "Unable to dispatch pointer events to JS before the dispatcher is available");
        return false;
    }

    private boolean m() {
        return getUIManagerType() == 2;
    }

    private boolean n() {
        int i10 = this.f24222x;
        return (i10 == 0 || i10 == -1) ? false : true;
    }

    private void q() {
        getViewTreeObserver().removeOnGlobalLayoutListener(getCustomGlobalLayoutListener());
    }

    private void s() {
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.f24210E = View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE);
        this.f24211F = View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE);
    }

    private void w(boolean z10, int i10, int i11) {
        UIManager uIManagerG;
        int i12;
        int i13;
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_START);
        if (!j()) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            M4.a.J("ReactRootView", "Unable to update root layout specs for uninitialized ReactInstanceManager");
            return;
        }
        boolean zM = m();
        if (zM && !n()) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            M4.a.m("ReactRootView", "Unable to update root layout specs for ReactRootView: no rootViewTag set yet");
            return;
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null && (uIManagerG = J0.g(currentReactContext, getUIManagerType())) != null) {
            if (zM) {
                Point pointB = C1991z0.b(this);
                i12 = pointB.x;
                i13 = pointB.y;
            } else {
                i12 = 0;
                i13 = 0;
            }
            if (z10 || i12 != this.f24214I || i13 != this.f24215J) {
                uIManagerG.updateRootLayoutSpecs(getRootViewTag(), i10, i11, i12, i13);
            }
            this.f24214I = i12;
            this.f24215J = i13;
        }
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1972p0
    public void a(int i10) {
        if (i10 != 101) {
            return;
        }
        p();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1989y0
    public void b(View view, MotionEvent motionEvent) {
        EventDispatcher eventDispatcherB;
        com.facebook.react.uimanager.P p10;
        if (l() && (eventDispatcherB = J0.b(getCurrentReactContext(), getUIManagerType())) != null) {
            this.f24206A.f(motionEvent, eventDispatcherB);
            if (view == null || (p10 = this.f24207B) == null) {
                return;
            }
            p10.p(view, motionEvent, eventDispatcherB);
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC1972p0
    public void c() {
        X6.a.c(0L, "ReactRootView.runApplication");
        try {
            if (j() && o()) {
                ReactContext currentReactContext = getCurrentReactContext();
                if (currentReactContext == null) {
                    return;
                }
                CatalystInstance catalystInstance = currentReactContext.getCatalystInstance();
                String jSModuleName = getJSModuleName();
                if (this.f24209D) {
                    w(true, this.f24210E, this.f24211F);
                }
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putDouble("rootTag", getRootViewTag());
                Bundle appProperties = getAppProperties();
                if (appProperties != null) {
                    writableNativeMap.putMap("initialProps", Arguments.fromBundle(appProperties));
                }
                this.f24224z = true;
                ((AppRegistry) catalystInstance.getJSModule(AppRegistry.class)).runApplication(jSModuleName, writableNativeMap);
            }
        } finally {
            X6.a.i(0L);
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC1989y0
    public void d(View view, MotionEvent motionEvent) {
        EventDispatcher eventDispatcherB;
        if (l() && (eventDispatcherB = J0.b(getCurrentReactContext(), getUIManagerType())) != null) {
            this.f24206A.e(motionEvent, eventDispatcherB);
            com.facebook.react.uimanager.P p10 = this.f24207B;
            if (p10 != null) {
                p10.o();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (StackOverflowError e10) {
            h(e10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (i() && o()) {
            this.f24208C.d(keyEvent);
            return super.dispatchKeyEvent(keyEvent);
        }
        M4.a.J("ReactRootView", "Unable to handle key event as the catalyst instance has not been attached");
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        BlendMode blendModeA;
        if (Build.VERSION.SDK_INT >= 29 && G6.a.c(this) == 2 && C1982v.a(this)) {
            blendModeA = V.a(view.getTag(C1934n.f24965p));
            if (blendModeA != null) {
                Paint paint = new Paint();
                paint.setBlendMode(blendModeA);
                canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), paint);
            }
        } else {
            blendModeA = null;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        if (blendModeA != null) {
            canvas.restore();
        }
        return zDrawChild;
    }

    protected void f(MotionEvent motionEvent, boolean z10) {
        if (!i() || !o()) {
            M4.a.J("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return;
        }
        if (this.f24207B == null) {
            if (ReactFeatureFlags.dispatchPointerEvents) {
                M4.a.J("ReactRootView", "Unable to dispatch pointer events to JS before the dispatcher is available");
            }
        } else {
            EventDispatcher eventDispatcherB = J0.b(getCurrentReactContext(), getUIManagerType());
            if (eventDispatcherB != null) {
                this.f24207B.k(motionEvent, eventDispatcherB, z10);
            }
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        p009a6.a.b(!this.f24223y, "The application this ReactRootView was rendering was not unmounted before the ReactRootView was garbage collected. This usually means that your application is leaking large amounts of memory. To solve this, make sure to call ReactRootView#unmountReactApplication in the onDestroy() of your hosting Activity or in the onDestroyView() of your hosting Fragment.");
    }

    protected void g(MotionEvent motionEvent) {
        if (!i() || !o()) {
            M4.a.J("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return;
        }
        if (this.f24206A == null) {
            M4.a.J("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
            return;
        }
        EventDispatcher eventDispatcherB = J0.b(getCurrentReactContext(), getUIManagerType());
        if (eventDispatcherB != null) {
            this.f24206A.c(motionEvent, eventDispatcherB, getCurrentReactContext());
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC1972p0
    public Bundle getAppProperties() {
        return this.f24220v;
    }

    public ReactContext getCurrentReactContext() {
        I i10 = this.f24218q;
        if (i10 == null) {
            return null;
        }
        return i10.D();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1972p0
    public int getHeightMeasureSpec() {
        return this.f24211F;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1972p0
    public String getJSModuleName() {
        return (String) p009a6.a.c(this.f24219u);
    }

    public I getReactInstanceManager() {
        return this.f24218q;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1972p0
    public int getRootViewTag() {
        return this.f24222x;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1972p0
    public AtomicInteger getState() {
        return this.f24217L;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1972p0
    public String getSurfaceID() {
        Bundle appProperties = getAppProperties();
        if (appProperties != null) {
            return appProperties.getString("surfaceID");
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1972p0
    public int getUIManagerType() {
        return this.f24216K;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1972p0
    public int getWidthMeasureSpec() {
        return this.f24210E;
    }

    public void h(Throwable th) {
        if (!i()) {
            throw new RuntimeException(th);
        }
        getCurrentReactContext().handleException(new com.facebook.react.uimanager.O(th.getMessage(), this, th));
    }

    public boolean i() {
        I i10 = this.f24218q;
        return (i10 == null || i10.D() == null) ? false : true;
    }

    public boolean j() {
        return this.f24218q != null;
    }

    public boolean o() {
        return this.f24223y;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (o()) {
            q();
            getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (o()) {
            q();
        }
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        if (i() && o()) {
            this.f24208C.a();
            super.onFocusChanged(z10, i10, rect);
        } else {
            M4.a.J("ReactRootView", "Unable to handle focus changed event as the catalyst instance has not been attached");
            super.onFocusChanged(z10, i10, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        f(motionEvent, false);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        f(motionEvent, true);
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (t(motionEvent)) {
            g(motionEvent);
        }
        f(motionEvent, true);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.f24209D && m()) {
            w(false, this.f24210E, this.f24211F);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        int iMax;
        int iMax2;
        X6.a.c(0L, "ReactRootView.onMeasure");
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_START);
        try {
            boolean z10 = (i10 == this.f24210E && i11 == this.f24211F) ? false : true;
            this.f24210E = i10;
            this.f24211F = i11;
            int mode = View.MeasureSpec.getMode(i10);
            if (mode == Integer.MIN_VALUE || mode == 0) {
                iMax = 0;
                for (int i12 = 0; i12 < getChildCount(); i12++) {
                    View childAt = getChildAt(i12);
                    iMax = Math.max(iMax, childAt.getLeft() + childAt.getMeasuredWidth() + childAt.getPaddingLeft() + childAt.getPaddingRight());
                }
            } else {
                iMax = View.MeasureSpec.getSize(i10);
            }
            int mode2 = View.MeasureSpec.getMode(i11);
            if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
                iMax2 = 0;
                for (int i13 = 0; i13 < getChildCount(); i13++) {
                    View childAt2 = getChildAt(i13);
                    iMax2 = Math.max(iMax2, childAt2.getTop() + childAt2.getMeasuredHeight() + childAt2.getPaddingTop() + childAt2.getPaddingBottom());
                }
            } else {
                iMax2 = View.MeasureSpec.getSize(i11);
            }
            setMeasuredDimension(iMax, iMax2);
            this.f24209D = true;
            if (j() && !o()) {
                e();
            } else if (z10 || this.f24212G != iMax || this.f24213H != iMax2) {
                w(true, this.f24210E, this.f24211F);
            }
            this.f24212G = iMax;
            this.f24213H = iMax2;
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_END);
            X6.a.i(0L);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (t(motionEvent)) {
            g(motionEvent);
        }
        f(motionEvent, false);
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (this.f24224z) {
            this.f24224z = false;
            ReactMarker.logMarker(ReactMarkerConstants.CONTENT_APPEARED, getJSModuleName(), this.f24222x);
        }
    }

    public void p() {
        this.f24206A = new com.facebook.react.uimanager.Q(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.f24207B = new com.facebook.react.uimanager.P(this);
        }
    }

    void r(String str, WritableMap writableMap) {
        if (j()) {
            getCurrentReactContext().emitDeviceEvent(str, writableMap);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (i() && o()) {
            this.f24208C.e(view2);
            super.requestChildFocus(view, view2);
        } else {
            M4.a.J("ReactRootView", "Unable to handle child focus changed event as the catalyst instance has not been attached");
            super.requestChildFocus(view, view2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(z10);
        }
    }

    public void setAppProperties(Bundle bundle) {
        UiThreadUtil.assertOnUiThread();
        this.f24220v = bundle;
        if (n()) {
            c();
        }
    }

    public void setIsFabric(boolean z10) {
        this.f24216K = z10 ? 2 : 1;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1972p0
    public void setRootViewTag(int i10) {
        this.f24222x = i10;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1972p0
    public void setShouldLogContentAppeared(boolean z10) {
        this.f24224z = z10;
    }

    public boolean t(MotionEvent motionEvent) {
        return true;
    }

    public void u(I i10, String str, Bundle bundle) {
        X6.a.c(0L, "startReactApplication");
        try {
            UiThreadUtil.assertOnUiThread();
            p009a6.a.b(this.f24218q == null, "This root view has already been attached to a catalyst instance manager");
            this.f24218q = i10;
            this.f24219u = str;
            this.f24220v = bundle;
            i10.y();
            if (p211n6.b.f()) {
                if (!this.f24209D) {
                    s();
                }
                e();
            }
        } finally {
            X6.a.i(0L);
        }
    }

    public void v() {
        UiThreadUtil.assertOnUiThread();
        I i10 = this.f24218q;
        if (i10 != null && this.f24223y) {
            i10.B(this);
            this.f24223y = false;
        }
        this.f24218q = null;
        this.f24224z = false;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1972p0
    public ViewGroup getRootViewGroup() {
        return this;
    }

    public void setEventListener(b bVar) {
    }
}
