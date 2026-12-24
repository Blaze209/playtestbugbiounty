package com.facebook.react.runtime;

import android.content.res.AssetManager;
import android.view.ViewGroup;
import com.facebook.jni.HybridData;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.RuntimeScheduler;
import com.facebook.react.bridge.queue.MessageQueueThread;
import com.facebook.react.bridge.queue.ReactQueueConfiguration;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler;
import com.facebook.react.internal.turbomodule.core.TurboModuleManager;
import com.facebook.react.modules.core.JavaTimerManager;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.facebook.react.turbomodule.core.NativeMethodCallInvokerHolderImpl;
import com.facebook.react.uimanager.O;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.soloader.SoLoader;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
final class ReactInstance {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f25043e = "ReactInstance";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile boolean f25044f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactQueueConfiguration f25045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TurboModuleManager f25046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FabricUIManager f25047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final JavaScriptContextHolder f25048d;

    @p042c6.a
    private final HybridData mHybridData;

    static {
        h();
    }

    @p042c6.a
    private static native JSTimerExecutor createJSTimerExecutor();

    private native long getJavaScriptContext();

    private native NativeMethodCallInvokerHolderImpl getNativeMethodCallInvokerHolder();

    private native RuntimeScheduler getRuntimeScheduler();

    private native RuntimeExecutor getUnbufferedRuntimeExecutor();

    private static synchronized void h() {
        if (!f25044f) {
            SoLoader.t("rninstance");
            f25044f = true;
        }
    }

    private native void handleMemoryPressureJs(int i10);

    @p042c6.a
    private native HybridData initHybrid(JSRuntimeFactory jSRuntimeFactory, MessageQueueThread messageQueueThread, MessageQueueThread messageQueueThread2, JavaTimerManager javaTimerManager, JSTimerExecutor jSTimerExecutor, ReactJsExceptionHandler reactJsExceptionHandler, BindingsInstaller bindingsInstaller, boolean z10, ReactHostInspectorTarget reactHostInspectorTarget);

    @p042c6.a
    private native void installGlobals(boolean z10);

    private native void loadJSBundleFromAssets(AssetManager assetManager, String str);

    private native void loadJSBundleFromFile(String str, String str2);

    private native void registerSegmentNative(int i10, String str);

    EventDispatcher a() {
        return this.f25047c.getEventDispatcher();
    }

    JavaScriptContextHolder b() {
        return this.f25048d;
    }

    public <T extends NativeModule> T c(Class<T> cls) {
        p271r6.a aVar = (p271r6.a) cls.getAnnotation(p271r6.a.class);
        if (aVar != null) {
            return (T) d(aVar.name());
        }
        return null;
    }

    native void callFunctionOnModule(String str, String str2, NativeArray nativeArray);

    public NativeModule d(String str) {
        NativeModule module;
        synchronized (this.f25046b) {
            module = this.f25046b.getModule(str);
        }
        return module;
    }

    public Collection<NativeModule> e() {
        return new ArrayList(this.f25046b.getModules());
    }

    public ReactQueueConfiguration f() {
        return this.f25045a;
    }

    public <T extends NativeModule> boolean g(Class<T> cls) {
        p271r6.a aVar = (p271r6.a) cls.getAnnotation(p271r6.a.class);
        if (aVar != null) {
            return this.f25046b.hasModule(aVar.name());
        }
        return false;
    }

    native RuntimeExecutor getBufferedRuntimeExecutor();

    native CallInvokerHolderImpl getJSCallInvokerHolder();

    void i(p pVar) {
        String str = f25043e;
        M4.a.b(str, "startSurface() is called with surface: " + pVar.k());
        X6.a.c(0L, "ReactInstance.startSurface");
        ViewGroup viewGroupB = pVar.b();
        if (viewGroupB == null) {
            throw new IllegalStateException("Starting surface without a view is not supported, use prerenderSurface instead.");
        }
        if (viewGroupB.getId() != -1) {
            ReactSoftExceptionLogger.logSoftException(str, new O("surfaceView's is NOT equal to View.NO_ID before calling startSurface."));
            viewGroupB.setId(-1);
        }
        if (pVar.n()) {
            this.f25047c.attachRootView(pVar.j(), viewGroupB);
        } else {
            this.f25047c.startSurface(pVar.j(), pVar.e(), viewGroupB);
        }
        X6.a.i(0L);
    }

    void j(p pVar) {
        M4.a.b(f25043e, "stopSurface() is called with surface: " + pVar.k());
        this.f25047c.stopSurface(pVar.j());
    }

    native void unregisterFromInspector();
}
