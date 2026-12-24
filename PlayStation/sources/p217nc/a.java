package p217nc;

import android.text.TextUtils;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p187lc.C2955d;
import p187lc.C2961j;
import p187lc.K;
import p187lc.v;

/* JADX INFO: compiled from: BranchRemoteInterface.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: nc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BranchRemoteInterface.java */
    public static class C0458a extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f40905q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private String f40906u;

        public C0458a(int i10, String str) {
            this.f40905q = i10;
            this.f40906u = str;
        }
    }

    /* JADX INFO: compiled from: BranchRemoteInterface.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f40907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f40908b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f40909c;

        public b(String str, int i10) {
            this.f40907a = str;
            this.f40908b = i10;
        }
    }

    private boolean a(JSONObject jSONObject, String str) {
        try {
            if (!jSONObject.has(v.UserData.d())) {
                jSONObject.put(v.SDK.d(), "android" + C2955d.c0());
            }
            if (str.equals("bnc_no_value")) {
                return false;
            }
            jSONObject.put(v.BranchKey.d(), str);
            return true;
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
            return false;
        }
    }

    private String b(JSONObject jSONObject) {
        JSONArray jSONArrayNames;
        StringBuilder sb2 = new StringBuilder();
        if (jSONObject != null && (jSONArrayNames = jSONObject.names()) != null) {
            int length = jSONArrayNames.length();
            boolean z10 = true;
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    String string = jSONArrayNames.getString(i10);
                    if (z10) {
                        sb2.append("?");
                        z10 = false;
                    } else {
                        sb2.append("&");
                    }
                    String string2 = jSONObject.getString(string);
                    sb2.append(string);
                    sb2.append("=");
                    sb2.append(string2);
                } catch (JSONException e10) {
                    C2961j.j("Caught JSONException " + e10.getMessage());
                    return null;
                }
            }
        }
        return sb2.toString();
    }

    private K g(b bVar, String str, String str2) {
        String str3 = bVar.f40907a;
        int i10 = bVar.f40908b;
        K k10 = new K(str, i10, str2, "");
        if (TextUtils.isEmpty(str2)) {
            C2961j.i(String.format("returned %s", str3));
        } else {
            C2961j.i(String.format(Locale.getDefault(), "Server returned: [%s] Status: [%d]; Data: %s", str2, Integer.valueOf(i10), str3));
        }
        if (str3 != null) {
            try {
                try {
                    k10.e(new JSONObject(str3));
                } catch (JSONException unused) {
                    k10.e(new JSONArray(str3));
                }
            } catch (JSONException e10) {
                if (str.contains(v.QRCodeTag.d())) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(v.QRCodeResponseString.d(), str3);
                        k10.e(jSONObject);
                    } catch (JSONException e11) {
                        C2961j.j("Caught JSONException " + e11.getMessage());
                    }
                } else {
                    C2961j.j("Caught JSONException " + e10.getMessage());
                }
            }
        }
        return k10;
    }

    public abstract b c(String str);

    public abstract b d(String str, JSONObject jSONObject);

    public final K e(String str, JSONObject jSONObject, String str2, String str3) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (!a(jSONObject, str3)) {
            return new K(str2, -114, "", "");
        }
        String str4 = str + b(jSONObject);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2961j.i("getting " + str4);
        try {
            b bVarC = c(str4);
            return g(bVarC, str2, bVarC.f40909c);
        } catch (C0458a e10) {
            return new K(str2, e10.f40905q, "", e10.f40906u);
        } finally {
            if (C2955d.V() != null) {
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                C2955d.V().f39406h.b(str2 + "-" + v.Branch_Round_Trip_Time.d(), String.valueOf(iCurrentTimeMillis));
            }
        }
    }

    public final K f(JSONObject jSONObject, String str, String str2, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (!a(jSONObject, str3)) {
            return new K(str2, -114, "", "");
        }
        C2961j.i("posting to " + str);
        C2961j.i("Post value = " + jSONObject.toString());
        try {
            b bVarD = d(str, jSONObject);
            return g(bVarD, str2, bVarD.f40909c);
        } catch (C0458a e10) {
            return new K(str2, e10.f40905q, "", e10.f40906u);
        } finally {
            if (C2955d.V() != null) {
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                C2955d.V().f39406h.b(str2 + "-" + v.Branch_Round_Trip_Time.d(), String.valueOf(iCurrentTimeMillis));
            }
        }
    }
}
