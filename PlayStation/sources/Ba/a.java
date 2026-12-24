package Ba;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: AccountWebAppHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e f1059a = new C0013a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e f1060b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e f1061c = new c();

    /* JADX INFO: renamed from: Ba.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AccountWebAppHandler.java */
    class C0013a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<Pattern> f1062a;

        C0013a() {
            ArrayList arrayList = new ArrayList();
            this.f1062a = arrayList;
            arrayList.add(Pattern.compile("^id\\.([^/?#.]+\\.)*sonyentertainmentnetwork\\.com$"));
            arrayList.add(Pattern.compile("^id\\.([^/?#.]+\\.)*playstation\\.com$"));
            arrayList.add(Pattern.compile("^id\\.([^/?#.]+\\.)*playstationnetwork\\.com$"));
            arrayList.add(Pattern.compile("^my\\.([^/?#.]+\\.)*account\\.sony\\.com$"));
            arrayList.add(Pattern.compile("^cert\\.vno\\.co\\.kr$"));
            arrayList.add(Pattern.compile("^auth\\.api\\.([^/?#.]+\\.)*sonyentertainmentnetwork\\.com$"));
            arrayList.add(Pattern.compile("^auth\\.api\\.([^/?#.]+\\.)*playstation\\.com$"));
            arrayList.add(Pattern.compile("^auth\\.api\\.([^/?#.]+\\.)*playstationnetwork\\.com$"));
            arrayList.add(Pattern.compile("^ca\\.([^/?#.]+\\.)*account\\.sony\\.com$"));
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
            Iterator<Pattern> it = this.f1062a.iterator();
            while (it.hasNext()) {
                if (it.next().matcher(authority).matches()) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: AccountWebAppHandler.java */
    class b implements e {
        b() {
        }

        @Override // Ba.e
        public boolean a(Uri uri) {
            return uri != null && "scepsappint".equals(uri.getScheme());
        }
    }

    /* JADX INFO: compiled from: AccountWebAppHandler.java */
    class c implements e {
        c() {
        }

        @Override // Ba.e
        public boolean a(Uri uri) {
            return uri != null && "sneiprls".equals(uri.getScheme());
        }
    }

    private boolean e(WebView webView, Uri uri) {
        l(webView, uri);
        return true;
    }

    private boolean f(WebView webView, Uri uri) {
        String queryParameter = uri.getQueryParameter("code");
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        try {
            m(webView, uri, Integer.parseInt(queryParameter));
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

    private boolean h(WebView webView, Uri uri) {
        String queryParameter = uri.getQueryParameter("url");
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        n(webView, Uri.parse(queryParameter));
        return true;
    }

    private boolean i(WebView webView, Uri uri) {
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            return false;
        }
        if (authority.equals("openexternalurl")) {
            return h(webView, uri);
        }
        if (authority.equals("error")) {
            return f(webView, uri);
        }
        if (authority.equals("close")) {
            return e(webView, uri);
        }
        return false;
    }

    private static boolean j(Uri uri) {
        return f1060b.a(uri);
    }

    private static boolean k(Uri uri) {
        return f1061c.a(uri);
    }

    @Override // Ba.g
    protected boolean b(WebView webView, Uri uri) {
        if (j(uri)) {
            g(webView, uri);
            return true;
        }
        if (!k(uri)) {
            return false;
        }
        i(webView, uri);
        return true;
    }

    @Override // Ba.g
    protected final boolean c(Uri uri) {
        return j(uri) || k(uri) || f1059a.a(uri);
    }

    protected void n(WebView webView, Uri uri) {
        throw null;
    }

    protected void l(WebView webView, Uri uri) {
    }

    protected void m(WebView webView, Uri uri, int i10) {
    }
}
