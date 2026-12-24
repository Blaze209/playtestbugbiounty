package p396zb;

import Jb.h;
import Ob.b;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: AuthTokenResponse.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h.a<c> f50763b = new a();

    @Override // p396zb.h
    public Bundle d() {
        Bundle bundleD = super.d();
        bundleD.putBoolean("booleanResult", true);
        bundleD.putString("authtoken", l());
        bundleD.putString("dfg", z());
        bundleD.putLong("SRQ", p().longValue());
        bundleD.putString("pl1", n());
        bundleD.putString("authAccount", t());
        String strR = r();
        if (!TextUtils.isEmpty(strR)) {
            bundleD.putString("V4e", strR);
        }
        String strX = x();
        if (!TextUtils.isEmpty(strX)) {
            bundleD.putString("adh", strX);
        }
        if (TextUtils.isEmpty(v())) {
            bundleD.putBoolean("ROT", false);
        } else {
            bundleD.putBoolean("ROT", true);
        }
        HashMap<String, Object> mapY = y();
        if (mapY != null) {
            bundleD.putBundle("XA2", b.b(mapY));
        }
        return bundleD;
    }

    public void f(h hVar) {
        if (hVar != null) {
            i(hVar.f4472a);
            s(hVar.f4473b);
            q(hVar.f4482k);
            w(hVar.f4474c);
            u(hVar.f4475d);
            g(hVar.f4476e);
            h(hVar.f4477f);
            m(hVar.f4478g);
            return;
        }
        i(null);
        q(null);
        s(null);
        w(null);
        u(null);
        g(null);
        h(null);
        m(null);
    }

    protected void g(Integer num) {
        e("K8L", num);
    }

    protected void h(Long l10) {
        e("ux7", l10);
    }

    protected void i(String str) {
        e("xSx", str);
    }

    protected void j(HashMap<String, ArrayList<Object>> map) {
        e("0bk", map);
    }

    public void k(String str) {
        e("5Xn", str);
    }

    protected String l() {
        return (String) b("xSx", null);
    }

    protected void m(String str) {
        e("KUI", str);
    }

    public String n() {
        return (String) b("5Xn", null);
    }

    public void o(String str) {
        e("4pC", str);
    }

    protected Long p() {
        return (Long) b("ux7", null);
    }

    protected void q(String str) {
        e("npsso", str);
    }

    protected String r() {
        return (String) b("KUI", null);
    }

    protected void s(String str) {
        e("Uab", str);
    }

    public String t() {
        return (String) b("4pC", null);
    }

    protected void u(String str) {
        e("w5r", str);
    }

    protected String v() {
        return (String) b("npsso", null);
    }

    protected void w(String str) {
        e("rA2", str);
    }

    protected String x() {
        return (String) b("Uab", null);
    }

    protected HashMap<String, Object> y() {
        return (HashMap) b("0bk", null);
    }

    protected String z() {
        return (String) b("rA2", null);
    }
}
