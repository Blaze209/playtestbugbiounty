package F2;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: WebViewProviderFactoryAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class u implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WebViewProviderFactoryBoundaryInterface f2340a;

    public u(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f2340a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // F2.t
    public String[] a() {
        return this.f2340a.getSupportedFeatures();
    }

    @Override // F2.t
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) Ce.a.a(WebViewProviderBoundaryInterface.class, this.f2340a.createWebView(webView));
    }

    @Override // F2.t
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) Ce.a.a(StaticsBoundaryInterface.class, this.f2340a.getStatics());
    }

    @Override // F2.t
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) Ce.a.a(WebkitToCompatConverterBoundaryInterface.class, this.f2340a.getWebkitToCompatConverter());
    }
}
