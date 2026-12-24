package Pb;

import Ob.o;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: AbstractVersaWebAppHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f7196c = "AbstractVersaWebAppHandler";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b f7197d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f7198e = new b() { // from class: Pb.a
        @Override // Pb.d.b
        public final boolean a(Uri uri) {
            return d.m(uri);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b f7199f = new b() { // from class: Pb.b
        @Override // Pb.d.b
        public final boolean a(Uri uri) {
            return d.o(uri);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f7200g = new b() { // from class: Pb.c
        @Override // Pb.d.b
        public final boolean a(Uri uri) {
            return d.q(uri);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f7201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f7202b;

    /* JADX INFO: compiled from: AbstractVersaWebAppHandler.java */
    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<Pattern> f7203a;

        a() {
            ArrayList arrayList = new ArrayList();
            this.f7203a = arrayList;
            arrayList.add(Pattern.compile("^auth\\.api\\.([^/?#.]+\\.)*ac\\.playstation\\.net$"));
            arrayList.add(Pattern.compile("^ca\\.([^/?#.]+\\.)*account\\.sony\\.com$"));
            arrayList.add(Pattern.compile("^web\\.([^/?#.]+\\.)*playstation\\.com$"));
            arrayList.add(Pattern.compile("^my\\.([^/?#.]+\\.)*account\\.sony\\.com$"));
            arrayList.add(Pattern.compile("^link\\.([^/?#.]+\\.)*account\\.sony\\.com$"));
            arrayList.add(Pattern.compile("^auth\\.api\\.([^/?#.]+\\.)*sonyentertainmentnetwork\\.com$"));
            arrayList.add(Pattern.compile("^auth\\.api\\.([^/?#.]+\\.)*playstation\\.com$"));
            arrayList.add(Pattern.compile("^auth\\.api\\.([^/?#.]+\\.)*playstationnetwork\\.com$"));
            arrayList.add(Pattern.compile("^id\\.([^/?#.]+\\.)*sonyentertainmentnetwork\\.com$"));
            arrayList.add(Pattern.compile("^id\\.([^/?#.]+\\.)*playstation\\.com$"));
            arrayList.add(Pattern.compile("^id\\.([^/?#.]+\\.)*playstationnetwork\\.com$"));
            arrayList.add(Pattern.compile("^cert\\.vno\\.co\\.kr$"));
        }

        @Override // Pb.d.b
        public boolean a(Uri uri) {
            if (uri == null || !"https".equals(uri.getScheme())) {
                return false;
            }
            String authority = uri.getAuthority();
            if (TextUtils.isEmpty(authority)) {
                return false;
            }
            Iterator<Pattern> it = this.f7203a.iterator();
            while (it.hasNext()) {
                if (it.next().matcher(authority).matches()) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AbstractVersaWebAppHandler.java */
    interface b {
        boolean a(Uri uri);
    }

    public d(Uri uri, Uri uri2) {
        this.f7201a = uri;
        this.f7202b = uri2;
    }

    private boolean d(Uri uri) {
        return this.f7202b != null && uri.getScheme().equalsIgnoreCase(this.f7202b.getScheme()) && uri.getAuthority().equals(this.f7202b.getAuthority()) && TextUtils.isEmpty(this.f7202b.getPath()) && uri.getPath().matches("/?");
    }

    private boolean e(WebView webView, Uri uri) {
        x(webView, uri, -1895825153);
        return true;
    }

    private static boolean f(Uri uri) {
        return f7200g.a(uri);
    }

    private boolean g(WebView webView, Uri uri) {
        String queryParameter = uri.getQueryParameter("code");
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        try {
            x(webView, uri, Db.b.c(-2146238464, Integer.parseInt(queryParameter)));
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private static boolean h(Uri uri) {
        return f7199f.a(uri);
    }

    private boolean i(WebView webView, Uri uri) {
        String queryParameter = uri.getQueryParameter("url");
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        y(webView, Uri.parse(queryParameter));
        return true;
    }

    private boolean j(Uri uri) {
        return f7198e.a(uri);
    }

    private boolean k(WebView webView, Uri uri) {
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            return false;
        }
        if (authority.equals("openexternalurl")) {
            return i(webView, uri);
        }
        if (authority.equals("error")) {
            return g(webView, uri);
        }
        if (authority.equals("close")) {
            return e(webView, uri);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean m(Uri uri) {
        return uri != null && "sneiprls".equals(uri.getScheme());
    }

    private boolean n(WebView webView, Uri uri) {
        x(webView, uri, -1895825153);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean o(Uri uri) {
        return uri != null && "siedsbdwc".equals(uri.getScheme());
    }

    private boolean p(WebView webView, Uri uri) {
        String queryParameter = uri.getQueryParameter("code");
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        try {
            x(webView, uri, Db.b.c(-2146238464, Integer.parseInt(queryParameter)));
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean q(Uri uri) {
        return uri != null && "scepspcint".equals(uri.getScheme());
    }

    private boolean r(WebView webView, Uri uri) {
        String queryParameter = uri.getQueryParameter("url");
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        y(webView, Uri.parse(queryParameter));
        return true;
    }

    private boolean s(WebView webView, Uri uri) {
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            return false;
        }
        if (authority.equals("openexternalurl")) {
            return r(webView, uri);
        }
        if (authority.equals("error")) {
            return p(webView, uri);
        }
        if (authority.equals("close")) {
            return n(webView, uri);
        }
        return false;
    }

    private boolean t(WebView webView, Uri uri) {
        x(webView, uri, -1895825153);
        return true;
    }

    private boolean u(WebView webView, Uri uri) {
        String queryParameter = uri.getQueryParameter("code");
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        try {
            x(webView, uri, Db.b.c(-2146238464, Integer.parseInt(queryParameter)));
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private boolean v(WebView webView, Uri uri) {
        String queryParameter = uri.getQueryParameter("url");
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        y(webView, Uri.parse(queryParameter));
        return true;
    }

    private boolean w(WebView webView, Uri uri) {
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            return false;
        }
        if (authority.equals("openexternalurl")) {
            return v(webView, uri);
        }
        if (authority.equals("error")) {
            return u(webView, uri);
        }
        if (authority.equals("close")) {
            return t(webView, uri);
        }
        return false;
    }

    protected abstract boolean A(WebView webView, Uri uri);

    protected abstract void B(WebView webView, Uri uri);

    protected boolean C(Uri uri) {
        return d(uri) || j(uri) || h(uri) || f(uri) || f7197d.a(uri);
    }

    public boolean D(String str) {
        if (!TextUtils.isEmpty(str)) {
            return C(Uri.parse(str));
        }
        o.i(f7196c, "url is null or empty.", new Object[0]);
        return false;
    }

    public boolean l(WebView webView, String str) {
        if (webView == null) {
            o.i(f7196c, "WebView is null.", new Object[0]);
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            o.i(f7196c, "url is null or empty.", new Object[0]);
            return false;
        }
        Uri uri = Uri.parse(str);
        if (C(uri)) {
            boolean z10 = z(webView, uri);
            o.o(f7196c, "handled=%b, inboundUri=%s", Boolean.valueOf(z10), uri);
            return z10;
        }
        boolean zA = A(webView, uri);
        o.o(f7196c, "handled=%b, outboundUri=%s", Boolean.valueOf(zA), uri);
        return zA;
    }

    protected abstract void x(WebView webView, Uri uri, int i10);

    protected abstract void y(WebView webView, Uri uri);

    protected boolean z(WebView webView, Uri uri) {
        if (d(uri)) {
            B(webView, uri);
            return true;
        }
        if (j(uri)) {
            w(webView, uri);
            return true;
        }
        if (h(uri)) {
            s(webView, uri);
            return true;
        }
        if (!f(uri)) {
            return false;
        }
        k(webView, uri);
        return false;
    }
}
