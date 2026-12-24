package Ob;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.SimpleTimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SharedCookieUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Long f6689a = 34560000000L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Long f6690b = Long.valueOf(new Date().getTime() + 34560000000L);

    private static String a(long j10) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("d MMM yyyy HH:mm:ss 'GMT'");
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "GMT"));
        return simpleDateFormat.format(new Date(j10));
    }

    private static String b(String str) {
        return String.format("npsso=%s", str);
    }

    private static HashMap<String, Object> c(String str, Long l10) {
        String[] strArrSplit = str.split("=");
        HashMap<String, Object> map = new HashMap<>();
        if (strArrSplit.length == 2) {
            map.put(strArrSplit[0].trim(), d(strArrSplit[1].trim(), true, l10));
        }
        return map;
    }

    private static HashMap<String, Object> d(String str, boolean z10, Long l10) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("fqt", str);
        map.put("3GB", Boolean.valueOf(z10));
        if (l10 != null) {
            map.put("xUe", l10);
        }
        return map;
    }

    public static void e(Bundle bundle, Pb.f fVar) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Bundle bundle2 = bundle.getBundle(str);
            if (bundle2 != null) {
                ArrayList arrayList = new ArrayList();
                for (String str2 : bundle2.keySet()) {
                    Bundle bundle3 = bundle2.getBundle(str2);
                    if (bundle3 != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str2);
                        sb2.append("=");
                        sb2.append(bundle3.getString("fqt"));
                        long j10 = bundle3.getLong("xUe", -1L);
                        if (j10 > 0) {
                            sb2.append("; expires=");
                            sb2.append(a(j10));
                        }
                        if (bundle3.getBoolean("3GB", false)) {
                            sb2.append("; secure");
                        }
                        if (str2.equals("dars")) {
                            sb2.append("; HttpOnly");
                        }
                        arrayList.add(sb2.toString());
                    }
                }
                if (arrayList.size() > 0) {
                    map.put(str, arrayList);
                }
            }
        }
        fVar.g(map).h();
    }

    public static JSONObject f(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Object obj = str;
        if (str == null) {
            obj = JSONObject.NULL;
        }
        jSONObject.put("authResponse", obj);
        return jSONObject;
    }

    public static JSONObject g(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("npsso", str != null ? str : JSONObject.NULL);
        Object obj = str2;
        if (str2 == null) {
            obj = JSONObject.NULL;
        }
        jSONObject.put("dars", obj);
        JSONObject jSONObject2 = new JSONObject();
        Object obj2 = str;
        if (str == null) {
            obj2 = JSONObject.NULL;
        }
        jSONObject2.put("authResponse", obj2);
        jSONObject2.put("ssoTokenWithDARS", jSONObject);
        return jSONObject2;
    }

    public static HashMap<String, ArrayList<Object>> h(Uri uri, String str, Long l10, String str2, Long l11) {
        HashMap<String, ArrayList<Object>> map = new HashMap<>();
        ArrayList<Object> arrayList = new ArrayList<>();
        String strU = TextUtils.isEmpty(str2) ? Lb.k.u(str, "npsso") : b(str2);
        if (l11 != null) {
            l10 = l11;
        }
        if (!TextUtils.isEmpty(strU)) {
            arrayList.add(c(strU, l10));
        }
        String strU2 = Lb.k.u(str, "dars");
        if (!TextUtils.isEmpty(strU2)) {
            arrayList.add(c(strU2, f6690b));
        }
        map.put(uri.toString(), arrayList);
        return map;
    }
}
