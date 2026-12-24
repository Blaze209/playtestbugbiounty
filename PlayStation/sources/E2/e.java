package E2;

import F2.q;
import F2.r;
import F2.s;
import F2.t;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: compiled from: WebViewCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Uri f2009a = Uri.parse("*");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Uri f2010b = Uri.parse("");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f2011c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final WeakHashMap<WebView, s> f2012d = new WeakHashMap<>();

    /* JADX INFO: compiled from: WebViewCompat.java */
    public interface a {
        void a(WebView webView, b bVar, Uri uri, boolean z10, E2.a aVar);
    }

    public static void a(WebView webView, String str, Set<String> set, a aVar) {
        if (!q.f2284V.d()) {
            throw q.a();
        }
        e(webView).a(str, (String[]) set.toArray(new String[0]), aVar);
    }

    private static WebViewProviderBoundaryInterface b(WebView webView) {
        return d().createWebView(webView);
    }

    public static PackageInfo c() {
        return F2.b.a();
    }

    private static t d() {
        return r.d();
    }

    private static s e(WebView webView) {
        if (!q.f2326s0.d() || !f2011c) {
            return new s(b(webView));
        }
        WeakHashMap<WebView, s> weakHashMap = f2012d;
        s sVar = weakHashMap.get(webView);
        if (sVar != null) {
            return sVar;
        }
        s sVar2 = new s(b(webView));
        weakHashMap.put(webView, sVar2);
        return sVar2;
    }

    public static boolean f() {
        if (q.f2281S.d()) {
            return d().getStatics().isMultiProcessEnabled();
        }
        throw q.a();
    }
}
