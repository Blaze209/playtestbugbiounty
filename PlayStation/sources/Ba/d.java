package Ba;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: StoreWebAppHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e f1068a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e f1069b = new b();

    /* JADX INFO: compiled from: StoreWebAppHandler.java */
    class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<Pattern> f1070a;

        a() {
            ArrayList arrayList = new ArrayList();
            this.f1070a = arrayList;
            arrayList.add(Pattern.compile("^store\\.([^/?#.]+\\.)*sonyentertainmentnetwork\\.com$"));
            arrayList.add(Pattern.compile("^(store|webcheckout)\\.([^/?#.]+\\.)*playstation\\.com$"));
            arrayList.add(Pattern.compile("^psnweb\\.([^/?#.]+\\.)*api\\.playstation\\.com$"));
            arrayList.add(Pattern.compile("^store\\.([^/?#.]+\\.)*playstationnetwork\\.com$"));
        }

        @Override // Ba.e
        public boolean a(Uri uri) {
            if (uri == null || !"https".equals(uri.getScheme())) {
                return false;
            }
            String authority = uri.getAuthority();
            if (TextUtils.isEmpty(authority)) {
                return false;
            }
            Iterator<Pattern> it = this.f1070a.iterator();
            while (it.hasNext()) {
                if (it.next().matcher(authority).matches()) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: StoreWebAppHandler.java */
    class b implements e {
        b() {
        }

        @Override // Ba.e
        public boolean a(Uri uri) {
            return uri != null && "siemsls".equals(uri.getScheme());
        }
    }

    private boolean e(WebView webView, Uri uri) {
        String queryParameter = uri.getQueryParameter("url");
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        i(webView, Uri.parse(queryParameter));
        return true;
    }

    private boolean f(WebView webView, Uri uri) {
        h(webView, uri, 1);
        return true;
    }

    private boolean g(WebView webView, Uri uri) {
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            return false;
        }
        if (authority.equals("signout")) {
            return f(webView, uri);
        }
        if (authority.equals("openexternalurl")) {
            return e(webView, uri);
        }
        return false;
    }

    @Override // Ba.g
    protected boolean b(WebView webView, Uri uri) {
        if (!f1069b.a(uri)) {
            return false;
        }
        g(webView, uri);
        return true;
    }

    @Override // Ba.g
    protected final boolean c(Uri uri) {
        return f1069b.a(uri) || f1068a.a(uri);
    }

    protected void h(WebView webView, Uri uri, int i10) {
        throw null;
    }

    protected void i(WebView webView, Uri uri) {
        throw null;
    }
}
