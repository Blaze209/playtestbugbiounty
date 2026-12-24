package H3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: DefaultLottieFetchResult.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final HttpURLConnection f3494q;

    public a(HttpURLConnection httpURLConnection) {
        this.f3494q = httpURLConnection;
    }

    private String b(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                    sb2.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        }
        bufferedReader.close();
        return sb2.toString();
    }

    @Override // H3.d
    public String C0() {
        try {
            if (h1()) {
                return null;
            }
            return "Unable to fetch " + this.f3494q.getURL() + ". Failed with " + this.f3494q.getResponseCode() + "\n" + b(this.f3494q);
        } catch (IOException e10) {
            K3.d.d("get error failed ", e10);
            return e10.getMessage();
        }
    }

    @Override // H3.d
    public InputStream J0() {
        return this.f3494q.getInputStream();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f3494q.disconnect();
    }

    @Override // H3.d
    public boolean h1() {
        try {
            return this.f3494q.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // H3.d
    public String z0() {
        return this.f3494q.getContentType();
    }
}
