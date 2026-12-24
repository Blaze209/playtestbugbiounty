package p030ba;

import java.net.URI;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: WebSocketFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class V {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22211d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String[] f22215h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EnumC1750j f22212e = EnumC1750j.BOTH;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22213f = 250;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f22214g = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J f22208a = new J();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final F f22209b = new F(this);

    private I a(String str, int i10, boolean z10, int i11) {
        return new I(this.f22208a.a(z10), new C1741a(str, i10), i11, this.f22215h, this.f22211d).h(this.f22212e, this.f22213f).j(this.f22214g);
    }

    private I b(String str, int i10, boolean z10, int i11) {
        return new I(this.f22209b.i(), new C1741a(this.f22209b.b(), j(this.f22209b.e(), this.f22209b.g())), i11, this.f22211d, this.f22209b.f(), new E(str, i10, this.f22209b), z10 ? (SSLSocketFactory) this.f22208a.a(z10) : null, str, i10).h(this.f22212e, this.f22213f).j(this.f22214g);
    }

    private I c(String str, int i10, boolean z10, int i11) {
        int iJ = j(i10, z10);
        return this.f22209b.b() != null ? b(str, iJ, z10, i11) : a(str, iJ, z10, i11);
    }

    private P f(String str, String str2, String str3, int i10, String str4, String str5, int i11) {
        boolean zM = m(str);
        if (str3 == null || str3.length() == 0) {
            throw new IllegalArgumentException("The host part is empty.");
        }
        return h(zM, str2, str3, i10, i(str4), str5, c(str3, i10, zM, i11));
    }

    private P h(boolean z10, String str, String str2, int i10, String str3, String str4, I i11) {
        if (i10 >= 0) {
            str2 = str2 + ":" + i10;
        }
        String str5 = str2;
        if (str4 != null) {
            str3 = str3 + "?" + str4;
        }
        return new P(this, z10, str, str5, str3, i11);
    }

    private static String i(String str) {
        if (str == null || str.length() == 0) {
            return "/";
        }
        if (str.startsWith("/")) {
            return str;
        }
        return "/" + str;
    }

    private static int j(int i10, boolean z10) {
        if (i10 >= 0) {
            return i10;
        }
        return z10 ? 443 : 80;
    }

    private static boolean m(String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("The scheme part is empty.");
        }
        if ("wss".equalsIgnoreCase(str) || "https".equalsIgnoreCase(str)) {
            return true;
        }
        if ("ws".equalsIgnoreCase(str) || "http".equalsIgnoreCase(str)) {
            return false;
        }
        throw new IllegalArgumentException("Bad scheme: " + str);
    }

    public P d(String str) {
        return e(str, k());
    }

    public P e(String str, int i10) {
        if (str == null) {
            throw new IllegalArgumentException("The given URI is null.");
        }
        if (i10 >= 0) {
            return g(URI.create(str), i10);
        }
        throw new IllegalArgumentException("The given timeout value is negative.");
    }

    public P g(URI uri, int i10) {
        if (uri == null) {
            throw new IllegalArgumentException("The given URI is null.");
        }
        if (i10 >= 0) {
            return f(uri.getScheme(), uri.getUserInfo(), C1760u.a(uri), uri.getPort(), uri.getRawPath(), uri.getRawQuery(), i10);
        }
        throw new IllegalArgumentException("The given timeout value is negative.");
    }

    public int k() {
        return this.f22210c;
    }

    public F l() {
        return this.f22209b;
    }

    public V n(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("timeout value cannot be negative.");
        }
        this.f22210c = i10;
        return this;
    }

    public V o(SSLSocketFactory sSLSocketFactory) {
        this.f22208a.b(sSLSocketFactory);
        return this;
    }
}
