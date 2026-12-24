package com.facebook.react.uimanager;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.widget.EditText;
import androidx.core.view.C1382f0;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: compiled from: UIManagerHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f25131a = "com.facebook.react.uimanager.J0";

    public static float[] a(Context context) {
        EditText editText = new EditText(context);
        return new float[]{C1950e0.f(C1382f0.E(editText)), C1950e0.f(C1382f0.D(editText)), C1950e0.f(editText.getPaddingTop()), C1950e0.f(editText.getPaddingBottom())};
    }

    public static EventDispatcher b(ReactContext reactContext, int i10) {
        Object objB;
        if (reactContext.isBridgeless()) {
            if (reactContext instanceof D0) {
                objB = reactContext;
                objB = ((D0) reactContext).b();
            }
            objB = reactContext;
            return ((com.facebook.react.uimanager.events.h) objB).getEventDispatcher();
        }
        UIManager uIManagerH = h(reactContext, i10, false);
        if (uIManagerH == null) {
            ReactSoftExceptionLogger.logSoftException(f25131a, new ReactNoCrashSoftException("Unable to find UIManager for UIManagerType " + i10));
            return null;
        }
        EventDispatcher eventDispatcher = uIManagerH.getEventDispatcher();
        if (eventDispatcher == null) {
            ReactSoftExceptionLogger.logSoftException(f25131a, new IllegalStateException("Cannot get EventDispatcher for UIManagerType " + i10));
        }
        return eventDispatcher;
    }

    public static EventDispatcher c(ReactContext reactContext, int i10) {
        EventDispatcher eventDispatcherB = b(reactContext, G6.a.a(i10));
        if (eventDispatcherB == null) {
            ReactSoftExceptionLogger.logSoftException(f25131a, new IllegalStateException("Cannot get EventDispatcher for reactTag " + i10));
        }
        return eventDispatcherB;
    }

    public static ReactContext d(View view) {
        Context context = view.getContext();
        if (!(context instanceof ReactContext) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return (ReactContext) context;
    }

    public static int e(Context context) {
        if (context instanceof D0) {
            return ((D0) context).c();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int f(View view) {
        if (view instanceof InterfaceC1972p0) {
            InterfaceC1972p0 interfaceC1972p0 = (InterfaceC1972p0) view;
            if (interfaceC1972p0.getUIManagerType() == 2) {
                return interfaceC1972p0.getRootViewTag();
            }
            return -1;
        }
        int id2 = view.getId();
        if (G6.a.a(id2) == 1) {
            return -1;
        }
        Context context = view.getContext();
        if (!(context instanceof D0) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        int iE = e(context);
        if (iE == -1) {
            ReactSoftExceptionLogger.logSoftException(f25131a, new IllegalStateException("Fabric View [" + id2 + "] does not have SurfaceId associated with it"));
        }
        return iE;
    }

    public static UIManager g(ReactContext reactContext, int i10) {
        return h(reactContext, i10, true);
    }

    private static UIManager h(ReactContext reactContext, int i10, boolean z10) {
        if (reactContext.isBridgeless()) {
            UIManager fabricUIManager = reactContext.getFabricUIManager();
            if (fabricUIManager != null) {
                return fabricUIManager;
            }
            ReactSoftExceptionLogger.logSoftException(f25131a, new ReactNoCrashSoftException("Cannot get UIManager because the instance hasn't been initialized yet."));
            return null;
        }
        if (!reactContext.hasCatalystInstance()) {
            ReactSoftExceptionLogger.logSoftException(f25131a, new ReactNoCrashSoftException("Cannot get UIManager because the context doesn't contain a CatalystInstance."));
            return null;
        }
        if (!reactContext.hasActiveReactInstance()) {
            ReactSoftExceptionLogger.logSoftException(f25131a, new ReactNoCrashSoftException("Cannot get UIManager because the context doesn't contain an active CatalystInstance."));
            if (z10) {
                return null;
            }
        }
        CatalystInstance catalystInstance = reactContext.getCatalystInstance();
        try {
            return i10 == 2 ? reactContext.getFabricUIManager() : (UIManager) catalystInstance.getNativeModule(UIManagerModule.class);
        } catch (IllegalArgumentException unused) {
            ReactSoftExceptionLogger.logSoftException(f25131a, new ReactNoCrashSoftException("Cannot get UIManager for UIManagerType: " + i10));
            return (UIManager) catalystInstance.getNativeModule(UIManagerModule.class);
        }
    }

    public static UIManager i(ReactContext reactContext, int i10) {
        return g(reactContext, G6.a.a(i10));
    }
}
