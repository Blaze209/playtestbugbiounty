package com.facebook.react.views.modal;

import N6.C0940o;
import N6.InterfaceC0942p;
import android.content.DialogInterface;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.C1979t0;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.T0;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.playstation.ssowebview.SsoWebViewManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.t;
import p277rc.I;

/* JADX INFO: compiled from: ReactModalHostManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@p271r6.a(name = ReactModalHostManager.REACT_CLASS)
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001<B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0019\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u001b\u0010\u0017J\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u001d\u0010\u0017J\u001f\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u001f\u0010\u0017J!\u0010!\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b!\u0010\u0013J\u001f\u0010\"\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0014H\u0017¢\u0006\u0004\b\"\u0010\u0017J!\u0010$\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010 \u001a\u00020&H\u0017¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b)\u0010*J\u001b\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020,0+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b/\u0010\u0010J)\u00104\u001a\u0004\u0018\u00010,2\u0006\u0010\r\u001a\u00020\u00022\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\b\u0012\u0004\u0012\u00020\u000206H\u0016¢\u0006\u0004\b7\u00108R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/facebook/react/views/modal/ReactModalHostManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/facebook/react/views/modal/d;", "LN6/p;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/D0;", "reactContext", "createViewInstance", "(Lcom/facebook/react/uimanager/D0;)Lcom/facebook/react/views/modal/d;", "view", "Lqc/E;", "onDropViewInstance", "(Lcom/facebook/react/views/modal/d;)V", "animationType", "setAnimationType", "(Lcom/facebook/react/views/modal/d;Ljava/lang/String;)V", "", "transparent", "setTransparent", "(Lcom/facebook/react/views/modal/d;Z)V", "statusBarTranslucent", "setStatusBarTranslucent", "navigationBarTranslucent", "setNavigationBarTranslucent", "hardwareAccelerated", "setHardwareAccelerated", "visible", "setVisible", "value", "setPresentationStyle", "setAnimated", "Lcom/facebook/react/bridge/ReadableArray;", "setSupportedOrientations", "(Lcom/facebook/react/views/modal/d;Lcom/facebook/react/bridge/ReadableArray;)V", "", "setIdentifier", "(Lcom/facebook/react/views/modal/d;I)V", "addEventEmitters", "(Lcom/facebook/react/uimanager/D0;Lcom/facebook/react/views/modal/d;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "onAfterUpdateTransaction", "Lcom/facebook/react/uimanager/t0;", "props", "Lcom/facebook/react/uimanager/C0;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/modal/d;Lcom/facebook/react/uimanager/t0;Lcom/facebook/react/uimanager/C0;)Ljava/lang/Object;", "Lcom/facebook/react/uimanager/T0;", "getDelegate", "()Lcom/facebook/react/uimanager/T0;", "delegate", "Lcom/facebook/react/uimanager/T0;", "Companion", "a", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ReactModalHostManager extends ViewGroupManager<d> implements InterfaceC0942p<d> {
    public static final String REACT_CLASS = "RCTModalHostView";
    private final T0<d> delegate = new C0940o(this);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$0(EventDispatcher eventDispatcher, D0 d10, d dVar, DialogInterface dialogInterface) {
        eventDispatcher.c(new e(J0.e(d10), dVar.getId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$1(EventDispatcher eventDispatcher, D0 d10, d dVar, DialogInterface dialogInterface) {
        eventDispatcher.c(new f(J0.e(d10), dVar.getId()));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public T0<d> getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topRequestClose", I.e(t.a(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onRequestClose")));
        exportedCustomDirectEventTypeConstants.put("topShow", I.e(t.a(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onShow")));
        exportedCustomDirectEventTypeConstants.put("topDismiss", I.e(t.a(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onDismiss")));
        exportedCustomDirectEventTypeConstants.put("topOrientationChange", I.e(t.a(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onOrientationChange")));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.M
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // N6.InterfaceC0942p
    @F6.a(name = "animated")
    public void setAnimated(d view, boolean value) {
        l.g(view, "view");
    }

    @Override // N6.InterfaceC0942p
    @F6.a(name = "identifier")
    public void setIdentifier(d view, int value) {
        l.g(view, "view");
    }

    @Override // N6.InterfaceC0942p
    @F6.a(name = "presentationStyle")
    public void setPresentationStyle(d view, String value) {
        l.g(view, "view");
    }

    @Override // N6.InterfaceC0942p
    @F6.a(name = "supportedOrientations")
    public void setSupportedOrientations(d view, ReadableArray value) {
        l.g(view, "view");
    }

    @Override // N6.InterfaceC0942p
    @F6.a(name = "visible")
    public void setVisible(d view, boolean visible) {
        l.g(view, "view");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(final D0 reactContext, final d view) {
        l.g(reactContext, "reactContext");
        l.g(view, "view");
        final EventDispatcher eventDispatcherC = J0.c(reactContext, view.getId());
        if (eventDispatcherC != null) {
            view.setOnRequestCloseListener(new d.c() { // from class: com.facebook.react.views.modal.a
                @Override // com.facebook.react.views.modal.d.c
                public final void a(DialogInterface dialogInterface) {
                    ReactModalHostManager.addEventEmitters$lambda$0(eventDispatcherC, reactContext, view, dialogInterface);
                }
            });
            view.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.facebook.react.views.modal.b
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    ReactModalHostManager.addEventEmitters$lambda$1(eventDispatcherC, reactContext, view, dialogInterface);
                }
            });
            view.setEventDispatcher(eventDispatcherC);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public d createViewInstance(D0 reactContext) {
        l.g(reactContext, "reactContext");
        return new d(reactContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(d view) {
        l.g(view, "view");
        super.onAfterUpdateTransaction(view);
        view.c();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(d view) {
        l.g(view, "view");
        super.onDropViewInstance(view);
        view.b();
    }

    @Override // N6.InterfaceC0942p
    @F6.a(name = "animationType")
    public void setAnimationType(d view, String animationType) {
        l.g(view, "view");
        if (animationType != null) {
            view.setAnimationType(animationType);
        }
    }

    @Override // N6.InterfaceC0942p
    @F6.a(name = "hardwareAccelerated")
    public void setHardwareAccelerated(d view, boolean hardwareAccelerated) {
        l.g(view, "view");
        view.setHardwareAccelerated(hardwareAccelerated);
    }

    @Override // N6.InterfaceC0942p
    @F6.a(name = "navigationBarTranslucent")
    public void setNavigationBarTranslucent(d view, boolean navigationBarTranslucent) {
        l.g(view, "view");
        view.setNavigationBarTranslucent(navigationBarTranslucent);
    }

    @Override // N6.InterfaceC0942p
    @F6.a(name = "statusBarTranslucent")
    public void setStatusBarTranslucent(d view, boolean statusBarTranslucent) {
        l.g(view, "view");
        view.setStatusBarTranslucent(statusBarTranslucent);
    }

    @Override // N6.InterfaceC0942p
    @F6.a(name = "transparent")
    public void setTransparent(d view, boolean transparent) {
        l.g(view, "view");
        view.setTransparent(transparent);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(d view, C1979t0 props, C0 stateWrapper) {
        l.g(view, "view");
        l.g(props, "props");
        l.g(stateWrapper, "stateWrapper");
        view.setStateWrapper(stateWrapper);
        return null;
    }
}
