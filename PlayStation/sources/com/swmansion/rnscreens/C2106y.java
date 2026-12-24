package com.swmansion.rnscreens;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.View;
import android.view.ViewParent;
import androidx.core.view.C1382f0;
import androidx.core.view.C1411u0;
import androidx.core.view.H0;
import com.facebook.react.bridge.ReactContext;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.swmansion.rnscreens.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ScreenFooter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\b\u0003\n\u0002\b\u0011*\u0002:=\b\u0007\u0018\u0000  2\u00020\u0001:\u0001LB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u00020\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010 \u001a\u00020\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u001aH\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001aH\u0014¢\u0006\u0004\b#\u0010\"J=\u0010%\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010$\u001a\u00020\f¢\u0006\u0004\b%\u0010&J/\u0010*\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\f2\u0006\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\f2\b\b\u0002\u0010)\u001a\u00020\f¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0016\u00101\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u00100R\u0016\u00103\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00105\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u00104R\u0016\u00107\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00106R\u0016\u00108\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00100R\u0016\u00109\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u00104R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010;R\u0016\u0010?\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010>R\u0016\u0010A\u001a\u0004\u0018\u00010\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\bR\u001c\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u000bR\u0014\u0010F\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0014\u0010I\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010K\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010H¨\u0006M"}, d2 = {"Lcom/swmansion/rnscreens/y;", "Lcom/facebook/react/views/view/g;", "Lcom/facebook/react/bridge/ReactContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactContext;)V", "Lcom/swmansion/rnscreens/t;", "y", "()Lcom/swmansion/rnscreens/t;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "z", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "", "state", "A", "(I)I", "", "slideOffset", "B", "(F)I", "", "changed", "left", "top", "right", "bottom", "Lqc/E;", "onLayout", "(ZIIII)V", "behavior", "x", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V", "C", "onAttachedToWindow", "()V", "onDetachedFromWindow", "containerHeight", "w", "(ZIIIII)V", "footerHeight", "sheetTop", "bottomInset", "u", "(IIII)V", "q", "Lcom/facebook/react/bridge/ReactContext;", "getReactContext", "()Lcom/facebook/react/bridge/ReactContext;", "I", "lastContainerHeight", "v", "lastStableSheetState", "Z", "isAnimationControlledByKeyboard", "F", "lastSlideOffset", "lastBottomInset", "isCallbackRegistered", "com/swmansion/rnscreens/y$c", "Lcom/swmansion/rnscreens/y$c;", "insetsAnimation", "com/swmansion/rnscreens/y$b", "Lcom/swmansion/rnscreens/y$b;", "footerCallback", "getScreenParent", "screenParent", "getSheetBehavior", "sheetBehavior", "getHasReceivedInitialLayoutFromParent", "()Z", "hasReceivedInitialLayoutFromParent", "getReactHeight", "()I", "reactHeight", "getReactWidth", "reactWidth", "a", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class C2106y extends com.facebook.react.views.view.g {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final c insetsAnimation;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private b footerCallback;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final ReactContext reactContext;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private int lastContainerHeight;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int lastStableSheetState;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean isAnimationControlledByKeyboard;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private float lastSlideOffset;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private int lastBottomInset;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean isCallbackRegistered;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.y$b */
    /* JADX INFO: compiled from: ScreenFooter.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/swmansion/rnscreens/y$b", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;", "Landroid/view/View;", "bottomSheet", "", "newState", "Lqc/E;", "c", "(Landroid/view/View;I)V", "", "slideOffset", "b", "(Landroid/view/View;F)V", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends BottomSheetBehavior.f {
        b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View bottomSheet, float slideOffset) {
            kotlin.jvm.internal.l.g(bottomSheet, "bottomSheet");
            C2106y.this.lastSlideOffset = Math.max(slideOffset, 0.0f);
            if (C2106y.this.isAnimationControlledByKeyboard) {
                return;
            }
            C2106y c2106y = C2106y.this;
            int i10 = c2106y.lastContainerHeight;
            int reactHeight = C2106y.this.getReactHeight();
            C2106y c2106y2 = C2106y.this;
            c2106y.u(i10, reactHeight, c2106y2.B(c2106y2.lastSlideOffset), C2106y.this.lastBottomInset);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View bottomSheet, int newState) {
            kotlin.jvm.internal.l.g(bottomSheet, "bottomSheet");
            if (Ub.i.f9566a.b(newState)) {
                if (newState == 3 || newState == 4 || newState == 6) {
                    C2106y c2106y = C2106y.this;
                    c2106y.u(c2106y.lastContainerHeight, C2106y.this.getReactHeight(), C2106y.this.A(newState), C2106y.this.lastBottomInset);
                }
                C2106y.this.lastStableSheetState = newState;
            }
        }
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.y$c */
    /* JADX INFO: compiled from: ScreenFooter.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/swmansion/rnscreens/y$c", "Landroidx/core/view/u0$b;", "Landroidx/core/view/u0;", "animation", "Landroidx/core/view/u0$a;", "bounds", "onStart", "(Landroidx/core/view/u0;Landroidx/core/view/u0$a;)Landroidx/core/view/u0$a;", "Landroidx/core/view/H0;", "insets", "", "runningAnimations", "onProgress", "(Landroidx/core/view/H0;Ljava/util/List;)Landroidx/core/view/H0;", "Lqc/E;", "onEnd", "(Landroidx/core/view/u0;)V", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends C1411u0.b {
        c() {
            super(0);
        }

        @Override // androidx.core.view.C1411u0.b
        public void onEnd(C1411u0 animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            C2106y.this.isAnimationControlledByKeyboard = false;
        }

        @Override // androidx.core.view.C1411u0.b
        public H0 onProgress(H0 insets, List<C1411u0> runningAnimations) {
            kotlin.jvm.internal.l.g(insets, "insets");
            kotlin.jvm.internal.l.g(runningAnimations, "runningAnimations");
            C2106y.this.lastBottomInset = insets.f(H0.m.b()).f16214d - insets.f(H0.m.e()).f16214d;
            C2106y c2106y = C2106y.this;
            int i10 = c2106y.lastContainerHeight;
            int reactHeight = C2106y.this.getReactHeight();
            C2106y c2106y2 = C2106y.this;
            c2106y.u(i10, reactHeight, c2106y2.B(c2106y2.lastSlideOffset), C2106y.this.lastBottomInset);
            return insets;
        }

        @Override // androidx.core.view.C1411u0.b
        public C1411u0.a onStart(C1411u0 animation, C1411u0.a bounds) {
            kotlin.jvm.internal.l.g(animation, "animation");
            kotlin.jvm.internal.l.g(bounds, "bounds");
            C2106y.this.isAnimationControlledByKeyboard = true;
            C1411u0.a aVarOnStart = super.onStart(animation, bounds);
            kotlin.jvm.internal.l.f(aVarOnStart, "onStart(...)");
            return aVarOnStart;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2106y(ReactContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        this.reactContext = reactContext;
        this.lastStableSheetState = 5;
        c cVar = new c();
        this.insetsAnimation = cVar;
        Activity currentActivity = reactContext.getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("[RNScreens] Context detached from activity while creating ScreenFooter");
        }
        View decorView = currentActivity.getWindow().getDecorView();
        kotlin.jvm.internal.l.f(decorView, "getDecorView(...)");
        C1382f0.J0(decorView, cVar);
        this.footerCallback = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int A(int state) {
        BottomSheetBehavior<C2101t> bottomSheetBehaviorZ = z();
        if (state == 3) {
            return bottomSheetBehaviorZ.n0();
        }
        if (state == 4) {
            return this.lastContainerHeight - bottomSheetBehaviorZ.p0();
        }
        if (state == 5) {
            return this.lastContainerHeight;
        }
        if (state == 6) {
            return (int) (this.lastContainerHeight * (1 - bottomSheetBehaviorZ.o0()));
        }
        throw new IllegalArgumentException("[RNScreens] use of stable-state method for unstable state");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int B(float slideOffset) {
        C2101t screenParent = getScreenParent();
        return screenParent != null ? screenParent.getTop() : (int) D8.a.c(A(4), A(3), slideOffset);
    }

    private final boolean getHasReceivedInitialLayoutFromParent() {
        return this.lastContainerHeight > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getReactHeight() {
        return getMeasuredHeight();
    }

    private final int getReactWidth() {
        return getMeasuredWidth();
    }

    private final C2101t getScreenParent() {
        ViewParent parent = getParent();
        if (parent instanceof C2101t) {
            return (C2101t) parent;
        }
        return null;
    }

    private final BottomSheetBehavior<C2101t> getSheetBehavior() {
        return y().getSheetBehavior();
    }

    public static /* synthetic */ void v(C2106y c2106y, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i13 = 0;
        }
        c2106y.u(i10, i11, i12, i13);
    }

    private final C2101t y() {
        C2101t screenParent = getScreenParent();
        if (screenParent != null) {
            return screenParent;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final BottomSheetBehavior<C2101t> z() {
        BottomSheetBehavior<C2101t> sheetBehavior = getSheetBehavior();
        if (sheetBehavior != null) {
            return sheetBehavior;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void C(BottomSheetBehavior<C2101t> behavior) {
        kotlin.jvm.internal.l.g(behavior, "behavior");
        if (this.isCallbackRegistered) {
            behavior.A0(this.footerCallback);
            this.isCallbackRegistered = false;
        }
    }

    public final ReactContext getReactContext() {
        return this.reactContext;
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        BottomSheetBehavior<C2101t> sheetBehavior = getSheetBehavior();
        if (sheetBehavior != null) {
            x(sheetBehavior);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BottomSheetBehavior<C2101t> sheetBehavior = getSheetBehavior();
        if (sheetBehavior != null) {
            C(sheetBehavior);
        }
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (getHasReceivedInitialLayoutFromParent()) {
            u(this.lastContainerHeight, bottom - top, A(z().q0()), this.lastBottomInset);
        }
    }

    public final void u(int containerHeight, int footerHeight, int sheetTop, int bottomInset) {
        int iMax = ((containerHeight - footerHeight) - sheetTop) - Math.max(bottomInset, 0);
        int reactHeight = getReactHeight();
        setTop(Math.max(iMax, 0));
        setBottom(getTop() + reactHeight);
    }

    public final void w(boolean changed, int left, int top, int right, int bottom, int containerHeight) {
        this.lastContainerHeight = containerHeight;
        v(this, containerHeight, getReactHeight(), A(z().q0()), 0, 8, null);
    }

    public final void x(BottomSheetBehavior<C2101t> behavior) {
        kotlin.jvm.internal.l.g(behavior, "behavior");
        if (this.isCallbackRegistered) {
            return;
        }
        behavior.Y(this.footerCallback);
        this.isCallbackRegistered = true;
    }
}
