package Jb;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OAuthJsonParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JSONObject f4470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4471b;

    public e(JSONObject jSONObject) {
        this.f4470a = jSONObject;
    }

    @Override // Jb.f
    public String a() {
        return (String) r("error");
    }

    @Override // Jb.f
    public int b() {
        return ((Integer) t("npsso_expires_in", -1)).intValue();
    }

    @Override // Jb.f
    public String c(String str) {
        return (String) t("error_description", str);
    }

    @Override // Jb.f
    public String d(String str) {
        return (String) t("refresh_token", str);
    }

    @Override // Jb.f
    public String e() {
        return (String) r("code");
    }

    @Override // Jb.f
    public int f(int i10) {
        return ((Integer) t("refresh_token_expires_in", Integer.valueOf(i10))).intValue();
    }

    @Override // Jb.f
    public String g() {
        return this.f4471b;
    }

    @Override // Jb.f
    public int getErrorCode() {
        return ((Integer) r("error_code")).intValue();
    }

    @Override // Jb.f
    public String h() {
        return (String) t("id_token", null);
    }

    @Override // Jb.f
    public String i() {
        return (String) r("scope");
    }

    @Override // Jb.f
    public boolean j() {
        if (!s("pdr_error_code")) {
            return false;
        }
        try {
            return r("pdr_error_code") instanceof Integer;
        } catch (Kb.e unused) {
            return false;
        }
    }

    @Override // Jb.f
    public String k() {
        return (String) r("access_token");
    }

    @Override // Jb.f
    public String l() {
        return (String) t("npsso", null);
    }

    @Override // Jb.f
    public boolean m() {
        return s("error") || j();
    }

    @Override // Jb.f
    public boolean n() {
        if (!s("error_code")) {
            return false;
        }
        try {
            return r("error_code") instanceof Integer;
        } catch (Kb.e unused) {
            return false;
        }
    }

    @Override // Jb.f
    public String o() {
        return (String) r("token_type");
    }

    @Override // Jb.f
    public int p() {
        return ((Integer) r("pdr_error_code")).intValue();
    }

    @Override // Jb.f
    public int q() {
        return ((Integer) r("expires_in")).intValue();
    }

    public <V> V r(String str) throws Kb.e {
        try {
            return (V) this.f4470a.get(str);
        } catch (ClassCastException | JSONException e10) {
            throw new Kb.e(e10);
        }
    }

    public boolean s(String str) {
        return this.f4470a.has(str);
    }

    public <V> V t(String str, V v10) {
        try {
            if (!this.f4470a.isNull(str)) {
                return (V) this.f4470a.opt(str);
            }
        } catch (ClassCastException unused) {
        }
        return v10;
    }

    public e(JSONObject jSONObject, String str) {
        this(jSONObject);
        this.f4471b = str;
    }

    public e(String str, String str2) throws Kb.e {
        try {
            this.f4470a = new JSONObject(str);
            this.f4471b = str2;
        } catch (JSONException e10) {
            throw new Kb.e(e10);
        }
    }
}
