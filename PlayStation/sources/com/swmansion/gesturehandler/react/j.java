package com.swmansion.gesturehandler.react;

import Sb.C1069d;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.InterfaceC1989y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RNGestureHandlerRootHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00152\u00020\u0001:\u0002\u001e\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010)R\u0016\u0010+\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010)¨\u0006,"}, d2 = {"Lcom/swmansion/gesturehandler/react/j;", "", "Lcom/facebook/react/bridge/ReactContext;", "context", "Landroid/view/ViewGroup;", "wrappedView", "<init>", "(Lcom/facebook/react/bridge/ReactContext;Landroid/view/ViewGroup;)V", "Lqc/E;", "k", "()V", "j", "i", "Landroid/view/MotionEvent;", "ev", "", "e", "(Landroid/view/MotionEvent;)Z", "", "viewTag", "blockNativeResponder", "g", "(IZ)V", "Landroid/view/View;", "view", "d", "(Landroid/view/View;)V", "a", "Lcom/facebook/react/bridge/ReactContext;", "LSb/i;", "b", "LSb/i;", "orchestrator", "LSb/d;", "c", "LSb/d;", "jsGestureHandler", "Landroid/view/ViewGroup;", "f", "()Landroid/view/ViewGroup;", "rootView", "Z", "shouldIntercept", "passingTouch", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ReactContext context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Sb.i orchestrator;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C1069d<?> jsGestureHandler;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ViewGroup rootView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean shouldIntercept;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean passingTouch;

    /* JADX INFO: renamed from: com.swmansion.gesturehandler.react.j$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RNGestureHandlerRootHelper.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/swmansion/gesturehandler/react/j$a;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "viewGroup", "b", "(Landroid/view/ViewGroup;)Landroid/view/ViewGroup;", "", "MIN_ALPHA_FOR_TOUCH", "F", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ViewGroup b(ViewGroup viewGroup) {
            UiThreadUtil.assertOnUiThread();
            ViewParent parent = viewGroup;
            while (parent != null && !(parent instanceof InterfaceC1989y0)) {
                parent = parent.getParent();
            }
            if (parent != null) {
                return (ViewGroup) parent;
            }
            throw new IllegalStateException(("View " + viewGroup + " has not been mounted under ReactRootView").toString());
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RNGestureHandlerRootHelper.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0080\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/swmansion/gesturehandler/react/j$b;", "LSb/d;", "Lcom/swmansion/gesturehandler/react/j;", "<init>", "(Lcom/swmansion/gesturehandler/react/j;)V", "Landroid/view/MotionEvent;", "event", "Lqc/E;", "S0", "(Landroid/view/MotionEvent;)V", "sourceEvent", "h0", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V", "i0", "g0", "()V", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class b extends C1069d<b> {
        public b() {
        }

        private final void S0(MotionEvent event) {
            Sb.i orchestrator;
            if (getState() == 0 && (!j.this.shouldIntercept || (orchestrator = getOrchestrator()) == null || !orchestrator.v())) {
                n();
                j.this.shouldIntercept = false;
            }
            if (event.getActionMasked() == 1 || event.getActionMasked() == 10) {
                z();
            }
        }

        @Override // Sb.C1069d
        protected void g0() {
            j.this.shouldIntercept = true;
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setAction(3);
            if (j.this.getRootView() instanceof InterfaceC1989y0) {
                ((InterfaceC1989y0) j.this.getRootView()).b(j.this.getRootView(), motionEventObtain);
            }
            motionEventObtain.recycle();
        }

        @Override // Sb.C1069d
        protected void h0(MotionEvent event, MotionEvent sourceEvent) {
            kotlin.jvm.internal.l.g(event, "event");
            kotlin.jvm.internal.l.g(sourceEvent, "sourceEvent");
            S0(event);
        }

        @Override // Sb.C1069d
        protected void i0(MotionEvent event, MotionEvent sourceEvent) {
            kotlin.jvm.internal.l.g(event, "event");
            kotlin.jvm.internal.l.g(sourceEvent, "sourceEvent");
            S0(event);
        }
    }

    public j(ReactContext context, ViewGroup wrappedView) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(wrappedView, "wrappedView");
        this.context = context;
        UiThreadUtil.assertOnUiThread();
        int id2 = wrappedView.getId();
        if (id2 < 1) {
            throw new IllegalStateException(("Expect view tag to be set for " + wrappedView).toString());
        }
        kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        NativeModule nativeModule = ((D0) context).b().getNativeModule((Class<NativeModule>) RNGestureHandlerModule.class);
        kotlin.jvm.internal.l.d(nativeModule);
        RNGestureHandlerModule rNGestureHandlerModule = (RNGestureHandlerModule) nativeModule;
        h registry = rNGestureHandlerModule.getRegistry();
        ViewGroup viewGroupB = INSTANCE.b(wrappedView);
        this.rootView = viewGroupB;
        Log.i("ReactNative", "[GESTURE HANDLER] Initialize gesture handler for root view " + viewGroupB);
        Sb.i iVar = new Sb.i(wrappedView, registry, new n());
        iVar.F(0.1f);
        this.orchestrator = iVar;
        b bVar = new b();
        bVar.G0(-id2);
        this.jsGestureHandler = bVar;
        registry.j(bVar);
        registry.c(bVar.getTag(), id2, 3);
        rNGestureHandlerModule.registerRootHelper(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(j jVar) {
        jVar.k();
    }

    private final void k() {
        C1069d<?> c1069d = this.jsGestureHandler;
        if (c1069d == null || c1069d.getState() != 2) {
            return;
        }
        c1069d.i();
        c1069d.z();
    }

    public final void d(View view) {
        kotlin.jvm.internal.l.g(view, "view");
        Sb.i iVar = this.orchestrator;
        if (iVar != null) {
            iVar.f(view);
        }
    }

    public final boolean e(MotionEvent ev) {
        kotlin.jvm.internal.l.g(ev, "ev");
        this.passingTouch = true;
        Sb.i iVar = this.orchestrator;
        kotlin.jvm.internal.l.d(iVar);
        iVar.B(ev);
        this.passingTouch = false;
        return this.shouldIntercept;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final ViewGroup getRootView() {
        return this.rootView;
    }

    public final void g(int viewTag, boolean blockNativeResponder) {
        if (blockNativeResponder) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.gesturehandler.react.i
                @Override // java.lang.Runnable
                public final void run() {
                    j.h(this.f30150q);
                }
            });
        }
    }

    public final void i() {
        if (this.orchestrator == null || this.passingTouch) {
            return;
        }
        k();
    }

    public final void j() {
        Log.i("ReactNative", "[GESTURE HANDLER] Tearing down gesture handler registered for root view " + this.rootView);
        ReactContext reactContext = this.context;
        kotlin.jvm.internal.l.e(reactContext, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        NativeModule nativeModule = ((D0) reactContext).b().getNativeModule((Class<NativeModule>) RNGestureHandlerModule.class);
        kotlin.jvm.internal.l.d(nativeModule);
        RNGestureHandlerModule rNGestureHandlerModule = (RNGestureHandlerModule) nativeModule;
        h registry = rNGestureHandlerModule.getRegistry();
        C1069d<?> c1069d = this.jsGestureHandler;
        kotlin.jvm.internal.l.d(c1069d);
        registry.g(c1069d.getTag());
        rNGestureHandlerModule.unregisterRootHelper(this);
    }
}
