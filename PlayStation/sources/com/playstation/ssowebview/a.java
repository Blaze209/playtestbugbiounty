package com.playstation.ssowebview;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import java.util.Set;

/* JADX INFO: compiled from: SsoWebView.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends WebView implements LifecycleEventListener, ActivityEventListener, za.b.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ValueCallback<?> f29645A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final ReactApplicationContext f29646B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f29647C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private String f29648D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Runnable f29649E;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f29650q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.facebook.react.views.scroll.c f29651u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f29652v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f29653w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final p380ya.d f29654x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final e f29655y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.playstation.ssowebview.b f29656z;

    /* JADX INFO: renamed from: com.playstation.ssowebview.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SsoWebView.java */
    class C0357a extends com.playstation.ssowebview.b {
        C0357a(p380ya.d dVar) {
            super(dVar);
        }

        @Override // com.playstation.ssowebview.b
        public boolean b(WebView webView, Uri uri) {
            try {
                d.b(webView.getContext(), uri, false);
                return true;
            } catch (ActivityNotFoundException unused) {
                return true;
            }
        }

        @Override // com.playstation.ssowebview.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            a.this.f29647C = true;
        }
    }

    /* JADX INFO: compiled from: SsoWebView.java */
    class b {
        b() {
        }

        @JavascriptInterface
        public void postMessage(String str) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("message", str);
            ((RCTEventEmitter) ((ReactContext) a.this.getContext()).getJSModule(RCTEventEmitter.class)).receiveEvent(a.this.getId(), SsoWebViewManager.PROP_WEBKIT_HANDLER, writableMapCreateMap);
        }
    }

    /* JADX INFO: compiled from: SsoWebView.java */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            aVar.measure(View.MeasureSpec.makeMeasureSpec(aVar.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(a.this.getHeight(), 1073741824));
            a aVar2 = a.this;
            aVar2.layout(aVar2.getLeft(), a.this.getTop(), a.this.getRight(), a.this.getBottom());
        }
    }

    public a(ReactApplicationContext reactApplicationContext, D0 d10) {
        super(d10);
        this.f29651u = new com.facebook.react.views.scroll.c();
        this.f29652v = false;
        this.f29653w = true;
        this.f29645A = null;
        this.f29647C = false;
        this.f29648D = "";
        this.f29649E = new c();
        this.f29646B = reactApplicationContext;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        } else {
            if (layoutParams.width == -2) {
                layoutParams.width = -1;
            }
            if (layoutParams.height == -2) {
                layoutParams.height = -1;
            }
        }
        setLayoutParams(layoutParams);
        this.f29655y = new e(this);
        p380ya.d dVar = new p380ya.d();
        this.f29654x = dVar;
        dVar.c(new p380ya.c(d10));
        C0357a c0357a = new C0357a(dVar);
        this.f29656z = c0357a;
        setWebViewClient(c0357a);
        reactApplicationContext.addActivityEventListener(this);
        reactApplicationContext.addLifecycleEventListener(this);
        addJavascriptInterface(new b(), "Android");
    }

    private <T> void g(T t10) {
        ValueCallback<?> valueCallback = this.f29645A;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(t10);
            this.f29645A = null;
        }
    }

    private void h(int i10, Intent intent) {
        if (i10 != -1 || intent == null) {
            g(null);
        } else {
            g(WebChromeClient.FileChooserParams.parseResult(i10, intent));
        }
    }

    private void setValueCallback(ValueCallback<?> valueCallback) {
        g(null);
        this.f29645A = valueCallback;
    }

    @Override // za.b.a
    public void a() {
        if (canGoBack() && e()) {
            goBack();
        } else {
            this.f29654x.a(p380ya.e.a(this, getUrl()));
        }
    }

    void c() {
        this.f29654x.b(false);
        this.f29646B.removeActivityEventListener(this);
        this.f29646B.removeLifecycleEventListener(this);
        ComponentCallbacks2 currentActivity = this.f29646B.getCurrentActivity();
        if (currentActivity instanceof p395za.b) {
            ((p395za.b) currentActivity).v(this);
        }
        setWebViewClient(null);
        destroy();
    }

    public boolean d() {
        return this.f29652v;
    }

    public boolean e() {
        return this.f29653w;
    }

    public boolean f(String str) {
        String str2 = this.f29648D;
        if (str2 != null && str2.equals(str)) {
            return false;
        }
        this.f29648D = str;
        return true;
    }

    public p380ya.d getEventEmitter() {
        return this.f29654x;
    }

    public e getUserAgentHelper() {
        return this.f29655y;
    }

    void i(WebView webView, String str) {
        this.f29654x.a(p380ya.e.b(webView, webView.getUrl()));
    }

    boolean j(ReactContext reactContext, WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        setValueCallback(valueCallback);
        try {
            reactContext.startActivityForResult(fileChooserParams.createIntent(), 19284, null);
            return true;
        } catch (ActivityNotFoundException unused) {
            g(null);
            return false;
        }
    }

    public void k(Set<Integer> set) {
        this.f29656z.e(set);
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
        if (i10 != 19284) {
            return;
        }
        h(i11, intent);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        c();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        ComponentCallbacks2 currentActivity = this.f29646B.getCurrentActivity();
        if (currentActivity instanceof p395za.b) {
            ((p395za.b) currentActivity).x(this);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        if (this.f29651u.c(i10, i11)) {
            this.f29654x.a(p380ya.e.f(this, i10, i11, i12, i13));
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        if (this.f29647C) {
            post(this.f29649E);
        }
    }

    public void setEventEmissionEnabled(boolean z10) {
        this.f29654x.b(z10);
    }

    public void setGeolocationEnabled(boolean z10) {
        this.f29652v = z10;
    }

    public void setHistoricalBackEnabled(boolean z10) {
        this.f29653w = z10;
    }

    void setInjectedJavaScript(String str) {
        this.f29650q = str;
    }

    @Override // android.webkit.WebView
    public com.playstation.ssowebview.b getWebViewClient() {
        return this.f29656z;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }
}
