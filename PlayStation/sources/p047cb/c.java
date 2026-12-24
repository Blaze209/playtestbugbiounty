package p047cb;

import java.util.Map;

/* JADX INFO: compiled from: NpRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f22778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f22779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f22780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f22781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, String> f22782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, String> f22783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map<String, String> f22784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<String, String> f22785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f22786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22787j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f22788k;

    /* JADX INFO: compiled from: NpRequest.java */
    public enum a {
        ACCESS_TOKEN,
        AUTHORIZATION_CODE,
        NP_TITLE_TOKEN
    }

    /* JADX INFO: compiled from: NpRequest.java */
    public enum b {
        GET,
        POST,
        PUT,
        PATCH,
        DELETE
    }

    public c(String str, String str2) {
        this(str, a.ACCESS_TOKEN, b.GET, str2, null);
    }

    private void m(String str) {
        Map<String, String> map = this.f22782e;
        if (map == null || map.isEmpty()) {
            this.f22781d = str;
            return;
        }
        for (String str2 : this.f22782e.keySet()) {
            str = str.replace("{" + str2 + "}", this.f22782e.get(str2));
        }
        this.f22781d = str;
    }

    public String a() {
        return this.f22778a;
    }

    public a b() {
        return this.f22779b;
    }

    public String c() {
        return this.f22786i;
    }

    public int d() {
        return this.f22787j;
    }

    public String e() {
        return this.f22781d;
    }

    public Map<String, String> f() {
        return this.f22785h;
    }

    public Map<String, String> g() {
        return this.f22783f;
    }

    public b h() {
        return this.f22780c;
    }

    public Map<String, String> i() {
        return this.f22784g;
    }

    public int j() {
        return this.f22788k;
    }

    public boolean k() {
        return c() != null && c().length() > 0;
    }

    public void l(String str) {
        this.f22786i = str;
    }

    public void n(Map<String, String> map) {
        this.f22783f = map;
    }

    public void o(Map<String, String> map) {
        this.f22784g = map;
    }

    public c(String str, a aVar, b bVar, String str2, Map<String, String> map) {
        this.f22787j = -1;
        this.f22788k = -1;
        this.f22778a = str;
        this.f22779b = aVar;
        this.f22780c = bVar;
        this.f22782e = map;
        m(str2);
    }
}
