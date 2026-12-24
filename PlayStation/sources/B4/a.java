package B4;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: OnBegin.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements Callable<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.eko.b f917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C4.a f918b;

    public a(com.eko.b bVar, C4.a aVar) {
        this.f917a = bVar;
        this.f918b = aVar;
    }

    private HttpURLConnection b(String str) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("HEAD");
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode == 200 || responseCode == 206) {
            return httpURLConnection;
        }
        throw new Exception("HTTP response not valid: " + responseCode);
    }

    private long c(WritableMap writableMap) {
        String string = writableMap.getString("Content-Length");
        if (string == null) {
            return 0L;
        }
        try {
            return Long.parseLong(string);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    private WritableMap d(URLConnection uRLConnection, Map<String, List<String>> map) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (String str : map.keySet()) {
            writableMapCreateMap.putString(str, uRLConnection.getHeaderField(str));
        }
        return writableMapCreateMap;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b call() {
        HttpURLConnection httpURLConnectionB = null;
        try {
            try {
                httpURLConnectionB = b(this.f917a.f23456u);
                WritableMap writableMapD = d(httpURLConnectionB, httpURLConnectionB.getHeaderFields());
                httpURLConnectionB.getInputStream().close();
                long jC = c(writableMapD);
                this.f918b.a(this.f917a.f23455q, writableMapD, jC);
                b bVar = new b(this.f917a.f23455q, writableMapD, jC);
                httpURLConnectionB.disconnect();
                return bVar;
            } catch (Exception e10) {
                throw new Exception(e10);
            }
        } catch (Throwable th) {
            if (httpURLConnectionB != null) {
                httpURLConnectionB.disconnect();
            }
            throw th;
        }
    }
}
