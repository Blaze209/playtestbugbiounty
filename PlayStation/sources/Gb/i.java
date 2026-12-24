package Gb;

import Ob.o;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: NpHttpUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class i {
    public static d a(String str, String str2) {
        return new d("Authorization", "Basic " + Base64.encodeToString((str + ":" + str2).getBytes(Charset.defaultCharset()), 2));
    }

    public static c b(HttpURLConnection httpURLConnection) {
        Hb.a aVar = new Hb.a(f(d(httpURLConnection)));
        aVar.c(httpURLConnection.getContentType());
        return aVar;
    }

    public static String c(List<Pair<String, String>> list, String str) throws UnsupportedEncodingException {
        StringBuilder sb2 = new StringBuilder();
        for (Pair<String, String> pair : list) {
            String strEncode = URLEncoder.encode((String) pair.first, str);
            Object obj = pair.second;
            String strEncode2 = obj == null ? "" : URLEncoder.encode((String) obj, str);
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append(strEncode);
            sb2.append("=");
            sb2.append(strEncode2);
        }
        return sb2.toString();
    }

    public static InputStream d(HttpURLConnection httpURLConnection) throws IOException {
        try {
            return httpURLConnection.getInputStream();
        } catch (IOException e10) {
            InputStream errorStream = httpURLConnection.getErrorStream();
            if (errorStream == null) {
                throw e10;
            }
            o.i("NpHttp", "Due to input stream is not available, use error stream instead.", new Object[0]);
            return errorStream;
        }
    }

    public static String e(c cVar) {
        String strB;
        if (cVar == null || (strB = cVar.b()) == null) {
            return null;
        }
        Matcher matcher = Pattern.compile("charset\\s*=\\s*\"?([^\\s;\"]*)", 2).matcher(strB);
        if (!matcher.find() || matcher.groupCount() <= 0) {
            return null;
        }
        return matcher.group(1);
    }

    public static byte[] f(InputStream inputStream) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Ob.i.b(inputStream, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } finally {
            Ob.i.a(inputStream);
        }
    }

    public static String g(c cVar) {
        return h(cVar.a(), e(cVar));
    }

    public static String h(InputStream inputStream, String str) throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            if (TextUtils.isEmpty(str)) {
                str = "ISO-8859-1";
            }
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, str));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        String string = sb2.toString();
                        Ob.i.a(bufferedReader2);
                        return string;
                    }
                    sb2.append(line);
                    sb2.append("\n");
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
                Ob.i.a(bufferedReader);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
