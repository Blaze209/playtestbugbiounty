package p047cb;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p031bb.a;
import p031bb.e;
import p340w0.c;

/* JADX INFO: compiled from: BaseUrlResolver.java */
/* JADX INFO: loaded from: classes2.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f22773a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f22774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e.a f22775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f22776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, Map<String, String>> f22777e;

    b(String str, e.a aVar, a aVar2, Map<String, Map<String, String>> map) {
        this.f22774b = str;
        this.f22775c = aVar;
        this.f22776d = aVar2;
        if (map != null) {
            this.f22777e = new HashMap(map);
        } else {
            this.f22777e = new HashMap();
        }
        String[] strArr = {"np", "e1-np"};
        for (int i10 = 0; i10 < 2; i10++) {
            g(strArr[i10]);
        }
    }

    private static String a(String str) {
        if (str == null) {
            return "/";
        }
        if (str.endsWith("/")) {
            return str;
        }
        return str + "/";
    }

    private e e(c cVar) throws MalformedURLException {
        URL urlB = b(this.f22774b, cVar.a());
        return (cVar.d() > 0 || cVar.j() > 0) ? f.d(urlB, this.f22775c, cVar.b(), this.f22776d, cVar.d(), cVar.j()) : f.c(urlB, this.f22775c, cVar.b(), this.f22776d);
    }

    private void f(String str, String str2) {
        synchronized (this.f22773a) {
            try {
                Map<String, String> map = this.f22777e.get(this.f22774b);
                if (map != null) {
                    map.put(str, a(str2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void g(String str) {
        String str2 = String.format("https://asm.%s.community.playstation.net/asm/v1/apps/me/baseUrls/", str);
        HashMap map = this.f22777e.get(str) == null ? new HashMap() : new HashMap(this.f22777e.get(str));
        if (map.get("asm") == null) {
            map.put("asm", str2);
        }
        this.f22777e.put(str, map);
    }

    URL b(String str, String str2) throws MalformedURLException {
        Map<String, String> map = this.f22777e.get(str);
        if (map == null) {
            throw new MalformedURLException("npEnv is not registered");
        }
        return new URL(a(map.get("asm")) + str2);
    }

    String c(String str) {
        String str2;
        synchronized (this.f22773a) {
            try {
                Map<String, String> map = this.f22777e.get(this.f22774b);
                str2 = map != null ? map.get(str) : null;
                if (str2 != null && !str2.endsWith("/")) {
                    str2 = str2 + "/";
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    c<String, e> d(c cVar) throws MalformedURLException {
        String strA = cVar.a();
        String strC = c(strA);
        if (strC != null) {
            return c.a(strC, null);
        }
        e eVarE = e(cVar);
        if (eVarE.g()) {
            f(strA, new JSONObject(eVarE.a()).getString("url"));
        }
        return c.a(c(strA), eVarE);
    }
}
