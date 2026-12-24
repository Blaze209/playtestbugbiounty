package com.playstation.ssowebview;

import B0.InterfaceC0669j;
import E2.f;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.views.scroll.k;
import com.playstation.telemetry.NativeTelemetryEventEmitter;
import com.reactnativecommunity.webview.i;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class SsoWebViewManager extends SimpleViewManager<com.playstation.ssowebview.a> {
    private static final Set<String> BLACKLIST_URI_PATTERN_SET;
    private static final String BLANK_URL = "about:blank";
    public static final int COMMAND_GO_BACK = 1;
    public static final int COMMAND_GO_FORWARD = 2;
    public static final int COMMAND_RELOAD = 3;
    public static final int COMMAND_STOP_LOADING = 4;
    private static final String HTML_ENCODING = "UTF-8";
    private static final String HTML_MIME_TYPE = "text/html; charset=utf-8";
    private static final String HTTP_METHOD_GET = "GET";
    private static final String HTTP_METHOD_POST = "POST";
    private static final Set<String> IGNORE_URI_PATTERN_SET;
    private static final String MOBILE_FEATURE_AREA_PASSKEY = "passkey";
    public static final String PROP_BACK_NO_CONTENT_HISTORY = "onBackNoContentHistory";
    public static final String PROP_CUSTOM_SCHEME_EVENT_CLOSE = "onCustomSchemeEventClose";
    public static final String PROP_CUSTOM_SCHEME_EVENT_ERROR = "onCustomSchemeEventError";
    public static final String PROP_CUSTOM_SCHEME_EVENT_SIGNED_OUT = "onCustomSchemeEventSignedOut";
    public static final String PROP_NAVIGATION_STATE_CHANGED = "onNavigationStateChange";
    public static final String PROP_SCROLL = "onScroll";
    public static final String PROP_WEBKIT_HANDLER = "onWebKit";
    private static final String REACT_CLASS = "SsoWebView";
    private static final String SEVERITY = "major";
    private static final String TAG = "SsoWebViewManager";
    public static final String WEB_VIEW_EVENT_REGISTRATION_NAME = "registrationName";
    private static final Set<String> WHITELIST_URI_PATTERN_SET;
    private final Handler mMainHandler;
    private final ReactApplicationContext mReactAppContext;
    private String mUri;
    private final i mWebViewConfig;

    class b extends WebChromeClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.playstation.ssowebview.a f29638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ D0 f29639b;

        b(com.playstation.ssowebview.a aVar, D0 d10) {
            this.f29638a = aVar;
            this.f29639b = d10;
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            callback.invoke(str, this.f29638a.d(), false);
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            this.f29638a.i(webView, str);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            return this.f29638a.j(this.f29639b, webView, valueCallback, fileChooserParams);
        }
    }

    class c implements Cb.a {
        c() {
        }

        @Override // Cb.a
        public void a(int i10, String str, String str2) {
            SsoWebViewManager.this.callbackPasskeyErrorResultIfNeeded(i10, str, str2);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ReadableMap f29642q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ com.playstation.ssowebview.a f29643u;

        d(ReadableMap readableMap, com.playstation.ssowebview.a aVar) {
            this.f29642q = readableMap;
            this.f29643u = aVar;
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00c9  */
        @Override // java.lang.Runnable
        public void run() {
            boolean zLoadFromGetUriSource;
            ReadableMap readableMap = this.f29642q;
            if (readableMap == null) {
                zLoadFromGetUriSource = false;
            } else if (readableMap.hasKey("html")) {
                zLoadFromGetUriSource = SsoWebViewManager.this.loadFromHtmlSource(this.f29643u, this.f29642q);
            } else if (this.f29642q.hasKey("uri")) {
                String string = this.f29642q.getString("uri");
                SsoWebViewManager.this.setUri("");
                if (this.f29642q.hasKey("traceId") && !this.f29642q.getString("traceId").isEmpty()) {
                    string = Uri.parse(string).buildUpon().appendQueryParameter("traceId", this.f29642q.getString("traceId")).build().toString();
                }
                if (this.f29643u.f(string)) {
                    SsoWebViewManager.this.setUri(string);
                    if (SsoWebViewManager.HTTP_METHOD_POST.equalsIgnoreCase(this.f29642q.hasKey("method") ? this.f29642q.getString("method") : SsoWebViewManager.HTTP_METHOD_GET)) {
                        zLoadFromGetUriSource = SsoWebViewManager.this.loadFromPostUriSource(this.f29643u, string, this.f29642q);
                    } else {
                        if (this.f29642q.hasKey("enableCookieHack") && this.f29642q.getBoolean("enableCookieHack")) {
                            Uri uri = Uri.parse(string);
                            CookieManager cookieManager = CookieManager.getInstance();
                            cookieManager.setAcceptCookie(true);
                            cookieManager.setCookie(uri.getHost(), "deviceId=kobik; path=/; max-age=86400; secure ");
                            cookieManager.flush();
                        }
                        zLoadFromGetUriSource = SsoWebViewManager.this.loadFromGetUriSource(this.f29643u, string, this.f29642q);
                    }
                } else {
                    zLoadFromGetUriSource = true;
                }
            } else {
                zLoadFromGetUriSource = false;
            }
            if (zLoadFromGetUriSource) {
                return;
            }
            this.f29643u.loadUrl(SsoWebViewManager.BLANK_URL);
        }
    }

    static {
        HashSet hashSet = new HashSet();
        IGNORE_URI_PATTERN_SET = hashSet;
        HashSet hashSet2 = new HashSet();
        WHITELIST_URI_PATTERN_SET = hashSet2;
        HashSet hashSet3 = new HashSet();
        BLACKLIST_URI_PATTERN_SET = hashSet3;
        hashSet2.add("^https?:\\/\\/status\\.([^.]+\\.)?playstation\\.com\\/.*$");
        hashSet2.add("^https?:\\/\\/(web|)checkout\\.([^.]+\\.)?playstation\\.com\\/.*$");
        hashSet2.add("^https?:\\/\\/(web|)\\.(e1-np|mgmt|np)\\.playstation\\.com\\/.*$");
        hashSet2.add("^https?:\\/\\/id\\.([^.]+\\.)?sonyentertainmentnetwork\\.com\\/id\\/management\\_ca\\/.*$");
        hashSet2.add("^https?:\\/\\/(www\\.|)playstation\\.com(\\/.*|)\\/seize\\-the\\-throne(\\/|)");
        hashSet2.add("^https?:\\/\\/(www\\.|)playstation\\.com(\\/.*|)\\/playstation\\-wrap\\-up(\\/|)");
        hashSet2.add("^https?:\\/\\/(www\\.|)io\\.playstation\\.com(\\/.*|)");
        hashSet2.add("^https?:\\/\\/m\\.(e1-np|mgmt|np)\\.([^.]+\\.)?([^.]+\\.)?playstation\\.com\\/api\\/session\\/.*$");
        hashSet2.add("^https:\\/\\/(dev\\.|qa\\.|)(wrapup|www)\\.playstation\\.com\\/.*$");
        hashSet3.add("https?:\\/\\/account\\.([^.]+\\.)?sonyentertainmentnetwork\\.com\\/liquid\\/cam\\/account\\/mywallet\\/add\\-paypal\\.action\\??.*$");
        hashSet.add("https?:\\/\\/account\\.([^.]+\\.)?sonyentertainmentnetwork\\.com\\/liquid\\/cam\\/account\\/mywallet\\/add\\-paypal\\.action\\?$");
        hashSet2.add("^https:\\/\\/direct\\.playstation\\.com\\/.*$");
        hashSet2.add("^https:\\/\\/direct\\.(e1-np|e1-pqa|e1-pmgt)\\.playstation\\.com\\/.*$");
        hashSet2.add("^https:\\/\\/direct-queue\\.playstation\\.com\\/.*$");
        hashSet2.add("^https:\\/\\/sonyiednp\\.queue-it\\.net\\/.*$");
        hashSet2.add("^https:\\/\\/(usgqa|eugqa|www|stage)\\.playstation\\.com([\\/?#].*)?$");
    }

    public SsoWebViewManager(ReactApplicationContext reactApplicationContext) {
        this(reactApplicationContext, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callbackPasskeyErrorResultIfNeeded(int i10, String str, String str2) {
        NativeTelemetryEventEmitter nativeTelemetryEventEmitter = new NativeTelemetryEventEmitter(this.mReactAppContext);
        HashMap map = new HashMap();
        String queryParameter = Uri.parse(this.mUri).getQueryParameter("traceId");
        if (queryParameter != null) {
            map.put("parentTracingId", queryParameter);
        }
        map.put("reasonCode", Integer.valueOf(i10));
        map.put("errorMessage", str);
        map.put("stack", str2);
        map.put("severity", SEVERITY);
        map.put("mobileFeatureArea", MOBILE_FEATURE_AREA_PASSKEY);
        nativeTelemetryEventEmitter.sendApplicationError(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean loadFromGetUriSource(WebView webView, String str, ReadableMap readableMap) {
        HashMap map = new HashMap();
        if (readableMap.hasKey("headers")) {
            ReadableMap map2 = readableMap.getMap("headers");
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map2.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                map.put(strNextKey, map2.getString(strNextKey));
            }
        }
        if (((com.playstation.ssowebview.a) webView).getWebViewClient().shouldOverrideUrlLoading(webView, str)) {
            return false;
        }
        webView.loadUrl(str, map);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean loadFromHtmlSource(WebView webView, ReadableMap readableMap) {
        String string = readableMap.getString("html");
        if (readableMap.hasKey("baseUrl")) {
            webView.loadDataWithBaseURL(readableMap.getString("baseUrl"), string, HTML_MIME_TYPE, HTML_ENCODING, null);
            return true;
        }
        webView.loadData(string, HTML_MIME_TYPE, HTML_ENCODING);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean loadFromPostUriSource(WebView webView, String str, ReadableMap readableMap) {
        byte[] bytes;
        if (readableMap.hasKey("body")) {
            String string = readableMap.getString("body");
            try {
                bytes = string.getBytes(HTML_ENCODING);
            } catch (UnsupportedEncodingException unused) {
                bytes = string.getBytes();
            }
        } else {
            bytes = null;
        }
        if (bytes == null) {
            bytes = new byte[0];
        }
        webView.postUrl(str, bytes);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUri(String str) {
        this.mUri = str;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return p058d6.d.g("goBack", 1, "goForward", 2, "reload", 3, "stopLoading", 4);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return p058d6.d.a().b("customSchemeError", p058d6.d.d(WEB_VIEW_EVENT_REGISTRATION_NAME, PROP_CUSTOM_SCHEME_EVENT_ERROR)).b("customSchemeClose", p058d6.d.d(WEB_VIEW_EVENT_REGISTRATION_NAME, PROP_CUSTOM_SCHEME_EVENT_CLOSE)).b("customSchemeSignedOut", p058d6.d.d(WEB_VIEW_EVENT_REGISTRATION_NAME, PROP_CUSTOM_SCHEME_EVENT_SIGNED_OUT)).b("contentTitleChange", p058d6.d.d(WEB_VIEW_EVENT_REGISTRATION_NAME, PROP_NAVIGATION_STATE_CHANGED)).b("backNoContentHistory", p058d6.d.d(WEB_VIEW_EVENT_REGISTRATION_NAME, PROP_BACK_NO_CONTENT_HISTORY)).b(k.d(k.SCROLL), p058d6.d.d(WEB_VIEW_EVENT_REGISTRATION_NAME, PROP_SCROLL)).b(PROP_WEBKIT_HANDLER, p058d6.d.d(WEB_VIEW_EVENT_REGISTRATION_NAME, PROP_WEBKIT_HANDLER)).a();
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    public void onPasskeyProcessFailed(int i10, String str, String str2) {
        callbackPasskeyErrorResultIfNeeded(i10, str, str2);
    }

    @F6.a(name = "accountLocale")
    public void setAccountLocale(com.playstation.ssowebview.a aVar, ReadableMap readableMap) {
        if (readableMap != null && readableMap.hasKey("country") && readableMap.hasKey("language")) {
            aVar.getUserAgentHelper().b(readableMap.getString("language"), readableMap.getString("country"));
        }
    }

    @F6.a(name = "appCacheEnabled")
    public void setAppCacheEnabled(com.playstation.ssowebview.a aVar, boolean z10) {
        if (z10) {
            new File(aVar.getContext().getNoBackupFilesDir(), "LSWebView");
        } else {
            aVar.getSettings().setCacheMode(2);
        }
    }

    @F6.a(name = "appInfo")
    public void setAppInfo(com.playstation.ssowebview.a aVar, ReadableMap readableMap) {
        if (readableMap != null && readableMap.hasKey("name") && readableMap.hasKey("version")) {
            aVar.getUserAgentHelper().c(readableMap.getString("name"), readableMap.getString("version"));
        }
    }

    @F6.a(name = "domStorageEnabled")
    public void setDomStorageEnabled(WebView webView, boolean z10) {
        webView.getSettings().setDomStorageEnabled(z10);
    }

    @F6.a(name = "geolocationEnabled")
    public void setGeolocationEnabled(com.playstation.ssowebview.a aVar, boolean z10) {
        aVar.setGeolocationEnabled(z10);
    }

    @F6.a(name = "historicalBackEnabled")
    public void setHistoricalBackEnabled(com.playstation.ssowebview.a aVar, boolean z10) {
        aVar.setHistoricalBackEnabled(z10);
    }

    @F6.a(name = "injectedJavaScript")
    public void setInjectedJavaScript(WebView webView, String str) {
        ((com.playstation.ssowebview.a) webView).setInjectedJavaScript(str);
    }

    @F6.a(name = "javaScriptEnabled")
    public void setJavaScriptEnabled(WebView webView, boolean z10) {
        webView.getSettings().setJavaScriptEnabled(z10);
    }

    @F6.a(name = "layerType")
    public void setLayerType(com.playstation.ssowebview.a aVar, String str) {
        int i10;
        if ("hardware".equalsIgnoreCase(str)) {
            i10 = 2;
        } else {
            i10 = "software".equalsIgnoreCase(str) ? 1 : 0;
        }
        aVar.setLayerType(i10, null);
    }

    @F6.a(name = "mediaPlaybackRequiresUserAction")
    public void setMediaPlaybackRequiresUserAction(WebView webView, boolean z10) {
        webView.getSettings().setMediaPlaybackRequiresUserGesture(z10);
    }

    @F6.a(name = "mixedContentModeEnabled")
    public void setMixedContentModeEnabled(com.playstation.ssowebview.a aVar, boolean z10) {
        aVar.getSettings().setMixedContentMode(!z10 ? 1 : 0);
    }

    @F6.a(name = "scalesPageToFit")
    public void setScalesPageToFit(WebView webView, boolean z10) {
        webView.getSettings().setUseWideViewPort(z10);
        webView.getSettings().setLoadWithOverviewMode(z10);
    }

    @F6.a(name = "screenProtectionEnabled")
    public void setScreenProtectionEnabled(com.playstation.ssowebview.a aVar, boolean z10) {
        Window window;
        Context context = aVar.getContext();
        if (!(context instanceof Activity) || (window = ((Activity) context).getWindow()) == null) {
            return;
        }
        if (z10) {
            window.addFlags(8192);
        } else {
            window.clearFlags(8192);
        }
    }

    @F6.a(name = "source")
    public void setSource(com.playstation.ssowebview.a aVar, ReadableMap readableMap) {
        this.mMainHandler.post(new d(readableMap, aVar));
    }

    @F6.a(name = "supportedContents")
    public void setSupportedContents(com.playstation.ssowebview.a aVar, ReadableArray readableArray) {
        if (readableArray != null) {
            HashSet hashSet = new HashSet();
            for (int i10 = 0; i10 < readableArray.size(); i10++) {
                String string = readableArray.getString(i10);
                if ("store".equals(string)) {
                    hashSet.add(1);
                    hashSet.add(2);
                } else if ("account".equals(string)) {
                    hashSet.add(2);
                } else if ("grief".equals(string)) {
                    hashSet.add(4);
                    hashSet.add(2);
                } else if ("event".equals(string)) {
                    hashSet.add(5);
                    hashSet.add(2);
                }
            }
            aVar.k(hashSet);
        }
    }

    @F6.a(name = "thirdPartyCookiesEnabled")
    public void setThirdPartyCookiesEnabled(com.playstation.ssowebview.a aVar, boolean z10) {
        CookieManager cookieManager = CookieManager.getInstance();
        if (cookieManager != null) {
            cookieManager.setAcceptThirdPartyCookies(aVar, z10);
        }
    }

    public SsoWebViewManager(ReactApplicationContext reactApplicationContext, i iVar) {
        this.mMainHandler = new Handler(Looper.getMainLooper());
        this.mReactAppContext = reactApplicationContext;
        this.mWebViewConfig = iVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(D0 d10, com.playstation.ssowebview.a aVar) {
        aVar.setEventEmissionEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public com.playstation.ssowebview.a createViewInstance(D0 d10) {
        com.playstation.ssowebview.a aVar = new com.playstation.ssowebview.a(this.mReactAppContext, d10);
        aVar.setWebChromeClient(new b(aVar, d10));
        if (Build.VERSION.SDK_INT >= 28) {
            Cb.c cVar = new Cb.c(this.mReactAppContext.getCurrentActivity(), InterfaceC0669j.a(aVar.getContext()), new c());
            HashSet hashSet = new HashSet();
            hashSet.add("*");
            if (f.a("WEB_MESSAGE_LISTENER")) {
                E2.e.a(aVar, "webauthn_interface", hashSet, cVar);
            }
            aVar.getWebViewClient().g(cVar);
        }
        aVar.getSettings().setSupportZoom(true);
        aVar.getSettings().setBuiltInZoomControls(true);
        aVar.getSettings().setDisplayZoomControls(false);
        aVar.getSettings().setAllowFileAccess(true);
        setScalesPageToFit(aVar, true);
        setAppCacheEnabled(aVar, true);
        setJavaScriptEnabled(aVar, true);
        setDomStorageEnabled(aVar, true);
        setMixedContentModeEnabled(aVar, true);
        setThirdPartyCookiesEnabled(aVar, false);
        setLayerType(aVar, "hardware");
        aVar.getWebViewClient().d(IGNORE_URI_PATTERN_SET);
        aVar.getWebViewClient().c(BLACKLIST_URI_PATTERN_SET);
        aVar.getWebViewClient().f(WHITELIST_URI_PATTERN_SET);
        this.mWebViewConfig.a(aVar);
        return aVar;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(com.playstation.ssowebview.a aVar) {
        super.onDropViewInstance(aVar);
        ((D0) aVar.getContext()).removeLifecycleEventListener(aVar);
        aVar.c();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(com.playstation.ssowebview.a aVar, int i10, ReadableArray readableArray) {
        if (i10 == 1) {
            if (aVar.canGoBack()) {
                aVar.goBack();
                return;
            } else {
                aVar.getEventEmitter().a(p380ya.e.a(aVar, aVar.getUrl()));
                return;
            }
        }
        if (i10 == 2) {
            aVar.goForward();
        } else if (i10 == 3) {
            aVar.reload();
        } else {
            if (i10 != 4) {
                return;
            }
            aVar.stopLoading();
        }
    }

    class a implements i {
        a() {
        }

        @Override // com.reactnativecommunity.webview.i
        public void a(WebView webView) {
        }
    }
}
