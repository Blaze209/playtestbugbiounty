package com.psmobilerndraganddrop;

import F6.a;
import com.facebook.react.uimanager.D0;
import com.facebook.react.views.view.ReactViewManager;
import com.facebook.react.views.view.g;
import com.playstation.ssowebview.SsoWebViewManager;
import java.util.Map;
import p058d6.d;

/* JADX INFO: loaded from: classes2.dex */
public class PsMobileRnDropZoneDetectorManager extends ReactViewManager {
    public static final String REACT_CLASS = "PsMobileRnDropZoneDetector";

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return d.a().b("onDropZoneStatusChanged", d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onDropZoneStatusChanged")).a();
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @a(name = "bottomOffset")
    public void setBottom(Ea.d dVar, float f10) {
        dVar.setBottomOffset(f10);
    }

    @a(name = "topOffset")
    public void setTop(Ea.d dVar, float f10) {
        dVar.setTopOffset(f10);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public g createViewInstance(D0 d10) {
        return new Ea.d(d10);
    }
}
