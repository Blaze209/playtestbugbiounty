package Ba;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: GriefReportWebAppHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e f1063a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e f1064b = new C0014b();

    /* JADX INFO: compiled from: GriefReportWebAppHandler.java */
    class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<Pattern> f1065a;

        a() {
            ArrayList arrayList = new ArrayList();
            this.f1065a = arrayList;
            arrayList.add(Pattern.compile("^onlinesafetyreport\\.([^/?#.]+\\.)*playstation\\.com$"));
            arrayList.add(Pattern.compile("^onlinesafetyreport\\.([^/?#.]+\\.)*playstationnetwork\\.com$"));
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
            Iterator<Pattern> it = this.f1065a.iterator();
            while (it.hasNext()) {
                if (it.next().matcher(authority).matches()) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: Ba.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GriefReportWebAppHandler.java */
    class C0014b implements e {
        C0014b() {
        }

        @Override // Ba.e
        public boolean a(Uri uri) {
            return uri != null && "sieccresult".equals(uri.getScheme());
        }
    }

    private boolean e(WebView webView, Uri uri) {
        h(webView, uri);
        return true;
    }

    private boolean f(WebView webView, Uri uri) {
        String queryParameter = uri.getQueryParameter("code");
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        try {
            i(webView, uri, Integer.parseInt(queryParameter));
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private boolean g(WebView webView, Uri uri) {
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            return false;
        }
        if (authority.equals("close")) {
            return e(webView, uri);
        }
        if (authority.equals("error")) {
            return f(webView, uri);
        }
        return false;
    }

    @Override // Ba.g
    protected boolean b(WebView webView, Uri uri) {
        if (!f1064b.a(uri)) {
            return false;
        }
        g(webView, uri);
        return true;
    }

    @Override // Ba.g
    protected final boolean c(Uri uri) {
        return f1064b.a(uri) || f1063a.a(uri);
    }

    protected void h(WebView webView, Uri uri) {
    }

    protected void i(WebView webView, Uri uri, int i10) {
    }
}
