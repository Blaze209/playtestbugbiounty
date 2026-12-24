package com.playstation.ssowebview;

import Aa.f;
import Ba.g;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: compiled from: SsoWebViewClient.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Cb.c f29660a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f29661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f29662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f29663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Ba.f f29664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p380ya.d f29665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<Integer, g> f29666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f29667h;

    /* JADX INFO: compiled from: SsoWebViewClient.java */
    class a extends f {
        a() {
        }

        @Override // Ba.g
        protected boolean b(WebView webView, Uri uri) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.playstation.ssowebview.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SsoWebViewClient.java */
    class C0358b extends f {
        C0358b() {
        }

        @Override // Ba.g
        protected boolean b(WebView webView, Uri uri) {
            b.this.b(webView, uri);
            return true;
        }
    }

    /* JADX INFO: compiled from: SsoWebViewClient.java */
    class c extends f {
        c() {
        }

        @Override // Ba.g
        protected boolean b(WebView webView, Uri uri) {
            return false;
        }
    }

    /* JADX INFO: compiled from: SsoWebViewClient.java */
    class d extends Ba.f {
        d() {
        }

        @Override // Ba.f
        protected boolean c(WebView webView, Uri uri) {
            return b.this.b(webView, uri);
        }
    }

    public b(p380ya.d dVar) {
        a aVar = new a();
        this.f29661b = aVar;
        C0358b c0358b = new C0358b();
        this.f29662c = c0358b;
        c cVar = new c();
        this.f29663d = cVar;
        d dVar2 = new d();
        this.f29664e = dVar2;
        this.f29666g = new HashMap<>();
        this.f29667h = false;
        this.f29665f = dVar;
        dVar2.d(aVar);
        dVar2.d(c0358b);
        dVar2.d(cVar);
    }

    public Ba.f a() {
        return this.f29664e;
    }

    public abstract boolean b(WebView webView, Uri uri);

    public void c(Set<String> set) {
        this.f29662c.f(set);
    }

    public void d(Set<String> set) {
        this.f29661b.f(set);
    }

    public void e(Set<Integer> set) {
        g gVarA;
        g gVarRemove;
        Ba.f fVarA = a();
        for (Integer num : this.f29666g.keySet()) {
            if (!set.contains(num) && (gVarRemove = this.f29666g.remove(num)) != null) {
                fVarA.e(gVarRemove);
            }
        }
        for (Integer num2 : set) {
            if (!this.f29666g.containsKey(num2) && (gVarA = Aa.e.a(num2.intValue(), this.f29665f)) != null) {
                this.f29666g.put(num2, gVarA);
                fVarA.d(gVarA);
            }
        }
    }

    public void f(Set<String> set) {
        this.f29663d.f(set);
    }

    public void g(Cb.c cVar) {
        this.f29660a = cVar;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (this.f29667h) {
            return;
        }
        this.f29665f.a(p380ya.e.h(webView, str));
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.f29667h = false;
        this.f29665f.a(p380ya.e.i(webView, str));
        if (Build.VERSION.SDK_INT >= 28) {
            this.f29660a.f();
            webView.evaluateJavascript("var webauthn_interface,webauthn_hooks;!function(e){webauthn_interface.addEventListener(\"message\",function e(n){var r=JSON.parse(n.data),t=r[2];\"get\"===t?o(r):u(r)});var n=null,r=null,t=null,a=null;function o(e){if(null!==n&&null!==t){if(\"success\"!=e[0]){var r=t;n=null,t=null,r(new DOMException(e[1],\"NotAllowedError\"));return}var a=i(e[1]),o=n;n=null,t=null,o(a)}}function l(e){var n=e.length%4;return Uint8Array.from(atob(e.replace(/-/g,\"+\").replace(/_/g,\"/\").padEnd(e.length+(0===n?0:4-n),\"=\")),function(e){return e.charCodeAt(0)}).buffer}function s(e){return btoa(Array.from(new Uint8Array(e),function(e){return String.fromCharCode(e)}).join(\"\")).replace(/\\+/g,\"-\").replace(/\\//g,\"_\").replace(/=+${'$'}/,\"\")}function u(e){if(null===r||null===a){return}if(\"success\"!=e[0]){var n=a;r=null,a=null,n(new DOMException(e[1],\"NotAllowedError\"));return}var t=i(e[1]),o=r;r=null,a=null,o(t)}function i(e){return e.rawId=l(e.rawId),e.response.clientDataJSON=l(e.response.clientDataJSON),e.response.hasOwnProperty(\"attestationObject\")&&(e.response.attestationObject=l(e.response.attestationObject)),e.response.hasOwnProperty(\"authenticatorData\")&&(e.response.authenticatorData=l(e.response.authenticatorData)),e.response.hasOwnProperty(\"signature\")&&(e.response.signature=l(e.response.signature)),e.response.hasOwnProperty(\"userHandle\")&&(e.response.userHandle=l(e.response.userHandle)),e.getClientExtensionResults=function e(){return{}},e}e.create=function n(t){if(!(\"publicKey\"in t))return e.originalCreateFunction(t);var o=new Promise(function(e,n){r=e,a=n}),l=t.publicKey;if(l.hasOwnProperty(\"challenge\")){var u=s(l.challenge);l.challenge=u}if(l.hasOwnProperty(\"user\")&&l.user.hasOwnProperty(\"id\")){var i=s(l.user.id);l.user.id=i}var c=JSON.stringify({type:\"create\",request:l});return webauthn_interface.postMessage(c),o},e.get=function r(a){if(!(\"publicKey\"in a))return e.originalGetFunction(a);var o=new Promise(function(e,r){n=e,t=r}),l=a.publicKey;if(l.hasOwnProperty(\"challenge\")){var u=s(l.challenge);l.challenge=u}var i=JSON.stringify({type:\"get\",request:l});return webauthn_interface.postMessage(i),o},e.onReplyGet=o,e.CM_base64url_decode=l,e.CM_base64url_encode=s,e.onReplyCreate=u}(webauthn_hooks||(webauthn_hooks={})),webauthn_hooks.originalGetFunction=navigator.credentials.get,webauthn_hooks.originalCreateFunction=navigator.credentials.create,navigator.credentials.get=webauthn_hooks.get,navigator.credentials.create=webauthn_hooks.create,window.PublicKeyCredential=function(){},window.PublicKeyCredential.isUserVerifyingPlatformAuthenticatorAvailable=function(){return Promise.resolve(!1)};", null);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        super.onReceivedError(webView, i10, str, str2);
        this.f29667h = true;
        this.f29665f.a(p380ya.e.g(webView, str2, i10, str));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return this.f29664e.a(webView, str);
    }
}
