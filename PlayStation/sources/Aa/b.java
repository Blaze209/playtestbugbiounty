package Aa;

import android.net.Uri;
import android.webkit.WebView;

/* JADX INFO: compiled from: EventEmissionGriefReportWebAppHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends Ba.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p380ya.d f538c;

    public b(p380ya.d dVar) {
        this.f538c = dVar;
    }

    @Override // Ba.b
    protected void h(WebView webView, Uri uri) {
        super.h(webView, uri);
        this.f538c.a(p380ya.e.c(webView, uri));
    }

    @Override // Ba.b
    protected void i(WebView webView, Uri uri, int i10) {
        super.i(webView, uri, i10);
        this.f538c.a(p380ya.e.d(webView, uri, i10));
    }
}
