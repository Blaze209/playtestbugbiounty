package p031bb;

import java.util.Map;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: NpNetworkConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f22295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f22296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22297c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22298d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, String> f22299e;

    /* JADX INFO: compiled from: NpNetworkConfig.java */
    public interface a {
        SSLSocketFactory a(String str);
    }

    public e(String str, a aVar, Map<String, String> map, int i10, int i11) {
        h(str);
        j(aVar);
        g(map);
        f(i10);
        i(i11);
    }

    public int a() {
        return this.f22297c;
    }

    public Map<String, String> b() {
        return this.f22299e;
    }

    public String c() {
        return this.f22295a;
    }

    public int d() {
        return this.f22298d;
    }

    public a e() {
        return this.f22296b;
    }

    public void f(int i10) {
        if (i10 < 0) {
            this.f22297c = -1;
        } else {
            this.f22297c = i10;
        }
    }

    public void g(Map<String, String> map) {
        this.f22299e = map;
    }

    void h(String str) {
        this.f22295a = str;
    }

    public void i(int i10) {
        if (i10 < 0) {
            this.f22298d = -1;
        } else {
            this.f22298d = i10;
        }
    }

    public void j(a aVar) {
        this.f22296b = aVar;
    }
}
