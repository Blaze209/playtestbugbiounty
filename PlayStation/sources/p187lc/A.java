package p187lc;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PrefHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class A {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static A f39226g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f39227h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f39228i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f39229j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f39230k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f39231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferences.Editor f39232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JSONObject f39233c = new JSONObject();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final JSONObject f39234d = new JSONObject();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final JSONObject f39235e = new JSONObject();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final C2962k f39236f = new C2962k();

    private A(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("branch_referral_shared_pref", 0);
        this.f39231a = sharedPreferences;
        this.f39232b = sharedPreferences.edit();
    }

    public static A C(Context context) {
        if (f39226g == null) {
            f39226g = new A(context);
        }
        return f39226g;
    }

    private void c() {
        String strF = F();
        String strG = G();
        String strL = l();
        String strK = K();
        this.f39232b.clear();
        G0(strF);
        H0(strG);
        p0(strL);
        J0(strK);
        this.f39232b.apply();
    }

    private ArrayList<String> e(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, str.split(","));
        return arrayList;
    }

    static void f0(JSONObject jSONObject, C2962k c2962k) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, ConcurrentHashMap<String, String>> entry : c2962k.d().entrySet()) {
            JSONObject jSONObject3 = new JSONObject();
            for (Map.Entry<String, String> entry2 : entry.getValue().entrySet()) {
                jSONObject3.put(entry2.getKey(), entry2.getValue());
            }
            jSONObject2.put(entry.getKey(), jSONObject3);
        }
        jSONObject.put(v.PartnerData.d(), jSONObject2);
    }

    private ArrayList<String> g() {
        String strW = W("bnc_actions");
        return strW.equals("bnc_no_value") ? new ArrayList<>() : e(strW);
    }

    private String h0(ArrayList<String> arrayList) {
        Iterator<String> it = arrayList.iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + it.next() + ",";
        }
        return str.substring(0, str.length() - 1);
    }

    static void i0(String str) {
        f39227h = str;
    }

    private void l0(ArrayList<String> arrayList) {
        if (arrayList.size() == 0) {
            R0("bnc_actions", "bnc_no_value");
        } else {
            R0("bnc_actions", h0(arrayList));
        }
    }

    static String r() {
        return !TextUtils.isEmpty(f39228i) ? f39228i : "https://cdn.branch.io/";
    }

    public JSONObject A() {
        return this.f39234d;
    }

    public void A0(String str) {
        R0("bnc_initial_referrer", str);
    }

    public String B() {
        return W("bnc_install_params");
    }

    public void B0(String str) {
        R0("bnc_install_params", str);
    }

    public void C0(String str) {
        R0("bnc_install_referrer", str);
    }

    public int D(String str, int i10) {
        return this.f39231a.getInt(str, i10);
    }

    public void D0(String str, int i10) {
        this.f39232b.putInt(str, i10).apply();
    }

    public boolean E() {
        return p("bnc_is_meta_clickthrough");
    }

    public void E0(boolean z10) {
        t0("bnc_is_full_app_conversion", Boolean.valueOf(z10));
    }

    public String F() {
        return W("bnc_link_click_id");
    }

    public void F0(boolean z10) {
        t0("bnc_is_meta_clickthrough", Boolean.valueOf(z10));
    }

    public String G() {
        return W("bnc_link_click_identifier");
    }

    public void G0(String str) {
        R0("bnc_link_click_id", str);
    }

    public long H(String str) {
        return I(str, 0L);
    }

    public void H0(String str) {
        R0("bnc_link_click_identifier", str);
    }

    public long I(String str, long j10) {
        return this.f39231a.getLong(str, j10);
    }

    public void I0(String str, long j10) {
        this.f39232b.putLong(str, j10).apply();
    }

    public int J() {
        return D("bnc_no_connection_retry_max", 3);
    }

    public void J0(String str) {
        R0("bnc_push_identifier", str);
    }

    public String K() {
        return W("bnc_push_identifier");
    }

    public void K0(String str) {
        R0("bnc_randomized_bundle_token", str);
    }

    public String L() {
        String strW = W("bnc_randomized_bundle_token");
        return (TextUtils.isEmpty(strW) || strW.equals("bnc_no_value")) ? W("bnc_identity_id") : strW;
    }

    public void L0(String str) {
        R0("bnc_randomized_device_token", str);
    }

    public String M() {
        String strW = W("bnc_randomized_device_token");
        return (TextUtils.isEmpty(strW) || strW.equals("bnc_no_value")) ? W("bnc_device_fingerprint_id") : strW;
    }

    public void M0(String str) {
        R0("bnc_randomly_generated_uuid", str);
    }

    public String N() {
        return W("bnc_randomly_generated_uuid");
    }

    public void N0(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            R0("bnc_referringUrlQueryParameters", "bnc_no_value");
        } else {
            R0("bnc_referringUrlQueryParameters", jSONObject.toString());
        }
    }

    public String O() {
        String strW = W("bnc_gclid_json_object");
        if (strW.equals("bnc_no_value")) {
            return "bnc_no_value";
        }
        String string = null;
        try {
            JSONObject jSONObject = new JSONObject(strW);
            if (((Long) jSONObject.get("bnc_gclid_expiration_date")).longValue() - System.currentTimeMillis() > 0) {
                string = jSONObject.getString("bnc_gclid_value");
            } else {
                g0("bnc_gclid_json_object");
            }
        } catch (JSONException e10) {
            g0("bnc_gclid_json_object");
            e10.printStackTrace();
        }
        return string;
    }

    public void O0(String str, String str2) {
        if (str == null) {
            return;
        }
        if (this.f39233c.has(str) && str2 == null) {
            this.f39233c.remove(str);
        }
        try {
            this.f39233c.put(str, str2);
        } catch (JSONException unused) {
        }
    }

    public long P() {
        return I("bnc_gclid_expiration_window", 2592000000L);
    }

    public void P0(String str) {
        R0("bnc_session_id", str);
    }

    public JSONObject Q() {
        String strW = W("bnc_referringUrlQueryParameters");
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(strW) || "bnc_no_value".equals(strW)) {
            return jSONObject;
        }
        try {
            return new JSONObject(strW);
        } catch (JSONException e10) {
            C2961j.j("Unable to get URL query parameters as string: " + e10);
            return jSONObject;
        }
    }

    public void Q0(String str) {
        R0("bnc_session_params", str);
    }

    public JSONObject R() {
        return this.f39233c;
    }

    public void R0(String str, String str2) {
        this.f39232b.putString(str, str2).apply();
    }

    public int S() {
        return D("bnc_retry_count", 3);
    }

    public void S0(String str) {
        R0("bnc_user_url", str);
    }

    public int T() {
        return D("bnc_retry_interval", 1000);
    }

    public String U() {
        return W("bnc_session_id");
    }

    public String V() {
        return W("bnc_session_params");
    }

    public String W(String str) {
        return this.f39231a.getString(str, "bnc_no_value");
    }

    public int X() {
        return D("bnc_timeout", 5500) + D("bnc_connect_timeout", 10000);
    }

    public int Y() {
        return D("bnc_timeout", 5500);
    }

    public String Z() {
        return W("bnc_user_url");
    }

    void a(String str, String str2) {
        if (str == null) {
            return;
        }
        try {
            this.f39234d.putOpt(str, str2);
        } catch (JSONException e10) {
            C2961j.a(e10.getMessage());
        }
    }

    public boolean a0(String str) {
        return this.f39231a.contains(str);
    }

    public void b() {
        g0("bnc_gclid_json_object");
    }

    boolean b0() {
        return p("bnc_limit_facebook_tracking");
    }

    boolean c0() {
        return a0("bnc_dma_eea");
    }

    public void d() {
        for (String str : g()) {
            j0(str, 0);
            k0(str, 0);
        }
        l0(new ArrayList<>());
    }

    public boolean d0() {
        return p("bnc_is_full_app_conversion");
    }

    public void e0(JSONObject jSONObject) throws JSONException {
        f0(jSONObject, this.f39236f);
    }

    public String f() {
        if (URLUtil.isHttpsUrl(f39227h)) {
            return f39227h;
        }
        return f39229j ? "https://api3-eu.branch.io/" : "https://api2.branch.io/";
    }

    public void g0(String str) {
        this.f39232b.remove(str).apply();
    }

    public boolean h() {
        return p("bnc_ad_network_callouts_disabled");
    }

    boolean i() {
        return p("bnc_dma_ad_personalization");
    }

    boolean j() {
        return p("bnc_dma_ad_user_data");
    }

    public void j0(String str, int i10) {
        ArrayList<String> arrayListG = g();
        if (!arrayListG.contains(str)) {
            arrayListG.add(str);
            l0(arrayListG);
        }
        D0("bnc_total_base_" + str, i10);
    }

    public String k() {
        return W("bnc_anon_id");
    }

    public void k0(String str, int i10) {
        D0("bnc_balance_base_" + str, i10);
    }

    public String l() {
        return W("bnc_app_link");
    }

    public String m() {
        return W("bnc_google_play_install_referrer_extras");
    }

    void m0(boolean z10) {
        t0("bnc_dma_ad_personalization", Boolean.valueOf(z10));
    }

    public String n() {
        return W("bnc_app_store_source");
    }

    void n0(boolean z10) {
        t0("bnc_dma_ad_user_data", Boolean.valueOf(z10));
    }

    public String o() {
        return W("bnc_app_version");
    }

    public void o0(String str) {
        R0("bnc_anon_id", str);
    }

    public boolean p(String str) {
        return this.f39231a.getBoolean(str, false);
    }

    public void p0(String str) {
        R0("bnc_app_link", str);
    }

    public String q() {
        return W("bnc_branch_key");
    }

    public void q0(String str) {
        R0("bnc_google_play_install_referrer_extras", str);
    }

    public void r0(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        R0("bnc_app_store_source", str);
    }

    public int s() {
        return D("bnc_connect_timeout", 10000);
    }

    public void s0(String str) {
        R0("bnc_app_version", str);
    }

    boolean t() {
        return p("bnc_dma_eea");
    }

    public void t0(String str, Boolean bool) {
        this.f39232b.putBoolean(str, bool.booleanValue()).apply();
    }

    public String u() {
        return W("bnc_external_intent_extra");
    }

    public boolean u0(String str) {
        if (W("bnc_branch_key").equals(str)) {
            return false;
        }
        c();
        R0("bnc_branch_key", str);
        if (C2955d.V() == null) {
            return true;
        }
        C2955d.V().f39407i.clear();
        C2955d.V().f39406h.e();
        return true;
    }

    public String v() {
        return W("bnc_external_intent_uri");
    }

    void v0(boolean z10) {
        t0("bnc_dma_eea", Boolean.valueOf(z10));
    }

    public String w() {
        return W("bnc_google_search_install_identifier");
    }

    public void w0(String str) {
        R0("bnc_external_intent_extra", str);
    }

    public String x() {
        return W("bnc_identity");
    }

    public void x0(String str) {
        R0("bnc_external_intent_uri", str);
    }

    public String y() {
        return W("bnc_initial_referrer");
    }

    public void y0(String str) {
        R0("bnc_google_search_install_identifier", str);
    }

    String z(String str) {
        if (str == null) {
            return null;
        }
        try {
            return this.f39234d.get(str).toString();
        } catch (JSONException e10) {
            C2961j.a(e10.getMessage());
            return null;
        }
    }

    public void z0(String str) {
        R0("bnc_identity", str);
    }
}
