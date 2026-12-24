package p396zb;

import android.os.Bundle;

/* JADX INFO: compiled from: AuthorizationResponse.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h.a<d> f50764b = new a();

    @Override // p396zb.h
    public Bundle d() {
        Bundle bundleD = super.d();
        bundleD.putBoolean("booleanResult", true);
        bundleD.putString("3Rc", h());
        bundleD.putString("V4e", l());
        bundleD.putString("nzD", m());
        bundleD.putString("Dsn", j());
        return bundleD;
    }

    public void f(String str) {
        e("APz", str);
    }

    public void g(String str) {
        e("vxr", str);
    }

    public String h() {
        return (String) b("APz", null);
    }

    public void i(String str) {
        e("KUI", str);
    }

    public String j() {
        return (String) b("vxr", null);
    }

    public void k(String str) {
        e("hB7", str);
    }

    public String l() {
        return (String) b("KUI", null);
    }

    public String m() {
        return (String) b("hB7", null);
    }
}
