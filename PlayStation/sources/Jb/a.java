package Jb;

import android.text.TextUtils;
import android.util.Base64;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JWTObject.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f4459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONObject f4460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4461c;

    public static a b(String str) {
        String[] strArrSplit;
        try {
            if (TextUtils.isEmpty(str) || (strArrSplit = str.split("\\.")) == null || strArrSplit.length != 3) {
                return null;
            }
            a aVar = new a();
            aVar.f4459a = new JSONObject(new String(Base64.decode(strArrSplit[0], 0), Charset.defaultCharset()));
            aVar.f4460b = new JSONObject(new String(Base64.decode(strArrSplit[1], 0), Charset.defaultCharset()));
            aVar.f4461c = strArrSplit[2];
            return aVar;
        } catch (JSONException unused) {
            return null;
        }
    }

    public JSONObject a() {
        return this.f4460b;
    }
}
