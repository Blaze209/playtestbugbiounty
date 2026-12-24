package Aa;

import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.webkit.WebView;

/* JADX INFO: compiled from: EventEmissionAccountWebAppHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends Ba.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p380ya.d f537d;

    public a(p380ya.d dVar) {
        this.f537d = dVar;
    }

    @Override // Ba.a
    protected void l(WebView webView, Uri uri) {
        super.l(webView, uri);
        this.f537d.a(p380ya.e.c(webView, uri));
    }

    @Override // Ba.a
    protected void m(WebView webView, Uri uri, int i10) {
        super.m(webView, uri, i10);
        this.f537d.a(p380ya.e.d(webView, uri, i10));
    }

    @Override // Ba.a
    protected void n(WebView webView, Uri uri) {
        try {
            com.playstation.ssowebview.d.b(webView.getContext(), uri, true);
        } catch (ActivityNotFoundException unused) {
        }
    }
}
