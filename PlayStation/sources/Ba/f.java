package Ba;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: WebAppClient.java */
/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList<g> f1071a = new CopyOnWriteArrayList<>();

    private g b(Uri uri) {
        for (g gVar : this.f1071a) {
            if (gVar.d(uri)) {
                return gVar;
            }
        }
        return null;
    }

    public boolean a(WebView webView, String str) {
        if (webView == null) {
            p395za.c.a("WebView is null.");
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            p395za.c.a("url is null or empty.");
            return false;
        }
        Uri uri = Uri.parse(str);
        g gVarB = b(uri);
        if (gVarB == null) {
            p395za.c.a("outboundUri=" + uri);
            return c(webView, uri);
        }
        boolean zA = gVarB.a(webView, uri);
        p395za.c.a("handled=" + zA + ", webApp=" + gVarB + ", uri=" + uri);
        return zA;
    }

    protected boolean c(WebView webView, Uri uri) {
        throw null;
    }

    public void d(g gVar) {
        if (gVar != null) {
            this.f1071a.add(gVar);
        }
    }

    public void e(g gVar) {
        if (gVar != null) {
            this.f1071a.remove(gVar);
        }
    }
}
