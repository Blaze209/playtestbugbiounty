package Pb;

import Lb.k;
import android.content.Context;
import android.net.Uri;
import android.webkit.CookieManager;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: WebViewCookieManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f7204a = Arrays.asList("a_us", "a_ca");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CookieManager f7205b = CookieManager.getInstance();

    public f(Context context) {
    }

    public String a(Uri uri) {
        return b(uri.toString());
    }

    public String b(String str) {
        return this.f7205b.getCookie(str);
    }

    public void c() {
        this.f7205b.removeAllCookie();
    }

    public void d(String str) {
        Iterator it = com.playstation.message.b.a(new Map.Entry[]{new AbstractMap.SimpleEntry("createAccountUri", k.x(str)), new AbstractMap.SimpleEntry("rootUri", k.A(str)), new AbstractMap.SimpleEntry("rootUriV2", k.B(str))}).entrySet().iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) ((Map.Entry) it.next()).getValue();
            String strA = a(uri);
            if (strA != null && (strA.contains("npsso=") || strA.contains("dars="))) {
                k.E(this, uri);
            }
        }
    }

    public void e(Uri uri, String str) {
        f(uri.toString(), str);
    }

    public void f(String str, String str2) {
        this.f7205b.setCookie(str, str2);
    }

    public f g(Map<String, ? extends Collection<String>> map) {
        if (map.size() > 0) {
            for (Map.Entry<String, ? extends Collection<String>> entry : map.entrySet()) {
                Collection<String> value = entry.getValue();
                if (value != null) {
                    Iterator<String> it = value.iterator();
                    while (it.hasNext()) {
                        this.f7205b.setCookie(entry.getKey(), it.next());
                    }
                }
            }
        }
        return this;
    }

    public void h() {
        this.f7205b.flush();
    }
}
