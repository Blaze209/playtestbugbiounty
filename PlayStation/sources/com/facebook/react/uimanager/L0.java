package com.facebook.react.uimanager;

import android.widget.ImageView;
import com.playstation.ssowebview.SsoWebViewManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: UIManagerModuleConstants.java */
/* JADX INFO: loaded from: classes2.dex */
class L0 {
    static Map a() {
        return p058d6.d.a().b("topChange", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onChange", "captured", "onChangeCapture"))).b("topSelect", p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onSelect", "captured", "onSelectCapture"))).b(com.facebook.react.uimanager.events.q.d(com.facebook.react.uimanager.events.q.START), p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onTouchStart", "captured", "onTouchStartCapture"))).b(com.facebook.react.uimanager.events.q.d(com.facebook.react.uimanager.events.q.MOVE), p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onTouchMove", "captured", "onTouchMoveCapture"))).b(com.facebook.react.uimanager.events.q.d(com.facebook.react.uimanager.events.q.END), p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onTouchEnd", "captured", "onTouchEndCapture"))).b(com.facebook.react.uimanager.events.q.d(com.facebook.react.uimanager.events.q.CANCEL), p058d6.d.d("phasedRegistrationNames", p058d6.d.e("bubbled", "onTouchCancel", "captured", "onTouchCancelCapture"))).a();
    }

    public static Map<String, Object> b() {
        HashMap mapB = p058d6.d.b();
        mapB.put("UIView", p058d6.d.d("ContentMode", p058d6.d.f("ScaleAspectFit", Integer.valueOf(ImageView.ScaleType.FIT_CENTER.ordinal()), "ScaleAspectFill", Integer.valueOf(ImageView.ScaleType.CENTER_CROP.ordinal()), "ScaleAspectCenter", Integer.valueOf(ImageView.ScaleType.CENTER_INSIDE.ordinal()))));
        mapB.put("StyleConstants", p058d6.d.d("PointerEventsValues", p058d6.d.g("none", Integer.valueOf(EnumC1952f0.NONE.ordinal()), "boxNone", Integer.valueOf(EnumC1952f0.BOX_NONE.ordinal()), "boxOnly", Integer.valueOf(EnumC1952f0.BOX_ONLY.ordinal()), "unspecified", Integer.valueOf(EnumC1952f0.AUTO.ordinal()))));
        mapB.put("AccessibilityEventTypes", p058d6.d.f("typeWindowStateChanged", 32, "typeViewFocused", 8, "typeViewClicked", 1));
        return mapB;
    }

    static Map c() {
        return p058d6.d.a().b("topContentSizeChange", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onContentSizeChange")).b("topLayout", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onLayout")).b("topLoadingError", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onLoadingError")).b("topLoadingFinish", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onLoadingFinish")).b("topLoadingStart", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onLoadingStart")).b("topSelectionChange", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onSelectionChange")).b("topMessage", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onMessage")).b("topScrollBeginDrag", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onScrollBeginDrag")).b("topScrollEndDrag", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onScrollEndDrag")).b("topScroll", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, SsoWebViewManager.PROP_SCROLL)).b("topMomentumScrollBegin", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onMomentumScrollBegin")).b("topMomentumScrollEnd", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onMomentumScrollEnd")).a();
    }
}
