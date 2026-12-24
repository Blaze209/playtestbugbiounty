package com.sony.sie.metropolis.account;

import La.c;
import La.d;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebView;
import android.widget.ProgressBar;
import com.facebook.react.bridge.ReactApplicationContext;
import com.playstation.telemetry.NativeTelemetryEventEmitter;
import com.sony.sie.metropolis.MainApplication;
import com.sony.snei.np.android.sso.service.e;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class AccountWebViewActivity extends e {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private WebView f29959E = null;

    class a extends e.b {
        a() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i10) {
            int iMax = Math.max(i10, 5);
            super.onProgressChanged(webView, iMax);
            ProgressBar progressBar = (ProgressBar) AccountWebViewActivity.this.findViewById(c.f5639a);
            if (progressBar != null) {
                if (iMax >= 100) {
                    progressBar.setVisibility(8);
                } else {
                    progressBar.setVisibility(0);
                    progressBar.setProgress(iMax);
                }
            }
        }
    }

    private void A(int i10, String str, String str2) {
        NativeTelemetryEventEmitter nativeTelemetryEventEmitter = new NativeTelemetryEventEmitter((ReactApplicationContext) ((MainApplication) getApplication()).a().p().D());
        HashMap map = new HashMap();
        map.put("reasonCode", Integer.valueOf(i10));
        map.put("errorMessage", str);
        map.put("stack", str2);
        map.put("severity", "major");
        map.put("mobileFeatureArea", "passkey");
        String queryParameter = i().getQueryParameter("traceId");
        if (queryParameter != null) {
            map.put("parentTracingId", queryParameter);
        }
        nativeTelemetryEventEmitter.sendApplicationError(map);
    }

    @Override // com.sony.snei.np.android.sso.service.e
    public void f(int i10, String str, String str2) {
        A(i10, str, str2);
    }

    @Override // com.sony.snei.np.android.sso.service.e
    protected boolean m() {
        return false;
    }

    @Override // com.sony.snei.np.android.sso.service.e, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(d.f5641a);
        this.f29959E = (WebView) findViewById(c.f5640b);
        x(c.f5640b, null, new a(), bundle);
        z();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        WebView webView;
        if (4 != i10 || (webView = this.f29959E) == null || !webView.canGoBack()) {
            return super.onKeyUp(i10, keyEvent);
        }
        this.f29959E.goBack();
        return true;
    }

    @Override // com.sony.snei.np.android.sso.service.e
    protected boolean t(WebView webView, Uri uri) {
        return !Pattern.compile("^(ca|my)\\.([^/?#.]+\\.)*account\\.sony\\.com$").matcher(uri.getAuthority()).matches();
    }
}
