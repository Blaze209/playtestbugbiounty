package p047cb;

import android.net.Uri;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import p031bb.e;

/* JADX INFO: compiled from: RequestProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
class f {

    /* JADX INFO: compiled from: RequestProcessor.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22812a;

        static {
            int[] iArr = new int[c.a.values().length];
            f22812a = iArr;
            try {
                iArr[c.a.ACCESS_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22812a[c.a.AUTHORIZATION_CODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22812a[c.a.NP_TITLE_TOKEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static void a(Uri.Builder builder, Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (String str : map.keySet()) {
            builder.appendQueryParameter(str, map.get(str));
        }
    }

    static Uri.Builder b(String str, String str2) {
        String str3;
        if (str2.startsWith("/")) {
            str3 = str + str2.substring(1);
        } else {
            str3 = str + str2;
        }
        return Uri.parse(str3).buildUpon();
    }

    static e c(URL url, e.a aVar, c.a aVar2, p031bb.a aVar3) {
        return d(url, aVar, aVar2, aVar3, -1, -1);
    }

    static e d(URL url, e.a aVar, c.a aVar2, p031bb.a aVar3, int i10, int i11) throws Throwable {
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
            try {
                httpURLConnection2.setRequestMethod("GET");
                if (i10 >= 0) {
                    httpURLConnection2.setConnectTimeout(i10);
                }
                if (i11 >= 0) {
                    httpURLConnection2.setReadTimeout(i11);
                }
                if (!(httpURLConnection2 instanceof HttpsURLConnection)) {
                    throw new IOException("Cleartext HTTP traffic is not permitted");
                }
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection2;
                f(httpsURLConnection, aVar2, aVar3);
                if (aVar != null) {
                    httpsURLConnection.setSSLSocketFactory(aVar.a(url.getHost()));
                }
                httpURLConnection2.connect();
                e eVarA = g.a(httpURLConnection2);
                httpURLConnection2.disconnect();
                return eVarA;
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    static e e(String str, e.a aVar, c cVar, p031bb.a aVar2, int i10, int i11) throws Throwable {
        Uri.Builder builderB = b(str, cVar.e());
        a(builderB, cVar.i());
        a(builderB, cVar.f());
        c.b bVarH = cVar.h();
        HttpURLConnection httpURLConnection = null;
        try {
            URL url = new URL(builderB.build().toString());
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
            try {
                if (!(httpURLConnection2 instanceof HttpsURLConnection)) {
                    throw new IOException("Cleartext HTTP traffic is not permitted");
                }
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection2;
                f(httpsURLConnection, cVar.b(), aVar2);
                if (aVar != null) {
                    httpsURLConnection.setSSLSocketFactory(aVar.a(url.getHost()));
                }
                Map<String, String> mapG = cVar.g();
                if (mapG != null && !mapG.isEmpty()) {
                    for (String str2 : mapG.keySet()) {
                        httpURLConnection2.setRequestProperty(str2, mapG.get(str2));
                    }
                }
                httpURLConnection2.setRequestMethod(bVarH.name());
                if (cVar.k()) {
                    httpURLConnection2.setDoOutput(true);
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(httpURLConnection2.getOutputStream()));
                    try {
                        bufferedWriter.write(cVar.c());
                        bufferedWriter.flush();
                        bufferedWriter.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            try {
                                bufferedWriter.close();
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                }
                if (i10 >= 0) {
                    httpURLConnection2.setConnectTimeout(i10);
                }
                if (i11 >= 0) {
                    httpURLConnection2.setReadTimeout(i11);
                }
                httpURLConnection2.connect();
                e eVarA = g.a(httpURLConnection2);
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                return eVarA;
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = httpURLConnection2;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    private static void f(HttpsURLConnection httpsURLConnection, c.a aVar, p031bb.a aVar2) {
        int i10 = a.f22812a[aVar.ordinal()];
        if (i10 == 1) {
            httpsURLConnection.setRequestProperty("Authorization", "Bearer " + aVar2.a().get());
            return;
        }
        if (i10 == 2) {
            httpsURLConnection.setRequestProperty("X-NP-GRANT-CODE", aVar2.b().get());
        } else {
            if (i10 != 3) {
                return;
            }
            httpsURLConnection.setRequestProperty("X-NP-TITLE-TOKEN", aVar2.c().get());
        }
    }
}
