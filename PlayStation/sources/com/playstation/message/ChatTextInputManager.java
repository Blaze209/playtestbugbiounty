package com.playstation.message;

import com.facebook.react.uimanager.D0;
import com.facebook.react.views.textinput.ReactTextInputManager;
import com.facebook.react.views.textinput.j;
import com.playstation.ssowebview.SsoWebViewManager;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ChatTextInputManager extends ReactTextInputManager {
    @Override // com.facebook.react.views.textinput.ReactTextInputManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("gifImageChangeEvent", b.a(new Map.Entry[]{new AbstractMap.SimpleEntry(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onChangeGifImage")}));
        return Collections.unmodifiableMap(exportedCustomDirectEventTypeConstants);
    }

    @F6.a(name = "onChangeGifImage")
    public void setOnChangeGifImage(p125ha.c cVar, boolean z10) {
        cVar.setOnChangeGifImage(z10);
    }

    @Override // com.facebook.react.views.textinput.ReactTextInputManager, com.facebook.react.uimanager.ViewManager
    public j createViewInstance(D0 d10) {
        return new p125ha.c(d10);
    }
}
