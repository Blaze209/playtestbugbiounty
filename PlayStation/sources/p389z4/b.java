package p389z4;

import A4.a;
import android.os.AsyncTask;
import android.util.Base64;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import p374y4.e;

/* JADX INFO: compiled from: BackgroundReporterTask.java */
/* JADX INFO: loaded from: classes.dex */
class b extends AsyncTask<Object, Void, Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SSLSocketFactory f50625a = b();

    b() {
    }

    private static SSLSocketFactory b() {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            if (sSLContext == null) {
                throw new IllegalStateException("Should never happen");
            }
            try {
                sSLContext.init(null, new TrustManager[]{e.a()}, null);
                return sSLContext.getSocketFactory();
            } catch (KeyManagementException unused) {
                throw new IllegalStateException("Should never happen");
            }
        } catch (NoSuchAlgorithmException unused2) {
            throw new IllegalStateException("Should never happen");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Integer doInBackground(Object... objArr) throws Throwable {
        HttpURLConnection httpURLConnection;
        c cVar = (c) objArr[0];
        HttpURLConnection httpURLConnection2 = null;
        Integer numValueOf = null;
        for (int i10 = 1; i10 < objArr.length; i10++) {
            URL url = (URL) objArr[i10];
            try {
                httpURLConnection = (HttpURLConnection) url.openConnection();
                try {
                    try {
                        httpURLConnection.setRequestMethod("POST");
                        httpURLConnection.setRequestProperty("Content-Type", "application/json");
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setChunkedStreamingMode(0);
                        if (url.getUserInfo() != null) {
                            httpURLConnection.setRequestProperty("Authorization", "Basic " + new String(Base64.encode(url.getUserInfo().getBytes(), 0)));
                        }
                        if (httpURLConnection instanceof HttpsURLConnection) {
                            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(f50625a);
                        }
                        httpURLConnection.connect();
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                        bufferedOutputStream.write(cVar.f().toString().getBytes("UTF-8"));
                        bufferedOutputStream.flush();
                        bufferedOutputStream.close();
                        numValueOf = Integer.valueOf(httpURLConnection.getResponseCode());
                    } catch (IOException e10) {
                        e = e10;
                        a.a("Background upload - task completed with error:" + e.getMessage());
                        if (httpURLConnection != null) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection2 = httpURLConnection;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
                httpURLConnection = null;
            } catch (Throwable th2) {
                th = th2;
            }
            httpURLConnection.disconnect();
        }
        return numValueOf;
    }
}
