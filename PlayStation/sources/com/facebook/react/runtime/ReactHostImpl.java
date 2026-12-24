package com.facebook.react.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.react.A;
import com.facebook.react.InterfaceC2003z;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashBridgeNotAllowedSoftException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.queue.ReactQueueConfiguration;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
@p042c6.a
public class ReactHostImpl implements InterfaceC2003z {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final AtomicInteger f25026p = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.react.runtime.a f25028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p151j6.d f25029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f25030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<p> f25031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f25032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ReactInstance f25033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicReference<Activity> f25034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicReference<WeakReference<Activity>> f25035i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f25036j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private p331v6.a f25037k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<A> f25038l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private C6.d<Void> f25039m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C6.d<ReactInstance> f25040n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private C6.d<Void> f25041o;

    class a implements j6.d.a {
        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface b {
        void a(ReactInstance reactInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface c {
    }

    private Executor D() {
        return p211n6.b.q() ? C6.d.f1304i : this.f25030d;
    }

    private C6.d<Void> K(String str, Exception exc) {
        c0("getOrCreateDestroyTask()");
        i0("getOrCreateDestroyTask()", str, exc);
        z("Destroy", "getOrCreateDestroyTask()", str);
        C6.d<Void> dVar = this.f25041o;
        if (dVar != null) {
            return dVar;
        }
        if (p211n6.b.c()) {
            throw null;
        }
        throw null;
    }

    private C6.d<ReactInstance> L() {
        return C6.d.c(new Callable() { // from class: com.facebook.react.runtime.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f25051a.m0();
            }
        }, this.f25030d).i(new g());
    }

    private C6.d<ReactInstance> M() {
        c0("getOrCreateReactInstanceTask()");
        new Object() { // from class: com.facebook.react.runtime.e
        };
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C6.d<Void> N() {
        if (this.f25039m == null) {
            d0("getOrCreateStartTask()", "Schedule");
            if (p090f6.a.DEBUG) {
                p009a6.a.b(p211n6.b.e(), "enableBridgelessArchitecture FeatureFlag must be set to start ReactNative.");
                p009a6.a.b(p211n6.b.i(), "enableFabricRenderer FeatureFlag must be set to start ReactNative.");
                p009a6.a.b(p211n6.b.u(), "useTurboModules FeatureFlag must be set to start ReactNative.");
            }
            this.f25039m = m0().j(new C6.a() { // from class: com.facebook.react.runtime.j
                @Override // C6.a
                public final Object a(C6.d dVar) {
                    return this.f25063a.Y(dVar);
                }
            }, this.f25030d);
        }
        return this.f25039m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object T(String str, b bVar, C6.d dVar) {
        ReactInstance reactInstance = p211n6.b.c() ? (ReactInstance) dVar.n() : this.f25033g;
        if (reactInstance == null) {
            h0(str, "Execute: reactInstance is null. Dropping work.");
            return null;
        }
        bVar.a(reactInstance);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void U(C6.d dVar) {
        if (!dVar.r()) {
            return null;
        }
        Q(dVar.m());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ C6.d V(String str, Exception exc, C6.d dVar) {
        return K(str, exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ C6.d W(final String str, final Exception exc) {
        if (this.f25040n == null) {
            return K(str, exc);
        }
        d0("destroy()", "Reloading React Native. Waiting for reload to finish before destroying React Native.");
        return this.f25040n.j(new C6.a() { // from class: com.facebook.react.runtime.n
            @Override // C6.a
            public final Object a(C6.d dVar) {
                return this.f25071a.V(str, exc, dVar);
            }
        }, this.f25030d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ C6.d X(C6.d dVar, C6.d dVar2) {
        return C6.d.k(dVar.m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ C6.d Y(final C6.d dVar) {
        if (!dVar.r()) {
            return dVar.s();
        }
        Exception excM = dVar.m();
        if (this.f25032f) {
            this.f25029c.handleException(excM);
        } else {
            this.f25028b.a(excM);
        }
        return K("getOrCreateStartTask() failure: " + dVar.m().getMessage(), dVar.m()).i(new C6.a() { // from class: com.facebook.react.runtime.c
            @Override // C6.a
            public final Object a(C6.d dVar2) {
                return ReactHostImpl.X(dVar, dVar2);
            }
        }).s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(String str, p pVar, ReactInstance reactInstance) {
        d0(str, "Execute");
        reactInstance.i(pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(String str, p pVar, ReactInstance reactInstance) {
        d0(str, "Execute");
        reactInstance.j(pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ C6.d b0(int i10, int i11, C6.d dVar) {
        return n0(i10 + 1, i11);
    }

    private void c0(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ReactHost{");
        sb2.append(this.f25036j);
        sb2.append("}.");
        sb2.append(str);
        throw null;
    }

    private void d0(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ReactHost{");
        sb2.append(this.f25036j);
        sb2.append("}.");
        sb2.append(str);
        sb2.append(": ");
        sb2.append(str2);
        throw null;
    }

    private void e0(boolean z10) {
        if (this.f25032f) {
            this.f25029c.u(z10);
        }
    }

    private void f0(ReactContext reactContext) {
        throw null;
    }

    @p042c6.a
    private Map<String, String> getHostMetadata() {
        return com.facebook.react.modules.systeminfo.a.e(this.f25027a);
    }

    private void h0(String str, String str2) {
        i0(str, str2, null);
    }

    private void i0(String str, String str2, Throwable th) {
        String str3 = "raiseSoftException(" + str + ")";
        d0(str3, str2);
        ReactSoftExceptionLogger.logSoftException("ReactHost", new ReactNoCrashSoftException(str3 + ": " + str2, th));
    }

    private void j0(Activity activity) {
        this.f25034h.set(activity);
        if (activity != null) {
            this.f25035i.set(new WeakReference<>(activity));
        }
    }

    @p042c6.a
    private void loadNetworkResource(String str, InspectorNetworkRequestListener inspectorNetworkRequestListener) {
        p136i6.a.a(str, inspectorNetworkRequestListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C6.d<ReactInstance> m0() {
        return n0(0, 4);
    }

    private C6.d<ReactInstance> n0(final int i10, final int i11) {
        if (this.f25040n != null) {
            d0("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is reloading. Return reload task.");
            return this.f25040n;
        }
        if (this.f25041o != null) {
            if (i10 < i11) {
                d0("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down.Wait for teardown to finish, before trying again (try count = " + i10 + ").");
                return this.f25041o.u(new C6.a() { // from class: com.facebook.react.runtime.o
                    @Override // C6.a
                    public final Object a(C6.d dVar) {
                        return this.f25074a.b0(i10, i11, dVar);
                    }
                }, this.f25030d);
            }
            h0("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down. Not wait for teardown to finish: reached max retries.");
        }
        return M();
    }

    @p042c6.a
    private void setPausedInDebuggerMessage(String str) {
        if (str == null) {
            this.f25029c.h();
        } else {
            this.f25029c.a(str, new a());
        }
    }

    private C6.d<Void> x(String str, final b bVar, Executor executor) {
        final String str2 = "callAfterGetOrCreateReactInstance(" + str + ")";
        if (executor == null) {
            executor = D();
        }
        return L().t(new C6.a() { // from class: com.facebook.react.runtime.l
            @Override // C6.a
            public final Object a(C6.d dVar) {
                return this.f25067a.T(str2, bVar, dVar);
            }
        }, executor).g(new C6.a() { // from class: com.facebook.react.runtime.m
            @Override // C6.a
            public final Object a(C6.d dVar) {
                return this.f25070a.U(dVar);
            }
        });
    }

    private C6.d<Boolean> y(String str, b bVar, Executor executor) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("callWithExistingReactInstance(");
        sb2.append(str);
        sb2.append(")");
        if (executor == null) {
            D();
        }
        throw null;
    }

    private c z(final String str, final String str2, final String str3) {
        return new c() { // from class: com.facebook.react.runtime.f
        };
    }

    public p166k6.a<Void> A(final String str, final Exception exc) {
        return C6.d.c(new Callable() { // from class: com.facebook.react.runtime.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f25064a.W(str, exc);
            }
        }, this.f25030d).i(new g());
    }

    void B(p pVar) {
        c0("detachSurface(surfaceId = " + pVar.k() + ")");
        synchronized (this.f25031e) {
            this.f25031e.remove(pVar);
        }
    }

    Activity C() {
        return this.f25034h.get();
    }

    EventDispatcher E() {
        ReactInstance reactInstance = this.f25033g;
        return reactInstance == null ? com.facebook.react.uimanager.events.b.l() : reactInstance.a();
    }

    CallInvokerHolder F() {
        ReactInstance reactInstance = this.f25033g;
        if (reactInstance != null) {
            return reactInstance.getJSCallInvokerHolder();
        }
        h0("getJSCallInvokerHolder()", "Tried to get JSCallInvokerHolder while instance is not ready");
        return null;
    }

    JavaScriptContextHolder G() {
        ReactInstance reactInstance = this.f25033g;
        if (reactInstance != null) {
            return reactInstance.b();
        }
        return null;
    }

    <T extends NativeModule> T H(Class<T> cls) {
        if (cls == UIManagerModule.class) {
            ReactSoftExceptionLogger.logSoftExceptionVerbose("ReactHost", new ReactNoCrashBridgeNotAllowedSoftException("getNativeModule(UIManagerModule.class) cannot be called when the bridge is disabled"));
        }
        ReactInstance reactInstance = this.f25033g;
        if (reactInstance != null) {
            return (T) reactInstance.c(cls);
        }
        return null;
    }

    NativeModule I(String str) {
        ReactInstance reactInstance = this.f25033g;
        if (reactInstance != null) {
            return reactInstance.d(str);
        }
        return null;
    }

    Collection<NativeModule> J() {
        ReactInstance reactInstance = this.f25033g;
        return reactInstance != null ? reactInstance.e() : new ArrayList();
    }

    public ReactQueueConfiguration O() {
        ReactInstance reactInstance = this.f25033g;
        if (reactInstance != null) {
            return reactInstance.f();
        }
        return null;
    }

    RuntimeExecutor P() {
        ReactInstance reactInstance = this.f25033g;
        if (reactInstance != null) {
            return reactInstance.getBufferedRuntimeExecutor();
        }
        h0("getRuntimeExecutor()", "Tried to get runtime executor while instance is not ready");
        return null;
    }

    void Q(Exception exc) {
        String str = "handleHostException(message = \"" + exc.getMessage() + "\")";
        c0(str);
        if (this.f25032f) {
            this.f25029c.handleException(exc);
        } else {
            this.f25028b.a(exc);
        }
        A(str, exc);
    }

    <T extends NativeModule> boolean R(Class<T> cls) {
        ReactInstance reactInstance = this.f25033g;
        if (reactInstance != null) {
            return reactInstance.g(cls);
        }
        return false;
    }

    boolean S() {
        return this.f25033g != null;
    }

    @Override // com.facebook.react.InterfaceC2003z
    public boolean a() {
        DeviceEventManagerModule deviceEventManagerModule;
        UiThreadUtil.assertOnUiThread();
        ReactInstance reactInstance = this.f25033g;
        if (reactInstance == null || (deviceEventManagerModule = (DeviceEventManagerModule) reactInstance.c(DeviceEventManagerModule.class)) == null) {
            return false;
        }
        deviceEventManagerModule.emitHardwareBackPressed();
        return true;
    }

    public void g0(Activity activity) {
        c0("onHostResume(activity)");
        j0(activity);
        j();
        e0(true);
        C();
        throw null;
    }

    @Override // com.facebook.react.InterfaceC2003z
    public ReactContext j() {
        throw null;
    }

    @Override // com.facebook.react.InterfaceC2003z
    public p181l6.a k(Context context, String str, Bundle bundle) {
        p pVar = new p(context, str, bundle);
        q qVar = new q(context, pVar);
        qVar.setShouldLogContentAppeared(true);
        pVar.c(qVar);
        pVar.a(this);
        return pVar;
    }

    p166k6.a<Void> k0(final p pVar) {
        final String str = "startSurface(surfaceId = " + pVar.k() + ")";
        d0(str, "Schedule");
        w(pVar);
        return x(str, new b() { // from class: com.facebook.react.runtime.h
            @Override // com.facebook.react.runtime.ReactHostImpl.b
            public final void a(ReactInstance reactInstance) {
                this.f25057a.Z(str, pVar, reactInstance);
            }
        }, this.f25030d);
    }

    @Override // com.facebook.react.InterfaceC2003z
    public void l(Context context) {
        AppearanceModule appearanceModule;
        ReactContext reactContextJ = j();
        if (reactContextJ == null || (appearanceModule = (AppearanceModule) reactContextJ.getNativeModule(AppearanceModule.class)) == null) {
            return;
        }
        appearanceModule.onConfigurationChanged(context);
    }

    p166k6.a<Void> l0(final p pVar) {
        final String str = "stopSurface(surfaceId = " + pVar.k() + ")";
        d0(str, "Schedule");
        B(pVar);
        return y(str, new b() { // from class: com.facebook.react.runtime.i
            @Override // com.facebook.react.runtime.ReactHostImpl.b
            public final void a(ReactInstance reactInstance) {
                this.f25060a.a0(str, pVar, reactInstance);
            }
        }, this.f25030d).s();
    }

    @Override // com.facebook.react.InterfaceC2003z
    public void m(Activity activity, p331v6.a aVar) {
        this.f25037k = aVar;
        g0(activity);
    }

    @Override // com.facebook.react.InterfaceC2003z
    public void n(Activity activity) {
        c0("onHostPause(activity)");
        j();
        Activity activityC = C();
        if (activityC != null) {
            String simpleName = activityC.getClass().getSimpleName();
            String simpleName2 = activity == null ? "null" : activity.getClass().getSimpleName();
            p009a6.a.b(activity == activityC, "Pausing an activity that is not the current activity, this is incorrect! Current activity: " + simpleName + " Paused activity: " + simpleName2);
        }
        e0(false);
        this.f25037k = null;
        throw null;
    }

    @Override // com.facebook.react.InterfaceC2003z
    public void o(A a10) {
        this.f25038l.remove(a10);
    }

    @Override // com.facebook.react.InterfaceC2003z
    public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
        String str = "onActivityResult(activity = \"" + activity + "\", requestCode = \"" + i10 + "\", resultCode = \"" + i11 + "\", data = \"" + intent + "\")";
        ReactContext reactContextJ = j();
        if (reactContextJ != null) {
            reactContextJ.onActivityResult(activity, i10, i11, intent);
        } else {
            h0(str, "Tried to access onActivityResult while context is not ready");
        }
    }

    @Override // com.facebook.react.InterfaceC2003z
    public void onNewIntent(Intent intent) {
        DeviceEventManagerModule deviceEventManagerModule;
        String str = "onNewIntent(intent = \"" + intent + "\")";
        ReactContext reactContextJ = j();
        if (reactContextJ == null) {
            h0(str, "Tried to access onNewIntent while context is not ready");
            return;
        }
        String action = intent.getAction();
        Uri data = intent.getData();
        if (data != null && (("android.intent.action.VIEW".equals(action) || "android.nfc.action.NDEF_DISCOVERED".equals(action)) && (deviceEventManagerModule = (DeviceEventManagerModule) reactContextJ.getNativeModule(DeviceEventManagerModule.class)) != null)) {
            deviceEventManagerModule.emitNewIntentReceived(data);
        }
        reactContextJ.onNewIntent(C(), intent);
    }

    @Override // com.facebook.react.InterfaceC2003z
    public void onWindowFocusChange(boolean z10) {
        String str = "onWindowFocusChange(hasFocus = \"" + z10 + "\")";
        ReactContext reactContextJ = j();
        if (reactContextJ != null) {
            reactContextJ.onWindowFocusChange(z10);
        } else {
            h0(str, "Tried to access onWindowFocusChange while context is not ready");
        }
    }

    @Override // com.facebook.react.InterfaceC2003z
    public void p(Activity activity) {
        c0("onHostDestroy(activity)");
        if (C() == activity) {
            e0(false);
            f0(j());
        }
    }

    @Override // com.facebook.react.InterfaceC2003z
    public p151j6.d q() {
        return (p151j6.d) p009a6.a.c(this.f25029c);
    }

    @Override // com.facebook.react.InterfaceC2003z
    public void r(Activity activity) {
        c0("onUserLeaveHint(activity)");
        ReactContext reactContextJ = j();
        if (reactContextJ != null) {
            reactContextJ.onUserLeaveHint(activity);
        }
    }

    @Override // com.facebook.react.InterfaceC2003z
    public void s(A a10) {
        this.f25038l.add(a10);
    }

    @Override // com.facebook.react.InterfaceC2003z
    public p166k6.a<Void> start() {
        return C6.d.c(new Callable() { // from class: com.facebook.react.runtime.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f25049a.N();
            }
        }, this.f25030d).i(new g());
    }

    void w(p pVar) {
        c0("attachSurface(surfaceId = " + pVar.k() + ")");
        synchronized (this.f25031e) {
            this.f25031e.add(pVar);
        }
    }
}
