package p085f1;

import S8.o;
import T8.A;
import T8.AbstractC1087s;
import T8.a0;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import p037c1.C1774a;
import p037c1.S;
import p037c1.r;

/* JADX INFO: compiled from: DefaultHttpDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public class q extends AbstractC2171b implements InterfaceC2176g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f32443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f32444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f32445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f32446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f32447i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final z f32448j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final z f32449k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final o<String> f32450l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f32451m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private o f32452n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private HttpURLConnection f32453o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private InputStream f32454p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f32455q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f32456r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f32457s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f32458t;

    /* JADX INFO: compiled from: DefaultHttpDataSource.java */
    public static final class b implements v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private H f32460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private o<String> f32461c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f32462d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f32465g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f32466h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f32467i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z f32459a = new z();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f32463e = 8000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f32464f = 8000;

        @Override // p085f1.InterfaceC2176g.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public q a() {
            q qVar = new q(this.f32462d, this.f32463e, this.f32464f, this.f32465g, this.f32466h, this.f32459a, this.f32461c, this.f32467i);
            H h10 = this.f32460b;
            if (h10 != null) {
                qVar.k(h10);
            }
            return qVar;
        }

        public b c(String str) {
            this.f32462d = str;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultHttpDataSource.java */
    static class c extends AbstractC1087s<String, List<String>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Map<String, List<String>> f32468q;

        public c(Map<String, List<String>> map) {
            this.f32468q = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean o(Map.Entry entry) {
            return entry.getKey() != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean p(String str) {
            return str != null;
        }

        @Override // T8.AbstractC1087s, java.util.Map
        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return super.h(obj);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // T8.AbstractC1088t
        public Map<String, List<String>> e() {
            return this.f32468q;
        }

        @Override // T8.AbstractC1087s, java.util.Map
        public Set<Map.Entry<String, List<String>>> entrySet() {
            return a0.b(super.entrySet(), new o() { // from class: f1.r
                @Override // S8.o
                public final boolean apply(Object obj) {
                    return q.c.o((Map.Entry) obj);
                }
            });
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            return obj != null && super.j(obj);
        }

        @Override // java.util.Map
        public int hashCode() {
            return super.k();
        }

        @Override // T8.AbstractC1087s, java.util.Map
        public boolean isEmpty() {
            if (super.isEmpty()) {
                return true;
            }
            return super.size() == 1 && super.containsKey(null);
        }

        @Override // T8.AbstractC1087s, java.util.Map
        public Set<String> keySet() {
            return a0.b(super.keySet(), new o() { // from class: f1.s
                @Override // S8.o
                public final boolean apply(Object obj) {
                    return q.c.p((String) obj);
                }
            });
        }

        @Override // T8.AbstractC1087s, java.util.Map
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public List<String> get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        @Override // T8.AbstractC1087s, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }
    }

    private void A(long j10, o oVar) throws IOException {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            int i10 = ((InputStream) S.l(this.f32454p)).read(bArr, 0, (int) Math.min(j10, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new w(new InterruptedIOException(), oVar, 2000, 1);
            }
            if (i10 == -1) {
                throw new w(oVar, 2008, 1);
            }
            j10 -= (long) i10;
            o(i10);
        }
    }

    private void s() {
        HttpURLConnection httpURLConnection = this.f32453o;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                r.e("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
            this.f32453o = null;
        }
    }

    private URL t(URL url, String str, o oVar) throws w {
        if (str == null) {
            throw new w("Null location redirect", oVar, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new w("Unsupported protocol redirect: " + protocol, oVar, 2001, 1);
            }
            if (this.f32443e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.f32444f) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e10) {
                    throw new w(e10, oVar, 2001, 1);
                }
            }
            throw new w("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", oVar, 2001, 1);
        } catch (MalformedURLException e11) {
            throw new w(e11, oVar, 2001, 1);
        }
    }

    private static boolean u(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection v(o oVar) throws IOException {
        URL url = new URL(oVar.f32408a.toString());
        int i10 = oVar.f32410c;
        byte[] bArr = oVar.f32411d;
        long j10 = oVar.f32414g;
        long j11 = oVar.f32415h;
        boolean zD = oVar.d(1);
        if (!this.f32443e && !this.f32444f && !this.f32451m) {
            return w(url, i10, bArr, j10, j11, zD, true, oVar.f32412e);
        }
        int i11 = 0;
        URL urlT = url;
        int i12 = i10;
        byte[] bArr2 = bArr;
        while (true) {
            int i13 = i11 + 1;
            if (i11 > 20) {
                throw new w(new NoRouteToHostException("Too many redirects: " + i13), oVar, 2001, 1);
            }
            long j12 = j10;
            long j13 = j10;
            int i14 = i12;
            URL url2 = urlT;
            long j14 = j11;
            HttpURLConnection httpURLConnectionW = w(urlT, i12, bArr2, j12, j11, zD, false, oVar.f32412e);
            int responseCode = httpURLConnectionW.getResponseCode();
            String headerField = httpURLConnectionW.getHeaderField("Location");
            if ((i14 == 1 || i14 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionW.disconnect();
                urlT = t(url2, headerField, oVar);
                i12 = i14;
            } else {
                if (i14 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionW;
                }
                httpURLConnectionW.disconnect();
                if (this.f32451m && responseCode == 302) {
                    i12 = i14;
                } else {
                    bArr2 = null;
                    i12 = 1;
                }
                urlT = t(url2, headerField, oVar);
            }
            i11 = i13;
            j10 = j13;
            j11 = j14;
        }
    }

    private HttpURLConnection w(URL url, int i10, byte[] bArr, long j10, long j11, boolean z10, boolean z11, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnectionY = y(url);
        httpURLConnectionY.setConnectTimeout(this.f32445g);
        httpURLConnectionY.setReadTimeout(this.f32446h);
        HashMap map2 = new HashMap();
        z zVar = this.f32448j;
        if (zVar != null) {
            map2.putAll(zVar.b());
        }
        map2.putAll(this.f32449k.b());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionY.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = A.a(j10, j11);
        if (strA != null) {
            httpURLConnectionY.setRequestProperty("Range", strA);
        }
        String str = this.f32447i;
        if (str != null) {
            httpURLConnectionY.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionY.setRequestProperty("Accept-Encoding", z10 ? "gzip" : "identity");
        httpURLConnectionY.setInstanceFollowRedirects(z11);
        httpURLConnectionY.setDoOutput(bArr != null);
        httpURLConnectionY.setRequestMethod(o.c(i10));
        if (bArr != null) {
            httpURLConnectionY.setFixedLengthStreamingMode(bArr.length);
            httpURLConnectionY.connect();
            OutputStream outputStream = httpURLConnectionY.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnectionY.connect();
        }
        return httpURLConnectionY;
    }

    private static void x(HttpURLConnection httpURLConnection, long j10) {
        if (httpURLConnection == null || S.f22447a > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j10 == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j10 <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = ((Class) C1774a.f(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, new Object[0]);
            }
        } catch (Exception unused) {
        }
    }

    private int z(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f32457s;
        if (j10 != -1) {
            long j11 = j10 - this.f32458t;
            if (j11 == 0) {
                return -1;
            }
            i11 = (int) Math.min(i11, j11);
        }
        int i12 = ((InputStream) S.l(this.f32454p)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f32458t += (long) i12;
        o(i12);
        return i12;
    }

    @Override // p085f1.InterfaceC2176g
    public long a(o oVar) throws w {
        byte[] bArrB;
        this.f32452n = oVar;
        long j10 = 0;
        this.f32458t = 0L;
        this.f32457s = 0L;
        q(oVar);
        try {
            HttpURLConnection httpURLConnectionV = v(oVar);
            this.f32453o = httpURLConnectionV;
            this.f32456r = httpURLConnectionV.getResponseCode();
            String responseMessage = httpURLConnectionV.getResponseMessage();
            int i10 = this.f32456r;
            if (i10 < 200 || i10 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionV.getHeaderFields();
                if (this.f32456r == 416) {
                    if (oVar.f32414g == A.c(httpURLConnectionV.getHeaderField("Content-Range"))) {
                        this.f32455q = true;
                        r(oVar);
                        long j11 = oVar.f32415h;
                        if (j11 != -1) {
                            return j11;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionV.getErrorStream();
                try {
                    bArrB = errorStream != null ? U8.a.b(errorStream) : S.f22452f;
                } catch (IOException unused) {
                    bArrB = S.f22452f;
                }
                byte[] bArr = bArrB;
                s();
                throw new y(this.f32456r, responseMessage, this.f32456r == 416 ? new l(2008) : null, headerFields, oVar, bArr);
            }
            String contentType = httpURLConnectionV.getContentType();
            o<String> oVar2 = this.f32450l;
            if (oVar2 != null && !oVar2.apply(contentType)) {
                s();
                throw new x(contentType, oVar);
            }
            if (this.f32456r == 200) {
                long j12 = oVar.f32414g;
                if (j12 != 0) {
                    j10 = j12;
                }
            }
            boolean zU = u(httpURLConnectionV);
            if (zU) {
                this.f32457s = oVar.f32415h;
            } else {
                long j13 = oVar.f32415h;
                if (j13 != -1) {
                    this.f32457s = j13;
                } else {
                    long jB = A.b(httpURLConnectionV.getHeaderField("Content-Length"), httpURLConnectionV.getHeaderField("Content-Range"));
                    this.f32457s = jB != -1 ? jB - j10 : -1L;
                }
            }
            try {
                this.f32454p = httpURLConnectionV.getInputStream();
                if (zU) {
                    this.f32454p = new GZIPInputStream(this.f32454p);
                }
                this.f32455q = true;
                r(oVar);
                try {
                    A(j10, oVar);
                    return this.f32457s;
                } catch (IOException e10) {
                    s();
                    if (e10 instanceof w) {
                        throw ((w) e10);
                    }
                    throw new w(e10, oVar, 2000, 1);
                }
            } catch (IOException e11) {
                s();
                throw new w(e11, oVar, 2000, 1);
            }
        } catch (IOException e12) {
            s();
            throw w.c(e12, oVar, 1);
        }
    }

    @Override // p085f1.InterfaceC2176g
    public void close() {
        try {
            InputStream inputStream = this.f32454p;
            if (inputStream != null) {
                long j10 = this.f32457s;
                long j11 = -1;
                if (j10 != -1) {
                    j11 = j10 - this.f32458t;
                }
                x(this.f32453o, j11);
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    throw new w(e10, (o) S.l(this.f32452n), 2000, 3);
                }
            }
            this.f32454p = null;
            s();
            if (this.f32455q) {
                this.f32455q = false;
                p();
            }
        } catch (Throwable th) {
            this.f32454p = null;
            s();
            if (this.f32455q) {
                this.f32455q = false;
                p();
            }
            throw th;
        }
    }

    @Override // p085f1.InterfaceC2176g
    public Map<String, List<String>> h() {
        HttpURLConnection httpURLConnection = this.f32453o;
        return httpURLConnection == null ? A.k() : new c(httpURLConnection.getHeaderFields());
    }

    @Override // p085f1.InterfaceC2176g
    public Uri m() {
        HttpURLConnection httpURLConnection = this.f32453o;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // Z0.InterfaceC1267k
    public int read(byte[] bArr, int i10, int i11) throws w {
        try {
            return z(bArr, i10, i11);
        } catch (IOException e10) {
            throw w.c(e10, (o) S.l(this.f32452n), 2);
        }
    }

    HttpURLConnection y(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    private q(String str, int i10, int i11, boolean z10, boolean z11, z zVar, o<String> oVar, boolean z12) {
        super(true);
        this.f32447i = str;
        this.f32445g = i10;
        this.f32446h = i11;
        this.f32443e = z10;
        this.f32444f = z11;
        if (z10 && z11) {
            throw new IllegalArgumentException("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
        }
        this.f32448j = zVar;
        this.f32450l = oVar;
        this.f32449k = new z();
        this.f32451m = z12;
    }
}
