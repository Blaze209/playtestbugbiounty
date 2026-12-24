package com.swmansion.rnscreens;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.Choreographer;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.H0;
import com.facebook.react.uimanager.D0;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.swmansion.rnscreens.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomToolbar.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00105\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00102¨\u00066"}, d2 = {"Lcom/swmansion/rnscreens/d;", "Landroidx/appcompat/widget/Toolbar;", "Landroid/content/Context;", "context", "Lcom/swmansion/rnscreens/X;", "config", "<init>", "(Landroid/content/Context;Lcom/swmansion/rnscreens/X;)V", "", "left", "top", "right", "bottom", "Lqc/E;", "V", "(IIII)V", "W", "()V", "requestLayout", "Landroid/view/WindowInsets;", "insets", "onApplyWindowInsets", "(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;", "", "hasSizeChanged", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "X", "q0", "Lcom/swmansion/rnscreens/X;", "getConfig", "()Lcom/swmansion/rnscreens/X;", "Landroidx/core/graphics/d;", "r0", "Landroidx/core/graphics/d;", "lastInsets", "s0", "Z", "isForceShadowStateUpdateOnLayoutRequested", "t0", "isLayoutEnqueued", "Landroid/view/Choreographer$FrameCallback;", "u0", "Landroid/view/Choreographer$FrameCallback;", "layoutCallback", "getShouldAvoidDisplayCutout", "()Z", "shouldAvoidDisplayCutout", "getShouldApplyTopInset", "shouldApplyTopInset", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public class C2086d extends Toolbar {

    /* JADX INFO: renamed from: q0, reason: collision with root package name and from kotlin metadata */
    private final X config;

    /* JADX INFO: renamed from: r0, reason: collision with root package name and from kotlin metadata */
    private androidx.core.graphics.d lastInsets;

    /* JADX INFO: renamed from: s0, reason: collision with root package name and from kotlin metadata */
    private boolean isForceShadowStateUpdateOnLayoutRequested;

    /* JADX INFO: renamed from: t0, reason: collision with root package name and from kotlin metadata */
    private boolean isLayoutEnqueued;

    /* JADX INFO: renamed from: u0, reason: collision with root package name and from kotlin metadata */
    private final Choreographer.FrameCallback layoutCallback;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.d$a */
    /* JADX INFO: compiled from: CustomToolbar.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/swmansion/rnscreens/d$a", "Landroid/view/Choreographer$FrameCallback;", "", "frameTimeNanos", "Lqc/E;", "doFrame", "(J)V", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements Choreographer.FrameCallback {
        a() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long frameTimeNanos) {
            C2086d.this.isLayoutEnqueued = false;
            C2086d c2086d = C2086d.this;
            c2086d.measure(View.MeasureSpec.makeMeasureSpec(c2086d.getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(C2086d.this.getHeight(), Integer.MIN_VALUE));
            C2086d c2086d2 = C2086d.this;
            c2086d2.layout(c2086d2.getLeft(), C2086d.this.getTop(), C2086d.this.getRight(), C2086d.this.getBottom());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2086d(Context context, X config) {
        super(context);
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(config, "config");
        this.config = config;
        androidx.core.graphics.d NONE = androidx.core.graphics.d.f16210e;
        kotlin.jvm.internal.l.f(NONE, "NONE");
        this.lastInsets = NONE;
        this.layoutCallback = new a();
    }

    private final void V(int left, int top, int right, int bottom) {
        W();
        setPadding(left, top, right, bottom);
    }

    private final void W() {
        this.isForceShadowStateUpdateOnLayoutRequested = getShouldAvoidDisplayCutout();
    }

    private final boolean getShouldApplyTopInset() {
        return this.config.getIsTopInsetEnabled();
    }

    private final boolean getShouldAvoidDisplayCutout() {
        return this.config.getIsTopInsetEnabled();
    }

    public final void X() {
        setContentInsetStartWithNavigation(this.config.getPreferredContentInsetStartWithNavigation());
        L(this.config.getPreferredContentInsetStart(), this.config.getDefaultStartInset());
    }

    public final X getConfig() {
        return this.config;
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets insets) {
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(insets);
        WindowInsets rootWindowInsets = getRootWindowInsets();
        androidx.core.graphics.d dVarB = p064dc.d.b(this, H0.m.a(), rootWindowInsets, false, 4, null);
        androidx.core.graphics.d dVarB2 = p064dc.d.b(this, H0.m.g(), rootWindowInsets, false, 4, null);
        androidx.core.graphics.d dVarA = p064dc.d.a(this, H0.m.g(), rootWindowInsets, true);
        androidx.core.graphics.d dVarC = androidx.core.graphics.d.c(dVarB.f16211a + dVarB2.f16211a, 0, dVarB.f16213c + dVarB2.f16213c, 0);
        kotlin.jvm.internal.l.f(dVarC, "of(...)");
        androidx.core.graphics.d dVarC2 = androidx.core.graphics.d.c(0, Math.max(dVarB.f16212b, getShouldApplyTopInset() ? dVarA.f16212b : 0), 0, Math.max(dVarB.f16214d, 0));
        kotlin.jvm.internal.l.f(dVarC2, "of(...)");
        androidx.core.graphics.d dVarA2 = androidx.core.graphics.d.a(dVarC, dVarC2);
        kotlin.jvm.internal.l.f(dVarA2, "add(...)");
        if (!kotlin.jvm.internal.l.c(this.lastInsets, dVarA2)) {
            this.lastInsets = dVarA2;
            V(dVarA2.f16211a, dVarA2.f16212b, dVarA2.f16213c, dVarA2.f16214d);
        }
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean hasSizeChanged, int l10, int t10, int r10, int b10) {
        super.onLayout(hasSizeChanged, l10, t10, r10, b10);
        this.config.k(this, hasSizeChanged || this.isForceShadowStateUpdateOnLayoutRequested);
        this.isForceShadowStateUpdateOnLayoutRequested = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        Window window;
        WindowManager.LayoutParams attributes;
        super.requestLayout();
        Context context = getContext();
        kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        Activity currentActivity = ((D0) context).getCurrentActivity();
        Integer numValueOf = (currentActivity == null || (window = currentActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : Integer.valueOf(attributes.softInputMode);
        if (Build.VERSION.SDK_INT > 29 || numValueOf == null || numValueOf.intValue() != 32 || this.isLayoutEnqueued || this.layoutCallback == null) {
            return;
        }
        this.isLayoutEnqueued = true;
        com.facebook.react.modules.core.b.INSTANCE.a().k(com.facebook.react.modules.core.b.a.NATIVE_ANIMATED_MODULE, this.layoutCallback);
    }
}
