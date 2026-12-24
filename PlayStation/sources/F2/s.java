package F2;

import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: compiled from: WebViewProviderAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WebViewProviderBoundaryInterface f2339a;

    public s(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.f2339a = webViewProviderBoundaryInterface;
    }

    public void a(String str, String[] strArr, E2.e.a aVar) {
        this.f2339a.addWebMessageListener(str, strArr, Ce.a.c(new m(aVar)));
    }
}
