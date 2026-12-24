package com.playstation.intersectionobserver;

import F6.a;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.D0;
import com.facebook.react.views.view.ReactViewManager;
import java.util.HashMap;
import java.util.Map;
import p058d6.d;

/* JADX INFO: loaded from: classes2.dex */
public class IntersectionObserverManager extends ReactViewManager {
    public static final String REACT_CLASS = "PSMIntersectionObserver";

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        HashMap map = new HashMap();
        map.put("onIntersectionChange", d.d("phasedRegistrationNames", d.d("bubbled", "onIntersectionChange")));
        return map;
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @a(name = "delay")
    public void setDelay(p110ga.a aVar, int i10) {
        aVar.setDelay(i10);
    }

    @a(name = "disabled")
    public void setDisabled(p110ga.a aVar, boolean z10) {
        aVar.setDisabled(z10);
    }

    @a(name = "occlusionLayer")
    public void setOcclusionLayer(p110ga.a aVar, int i10) {
        aVar.setOcclusionLayer(i10);
    }

    @a(name = "onlyOnce")
    public void setOnlyOnce(p110ga.a aVar, boolean z10) {
        aVar.setOnlyOnce(z10);
    }

    @a(name = "root")
    public void setRoot(p110ga.a aVar, int i10) {
        aVar.setRoot(i10);
    }

    @a(name = "threshold")
    public void setThreshold(p110ga.a aVar, ReadableArray readableArray) {
        aVar.setThreshold(readableArray);
    }

    @a(name = "trackVisibility")
    public void setTrackVisibility(p110ga.a aVar, boolean z10) {
        aVar.setTrackVisibility(z10);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public p110ga.a createViewInstance(D0 d10) {
        return new p110ga.a(d10);
    }
}
