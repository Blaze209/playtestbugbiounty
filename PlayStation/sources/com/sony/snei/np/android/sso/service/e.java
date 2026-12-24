package com.sony.snei.np.android.sso.service;

import B0.InterfaceC0669j;
import Jb.g;
import Ob.o;
import Ob.p;
import Pb.f;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.sony.snei.np.android.sso.share.service.SsoServiceResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import p396zb.h;
import p396zb.i;
import p396zb.j;

/* JADX INFO: compiled from: SsoWebViewActivity.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends Activity {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final String f30070B = e.class.getCanonicalName().concat(".xkm");

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final String f30071C = e.class.getCanonicalName().concat(".y8K");

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final String f30072D = e.class.getCanonicalName().concat(".iN3");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Bb.a f30080z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Uri f30074q = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Uri f30075u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private WebView f30076v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Bundle f30077w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private d f30078x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f30079y = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private f f30073A = null;

    /* JADX INFO: compiled from: SsoWebViewActivity.java */
    class a implements Cb.a {
        a() {
        }

        @Override // Cb.a
        public void a(int i10, String str, String str2) {
            e.this.f(i10, str, str2);
        }
    }

    /* JADX INFO: compiled from: SsoWebViewActivity.java */
    public static class b extends WebChromeClient {
    }

    /* JADX INFO: compiled from: SsoWebViewActivity.java */
    private class d extends Pb.d {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f30086h;

        public d(Uri uri, Uri uri2) {
            super(uri, uri2);
            this.f30086h = uri.getQueryParameter("cid");
        }

        @Override // Pb.d
        protected boolean A(WebView webView, Uri uri) {
            return e.this.t(webView, uri);
        }

        @Override // Pb.d
        protected void B(WebView webView, Uri uri) {
            e.this.s(uri.toString());
        }

        public String E() {
            return this.f30086h;
        }

        @Override // Pb.d
        protected void x(WebView webView, Uri uri, int i10) {
            e.this.r(i10, uri);
        }

        @Override // Pb.d
        protected void y(WebView webView, Uri uri) {
            e.this.v(webView, uri);
        }
    }

    private void d(int i10) {
        e(i10, null);
    }

    private void e(int i10, Uri uri) {
        if (this.f30079y) {
            return;
        }
        this.f30079y = true;
        p396zb.f fVarE = i.e(this, i10);
        if (uri != null) {
            fVarE.k(uri.getQuery());
        }
        p(fVarE);
    }

    private void g(h hVar) {
        if (this.f30079y) {
            return;
        }
        this.f30079y = true;
        if (hVar == null) {
            hVar = i.e(this, -1895825153);
        }
        p(hVar);
    }

    private static Map<String, String> h(Intent intent) throws Kb.d {
        if (intent == null) {
            o.i("WebView", "Intent is null.", new Object[0]);
            throw new Kb.d(-1895825153);
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            o.i("WebView", "Extras bundle is null.", new Object[0]);
            throw new Kb.d(-1895825153);
        }
        byte[] byteArray = extras.getByteArray("jZj");
        if (byteArray == null) {
            o.i("WebView", "Serialized extra is null.", new Object[0]);
            throw new Kb.d(-1895825153);
        }
        try {
            Object objA = p.a(byteArray);
            if (objA instanceof HashMap) {
                return (HashMap) objA;
            }
            o.i("WebView", "Unexpected deserialized data.", new Object[0]);
            throw new Kb.d(-1895825153);
        } catch (IOException e10) {
            e = e10;
            o.i("WebView", "Failed to deserialize extra.", new Object[0]);
            throw new Kb.d(-1895825153, e);
        } catch (ClassNotFoundException e11) {
            e = e11;
            o.i("WebView", "Failed to deserialize extra.", new Object[0]);
            throw new Kb.d(-1895825153, e);
        }
    }

    private int j(Bundle bundle) {
        this.f30079y = false;
        return 0;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private int k(int i10, c cVar, b bVar, Bundle bundle) {
        View viewFindViewById = findViewById(i10);
        if (!(viewFindViewById instanceof WebView)) {
            o.i("WebView", "WebView is not found.", new Object[0]);
            return -1895825153;
        }
        this.f30076v = (WebView) viewFindViewById;
        InterfaceC0669j interfaceC0669jA = InterfaceC0669j.a(this);
        Cb.c cVar2 = new Cb.c(this, interfaceC0669jA, new a());
        if (cVar == null) {
            cVar = new c();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            HashSet hashSet = new HashSet();
            hashSet.add("*");
            if (E2.f.a("WEB_MESSAGE_LISTENER")) {
                E2.e.a(this.f30076v, "webauthn_interface", hashSet, cVar2);
            }
        }
        cVar.e(this);
        cVar.g(this.f30076v);
        cVar.f(cVar2, interfaceC0669jA);
        this.f30076v.setWebViewClient(cVar);
        if (bVar == null) {
            bVar = new b();
        }
        this.f30076v.setWebChromeClient(bVar);
        WebSettings settings = this.f30076v.getSettings();
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setJavaScriptEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        return 0;
    }

    private int l(Bundle bundle) {
        String string;
        String string2;
        Bb.a aVarX;
        Bundle bundle2;
        if (bundle != null) {
            bundle2 = bundle.getBundle(f30070B);
            string = bundle.getString(f30071C);
            string2 = bundle.getString(f30072D);
            aVarX = Bb.a.y(this, bundle);
        } else {
            try {
                Map<String, String> mapH = h(getIntent());
                w(mapH);
                string = mapH.get("3jt");
                string2 = mapH.get("nzD");
                if (j.a(string2) == null) {
                    o.i("WebView", "Unknown intent.", new Object[0]);
                    return -1895825153;
                }
                aVarX = Bb.a.x(this, mapH);
                if (aVarX == null) {
                    o.i("WebView", "Failed to create AaContext.", new Object[0]);
                    return -1895825153;
                }
                bundle2 = null;
            } catch (Kb.d e10) {
                return e10.b();
            }
        }
        if (TextUtils.isEmpty(string)) {
            o.i("WebView", "requestUriString is null.", new Object[0]);
            return -1895825153;
        }
        Uri uri = Uri.parse(string);
        this.f30074q = uri;
        if (uri == null) {
            o.i("WebView", "Failed to parse. requestUriString=%s", string);
            return -1895825153;
        }
        if (TextUtils.isEmpty(string2)) {
            this.f30075u = null;
        } else {
            Uri uri2 = Uri.parse(string2);
            if (uri2 == null) {
                o.i("WebView", "Failed to parse. redirectUriString=%s", string2);
                return -1895825153;
            }
            this.f30075u = uri2;
        }
        this.f30080z = aVarX;
        if (o()) {
            this.f30080z.m();
        }
        this.f30077w = bundle2;
        d dVar = new d(this.f30074q, this.f30075u);
        this.f30078x = dVar;
        if (dVar.D(string)) {
            return 0;
        }
        o.i("WebView", "Initial URL is invalid. requestUriString=%s", string);
        return -1895825153;
    }

    private boolean n() {
        if (this.f30079y) {
            o.i("WebView", "mCallbackSent is true.", new Object[0]);
            return false;
        }
        if (this.f30074q == null) {
            o.i("WebView", "mRequestUri is null.", new Object[0]);
            return false;
        }
        if (this.f30076v != null) {
            return true;
        }
        o.i("WebView", "mWebView is null.", new Object[0]);
        return false;
    }

    private boolean o() {
        return this.f30075u != null;
    }

    private void p(h hVar) {
        SsoServiceResponse ssoServiceResponse;
        Intent intent = getIntent();
        if (!intent.hasExtra("TnA") || (ssoServiceResponse = (SsoServiceResponse) intent.getParcelableExtra("TnA")) == null) {
            return;
        }
        if (Db.b.d(hVar.a().intValue())) {
            hVar = i.e(this, -2146500607);
        }
        Bundle bundleD = hVar.d();
        if (o()) {
            this.f30080z.u(bundleD);
            this.f30080z.s(bundleD);
        }
        ssoServiceResponse.a(null, bundleD);
    }

    private void q(int i10) {
        d(i10);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(int i10, Uri uri) {
        e(i10, uri);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(String str) {
        try {
            try {
                Jb.f fVarB = g.b(Uri.parse(str));
                String strA = g.a(fVarB, 302);
                if (!TextUtils.isEmpty(this.f30078x.E()) && !strA.equals(this.f30078x.E())) {
                    throw new Kb.h(302, 1);
                }
                g(i.c(fVarB.e(), null, str, strA));
            } catch (Exception e10) {
                g(i.k(this, e10));
            }
            finish();
        } catch (Throwable th) {
            g(null);
            throw th;
        }
    }

    private void w(Map<String, String> map) {
        Bundle bundle = new Bundle();
        bundle.putString("3jt", map.get("3jt"));
        bundle.putString("nzD", map.get("nzD"));
        bundle.putString("1tq", map.get("1tq"));
        u(bundle);
        map.put("3jt", bundle.getString("3jt"));
    }

    private void y(Uri uri) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            startActivity(intent);
        } catch (ActivityNotFoundException e10) {
            o.i("WebView", "%s: %s", e10.getClass().getSimpleName(), e10.getMessage());
        }
    }

    protected void f(int i10, String str, String str2) {
        if (this.f30079y) {
            return;
        }
        this.f30079y = true;
        p396zb.f fVarE = i.e(this, i10);
        if (str != null) {
            fVarE.k(str);
        }
        p(fVarE);
    }

    @Override // android.app.Activity
    public void finish() {
        d(-2146500607);
        f fVar = this.f30073A;
        if (fVar != null) {
            fVar.h();
        }
        super.finish();
    }

    public Uri i() {
        return this.f30074q;
    }

    protected boolean m() {
        return true;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (m()) {
            getWindow().addFlags(8192);
        }
        int iJ = j(bundle);
        if (iJ != 0) {
            q(iJ);
            return;
        }
        int iL = l(bundle);
        if (iL != 0) {
            q(iL);
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        if (isFinishing()) {
            d(-2146500607);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Uri uri = this.f30074q;
        if (uri != null) {
            bundle.putString(f30071C, uri.toString());
        }
        Uri uri2 = this.f30075u;
        if (uri2 != null) {
            bundle.putString(f30072D, uri2.toString());
        }
        if (this.f30076v != null) {
            Bundle bundle2 = new Bundle();
            this.f30076v.saveState(bundle2);
            bundle.putBundle(f30070B, bundle2);
        }
        Bb.a aVar = this.f30080z;
        if (aVar != null) {
            aVar.t(bundle);
        }
    }

    protected boolean t(WebView webView, Uri uri) {
        return true;
    }

    protected void v(WebView webView, Uri uri) {
        y(uri);
    }

    protected void x(int i10, c cVar, b bVar, Bundle bundle) {
        if (k(i10, cVar, bVar, bundle) != 0) {
            throw new IllegalArgumentException("Setup failed.");
        }
    }

    protected void z() {
        if (n()) {
            this.f30073A = new f(getApplicationContext());
            if (o()) {
                this.f30080z.v();
            }
            Bundle bundle = this.f30077w;
            if (bundle != null) {
                this.f30076v.restoreState(bundle);
                this.f30077w = null;
                return;
            }
            String string = this.f30074q.toString();
            if (!this.f30078x.D(string) ? t(this.f30076v, this.f30074q) : false) {
                o.i("WebView", "Already handled outbound URI was not loading in WebView. uri=%s", string);
                q(-1895825153);
            } else {
                if (string.contains("prompt=login")) {
                    this.f30073A.c();
                }
                this.f30076v.loadUrl(string);
            }
        }
    }

    /* JADX INFO: compiled from: SsoWebViewActivity.java */
    public static class c extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f30082a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WebView f30083b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Cb.c f30084c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private InterfaceC0669j f30085d = null;

        /* JADX INFO: Access modifiers changed from: private */
        public void e(e eVar) {
            this.f30082a = eVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(Cb.c cVar, InterfaceC0669j interfaceC0669j) {
            this.f30084c = cVar;
            this.f30085d = interfaceC0669j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(WebView webView) {
            this.f30083b = webView;
        }

        @Deprecated
        protected boolean d(WebView webView, String str) {
            return super.shouldOverrideUrlLoading(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            if (Build.VERSION.SDK_INT >= 28) {
                this.f30084c.f();
                this.f30083b.evaluateJavascript("var webauthn_interface,webauthn_hooks;!function(e){console.log(\"In the hook.\"),webauthn_interface.addEventListener(\"message\",function e(n){var r=JSON.parse(n.data),t=r[2];\"get\"===t?o(r):\"create\"===t?u(r):console.log(\"Incorrect response format for reply\")});var n=null,r=null,t=null,a=null;function o(e){if(null!==n&&null!==t){if(\"success\"!=e[0]){var r=t;n=null,t=null,r(new DOMException(e[1],\"NotAllowedError\"));return}var a=i(e[1]),o=n;n=null,t=null,o(a)}}function l(e){var n=e.length%4;return Uint8Array.from(atob(e.replace(/-/g,\"+\").replace(/_/g,\"/\").padEnd(e.length+(0===n?0:4-n),\"=\")),function(e){return e.charCodeAt(0)}).buffer}function s(e){return btoa(Array.from(new Uint8Array(e),function(e){return String.fromCharCode(e)}).join(\"\")).replace(/\\+/g,\"-\").replace(/\\//g,\"_\").replace(/=+${'$'}/,\"\")}function u(e){if(null===r||null===a){console.log(\"Here: \"+r+\" and reject: \"+a);return}if(console.log(\"Output back: \"+e),\"success\"!=e[0]){var n=a;r=null,a=null,n(new DOMException(e[1],\"NotAllowedError\"));return}var t=i(e[1]),o=r;r=null,a=null,o(t)}function i(e){return console.log(\"Here is the response from credential manager: \"+e),e.rawId=l(e.rawId),e.response.clientDataJSON=l(e.response.clientDataJSON),e.response.hasOwnProperty(\"attestationObject\")&&(e.response.attestationObject=l(e.response.attestationObject)),e.response.hasOwnProperty(\"authenticatorData\")&&(e.response.authenticatorData=l(e.response.authenticatorData)),e.response.hasOwnProperty(\"signature\")&&(e.response.signature=l(e.response.signature)),e.response.hasOwnProperty(\"userHandle\")&&(e.response.userHandle=l(e.response.userHandle)),e.getClientExtensionResults=function e(){return{}},e}e.create=function n(t){if(!(\"publicKey\"in t))return e.originalCreateFunction(t);var o=new Promise(function(e,n){r=e,a=n}),l=t.publicKey;if(l.hasOwnProperty(\"challenge\")){var u=s(l.challenge);l.challenge=u}if(l.hasOwnProperty(\"user\")&&l.user.hasOwnProperty(\"id\")){var i=s(l.user.id);l.user.id=i}var c=JSON.stringify({type:\"create\",request:l});return webauthn_interface.postMessage(c),o},e.get=function r(a){if(!(\"publicKey\"in a))return e.originalGetFunction(a);var o=new Promise(function(e,r){n=e,t=r}),l=a.publicKey;if(l.hasOwnProperty(\"challenge\")){var u=s(l.challenge);l.challenge=u}var i=JSON.stringify({type:\"get\",request:l});return webauthn_interface.postMessage(i),o},e.onReplyGet=o,e.CM_base64url_decode=l,e.CM_base64url_encode=s,e.onReplyCreate=u}(webauthn_hooks||(webauthn_hooks={})),webauthn_hooks.originalGetFunction=navigator.credentials.get,webauthn_hooks.originalCreateFunction=navigator.credentials.create,navigator.credentials.get=webauthn_hooks.get,navigator.credentials.create=webauthn_hooks.create,window.PublicKeyCredential=function(){},window.PublicKeyCredential.isUserVerifyingPlatformAuthenticatorAvailable=function(){return Promise.resolve(!1)};", null);
            }
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            o.o("WebView", "url=%s", str);
            if (this.f30082a == null || TextUtils.isEmpty(str) || !this.f30082a.f30078x.l(webView, str)) {
                return d(webView, str);
            }
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            String string = webResourceRequest.getUrl().toString();
            o.o("WebView", "url=%s", string);
            if (this.f30082a == null || TextUtils.isEmpty(string) || !this.f30082a.f30078x.l(webView, string)) {
                return d(webView, string);
            }
            return true;
        }
    }

    protected void u(Bundle bundle) {
    }
}
