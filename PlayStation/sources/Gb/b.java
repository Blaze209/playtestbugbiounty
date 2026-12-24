package Gb;

import Ob.o;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: NpHttpClient.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f3425f = {"http", "https"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f3426g = {"Date", "Last-Modified", "Expires"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3428b = 60000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3429c = 60000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3430d = HttpURLConnection.getFollowRedirects();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SSLSocketFactory f3431e = HttpsURLConnection.getDefaultSSLSocketFactory();

    private b(String str) {
        this.f3427a = str;
    }

    private g a(f fVar) throws Throwable {
        c cVarK;
        fVar.a();
        HttpURLConnection httpURLConnection = null;
        OutputStream outputStream = null;
        httpURLConnection = null;
        try {
            try {
                HttpURLConnection httpURLConnectionF = f(fVar);
                try {
                    try {
                        if (httpURLConnectionF.getDoOutput() && (cVarK = fVar.k()) != null) {
                            try {
                                outputStream = httpURLConnectionF.getOutputStream();
                                cVarK.d(outputStream);
                                Ob.i.a(outputStream);
                            } catch (Throwable th) {
                                Ob.i.a(outputStream);
                                throw th;
                            }
                        }
                        httpURLConnectionF.connect();
                        g(httpURLConnectionF);
                        g gVar = new g(httpURLConnectionF.getResponseCode(), httpURLConnectionF.getResponseMessage(), i.b(httpURLConnectionF));
                        for (Map.Entry<String, List<String>> entry : httpURLConnectionF.getHeaderFields().entrySet()) {
                            String key = entry.getKey();
                            if (key != null) {
                                if (e(key)) {
                                    long headerFieldDate = httpURLConnectionF.getHeaderFieldDate(key, -1L);
                                    if (headerFieldDate >= 0) {
                                        gVar.d(key, httpURLConnectionF.getHeaderField(key), headerFieldDate);
                                    }
                                }
                                Iterator<String> it = entry.getValue().iterator();
                                while (it.hasNext()) {
                                    gVar.c(key, it.next());
                                }
                            }
                        }
                        gVar.a();
                        d(httpURLConnectionF);
                        return gVar;
                    } catch (IOException e10) {
                        e = e10;
                        httpURLConnection = httpURLConnectionF;
                        o.i("NpHttp", "Connection error. exception=%s, msg=%s", e.getClass().getSimpleName(), e.getMessage());
                        throw e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection = httpURLConnectionF;
                    d(httpURLConnection);
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private <T> T b(f fVar, h<T> hVar) {
        return hVar.a(a(fVar));
    }

    private static HttpURLConnection c(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    private static void d(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return;
        }
        try {
            Ob.i.a(i.d(httpURLConnection));
        } catch (IOException unused) {
        }
    }

    private static boolean e(String str) {
        for (String str2 : f3426g) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    private HttpURLConnection f(f fVar) throws ProtocolException, MalformedURLException {
        try {
            URL url = new URL(fVar.m());
            String protocol = url.getProtocol();
            if (h(protocol)) {
                HttpURLConnection httpURLConnectionC = c(url);
                i(httpURLConnectionC);
                fVar.h(httpURLConnectionC);
                return httpURLConnectionC;
            }
            o.i("NpHttp", "Protocol is not supported. protocol=%s", protocol);
            throw new IllegalArgumentException(protocol + " protocol is not supported.");
        } catch (MalformedURLException e10) {
            o.i("NpHttp", "URL is malformed. url=%s", fVar.m());
            throw e10;
        }
    }

    private static void g(HttpURLConnection httpURLConnection) throws IOException {
        try {
            httpURLConnection.getResponseCode();
        } catch (IOException e10) {
            o.i("NpHttp", "An error has occurred in the first step. (exception=%s, msg=%s)", e10.getClass().getSimpleName(), e10.getMessage());
            try {
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode >= 0) {
                    return;
                }
                o.i("NpHttp", "Failed to recovery, throw the first step's exception. (statusCode=%d)", Integer.valueOf(responseCode));
                throw e10;
            } catch (Throwable th) {
                o.i("NpHttp", "An error has occurred in the recovery step. (exception=%s, msg=%s)", th.getClass().getSimpleName(), th.getMessage());
                o.i("NpHttp", "Failed to recovery, throw the first step's exception.", new Object[0]);
                throw e10;
            }
        }
    }

    private static boolean h(String str) {
        for (String str2 : f3425f) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    private void i(HttpURLConnection httpURLConnection) {
        httpURLConnection.setConnectTimeout(l());
        httpURLConnection.setReadTimeout(n());
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setInstanceFollowRedirects(o());
        if (httpURLConnection instanceof HttpsURLConnection) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(m());
        }
        String str = this.f3427a;
        if (str != null) {
            httpURLConnection.addRequestProperty("User-Agent", str);
        }
    }

    public static b p(String str) {
        return new b(str);
    }

    public <T> T k(f fVar, h<T> hVar) {
        o.o("NpHttp", "Enter. url=%s", fVar.m());
        T t10 = (T) b(fVar, hVar);
        o.o("NpHttp", "Leave. url=%s", fVar.m());
        return t10;
    }

    public int l() {
        return this.f3428b;
    }

    public SSLSocketFactory m() {
        return this.f3431e;
    }

    public int n() {
        return this.f3429c;
    }

    public boolean o() {
        return this.f3430d;
    }

    public void q(boolean z10) {
        this.f3430d = z10;
    }

    public void r(SSLSocketFactory sSLSocketFactory) {
        this.f3431e = sSLSocketFactory;
    }

    public void s(int i10) {
        this.f3428b = i10;
        this.f3429c = i10;
    }

    public void j() {
    }
}
