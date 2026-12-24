package Jb;

import android.net.Uri;
import android.os.Bundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: OAuthUriFragmentParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f4486a;

    public j(Uri uri) {
        Bundle bundle = new Bundle();
        this.f4486a = bundle;
        bundle.putAll(r(uri.getFragment()));
    }

    private static Bundle r(String str) {
        Bundle bundle = new Bundle();
        String[] strArrSplit = str.split("&");
        Pattern patternCompile = Pattern.compile("^(\\w+)=(.*)$");
        for (String str2 : strArrSplit) {
            Matcher matcher = patternCompile.matcher(str2);
            if (matcher.find()) {
                bundle.putString(matcher.group(1), matcher.group(2));
            }
        }
        return bundle;
    }

    @Override // Jb.f
    public String a() {
        return s("error");
    }

    @Override // Jb.f
    public int b() {
        return u("npsso_expires_in", -1);
    }

    @Override // Jb.f
    public String c(String str) {
        return v("error_description", str);
    }

    @Override // Jb.f
    public String d(String str) {
        return v("refresh_token", str);
    }

    @Override // Jb.f
    public String e() {
        return s("code");
    }

    @Override // Jb.f
    public int f(int i10) {
        try {
            return Integer.parseInt(v("refresh_token_expires_in", String.valueOf(i10)));
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    @Override // Jb.f
    public String g() {
        return s("cid");
    }

    @Override // Jb.f
    public int getErrorCode() throws Kb.e {
        try {
            return Integer.parseInt(s("error_code"));
        } catch (NumberFormatException e10) {
            throw new Kb.e(e10);
        }
    }

    @Override // Jb.f
    public String h() {
        return v("id_token", null);
    }

    @Override // Jb.f
    public String i() {
        return s("scope");
    }

    @Override // Jb.f
    public boolean j() {
        return t("pdr_error_code");
    }

    @Override // Jb.f
    public String k() {
        return s("access_token");
    }

    @Override // Jb.f
    public String l() {
        return v("npsso", null);
    }

    @Override // Jb.f
    public boolean m() {
        return t("error") || j();
    }

    @Override // Jb.f
    public boolean n() {
        return t("error_code");
    }

    @Override // Jb.f
    public String o() {
        return s("token_type");
    }

    @Override // Jb.f
    public int p() throws Kb.e {
        try {
            return Integer.parseInt(s("pdr_error_code"));
        } catch (NumberFormatException e10) {
            throw new Kb.e(e10);
        }
    }

    @Override // Jb.f
    public int q() throws Kb.e {
        try {
            return Integer.parseInt(s("expires_in"));
        } catch (NumberFormatException e10) {
            throw new Kb.e(e10);
        }
    }

    public String s(String str) throws Kb.e {
        if (this.f4486a.containsKey(str)) {
            return this.f4486a.getString(str);
        }
        throw new Kb.e(str);
    }

    public boolean t(String str) {
        return this.f4486a.containsKey(str);
    }

    public int u(String str, int i10) {
        return this.f4486a.getInt(str, i10);
    }

    public String v(String str, String str2) {
        return this.f4486a.getString(str, str2);
    }
}
