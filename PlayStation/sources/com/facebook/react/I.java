package com.facebook.react;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C1382f0;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BridgeReactContext;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.CatalystInstanceImpl;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.JavaScriptExecutor;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.NativeModuleRegistry;
import com.facebook.react.bridge.NotThreadSafeBridgeIdleDebugListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactCxxErrorHandler;
import com.facebook.react.bridge.ReactInstanceManagerInspectorTarget;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.bridge.queue.ReactQueueConfigurationSpec;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.devsupport.InterfaceC1924z;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.facebook.react.internal.turbomodule.core.TurboModuleManager;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.appregistry.AppRegistry;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.uimanager.C1984w;
import com.facebook.react.uimanager.InterfaceC1972p0;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.soloader.SoLoader;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ReactInstanceManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class I {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final String f24116E = "I";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final U.a f24117A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private List<ViewManager> f24118B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile LifecycleState f24122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f24123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Thread f24124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final JavaScriptExecutorFactory f24125e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final JSBundleLoader f24127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f24128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<N> f24129i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p151j6.d f24130j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f24131k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f24132l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f24133m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final NotThreadSafeBridgeIdleDebugListener f24134n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile ReactContext f24136p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f24137q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private p331v6.a f24138r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Activity f24139s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ReactInstanceManagerInspectorTarget f24140t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ComponentCallbacks2C1931k f24144x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final JSExceptionHandler f24145y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final UIManagerProvider f24146z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<InterfaceC1972p0> f24121a = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Collection<String> f24126f = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Object f24135o = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Collection<A> f24141u = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile boolean f24142v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private volatile Boolean f24143w = Boolean.FALSE;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f24119C = true;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private volatile boolean f24120D = false;

    /* JADX INFO: compiled from: ReactInstanceManager.java */
    class a implements p331v6.a {
        a() {
        }

        @Override // p331v6.a
        public void d() {
            I.this.N();
        }
    }

    /* JADX INFO: compiled from: ReactInstanceManager.java */
    class b implements com.facebook.react.devsupport.P {
        b() {
        }

        @Override // com.facebook.react.devsupport.P
        public View b(String str) {
            Activity activityK = k();
            if (activityK == null) {
                return null;
            }
            Z z10 = new Z(activityK);
            z10.setIsFabric(p211n6.b.i());
            z10.u(I.this, str, new Bundle());
            return z10;
        }

        @Override // com.facebook.react.devsupport.P
        public void e(View view) {
            if (view instanceof Z) {
                ((Z) view).v();
            }
        }

        @Override // com.facebook.react.devsupport.P
        public void i() {
            I.this.y0();
        }

        @Override // com.facebook.react.devsupport.P
        public Activity k() {
            return I.this.f24139s;
        }

        @Override // com.facebook.react.devsupport.P
        public JavaScriptExecutorFactory l() {
            return I.this.F();
        }
    }

    /* JADX INFO: compiled from: ReactInstanceManager.java */
    class c implements p151j6.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p346w6.a f24149a;

        c(p346w6.a aVar) {
            this.f24149a = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(boolean z10, p346w6.a aVar) {
            if (I.this.f24120D) {
                return;
            }
            if (z10) {
                I.this.f24130j.s();
                return;
            }
            if (I.this.f24130j.B() && !aVar.m() && !I.this.f24119C) {
                I.this.j0();
            } else {
                aVar.g(false);
                I.this.q0();
            }
        }

        @Override // p151j6.g
        public void a(final boolean z10) {
            final p346w6.a aVar = this.f24149a;
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.J
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24159q.c(z10, aVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ReactInstanceManager.java */
    static class e implements ReactInstanceManagerInspectorTarget.TargetDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<I> f24153a;

        /* JADX INFO: compiled from: ReactInstanceManager.java */
        class a implements j6.d.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ I f24154a;

            a(I i10) {
                this.f24154a = i10;
            }
        }

        public e(I i10) {
            this.f24153a = new WeakReference<>(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            I i10 = this.f24153a.get();
            if (i10 != null) {
                i10.f24130j.s();
            }
        }

        @Override // com.facebook.react.bridge.ReactInstanceManagerInspectorTarget.TargetDelegate
        public Map<String, String> getMetadata() {
            I i10 = this.f24153a.get();
            return com.facebook.react.modules.systeminfo.a.e(i10 != null ? i10.f24137q : null);
        }

        @Override // com.facebook.react.bridge.ReactInstanceManagerInspectorTarget.TargetDelegate
        public void loadNetworkResource(String str, InspectorNetworkRequestListener inspectorNetworkRequestListener) {
            p136i6.a.a(str, inspectorNetworkRequestListener);
        }

        @Override // com.facebook.react.bridge.ReactInstanceManagerInspectorTarget.TargetDelegate
        public void onReload() {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.K
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24162q.b();
                }
            });
        }

        @Override // com.facebook.react.bridge.ReactInstanceManagerInspectorTarget.TargetDelegate
        public void onSetPausedInDebuggerMessage(String str) {
            I i10 = this.f24153a.get();
            if (i10 == null) {
                return;
            }
            if (str == null) {
                i10.f24130j.h();
            } else {
                i10.f24130j.a(str, new a(i10));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ReactInstanceManager.java */
    class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final JavaScriptExecutorFactory f24156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final JSBundleLoader f24157b;

        public f(JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader) {
            this.f24156a = (JavaScriptExecutorFactory) p009a6.a.c(javaScriptExecutorFactory);
            this.f24157b = (JSBundleLoader) p009a6.a.c(jSBundleLoader);
        }

        public JSBundleLoader a() {
            return this.f24157b;
        }

        public JavaScriptExecutorFactory b() {
            return this.f24156a;
        }
    }

    I(Context context, Activity activity, p331v6.a aVar, JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader, String str, List<N> list, boolean z10, InterfaceC1924z interfaceC1924z, boolean z11, boolean z12, NotThreadSafeBridgeIdleDebugListener notThreadSafeBridgeIdleDebugListener, LifecycleState lifecycleState, JSExceptionHandler jSExceptionHandler, p151j6.i iVar, boolean z13, p151j6.a aVar2, int i10, int i11, UIManagerProvider uIManagerProvider, Map<String, B6.f> map, U.a aVar3, p058d6.h hVar, p151j6.b bVar, p196m6.b bVar2, p151j6.h hVar2) {
        M4.a.b(f24116E, "ReactInstanceManager.ctor()");
        L(context);
        C1984w.f(context);
        this.f24137q = context;
        this.f24139s = activity;
        this.f24138r = aVar;
        this.f24125e = javaScriptExecutorFactory;
        this.f24127g = jSBundleLoader;
        this.f24128h = str;
        ArrayList arrayList = new ArrayList();
        this.f24129i = arrayList;
        this.f24131k = z10;
        this.f24132l = z11;
        this.f24133m = z12;
        X6.a.c(0L, "ReactInstanceManager.initDevSupportManager");
        p151j6.d dVarA = interfaceC1924z.a(context, w(), str, z10, iVar, aVar2, i10, map, hVar, bVar, hVar2);
        this.f24130j = dVarA;
        X6.a.i(0L);
        this.f24134n = notThreadSafeBridgeIdleDebugListener;
        this.f24122b = lifecycleState;
        this.f24144x = new ComponentCallbacks2C1931k(context);
        this.f24145y = jSExceptionHandler;
        this.f24117A = aVar3;
        synchronized (arrayList) {
            try {
                W4.c.a().c(X4.a.RN_CORE, "RNCore: Use Split Packages");
                arrayList.add(new C1898c(this, new a(), z13, i11));
                if (z10) {
                    arrayList.add(new C1926f());
                }
                arrayList.addAll(list);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f24146z = uIManagerProvider;
        com.facebook.react.modules.core.b.i(bVar2 != null ? bVar2 : p196m6.a.b());
        if (z10) {
            dVarA.A();
        }
        s0();
    }

    private void C(InterfaceC1972p0 interfaceC1972p0, ReactContext reactContext) {
        M4.a.b("ReactNative", "ReactInstanceManager.detachRootViewFromInstance()");
        UiThreadUtil.assertOnUiThread();
        if (interfaceC1972p0.getState().compareAndSet(1, 0)) {
            int uIManagerType = interfaceC1972p0.getUIManagerType();
            if (uIManagerType != 2) {
                ((AppRegistry) reactContext.getCatalystInstance().getJSModule(AppRegistry.class)).unmountApplicationComponentAtRootTag(interfaceC1972p0.getRootViewTag());
                return;
            }
            int rootViewTag = interfaceC1972p0.getRootViewTag();
            if (rootViewTag != -1) {
                UIManager uIManagerG = J0.g(reactContext, uIManagerType);
                if (uIManagerG != null) {
                    uIManagerG.stopSurface(rootViewTag);
                } else {
                    M4.a.J("ReactNative", "Failed to stop surface, UIManager has already gone away");
                }
            } else {
                ReactSoftExceptionLogger.logSoftException(f24116E, new RuntimeException("detachRootViewFromInstance called with ReactRootView with invalid id"));
            }
            v(interfaceC1972p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JavaScriptExecutorFactory F() {
        return this.f24125e;
    }

    private ReactInstanceManagerInspectorTarget G() {
        if (this.f24140t == null && InspectorFlags.getFuseboxEnabled()) {
            this.f24140t = new ReactInstanceManagerInspectorTarget(new e(this));
        }
        return this.f24140t;
    }

    static void L(Context context) {
        SoLoader.m(context, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        UiThreadUtil.assertOnUiThread();
        p331v6.a aVar = this.f24138r;
        if (aVar != null) {
            aVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O(int i10, InterfaceC1972p0 interfaceC1972p0) {
        X6.a.g(0L, "pre_rootView.onAttachedToReactInstance", i10);
        interfaceC1972p0.a(101);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P() {
        f fVar = this.f24123c;
        if (fVar != null) {
            u0(fVar);
            this.f24123c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(ReactApplicationContext reactApplicationContext) {
        try {
            v0(reactApplicationContext);
        } catch (Exception e10) {
            this.f24130j.handleException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(f fVar) {
        ReactMarker.logMarker(ReactMarkerConstants.REACT_CONTEXT_THREAD_END);
        synchronized (this.f24143w) {
            while (this.f24143w.booleanValue()) {
                try {
                    this.f24143w.wait();
                } catch (InterruptedException unused) {
                }
            }
        }
        this.f24142v = true;
        try {
            Process.setThreadPriority(-4);
            ReactMarker.logMarker(ReactMarkerConstants.VM_INIT);
            final ReactApplicationContext reactApplicationContextX = x(fVar.b().create(), fVar.a());
            try {
                this.f24124d = null;
                ReactMarker.logMarker(ReactMarkerConstants.PRE_SETUP_REACT_CONTEXT_START);
                Runnable runnable = new Runnable() { // from class: com.facebook.react.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f24110q.P();
                    }
                };
                reactApplicationContextX.runOnNativeModulesQueueThread(new Runnable() { // from class: com.facebook.react.E
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f24111q.Q(reactApplicationContextX);
                    }
                });
                UiThreadUtil.runOnUiThread(runnable);
            } catch (Exception e10) {
                this.f24130j.handleException(e10);
            }
        } catch (Exception e11) {
            this.f24142v = false;
            this.f24124d = null;
            this.f24130j.handleException(e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(A[] aArr, ReactApplicationContext reactApplicationContext) {
        W();
        for (A a10 : aArr) {
            if (a10 != null) {
                a10.a(reactApplicationContext);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void T() {
        Process.setThreadPriority(0);
        ReactMarker.logMarker(ReactMarkerConstants.CHANGE_THREAD_PRIORITY, "js_default");
    }

    private void V() {
        M4.a.g(f24116E, "ReactInstanceManager.destroy called", new RuntimeException("ReactInstanceManager.destroy called"));
    }

    private synchronized void W() {
        if (this.f24122b == LifecycleState.RESUMED) {
            Z(true);
        }
    }

    private synchronized void X() {
        try {
            ReactContext reactContextD = D();
            if (reactContextD != null) {
                if (this.f24122b == LifecycleState.RESUMED) {
                    reactContextD.onHostPause();
                    this.f24122b = LifecycleState.BEFORE_RESUME;
                }
                if (this.f24122b == LifecycleState.BEFORE_RESUME) {
                    reactContextD.onHostDestroy(this.f24133m);
                }
            }
            this.f24122b = LifecycleState.BEFORE_CREATE;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void Y() {
        try {
            ReactContext reactContextD = D();
            if (reactContextD != null) {
                if (this.f24122b == LifecycleState.BEFORE_CREATE) {
                    reactContextD.onHostResume(this.f24139s);
                    reactContextD.onHostPause();
                } else if (this.f24122b == LifecycleState.RESUMED) {
                    reactContextD.onHostPause();
                }
            }
            this.f24122b = LifecycleState.BEFORE_RESUME;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void Z(boolean z10) {
        try {
            ReactContext reactContextD = D();
            if (reactContextD != null && (z10 || this.f24122b == LifecycleState.BEFORE_RESUME || this.f24122b == LifecycleState.BEFORE_CREATE)) {
                reactContextD.onHostResume(this.f24139s);
            }
            this.f24122b = LifecycleState.RESUMED;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0() {
        M4.a.b("ReactNative", "ReactInstanceManager.onJSBundleLoadedFromServer()");
        p0(this.f24125e, JSBundleLoader.createCachedBundleFromNetworkLoader(this.f24130j.w(), this.f24130j.l()));
    }

    private void n0(N n10, C1932l c1932l) {
        X6.b.a(0L, "processPackage").b("className", n10.getClass().getSimpleName()).c();
        boolean z10 = n10 instanceof P;
        if (z10) {
            ((P) n10).a();
        }
        c1932l.b(n10);
        if (z10) {
            ((P) n10).b();
        }
        X6.b.b(0L).c();
    }

    private NativeModuleRegistry o0(ReactApplicationContext reactApplicationContext, List<N> list) {
        C1932l c1932l = new C1932l(reactApplicationContext);
        ReactMarker.logMarker(ReactMarkerConstants.PROCESS_PACKAGES_START);
        synchronized (this.f24129i) {
            try {
                Iterator<N> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        N next = it.next();
                        X6.a.c(0L, "createAndProcessCustomReactPackage");
                        try {
                            n0(next, c1932l);
                            X6.a.i(0L);
                        } catch (Throwable th) {
                            X6.a.i(0L);
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ReactMarker.logMarker(ReactMarkerConstants.PROCESS_PACKAGES_END);
        ReactMarker.logMarker(ReactMarkerConstants.BUILD_NATIVE_MODULE_REGISTRY_START);
        X6.a.c(0L, "buildNativeModuleRegistry");
        try {
            return c1932l.a();
        } finally {
            X6.a.i(0L);
            ReactMarker.logMarker(ReactMarkerConstants.BUILD_NATIVE_MODULE_REGISTRY_END);
        }
    }

    private void p0(JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader) {
        M4.a.b("ReactNative", "ReactInstanceManager.recreateReactContextInBackground()");
        UiThreadUtil.assertOnUiThread();
        f fVar = new f(javaScriptExecutorFactory, jSBundleLoader);
        if (this.f24124d == null) {
            u0(fVar);
        } else {
            this.f24123c = fVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0() {
        M4.a.b(f24116E, "ReactInstanceManager.recreateReactContextInBackgroundFromBundleLoader()");
        W4.c.a().c(X4.a.RN_CORE, "RNCore: load from BundleLoader");
        p0(this.f24125e, this.f24127g);
    }

    private void r0() {
        M4.a.b(f24116E, "ReactInstanceManager.recreateReactContextInBackgroundInner()");
        W4.c.a().c(X4.a.RN_CORE, "RNCore: recreateReactContextInBackground");
        UiThreadUtil.assertOnUiThread();
        if (this.f24131k && this.f24128h != null) {
            p346w6.a aVarY = this.f24130j.getDevSettings();
            if (!X6.a.j(0L)) {
                if (this.f24127g == null) {
                    this.f24130j.s();
                    return;
                } else {
                    this.f24130j.x(new c(aVarY));
                    return;
                }
            }
        }
        q0();
    }

    private void s0() {
        Method method;
        try {
            method = I.class.getMethod("J", Exception.class);
        } catch (NoSuchMethodException e10) {
            M4.a.n("ReactInstanceHolder", "Failed to set cxx error handler function", e10);
            method = null;
        }
        ReactCxxErrorHandler.setHandleErrorFunc(this, method);
    }

    private void t(final InterfaceC1972p0 interfaceC1972p0) {
        final int iAddRootView;
        M4.a.b("ReactNative", "ReactInstanceManager.attachRootViewToInstance()");
        if (interfaceC1972p0.getState().compareAndSet(0, 1)) {
            X6.a.c(0L, "attachRootViewToInstance");
            UIManager uIManagerG = J0.g(this.f24136p, interfaceC1972p0.getUIManagerType());
            if (uIManagerG == null) {
                throw new IllegalStateException("Unable to attach a rootView to ReactInstance when UIManager is not properly initialized.");
            }
            Bundle appProperties = interfaceC1972p0.getAppProperties();
            if (interfaceC1972p0.getUIManagerType() == 2) {
                iAddRootView = uIManagerG.startSurface(interfaceC1972p0.getRootViewGroup(), interfaceC1972p0.getJSModuleName(), appProperties == null ? new WritableNativeMap() : Arguments.fromBundle(appProperties), interfaceC1972p0.getWidthMeasureSpec(), interfaceC1972p0.getHeightMeasureSpec());
                interfaceC1972p0.setShouldLogContentAppeared(true);
            } else {
                iAddRootView = uIManagerG.addRootView(interfaceC1972p0.getRootViewGroup(), appProperties == null ? new WritableNativeMap() : Arguments.fromBundle(appProperties));
                interfaceC1972p0.setRootViewTag(iAddRootView);
                interfaceC1972p0.c();
            }
            X6.a.a(0L, "pre_rootView.onAttachedToReactInstance", iAddRootView);
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.B
                @Override // java.lang.Runnable
                public final void run() {
                    I.O(iAddRootView, interfaceC1972p0);
                }
            });
            X6.a.i(0L);
        }
    }

    public static L u() {
        return new L();
    }

    private void u0(final f fVar) {
        M4.a.b("ReactNative", "ReactInstanceManager.runCreateReactContextOnNewThread()");
        UiThreadUtil.assertOnUiThread();
        p009a6.a.b(!this.f24120D, "Cannot create a new React context on an invalidated ReactInstanceManager");
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGE_LOADING_START);
        synchronized (this.f24121a) {
            synchronized (this.f24135o) {
                try {
                    if (this.f24136p != null) {
                        x0(this.f24136p);
                        this.f24136p = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f24124d = new Thread(null, new Runnable() { // from class: com.facebook.react.C
            @Override // java.lang.Runnable
            public final void run() {
                this.f24108q.R(fVar);
            }
        }, "create_react_context");
        ReactMarker.logMarker(ReactMarkerConstants.REACT_CONTEXT_THREAD_START);
        this.f24124d.start();
    }

    private void v(InterfaceC1972p0 interfaceC1972p0) {
        UiThreadUtil.assertOnUiThread();
        interfaceC1972p0.getState().compareAndSet(1, 0);
        ViewGroup rootViewGroup = interfaceC1972p0.getRootViewGroup();
        rootViewGroup.removeAllViews();
        rootViewGroup.setId(-1);
    }

    private void v0(final ReactApplicationContext reactApplicationContext) {
        M4.a.b("ReactNative", "ReactInstanceManager.setupReactContext()");
        ReactMarker.logMarker(ReactMarkerConstants.PRE_SETUP_REACT_CONTEXT_END);
        ReactMarker.logMarker(ReactMarkerConstants.SETUP_REACT_CONTEXT_START);
        X6.a.c(0L, "setupReactContext");
        synchronized (this.f24121a) {
            try {
                synchronized (this.f24135o) {
                    this.f24136p = (ReactContext) p009a6.a.c(reactApplicationContext);
                }
                CatalystInstance catalystInstance = (CatalystInstance) p009a6.a.c(reactApplicationContext.getCatalystInstance());
                catalystInstance.initialize();
                this.f24130j.r(reactApplicationContext);
                this.f24144x.a(catalystInstance);
                ReactMarker.logMarker(ReactMarkerConstants.ATTACH_MEASURED_ROOT_VIEWS_START);
                Iterator<InterfaceC1972p0> it = this.f24121a.iterator();
                while (it.hasNext()) {
                    t(it.next());
                }
                ReactMarker.logMarker(ReactMarkerConstants.ATTACH_MEASURED_ROOT_VIEWS_END);
            } catch (Throwable th) {
                throw th;
            }
        }
        final A[] aArr = (A[]) this.f24141u.toArray(new A[this.f24141u.size()]);
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.F
            @Override // java.lang.Runnable
            public final void run() {
                this.f24113q.S(aArr, reactApplicationContext);
            }
        });
        reactApplicationContext.runOnJSQueueThread(new Runnable() { // from class: com.facebook.react.G
            @Override // java.lang.Runnable
            public final void run() {
                I.T();
            }
        });
        reactApplicationContext.runOnNativeModulesQueueThread(new Runnable() { // from class: com.facebook.react.H
            @Override // java.lang.Runnable
            public final void run() {
                Process.setThreadPriority(0);
            }
        });
        X6.a.i(0L);
        ReactMarker.logMarker(ReactMarkerConstants.SETUP_REACT_CONTEXT_END);
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGE_LOADING_END);
    }

    private com.facebook.react.devsupport.P w() {
        return new b();
    }

    private ReactApplicationContext x(JavaScriptExecutor javaScriptExecutor, JSBundleLoader jSBundleLoader) {
        UIManager uIManagerCreateUIManager;
        U.a aVar;
        M4.a.b("ReactNative", "ReactInstanceManager.createReactContext()");
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_REACT_CONTEXT_START, javaScriptExecutor.getName());
        BridgeReactContext bridgeReactContext = new BridgeReactContext(this.f24137q);
        JSExceptionHandler jSExceptionHandler = this.f24145y;
        if (jSExceptionHandler == null) {
            jSExceptionHandler = this.f24130j;
        }
        bridgeReactContext.setJSExceptionHandler(jSExceptionHandler);
        CatalystInstanceImpl.Builder inspectorTarget = new CatalystInstanceImpl.Builder().setReactQueueConfigurationSpec(ReactQueueConfigurationSpec.createDefault()).setJSExecutor(javaScriptExecutor).setRegistry(o0(bridgeReactContext, this.f24129i)).setJSBundleLoader(jSBundleLoader).setJSExceptionHandler(jSExceptionHandler).setInspectorTarget(G());
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_CATALYST_INSTANCE_START);
        X6.a.c(0L, "createCatalystInstance");
        try {
            CatalystInstanceImpl catalystInstanceImplBuild = inspectorTarget.build();
            X6.a.i(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_CATALYST_INSTANCE_END);
            bridgeReactContext.initializeWithInstance(catalystInstanceImplBuild);
            catalystInstanceImplBuild.getRuntimeScheduler();
            if (p211n6.b.u() && (aVar = this.f24117A) != null) {
                TurboModuleManager turboModuleManager = new TurboModuleManager(catalystInstanceImplBuild.getRuntimeExecutor(), aVar.c(this.f24129i).d(bridgeReactContext).a(), catalystInstanceImplBuild.getJSCallInvokerHolder(), catalystInstanceImplBuild.getNativeMethodCallInvokerHolder());
                catalystInstanceImplBuild.setTurboModuleRegistry(turboModuleManager);
                Iterator<String> it = turboModuleManager.getEagerInitModuleNames().iterator();
                while (it.hasNext()) {
                    turboModuleManager.getModule(it.next());
                }
            }
            UIManagerProvider uIManagerProvider = this.f24146z;
            if (uIManagerProvider != null && (uIManagerCreateUIManager = uIManagerProvider.createUIManager(bridgeReactContext)) != null) {
                catalystInstanceImplBuild.setFabricUIManager(uIManagerCreateUIManager);
                uIManagerCreateUIManager.initialize();
                catalystInstanceImplBuild.setFabricUIManager(uIManagerCreateUIManager);
            }
            NotThreadSafeBridgeIdleDebugListener notThreadSafeBridgeIdleDebugListener = this.f24134n;
            if (notThreadSafeBridgeIdleDebugListener != null) {
                catalystInstanceImplBuild.addBridgeIdleDebugListener(notThreadSafeBridgeIdleDebugListener);
            }
            if (X6.a.j(0L)) {
                catalystInstanceImplBuild.setGlobalVariable("__RCTProfileIsProfiling", "true");
            }
            ReactMarker.logMarker(ReactMarkerConstants.PRE_RUN_JS_BUNDLE_START);
            X6.a.c(0L, "runJSBundle");
            catalystInstanceImplBuild.runJSBundle();
            X6.a.i(0L);
            return bridgeReactContext;
        } catch (Throwable th) {
            X6.a.i(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_CATALYST_INSTANCE_END);
            throw th;
        }
    }

    private void x0(ReactContext reactContext) {
        M4.a.b("ReactNative", "ReactInstanceManager.tearDownReactContext()");
        UiThreadUtil.assertOnUiThread();
        if (this.f24122b == LifecycleState.RESUMED) {
            reactContext.onHostPause();
        }
        synchronized (this.f24121a) {
            try {
                Iterator<InterfaceC1972p0> it = this.f24121a.iterator();
                while (it.hasNext()) {
                    C(it.next(), reactContext);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f24144x.d(reactContext.getCatalystInstance());
        reactContext.destroy();
        this.f24130j.E(reactContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0() {
        ReactContext reactContextD = D();
        if (reactContextD == null || !reactContextD.hasActiveReactInstance()) {
            ReactSoftExceptionLogger.logSoftException(f24116E, new ReactNoCrashSoftException("Cannot toggleElementInspector, CatalystInstance not available"));
        } else {
            reactContextD.emitDeviceEvent("toggleElementInspector");
        }
    }

    private void z0() {
        ReactCxxErrorHandler.setHandleErrorFunc(null, null);
    }

    public void A() {
        ReactInstanceManagerInspectorTarget reactInstanceManagerInspectorTarget;
        UiThreadUtil.assertOnUiThread();
        W4.c.a().c(X4.a.RN_CORE, "RNCore: Destroy");
        V();
        if (this.f24143w.booleanValue()) {
            M4.a.m("ReactNative", "ReactInstanceManager.destroy called: bail out, already destroying");
            return;
        }
        this.f24143w = Boolean.TRUE;
        if (this.f24131k) {
            this.f24130j.u(false);
            this.f24130j.n();
        }
        X();
        this.f24144x.b(this.f24137q);
        z0();
        this.f24124d = null;
        synchronized (this.f24121a) {
            try {
                synchronized (this.f24135o) {
                    try {
                        if (this.f24136p != null) {
                            for (InterfaceC1972p0 interfaceC1972p0 : this.f24121a) {
                                if (interfaceC1972p0.getUIManagerType() == 2) {
                                    C(interfaceC1972p0, this.f24136p);
                                }
                            }
                            this.f24136p.destroy();
                            this.f24136p = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f24120D && (reactInstanceManagerInspectorTarget = this.f24140t) != null) {
            reactInstanceManagerInspectorTarget.close();
            this.f24140t = null;
        }
        this.f24142v = false;
        if (!this.f24133m) {
            this.f24139s = null;
        }
        R6.c.d().c();
        this.f24143w = Boolean.FALSE;
        synchronized (this.f24143w) {
            this.f24143w.notifyAll();
        }
        synchronized (this.f24129i) {
            this.f24126f = null;
        }
        M4.a.b("ReactNative", "ReactInstanceManager has been destroyed");
    }

    @Deprecated
    public void B(InterfaceC1972p0 interfaceC1972p0) {
        ReactContext reactContext;
        UiThreadUtil.assertOnUiThread();
        if (this.f24121a.remove(interfaceC1972p0) && (reactContext = this.f24136p) != null && reactContext.hasActiveReactInstance()) {
            C(interfaceC1972p0, reactContext);
        }
    }

    public ReactContext D() {
        ReactContext reactContext;
        synchronized (this.f24135o) {
            reactContext = this.f24136p;
        }
        return reactContext;
    }

    public p151j6.d E() {
        return this.f24130j;
    }

    public List<ViewManager> H(ReactApplicationContext reactApplicationContext) {
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_VIEW_MANAGERS_START);
        X6.a.c(0L, "createAllViewManagers");
        try {
            if (this.f24118B == null) {
                synchronized (this.f24129i) {
                    try {
                        if (this.f24118B == null) {
                            ArrayList arrayList = new ArrayList();
                            Iterator<N> it = this.f24129i.iterator();
                            while (it.hasNext()) {
                                arrayList.addAll(it.next().createViewManagers(reactApplicationContext));
                            }
                            this.f24118B = arrayList;
                            X6.a.i(0L);
                            ReactMarker.logMarker(ReactMarkerConstants.CREATE_VIEW_MANAGERS_END);
                            return arrayList;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            List<ViewManager> list = this.f24118B;
            X6.a.i(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_VIEW_MANAGERS_END);
            return list;
        } catch (Throwable th2) {
            X6.a.i(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_VIEW_MANAGERS_END);
            throw th2;
        }
    }

    public Collection<String> I() {
        Collection<String> collection;
        X6.a.c(0L, "ReactInstanceManager.getViewManagerNames");
        try {
            Collection<String> collection2 = this.f24126f;
            if (collection2 != null) {
                X6.a.i(0L);
                return collection2;
            }
            synchronized (this.f24135o) {
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) D();
                if (reactApplicationContext != null && reactApplicationContext.hasActiveReactInstance()) {
                    synchronized (this.f24129i) {
                        try {
                            if (this.f24126f == null) {
                                HashSet hashSet = new HashSet();
                                for (N n10 : this.f24129i) {
                                    X6.b.a(0L, "ReactInstanceManager.getViewManagerName").b("Package", n10.getClass().getSimpleName()).c();
                                    if (n10 instanceof b0) {
                                        Collection<String> viewManagerNames = ((b0) n10).getViewManagerNames(reactApplicationContext);
                                        if (viewManagerNames != null) {
                                            hashSet.addAll(viewManagerNames);
                                        }
                                    } else {
                                        M4.a.L("ReactNative", "Package %s is not a ViewManagerOnDemandReactPackage, view managers will not be loaded", n10.getClass().getSimpleName());
                                    }
                                    X6.a.i(0L);
                                }
                                this.f24126f = hashSet;
                            }
                            collection = this.f24126f;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    X6.a.i(0L);
                    return collection;
                }
                M4.a.J("ReactNative", "Calling getViewManagerNames without active context");
                List listEmptyList = Collections.emptyList();
                X6.a.i(0L);
                return listEmptyList;
            }
        } catch (Throwable th2) {
            X6.a.i(0L);
            throw th2;
        }
    }

    public void J(Exception exc) {
        this.f24130j.handleException(exc);
    }

    public boolean K() {
        return this.f24142v;
    }

    public void M() {
        M4.a.b("ReactNative", "ReactInstanceManager.invalidate()");
        this.f24120D = true;
        A();
    }

    public void a0(Activity activity, int i10, int i11, Intent intent) {
        ReactContext reactContextD = D();
        if (reactContextD != null) {
            reactContextD.onActivityResult(activity, i10, i11, intent);
        }
    }

    public void b0() {
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContext = this.f24136p;
        if (reactContext == null) {
            M4.a.J(f24116E, "Instance detached from instance manager");
            N();
        } else {
            DeviceEventManagerModule deviceEventManagerModule = (DeviceEventManagerModule) reactContext.getNativeModule(DeviceEventManagerModule.class);
            if (deviceEventManagerModule != null) {
                deviceEventManagerModule.emitHardwareBackPressed();
            }
        }
    }

    public void c0(Context context, Configuration configuration) {
        AppearanceModule appearanceModule;
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContextD = D();
        if (reactContextD == null || (appearanceModule = (AppearanceModule) reactContextD.getNativeModule(AppearanceModule.class)) == null) {
            return;
        }
        appearanceModule.onConfigurationChanged(context);
    }

    @Deprecated
    public void d0() {
        UiThreadUtil.assertOnUiThread();
        if (this.f24131k) {
            this.f24130j.u(false);
        }
        X();
        if (this.f24133m) {
            return;
        }
        this.f24139s = null;
    }

    public void e0(Activity activity) {
        if (activity == this.f24139s) {
            d0();
        }
    }

    @Deprecated
    public void f0() {
        UiThreadUtil.assertOnUiThread();
        this.f24138r = null;
        if (this.f24131k) {
            this.f24130j.u(false);
        }
        Y();
    }

    public void g0(Activity activity) {
        if (this.f24132l) {
            p009a6.a.a(this.f24139s != null);
        }
        Activity activity2 = this.f24139s;
        if (activity2 != null) {
            p009a6.a.b(activity == activity2, "Pausing an activity that is not the current activity, this is incorrect! Current activity: " + this.f24139s.getClass().getSimpleName() + " Paused activity: " + activity.getClass().getSimpleName());
        }
        f0();
    }

    public void h0(Activity activity) {
        UiThreadUtil.assertOnUiThread();
        this.f24139s = activity;
        if (this.f24131k) {
            if (activity != null) {
                View decorView = activity.getWindow().getDecorView();
                if (C1382f0.Q(decorView)) {
                    this.f24130j.u(true);
                } else {
                    decorView.addOnAttachStateChangeListener(new d(decorView));
                }
            } else if (!this.f24132l) {
                this.f24130j.u(true);
            }
        }
        Z(false);
    }

    public void i0(Activity activity, p331v6.a aVar) {
        UiThreadUtil.assertOnUiThread();
        this.f24138r = aVar;
        h0(activity);
    }

    public void k0(Intent intent) {
        DeviceEventManagerModule deviceEventManagerModule;
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContextD = D();
        if (reactContextD == null) {
            M4.a.J(f24116E, "Instance detached from instance manager");
            return;
        }
        String action = intent.getAction();
        Uri data = intent.getData();
        if (data != null && (("android.intent.action.VIEW".equals(action) || "android.nfc.action.NDEF_DISCOVERED".equals(action)) && (deviceEventManagerModule = (DeviceEventManagerModule) reactContextD.getNativeModule(DeviceEventManagerModule.class)) != null)) {
            deviceEventManagerModule.emitNewIntentReceived(data);
        }
        reactContextD.onNewIntent(this.f24139s, intent);
    }

    public void l0(Activity activity) {
        Activity activity2 = this.f24139s;
        if (activity2 == null || activity != activity2) {
            return;
        }
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContextD = D();
        if (reactContextD != null) {
            reactContextD.onUserLeaveHint(activity);
        }
    }

    public void m0(boolean z10) {
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContextD = D();
        if (reactContextD != null) {
            reactContextD.onWindowFocusChange(z10);
        }
    }

    public void r(A a10) {
        this.f24141u.add(a10);
    }

    @Deprecated
    public void s(InterfaceC1972p0 interfaceC1972p0) {
        UiThreadUtil.assertOnUiThread();
        synchronized (this.f24121a) {
            try {
                if (this.f24121a.add(interfaceC1972p0)) {
                    v(interfaceC1972p0);
                } else {
                    M4.a.m("ReactNative", "ReactRoot was attached multiple times");
                }
                ReactContext reactContextD = D();
                if (this.f24124d == null && reactContextD != null) {
                    t(interfaceC1972p0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void t0(A a10) {
        this.f24141u.remove(a10);
    }

    public void w0() {
        UiThreadUtil.assertOnUiThread();
        this.f24130j.D();
    }

    public void y() {
        M4.a.b(f24116E, "ReactInstanceManager.createReactContextInBackground()");
        UiThreadUtil.assertOnUiThread();
        if (this.f24142v) {
            return;
        }
        this.f24142v = true;
        r0();
    }

    public ViewManager z(String str) {
        ViewManager viewManagerCreateViewManager;
        synchronized (this.f24135o) {
            ReactApplicationContext reactApplicationContext = (ReactApplicationContext) D();
            if (reactApplicationContext != null && reactApplicationContext.hasActiveReactInstance()) {
                synchronized (this.f24129i) {
                    try {
                        for (N n10 : this.f24129i) {
                            if ((n10 instanceof b0) && (viewManagerCreateViewManager = ((b0) n10).createViewManager(reactApplicationContext, str)) != null) {
                                return viewManagerCreateViewManager;
                            }
                        }
                        return null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: ReactInstanceManager.java */
    class d implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f24151q;

        d(View view) {
            this.f24151q = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f24151q.removeOnAttachStateChangeListener(this);
            I.this.f24130j.u(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
