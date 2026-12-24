package p056d4;

import X3.f;
import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;
import p284s4.j;

/* JADX INFO: compiled from: GlideUrl.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f30877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final URL f30878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f30879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f30880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private URL f30881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile byte[] f30882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f30883h;

    public g(URL url) {
        this(url, h.f30885b);
    }

    private byte[] d() {
        if (this.f30882g == null) {
            this.f30882g = c().getBytes(f.f10682a);
        }
        return this.f30882g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f30880e)) {
            String string = this.f30879d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) j.d(this.f30878c)).toString();
            }
            this.f30880e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f30880e;
    }

    private URL g() {
        if (this.f30881f == null) {
            this.f30881f = new URL(f());
        }
        return this.f30881f;
    }

    @Override // X3.f
    public void a(MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.f30879d;
        return str != null ? str : ((URL) j.d(this.f30878c)).toString();
    }

    public Map<String, String> e() {
        return this.f30877b.a();
    }

    @Override // X3.f
    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return c().equals(gVar.c()) && this.f30877b.equals(gVar.f30877b);
    }

    public String h() {
        return f();
    }

    @Override // X3.f
    public int hashCode() {
        if (this.f30883h == 0) {
            int iHashCode = c().hashCode();
            this.f30883h = iHashCode;
            this.f30883h = (iHashCode * 31) + this.f30877b.hashCode();
        }
        return this.f30883h;
    }

    public URL i() {
        return g();
    }

    public String toString() {
        return c();
    }

    public g(String str) {
        this(str, h.f30885b);
    }

    public g(URL url, h hVar) {
        this.f30878c = (URL) j.d(url);
        this.f30879d = null;
        this.f30877b = (h) j.d(hVar);
    }

    public g(String str, h hVar) {
        this.f30878c = null;
        this.f30879d = j.b(str);
        this.f30877b = (h) j.d(hVar);
    }
}
