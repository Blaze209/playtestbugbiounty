package com.facebook.imagepipeline.producers;

import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: HttpUrlConnectionNetworkFetcher.java */
/* JADX INFO: loaded from: classes2.dex */
public class E extends AbstractC1872d<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f23803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f23804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, String> f23805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ExecutorService f23806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final S4.b f23807e;

    /* JADX INFO: compiled from: HttpUrlConnectionNetworkFetcher.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ c f23808q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Y.a f23809u;

        a(c cVar, Y.a aVar) {
            this.f23808q = cVar;
            this.f23809u = aVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            E.this.j(this.f23808q, this.f23809u);
        }
    }

    /* JADX INFO: compiled from: HttpUrlConnectionNetworkFetcher.java */
    class b extends C1874f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Future f23811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Y.a f23812b;

        b(Future future, Y.a aVar) {
            this.f23811a = future;
            this.f23812b = aVar;
        }

        @Override // com.facebook.imagepipeline.producers.g0
        public void a() {
            if (this.f23811a.cancel(false)) {
                this.f23812b.b();
            }
        }
    }

    /* JADX INFO: compiled from: HttpUrlConnectionNetworkFetcher.java */
    public static class c extends D {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f23814f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f23815g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f23816h;

        public c(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
            super(interfaceC1882n, f0Var);
        }
    }

    public E(int i10) {
        this(null, null, RealtimeSinceBootClock.get());
        this.f23803a = i10;
    }

    private HttpURLConnection g(Uri uri, int i10) throws IOException {
        HttpURLConnection httpURLConnectionO = o(uri);
        String str = this.f23804b;
        if (str != null) {
            httpURLConnectionO.setRequestProperty("User-Agent", str);
        }
        Map<String, String> map = this.f23805c;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionO.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        httpURLConnectionO.setConnectTimeout(this.f23803a);
        int responseCode = httpURLConnectionO.getResponseCode();
        if (m(responseCode)) {
            return httpURLConnectionO;
        }
        if (!l(responseCode)) {
            httpURLConnectionO.disconnect();
            throw new IOException(String.format("Image URL %s returned HTTP code %d", uri.toString(), Integer.valueOf(responseCode)));
        }
        String headerField = httpURLConnectionO.getHeaderField("Location");
        httpURLConnectionO.disconnect();
        Uri uri2 = headerField == null ? null : Uri.parse(headerField);
        String scheme = uri.getScheme();
        if (i10 <= 0 || uri2 == null || L4.i.a(uri2.getScheme(), scheme)) {
            throw new IOException(i10 == 0 ? h("URL %s follows too many redirects", uri.toString()) : h("URL %s returned %d without a valid redirect", uri.toString(), Integer.valueOf(responseCode)));
        }
        return g(uri2, i10 - 1);
    }

    private static String h(String str, Object... objArr) {
        return String.format(Locale.getDefault(), str, objArr);
    }

    private static boolean l(int i10) {
        if (i10 == 307 || i10 == 308) {
            return true;
        }
        switch (i10) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    private static boolean m(int i10) {
        return i10 >= 200 && i10 < 300;
    }

    static HttpURLConnection o(Uri uri) {
        return (HttpURLConnection) T4.f.q(uri).openConnection();
    }

    @Override // com.facebook.imagepipeline.producers.Y
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public c e(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        return new c(interfaceC1882n, f0Var);
    }

    @Override // com.facebook.imagepipeline.producers.Y
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void d(c cVar, Y.a aVar) {
        cVar.f23814f = this.f23807e.now();
        cVar.b().t(new b(this.f23806d.submit(new a(cVar, aVar)), aVar));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0045  */
    /* JADX WARN: Code duplicated, block: B:38:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[SYNTHETIC] */
    void j(c cVar, Y.a aVar) throws Throwable {
        HttpURLConnection httpURLConnectionG;
        InputStream inputStream = null;
        try {
            httpURLConnectionG = g(cVar.g(), 5);
            try {
                try {
                    cVar.f23815g = this.f23807e.now();
                    if (httpURLConnectionG != null) {
                        inputStream = httpURLConnectionG.getInputStream();
                        aVar.c(inputStream, -1);
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    if (httpURLConnectionG == null) {
                        return;
                    }
                } catch (IOException e10) {
                    e = e10;
                    aVar.a(e);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    if (httpURLConnectionG == null) {
                        return;
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                if (httpURLConnectionG != null) {
                    throw th;
                }
                httpURLConnectionG.disconnect();
                throw th;
            }
        } catch (IOException e11) {
            e = e11;
            httpURLConnectionG = null;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnectionG = null;
            if (inputStream != null) {
                inputStream.close();
            }
            if (httpURLConnectionG != null) {
                throw th;
            }
            httpURLConnectionG.disconnect();
            throw th;
        }
        httpURLConnectionG.disconnect();
    }

    @Override // com.facebook.imagepipeline.producers.Y
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Map<String, String> c(c cVar, int i10) {
        HashMap map = new HashMap(4);
        map.put("queue_time", Long.toString(cVar.f23815g - cVar.f23814f));
        map.put("fetch_time", Long.toString(cVar.f23816h - cVar.f23815g));
        map.put("total_time", Long.toString(cVar.f23816h - cVar.f23814f));
        map.put("image_size", Integer.toString(i10));
        return map;
    }

    @Override // com.facebook.imagepipeline.producers.Y
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void a(c cVar, int i10) {
        cVar.f23816h = this.f23807e.now();
    }

    E(String str, Map<String, String> map, S4.b bVar) {
        this.f23806d = Executors.newFixedThreadPool(3);
        this.f23807e = bVar;
        this.f23805c = map;
        this.f23804b = str;
    }
}
