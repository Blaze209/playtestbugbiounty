package Jb;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: compiled from: OAuthUriQueryParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f4487a;

    public k(Uri uri) {
        this.f4487a = uri;
    }

    @Override // Jb.f
    public String a() {
        return r("error");
    }

    @Override // Jb.f
    public int b() {
        return -1;
    }

    @Override // Jb.f
    public String c(String str) {
        return t("error_description", str);
    }

    @Override // Jb.f
    public String d(String str) {
        return t("refresh_token", str);
    }

    @Override // Jb.f
    public String e() {
        return r("code");
    }

    @Override // Jb.f
    public int f(int i10) {
        try {
            return Integer.parseInt(t("refresh_token_expires_in", String.valueOf(i10)));
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    @Override // Jb.f
    public String g() {
        return r("cid");
    }

    @Override // Jb.f
    public int getErrorCode() throws Kb.e {
        try {
            return Integer.parseInt(r("error_code"));
        } catch (NumberFormatException unused) {
            throw new Kb.e();
        }
    }

    @Override // Jb.f
    public String h() {
        return t("id_token", null);
    }

    @Override // Jb.f
    public String i() {
        return r("scope");
    }

    @Override // Jb.f
    public boolean j() {
        return s("pdr_error_code");
    }

    @Override // Jb.f
    public String k() {
        return r("access_token");
    }

    @Override // Jb.f
    public String l() {
        return t("npsso", null);
    }

    @Override // Jb.f
    public boolean m() {
        return s("error") || j();
    }

    @Override // Jb.f
    public boolean n() {
        return s("error_code");
    }

    @Override // Jb.f
    public String o() {
        return r("token_type");
    }

    @Override // Jb.f
    public int p() throws Kb.e {
        try {
            return Integer.parseInt(r("pdr_error_code"));
        } catch (NumberFormatException unused) {
            throw new Kb.e();
        }
    }

    @Override // Jb.f
    public int q() throws Kb.e {
        try {
            return Integer.parseInt(r("expires_in"));
        } catch (NumberFormatException unused) {
            throw new Kb.e();
        }
    }

    public String r(String str) throws Kb.e {
        if (s(str)) {
            String queryParameter = this.f4487a.getQueryParameter(str);
            if (!TextUtils.isEmpty(queryParameter)) {
                return queryParameter;
            }
        }
        throw new Kb.e();
    }

    public boolean s(String str) {
        return this.f4487a.getQueryParameterNames().contains(str);
    }

    public String t(String str, String str2) {
        if (s(str)) {
            String queryParameter = this.f4487a.getQueryParameter(str);
            if (!TextUtils.isEmpty(queryParameter)) {
                return queryParameter;
            }
        }
        return str2;
    }
}
