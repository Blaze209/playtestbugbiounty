package Ba;

import android.net.Uri;
import android.webkit.WebView;

/* JADX INFO: compiled from: WebAppHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    final boolean a(WebView webView, Uri uri) {
        return b(webView, uri);
    }

    protected abstract boolean b(WebView webView, Uri uri);

    protected abstract boolean c(Uri uri);

    final boolean d(Uri uri) {
        return c(uri);
    }
}
