package com.reactnativecommunity.webview;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.J0;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: RNCWebView.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends WebView implements LifecycleEventListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected String f29757A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    protected RNCWebViewMessagingModule f29758B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    protected h f29759C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    protected boolean f29760D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private com.facebook.react.views.scroll.c f29761E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    protected boolean f29762F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    protected boolean f29763G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    protected d f29764H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    protected List<Map<String, String>> f29765I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    WebChromeClient f29766J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    protected String f29767K;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected String f29768q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected String f29769u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected e f29770v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected E2.e.a f29771w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected boolean f29772x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected boolean f29773y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected boolean f29774z;

    /* JADX INFO: compiled from: RNCWebView.java */
    class b implements E2.e.a {
        b() {
        }

        @Override // E2.e.a
        public void a(WebView webView, E2.b bVar, Uri uri, boolean z10, E2.a aVar) {
            f.this.j(bVar.b(), uri.toString());
        }
    }

    /* JADX INFO: compiled from: RNCWebView.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ WebView f29782q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ String f29783u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f29784v;

        c(WebView webView, String str, String str2) {
            this.f29782q = webView;
            this.f29783u = str;
            this.f29784v = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = f.this.f29759C;
            if (hVar == null) {
                return;
            }
            WritableMap writableMapA = hVar.a(this.f29782q, this.f29783u);
            writableMapA.putString("data", this.f29784v);
            f fVar = f.this;
            if (fVar.f29758B != null) {
                fVar.e(writableMapA);
            } else {
                fVar.g(this.f29782q, new Ja.h(q.a(this.f29782q), writableMapA));
            }
        }
    }

    /* JADX INFO: compiled from: RNCWebView.java */
    protected static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f29786a = false;

        protected d() {
        }

        public boolean a() {
            return this.f29786a;
        }

        public void b(boolean z10) {
            this.f29786a = z10;
        }
    }

    /* JADX INFO: compiled from: RNCWebView.java */
    protected class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f29787a = "RNCWebViewBridge";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        f f29788b;

        e(f fVar) {
            this.f29788b = fVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(String str) {
            f fVar = this.f29788b;
            fVar.j(str, fVar.getUrl());
        }

        @JavascriptInterface
        public void postMessage(final String str) {
            if (this.f29788b.getMessagingEnabled()) {
                this.f29788b.post(new Runnable() { // from class: com.reactnativecommunity.webview.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f29790q.b(str);
                    }
                });
            } else {
                M4.a.J(this.f29787a, "ReactNativeWebView.postMessage method was called but messaging is disabled. Pass an onMessage handler to the WebView.");
            }
        }
    }

    public f(D0 d10) {
        super(d10);
        this.f29771w = null;
        this.f29772x = true;
        this.f29773y = true;
        this.f29774z = false;
        this.f29760D = false;
        this.f29762F = false;
        this.f29763G = false;
        this.f29767K = null;
        this.f29758B = (RNCWebViewMessagingModule) ((D0) getContext()).b().getJSModule(RNCWebViewMessagingModule.class);
        this.f29764H = new d();
    }

    private void i() {
        String str;
        if (getSettings().getJavaScriptEnabled()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("(function(){\n    window.ReactNativeWebView = window.ReactNativeWebView || {};\n    window.ReactNativeWebView.injectedObjectJson = function () { return ");
            if (this.f29767K == null) {
                str = null;
            } else {
                str = "`" + this.f29767K + "`";
            }
            sb2.append(str);
            sb2.append("; };\n})();");
            h(sb2.toString());
        }
    }

    public void a() {
        String str;
        if (!getSettings().getJavaScriptEnabled() || (str = this.f29768q) == null || TextUtils.isEmpty(str)) {
            return;
        }
        h("(function() {\n" + this.f29768q + ";\n})();");
        i();
    }

    public void b() {
        String str;
        if (!getSettings().getJavaScriptEnabled() || (str = this.f29769u) == null || TextUtils.isEmpty(str)) {
            return;
        }
        h("(function() {\n" + this.f29769u + ";\n})();");
        i();
    }

    protected void c() {
        setWebViewClient(null);
        destroy();
    }

    protected void d(f fVar) {
        if (E2.f.a("WEB_MESSAGE_LISTENER")) {
            if (this.f29771w == null) {
                this.f29771w = new b();
                E2.e.a(fVar, "ReactNativeWebView", com.reactnativecommunity.webview.e.a(new Object[]{"*"}), this.f29771w);
            }
        } else if (this.f29770v == null) {
            e eVar = new e(fVar);
            this.f29770v = eVar;
            addJavascriptInterface(eVar, "ReactNativeWebView");
        }
        i();
    }

    @Override // android.webkit.WebView
    public void destroy() {
        WebChromeClient webChromeClient = this.f29766J;
        if (webChromeClient != null) {
            webChromeClient.onHideCustomView();
        }
        super.destroy();
    }

    protected void e(WritableMap writableMap) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putMap("nativeEvent", writableMap);
        writableNativeMap.putString("messagingModuleName", this.f29757A);
        this.f29758B.onMessage(writableNativeMap);
    }

    protected boolean f(WritableMap writableMap) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putMap("nativeEvent", writableMap);
        writableNativeMap.putString("messagingModuleName", this.f29757A);
        this.f29758B.onShouldStartLoadWithRequest(writableNativeMap);
        return true;
    }

    protected void g(WebView webView, com.facebook.react.uimanager.events.d dVar) {
        J0.c(getThemedReactContext(), q.a(webView)).c(dVar);
    }

    public boolean getMessagingEnabled() {
        return this.f29774z;
    }

    public h getRNCWebViewClient() {
        return this.f29759C;
    }

    public ReactApplicationContext getReactApplicationContext() {
        return getThemedReactContext().b();
    }

    public D0 getThemedReactContext() {
        return (D0) getContext();
    }

    @Override // android.webkit.WebView
    public WebChromeClient getWebChromeClient() {
        return this.f29766J;
    }

    protected void h(String str) {
        evaluateJavascript(str, null);
    }

    public void j(String str, String str2) {
        getThemedReactContext();
        if (this.f29759C != null) {
            post(new c(this, str2, str));
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("data", str);
        if (this.f29758B != null) {
            e(writableMapCreateMap);
        } else {
            g(this, new Ja.h(q.a(this), writableMapCreateMap));
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        c();
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        if (this.f29762F) {
            if (this.f29761E == null) {
                this.f29761E = new com.facebook.react.views.scroll.c();
            }
            if (this.f29761E.c(i10, i11)) {
                g(this, com.facebook.react.views.scroll.j.f(q.a(this), com.facebook.react.views.scroll.k.SCROLL, i10, i11, this.f29761E.getXFlingVelocity(), this.f29761E.getYFlingVelocity(), computeHorizontalScrollRange(), computeVerticalScrollRange(), getWidth(), getHeight()));
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f29760D) {
            g(this, new com.facebook.react.uimanager.events.c(q.a(this), i10, i11));
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f29763G) {
            requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBasicAuthCredential(com.reactnativecommunity.webview.a aVar) {
        this.f29759C.d(aVar);
    }

    public void setHasScrollEvent(boolean z10) {
        this.f29762F = z10;
    }

    public void setInjectedJavaScriptObject(String str) {
        this.f29767K = str;
        i();
    }

    public void setMenuCustomItems(List<Map<String, String>> list) {
        this.f29765I = list;
    }

    @SuppressLint({"AddJavascriptInterface"})
    public void setMessagingEnabled(boolean z10) {
        if (this.f29774z == z10) {
            return;
        }
        this.f29774z = z10;
        if (z10) {
            d(this);
        }
    }

    public void setNestedScrollEnabled(boolean z10) {
        this.f29763G = z10;
    }

    public void setSendContentSizeChangeEvents(boolean z10) {
        this.f29760D = z10;
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f29766J = webChromeClient;
        super.setWebChromeClient(webChromeClient);
        if (webChromeClient instanceof com.reactnativecommunity.webview.c) {
            ((com.reactnativecommunity.webview.c) webChromeClient).h(this.f29764H);
        }
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof h) {
            h hVar = (h) webViewClient;
            this.f29759C = hVar;
            hVar.e(this.f29764H);
        }
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i10) {
        return this.f29765I == null ? super.startActionMode(callback, i10) : super.startActionMode(new a(callback), i10);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }

    /* JADX INFO: compiled from: RNCWebView.java */
    class a extends ActionMode.Callback2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActionMode.Callback f29775a;

        /* JADX INFO: renamed from: com.reactnativecommunity.webview.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RNCWebView.java */
        class C0360a implements ValueCallback<String> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ MenuItem f29777a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ WritableMap f29778b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ActionMode f29779c;

            C0360a(MenuItem menuItem, WritableMap writableMap, ActionMode actionMode) {
                this.f29777a = menuItem;
                this.f29778b = writableMap;
                this.f29779c = actionMode;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.webkit.ValueCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onReceiveValue(String str) {
                String string;
                Map<String, String> map = f.this.f29765I.get(this.f29777a.getItemId());
                this.f29778b.putString("label", map.get("label"));
                this.f29778b.putString("key", map.get("key"));
                try {
                    string = new JSONObject(str).getString("selection");
                } catch (JSONException unused) {
                    string = "";
                }
                this.f29778b.putString("selectedText", string);
                f fVar = f.this;
                fVar.g(fVar, new Ja.b(q.a(f.this), this.f29778b));
                this.f29779c.finish();
            }
        }

        a(ActionMode.Callback callback) {
            this.f29775a = callback;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            f.this.evaluateJavascript("(function(){return {selection: window.getSelection().toString()} })()", new C0360a(menuItem, Arguments.createMap(), actionMode));
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            for (int i10 = 0; i10 < f.this.f29765I.size(); i10++) {
                menu.add(0, i10, i10, f.this.f29765I.get(i10).get("label"));
            }
            return true;
        }

        @Override // android.view.ActionMode.Callback2
        public void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
            ActionMode.Callback callback = this.f29775a;
            if (callback instanceof ActionMode.Callback2) {
                ((ActionMode.Callback2) callback).onGetContentRect(actionMode, view, rect);
            } else {
                super.onGetContentRect(actionMode, view, rect);
            }
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
        }
    }
}
