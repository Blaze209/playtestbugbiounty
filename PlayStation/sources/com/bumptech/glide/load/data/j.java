package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: compiled from: HttpUrlFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements d<InputStream> {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final b f23343z = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p056d4.g f23344q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f23345u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final b f23346v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private HttpURLConnection f23347w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private InputStream f23348x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile boolean f23349y;

    /* JADX INFO: compiled from: HttpUrlFetcher.java */
    private static class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.data.j.b
        public HttpURLConnection a(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* JADX INFO: compiled from: HttpUrlFetcher.java */
    interface b {
        HttpURLConnection a(URL url);
    }

    public j(p056d4.g gVar, int i10) {
        this(gVar, i10, f23343z);
    }

    private HttpURLConnection c(URL url, Map<String, String> map) throws X3.e {
        try {
            HttpURLConnection httpURLConnectionA = this.f23346v.a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionA.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionA.setConnectTimeout(this.f23345u);
            httpURLConnectionA.setReadTimeout(this.f23345u);
            httpURLConnectionA.setUseCaches(false);
            httpURLConnectionA.setDoInput(true);
            httpURLConnectionA.setInstanceFollowRedirects(false);
            return httpURLConnectionA;
        } catch (IOException e10) {
            throw new X3.e("URL.openConnection threw", 0, e10);
        }
    }

    private static int f(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e10) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e10);
            return -1;
        }
    }

    private InputStream g(HttpURLConnection httpURLConnection) throws X3.e {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f23348x = p284s4.c.c(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.f23348x = httpURLConnection.getInputStream();
            }
            return this.f23348x;
        } catch (IOException e10) {
            throw new X3.e("Failed to obtain InputStream", f(httpURLConnection), e10);
        }
    }

    private static boolean h(int i10) {
        return i10 / 100 == 2;
    }

    private static boolean i(int i10) {
        return i10 / 100 == 3;
    }

    private InputStream j(URL url, int i10, URL url2, Map<String, String> map) throws X3.e {
        if (i10 >= 5) {
            throw new X3.e("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new X3.e("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionC = c(url, map);
        this.f23347w = httpURLConnectionC;
        try {
            httpURLConnectionC.connect();
            this.f23348x = this.f23347w.getInputStream();
            if (this.f23349y) {
                return null;
            }
            int iF = f(this.f23347w);
            if (h(iF)) {
                return g(this.f23347w);
            }
            if (!i(iF)) {
                if (iF == -1) {
                    throw new X3.e(iF);
                }
                try {
                    throw new X3.e(this.f23347w.getResponseMessage(), iF);
                } catch (IOException e10) {
                    throw new X3.e("Failed to get a response message", iF, e10);
                }
            }
            String headerField = this.f23347w.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new X3.e("Received empty or null redirect url", iF);
            }
            try {
                URL url3 = new URL(url, headerField);
                b();
                return j(url3, i10 + 1, url, map);
            } catch (MalformedURLException e11) {
                throw new X3.e("Bad redirect url: " + headerField, iF, e11);
            }
        } catch (IOException e12) {
            throw new X3.e("Failed to connect or obtain data", f(this.f23347w), e12);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        InputStream inputStream = this.f23348x;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f23347w;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f23347w = null;
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        this.f23349y = true;
    }

    @Override // com.bumptech.glide.load.data.d
    public X3.a d() {
        return X3.a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public void e(com.bumptech.glide.h hVar, d.a<? super InputStream> aVar) {
        StringBuilder sb2;
        long jB = p284s4.f.b();
        try {
            aVar.f(j(this.f23344q.i(), 0, null, this.f23344q.e()));
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb2 = new StringBuilder();
                sb2.append("Finished http url fetcher fetch in ");
                sb2.append(p284s4.f.a(jB));
                String string = sb2.toString();
            }
        } catch (IOException e10) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e10);
            }
            aVar.c(e10);
            if (!Log.isLoggable("HttpUrlFetcher", 2)) {
            } else {
                sb2 = new StringBuilder();
            }
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + p284s4.f.a(jB));
            }
        }
    }

    j(p056d4.g gVar, int i10, b bVar) {
        this.f23344q = gVar;
        this.f23345u = i10;
        this.f23346v = bVar;
    }
}
