package p047cb;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ResponseCreator.java */
/* JADX INFO: loaded from: classes2.dex */
class g {
    static e a(HttpURLConnection httpURLConnection) throws IOException {
        URL url = httpURLConnection.getURL();
        String requestMethod = httpURLConnection.getRequestMethod();
        int responseCode = httpURLConnection.getResponseCode();
        InputStream errorStream = httpURLConnection.getErrorStream();
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        return errorStream != null ? new e(url, requestMethod, responseCode, headerFields, null, b(errorStream)) : new e(url, requestMethod, responseCode, headerFields, b(httpURLConnection.getInputStream()), null);
    }

    private static String b(InputStream inputStream) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        try {
            String property = System.getProperty("line.separator");
            String line = bufferedReader.readLine();
            if (line != null && line.length() != 0) {
                sb2.append(line);
                while (true) {
                    String line2 = bufferedReader.readLine();
                    if (line2 == null) {
                        bufferedReader.close();
                        return sb2.toString();
                    }
                    sb2.append(property);
                    sb2.append(line2);
                }
            }
            bufferedReader.close();
            return "";
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }
}
