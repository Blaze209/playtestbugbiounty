package com.psmobilerndraganddrop;

import Ea.c;
import F6.a;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.D0;
import com.facebook.react.views.view.ReactViewManager;
import com.facebook.react.views.view.g;
import com.playstation.ssowebview.SsoWebViewManager;
import java.util.Map;
import p058d6.d;

/* JADX INFO: loaded from: classes2.dex */
public class PsMobileRnDragAndDropViewManager extends ReactViewManager {
    public static final int COMMAND_CANCEL_DRAG_READY = 12;
    public static final int COMMAND_SHOW_DRAG_READY = 11;
    public static final int COMMAND_START_DRAG = 10;
    public static final String REACT_CLASS = "PsMobileRnDragAndDropView";

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return d.f("startDrag", 10, "showDragReady", 11, "cancelDragReady", 12);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return d.a().b("onDragEnteredBounds", d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onDragEnteredBounds")).b("onDragExitedBounds", d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onDragExitedBounds")).b("onDropReceived", d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onDropReceived")).b("onDropFailed", d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onDropFailed")).b("onLongPressRelease", d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onLongPressRelease")).a();
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @a(name = "contentJSON")
    public void setContentJSON(c cVar, String str) {
        cVar.setContentJSON(str);
    }

    @a(name = "contentTypes")
    public void setContentType(c cVar, ReadableArray readableArray) {
        cVar.setContentTypes(readableArray);
    }

    @a(name = "draggable")
    public void setDraggable(c cVar, boolean z10) {
        cVar.setDraggable(z10);
    }

    @a(name = "dropDisabled")
    public void setDropDisabled(c cVar, boolean z10) {
        cVar.setDropDisabled(z10);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public void receiveCommand(g gVar, int i10, ReadableArray readableArray) {
        c cVar = (c) gVar;
        switch (i10) {
            case COMMAND_START_DRAG /* 10 */:
                cVar.o();
                break;
            case COMMAND_SHOW_DRAG_READY /* 11 */:
                cVar.n();
                break;
            case COMMAND_CANCEL_DRAG_READY /* 12 */:
                cVar.h();
                break;
        }
        super.receiveCommand(gVar, i10, readableArray);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public c createViewInstance(D0 d10) {
        return new c(d10);
    }
}
