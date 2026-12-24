package com.reactnativecommunity.webview;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.ViewGroupManager;
import com.playstation.ssowebview.SsoWebViewManager;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class RNCWebViewManager extends ViewGroupManager<q> {
    private final l mRNCWebViewManagerImpl = new l();

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return this.mRNCWebViewManagerImpl.g();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = p058d6.d.b();
        }
        exportedCustomDirectEventTypeConstants.put("topLoadingStart", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onLoadingStart"));
        exportedCustomDirectEventTypeConstants.put("topLoadingFinish", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onLoadingFinish"));
        exportedCustomDirectEventTypeConstants.put("topLoadingError", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onLoadingError"));
        exportedCustomDirectEventTypeConstants.put("topLoadingSubResourceError", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onLoadingSubResourceError"));
        exportedCustomDirectEventTypeConstants.put("topMessage", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onMessage"));
        exportedCustomDirectEventTypeConstants.put("topLoadingProgress", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onLoadingProgress"));
        exportedCustomDirectEventTypeConstants.put("topShouldStartLoadWithRequest", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onShouldStartLoadWithRequest"));
        exportedCustomDirectEventTypeConstants.put(com.facebook.react.views.scroll.k.d(com.facebook.react.views.scroll.k.SCROLL), p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, SsoWebViewManager.PROP_SCROLL));
        exportedCustomDirectEventTypeConstants.put("topHttpError", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onHttpError"));
        exportedCustomDirectEventTypeConstants.put("topRenderProcessGone", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onRenderProcessGone"));
        exportedCustomDirectEventTypeConstants.put("topCustomMenuSelection", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onCustomMenuSelection"));
        exportedCustomDirectEventTypeConstants.put("topOpenWindow", p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onOpenWindow"));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNCWebView";
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.M
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @F6.a(name = "allowFileAccess")
    public void setAllowFileAccess(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.o(qVar, z10);
    }

    @F6.a(name = "allowFileAccessFromFileURLs")
    public void setAllowFileAccessFromFileURLs(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.p(qVar, z10);
    }

    @F6.a(name = "allowUniversalAccessFromFileURLs")
    public void setAllowUniversalAccessFromFileURLs(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.q(qVar, z10);
    }

    @F6.a(name = "allowsFullscreenVideo")
    public void setAllowsFullscreenVideo(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.r(qVar, z10);
    }

    @F6.a(name = "allowsProtectedMedia")
    public void setAllowsProtectedMedia(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.s(qVar, z10);
    }

    @F6.a(name = "androidLayerType")
    public void setAndroidLayerType(q qVar, String str) {
        this.mRNCWebViewManagerImpl.t(qVar, str);
    }

    @F6.a(name = "applicationNameForUserAgent")
    public void setApplicationNameForUserAgent(q qVar, String str) {
        this.mRNCWebViewManagerImpl.u(qVar, str);
    }

    @F6.a(name = "basicAuthCredential")
    public void setBasicAuthCredential(q qVar, ReadableMap readableMap) {
        this.mRNCWebViewManagerImpl.v(qVar, readableMap);
    }

    @F6.a(name = "cacheEnabled")
    public void setCacheEnabled(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.w(qVar, z10);
    }

    @F6.a(name = "cacheMode")
    public void setCacheMode(q qVar, String str) {
        this.mRNCWebViewManagerImpl.x(qVar, str);
    }

    @F6.a(name = "domStorageEnabled")
    public void setDomStorageEnabled(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.y(qVar, z10);
    }

    @F6.a(name = "downloadingMessage")
    public void setDownloadingMessage(q qVar, String str) {
        this.mRNCWebViewManagerImpl.z(str);
    }

    @F6.a(name = "forceDarkOn")
    public void setForceDarkOn(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.A(qVar, z10);
    }

    @F6.a(name = "geolocationEnabled")
    public void setGeolocationEnabled(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.B(qVar, z10);
    }

    @F6.a(name = "hasOnOpenWindowEvent")
    public void setHasOnOpenWindowEvent(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.C(qVar, z10);
    }

    @F6.a(name = "hasOnScroll")
    public void setHasOnScroll(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.D(qVar, z10);
    }

    @F6.a(name = "incognito")
    public void setIncognito(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.E(qVar, z10);
    }

    @F6.a(name = "injectedJavaScript")
    public void setInjectedJavaScript(q qVar, String str) {
        this.mRNCWebViewManagerImpl.F(qVar, str);
    }

    @F6.a(name = "injectedJavaScriptBeforeContentLoaded")
    public void setInjectedJavaScriptBeforeContentLoaded(q qVar, String str) {
        this.mRNCWebViewManagerImpl.G(qVar, str);
    }

    @F6.a(name = "injectedJavaScriptBeforeContentLoadedForMainFrameOnly")
    public void setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.H(qVar, z10);
    }

    @F6.a(name = "injectedJavaScriptForMainFrameOnly")
    public void setInjectedJavaScriptForMainFrameOnly(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.I(qVar, z10);
    }

    @F6.a(name = "injectedJavaScriptObject")
    public void setInjectedJavaScriptObject(q qVar, String str) {
        this.mRNCWebViewManagerImpl.J(qVar, str);
    }

    @F6.a(name = "javaScriptCanOpenWindowsAutomatically")
    public void setJavaScriptCanOpenWindowsAutomatically(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.K(qVar, z10);
    }

    @F6.a(name = "javaScriptEnabled")
    public void setJavaScriptEnabled(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.L(qVar, z10);
    }

    @F6.a(name = "lackPermissionToDownloadMessage")
    public void setLackPermissionToDownloadMessage(q qVar, String str) {
        this.mRNCWebViewManagerImpl.M(str);
    }

    @F6.a(name = "mediaPlaybackRequiresUserAction")
    public void setMediaPlaybackRequiresUserAction(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.N(qVar, z10);
    }

    @F6.a(name = "menuItems")
    public void setMenuCustomItems(q qVar, ReadableArray readableArray) {
        this.mRNCWebViewManagerImpl.O(qVar, readableArray);
    }

    @F6.a(name = "messagingEnabled")
    public void setMessagingEnabled(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.P(qVar, z10);
    }

    @F6.a(name = "messagingModuleName")
    public void setMessagingModuleName(q qVar, String str) {
        this.mRNCWebViewManagerImpl.Q(qVar, str);
    }

    @F6.a(name = "minimumFontSize")
    public void setMinimumFontSize(q qVar, int i10) {
        this.mRNCWebViewManagerImpl.R(qVar, i10);
    }

    @F6.a(name = "mixedContentMode")
    public void setMixedContentMode(q qVar, String str) {
        this.mRNCWebViewManagerImpl.S(qVar, str);
    }

    @F6.a(name = "nestedScrollEnabled")
    public void setNestedScrollEnabled(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.T(qVar, z10);
    }

    @F6.a(name = "overScrollMode")
    public void setOverScrollMode(q qVar, String str) {
        this.mRNCWebViewManagerImpl.U(qVar, str);
    }

    @F6.a(name = "paymentRequestEnabled")
    public void setPaymentRequestEnabled(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.V(qVar, z10);
    }

    @F6.a(name = "saveFormDataDisabled")
    public void setSaveFormDataDisabled(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.W(qVar, z10);
    }

    @F6.a(name = "scalesPageToFit")
    public void setScalesPageToFit(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.X(qVar, z10);
    }

    @F6.a(name = "setBuiltInZoomControls")
    public void setSetBuiltInZoomControls(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.Y(qVar, z10);
    }

    @F6.a(name = "setDisplayZoomControls")
    public void setSetDisplayZoomControls(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.Z(qVar, z10);
    }

    @F6.a(name = "setSupportMultipleWindows")
    public void setSetSupportMultipleWindows(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.a0(qVar, z10);
    }

    @F6.a(name = "showsHorizontalScrollIndicator")
    public void setShowsHorizontalScrollIndicator(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.b0(qVar, z10);
    }

    @F6.a(name = "showsVerticalScrollIndicator")
    public void setShowsVerticalScrollIndicator(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.c0(qVar, z10);
    }

    @F6.a(name = "source")
    public void setSource(q qVar, ReadableMap readableMap) {
        this.mRNCWebViewManagerImpl.d0(qVar, readableMap);
    }

    @F6.a(name = "textZoom")
    public void setTextZoom(q qVar, int i10) {
        this.mRNCWebViewManagerImpl.e0(qVar, i10);
    }

    @F6.a(name = "thirdPartyCookiesEnabled")
    public void setThirdPartyCookiesEnabled(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.f0(qVar, z10);
    }

    @F6.a(name = "userAgent")
    public void setUserAgent(q qVar, String str) {
        this.mRNCWebViewManagerImpl.g0(qVar, str);
    }

    @F6.a(name = "webviewDebuggingEnabled")
    public void setWebviewDebuggingEnabled(q qVar, boolean z10) {
        this.mRNCWebViewManagerImpl.i0(qVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(D0 d10, q qVar) {
        qVar.getWebView().setWebViewClient(new h());
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public q createViewInstance(D0 d10) {
        return this.mRNCWebViewManagerImpl.d(d10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(q qVar) {
        super.onAfterUpdateTransaction(qVar);
        this.mRNCWebViewManagerImpl.l(qVar);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(q qVar) {
        this.mRNCWebViewManagerImpl.m(qVar);
        super.onDropViewInstance(qVar);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(q qVar, String str, ReadableArray readableArray) {
        this.mRNCWebViewManagerImpl.n(qVar, str, readableArray);
        super.receiveCommand(qVar, str, readableArray);
    }

    public q createViewInstance(D0 d10, f fVar) {
        return this.mRNCWebViewManagerImpl.e(d10, fVar);
    }
}
