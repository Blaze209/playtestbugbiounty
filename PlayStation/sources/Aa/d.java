package Aa;

import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.webkit.WebView;

/* JADX INFO: compiled from: EventEmissionPsStoreWebAppHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends Ba.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p380ya.d f540c;

    public d(p380ya.d dVar) {
        this.f540c = dVar;
    }

    @Override // Ba.d
    protected void h(WebView webView, Uri uri, int i10) {
        this.f540c.a(p380ya.e.e(webView, uri));
    }

    @Override // Ba.d
    protected void i(WebView webView, Uri uri) {
        try {
            com.playstation.ssowebview.d.b(webView.getContext(), uri, true);
        } catch (ActivityNotFoundException unused) {
        }
    }
}
