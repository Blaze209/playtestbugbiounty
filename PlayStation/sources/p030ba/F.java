package p030ba;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import javax.net.SocketFactory;

/* JADX INFO: compiled from: ProxySettings.java */
/* JADX INFO: loaded from: classes2.dex */
public class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V f22048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, List<String>> f22049b = new TreeMap(String.CASE_INSENSITIVE_ORDER);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final J f22050c = new J();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f22052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f22054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f22055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String[] f22056i;

    F(V v10) {
        this.f22048a = v10;
        h();
    }

    private void j(String str) {
        if ("http".equalsIgnoreCase(str)) {
            this.f22051d = false;
        } else if ("https".equalsIgnoreCase(str)) {
            this.f22051d = true;
        }
    }

    private void k(String str) {
        String str2;
        String str3;
        if (str == null) {
            return;
        }
        String[] strArrSplit = str.split(":", 2);
        int length = strArrSplit.length;
        if (length == 1) {
            str2 = strArrSplit[0];
            str3 = null;
        } else {
            if (length != 2) {
                return;
            }
            str2 = strArrSplit[0];
            str3 = strArrSplit[1];
        }
        if (str2.length() == 0) {
            return;
        }
        this.f22054g = str2;
        this.f22055h = str3;
    }

    private F n(String str, String str2, String str3, int i10) {
        j(str);
        k(str2);
        this.f22052e = str3;
        this.f22053f = i10;
        return this;
    }

    public Map<String, List<String>> a() {
        return this.f22049b;
    }

    public String b() {
        return this.f22052e;
    }

    public String c() {
        return this.f22054g;
    }

    public String d() {
        return this.f22055h;
    }

    public int e() {
        return this.f22053f;
    }

    public String[] f() {
        return this.f22056i;
    }

    public boolean g() {
        return this.f22051d;
    }

    public F h() {
        this.f22051d = false;
        this.f22052e = null;
        this.f22053f = -1;
        this.f22054g = null;
        this.f22055h = null;
        this.f22049b.clear();
        this.f22056i = null;
        return this;
    }

    SocketFactory i() {
        return this.f22050c.a(this.f22051d);
    }

    public F l(int i10) {
        this.f22053f = i10;
        return this;
    }

    public F m(String str) {
        return str == null ? this : o(URI.create(str));
    }

    public F o(URI uri) {
        return uri == null ? this : n(uri.getScheme(), uri.getUserInfo(), uri.getHost(), uri.getPort());
    }
}
