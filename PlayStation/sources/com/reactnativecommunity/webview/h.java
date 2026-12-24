package com.reactnativecommunity.webview;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.SystemClock;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.J0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: RNCWebViewClient.java */
/* JADX INFO: loaded from: classes2.dex */
public class h extends WebViewClient {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f29792d = "RNCWebViewClient";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f29793a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected f.d f29794b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected a f29795c = null;

    protected WritableMap a(WebView webView, String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("target", q.a(webView));
        writableMapCreateMap.putString("url", str);
        writableMapCreateMap.putBoolean("loading", (this.f29793a || webView.getProgress() == 100) ? false : true);
        writableMapCreateMap.putString("title", webView.getTitle());
        writableMapCreateMap.putBoolean("canGoBack", webView.canGoBack());
        writableMapCreateMap.putBoolean("canGoForward", webView.canGoForward());
        return writableMapCreateMap;
    }

    protected void b(WebView webView, String str) {
        int iA = q.a(webView);
        J0.c((ReactContext) webView.getContext(), iA).c(new Ja.e(iA, a(webView, str)));
    }

    public void c(WebView webView, int i10, String str, String str2) {
        WritableMap writableMapA = a(webView, str2);
        writableMapA.putDouble("code", i10);
        writableMapA.putString("description", str);
        int iA = q.a(webView);
        J0.c((ReactContext) webView.getContext(), iA).c(new Ja.a(iA, writableMapA));
    }

    public void d(a aVar) {
        this.f29795c = aVar;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z10) {
        super.doUpdateVisitedHistory(webView, str, z10);
        ((f) webView).g(webView, new Ja.g(q.a(webView), a(webView, str)));
    }

    public void e(f.d dVar) {
        this.f29794b = dVar;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (CookieManager.getInstance().getCookie(str) != null) {
            CookieManager.getInstance().flush();
        }
        if (this.f29793a) {
            return;
        }
        ((f) webView).a();
        b(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.f29793a = false;
        ((f) webView).b();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        super.onReceivedError(webView, i10, str, str2);
        this.f29793a = true;
        b(webView, str2);
        WritableMap writableMapA = a(webView, str2);
        writableMapA.putDouble("code", i10);
        writableMapA.putString("description", str);
        int iA = q.a(webView);
        J0.c((ReactContext) webView.getContext(), iA).c(new Ja.d(iA, writableMapA));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        a aVar = this.f29795c;
        if (aVar != null) {
            httpAuthHandler.proceed(aVar.f29738a, aVar.f29739b);
        } else {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (webResourceRequest.isForMainFrame()) {
            WritableMap writableMapA = a(webView, webResourceRequest.getUrl().toString());
            writableMapA.putInt("statusCode", webResourceResponse.getStatusCode());
            writableMapA.putString("description", webResourceResponse.getReasonPhrase());
            int iA = q.a(webView);
            J0.c((ReactContext) webView.getContext(), iA).c(new Ja.c(iA, writableMapA));
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String str;
        String url = webView.getUrl();
        String url2 = sslError.getUrl();
        sslErrorHandler.cancel();
        int primaryError = sslError.getPrimaryError();
        if (primaryError == 0) {
            str = "The certificate is not yet valid";
        } else if (primaryError == 1) {
            str = "The certificate has expired";
        } else if (primaryError == 2) {
            str = "Hostname mismatch";
        } else if (primaryError == 3) {
            str = "The certificate authority is not trusted";
        } else if (primaryError != 4) {
            str = primaryError != 5 ? "Unknown SSL Error" : "A generic error occurred";
        } else {
            str = "The date of the certificate is invalid";
        }
        String str2 = "SSL error: " + str;
        if (url.equalsIgnoreCase(url2)) {
            onReceivedError(webView, primaryError, str2, url2);
            return;
        }
        Log.w(f29792d, "Resource blocked from loading due to SSL error. Blocked URL: " + url2);
        c(webView, primaryError, str2, url2);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(26)
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        super.onRenderProcessGone(webView, renderProcessGoneDetail);
        if (renderProcessGoneDetail.didCrash()) {
            Log.e(f29792d, "The WebView rendering process crashed.");
        } else {
            Log.w(f29792d, "The WebView rendering process was killed by the system.");
        }
        if (webView == null) {
            return true;
        }
        WritableMap writableMapA = a(webView, webView.getUrl());
        writableMapA.putBoolean("didCrash", renderProcessGoneDetail.didCrash());
        int iA = q.a(webView);
        J0.c((ReactContext) webView.getContext(), iA).c(new Ja.j(iA, writableMapA));
        return true;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        f fVar = (f) webView;
        if (fVar.getReactApplicationContext().getJavaScriptContextHolder().get() == 0 || fVar.f29758B == null) {
            M4.a.J(f29792d, "Couldn't use blocking synchronous call for onShouldStartLoadWithRequest due to debugging or missing Catalyst instance, falling back to old event-and-load.");
            this.f29794b.b(true);
            int iA = q.a(webView);
            J0.c((ReactContext) webView.getContext(), iA).c(new Ja.k(iA, a(webView, str)));
            return true;
        }
        p340w0.c<Double, AtomicReference<n.d.a>> cVarB = n.f29830z.b();
        Double d10 = cVarB.f47942a;
        double dDoubleValue = d10.doubleValue();
        AtomicReference<n.d.a> atomicReference = cVarB.f47943b;
        WritableMap writableMapA = a(webView, str);
        writableMapA.putDouble("lockIdentifier", dDoubleValue);
        fVar.f(writableMapA);
        try {
            synchronized (atomicReference) {
                try {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    while (atomicReference.get() == n.d.a.UNDECIDED) {
                        if (SystemClock.elapsedRealtime() - jElapsedRealtime > 250) {
                            M4.a.J(f29792d, "Did not receive response to shouldOverrideUrlLoading in time, defaulting to allow loading.");
                            n.f29830z.c(d10);
                            return false;
                        }
                        atomicReference.wait(250L);
                    }
                    boolean z10 = atomicReference.get() == n.d.a.SHOULD_OVERRIDE;
                    n.f29830z.c(d10);
                    return z10;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException e10) {
            M4.a.n(f29792d, "shouldOverrideUrlLoading was interrupted while waiting for result.", e10);
            n.f29830z.c(d10);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(24)
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }
}
