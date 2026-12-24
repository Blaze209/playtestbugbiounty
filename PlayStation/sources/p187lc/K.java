package p187lc;

import org.json.JSONObject;

/* JADX INFO: compiled from: ServerResponse.java */
/* JADX INFO: loaded from: classes2.dex */
public class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f39286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f39287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f39288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f39289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f39290e;

    public K(String str, int i10, String str2, String str3) {
        this.f39287b = str;
        this.f39286a = i10;
        this.f39289d = str2;
        this.f39290e = str3;
    }

    public String a() {
        try {
            JSONObject jSONObjectC = c();
            if (jSONObjectC == null || !jSONObjectC.has("error") || !jSONObjectC.getJSONObject("error").has("message")) {
                return "";
            }
            String string = jSONObjectC.getJSONObject("error").getString("message");
            if (string == null || string.trim().length() <= 0) {
                return string;
            }
            return string + ".";
        } catch (Exception e10) {
            C2961j.j("Caught Exception " + e10.getMessage());
            return "";
        }
    }

    public String b() {
        return this.f39290e;
    }

    public JSONObject c() {
        Object obj = this.f39288c;
        return obj instanceof JSONObject ? (JSONObject) obj : new JSONObject();
    }

    public int d() {
        return this.f39286a;
    }

    public void e(Object obj) {
        this.f39288c = obj;
    }
}
