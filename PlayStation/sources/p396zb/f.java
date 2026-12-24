package p396zb;

import android.os.Bundle;

/* JADX INFO: compiled from: ErrorResponse.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h.a<f> f50766b = new a();

    @Override // p396zb.h
    public Bundle d() {
        Bundle bundleD = super.d();
        bundleD.putBoolean("booleanResult", false);
        bundleD.putString("errorMessage", q());
        int iO = o();
        if (iO > 0) {
            bundleD.putInt("errorCode", iO);
        }
        Integer numU = u();
        if (numU != null) {
            bundleD.putInt("Lqz", numU.intValue());
        }
        String strT = t();
        if (strT != null) {
            bundleD.putString("RhP", strT);
        }
        String strV = v();
        if (strV != null) {
            bundleD.putString("pob", strV);
        }
        String strM = m();
        if (strM != null) {
            bundleD.putString("Dsn", strM);
        }
        Integer numW = w();
        if (numW != null) {
            bundleD.putInt("ndb", numW.intValue());
        }
        String strS = s();
        if (strS != null) {
            bundleD.putString("mzX", strS);
        }
        String strR = r();
        if (strR != null) {
            bundleD.putString("PeS", strR);
        }
        return bundleD;
    }

    public void f(Integer num) {
        e("jb4", num);
    }

    public void g(String str) {
        e("Cjc", str);
    }

    public void h(boolean z10) {
        e("l9X", Boolean.valueOf(z10));
    }

    public void i(int i10) {
        e("EQf", Integer.valueOf(i10));
    }

    public void j(Integer num) {
        e("dNd", num);
    }

    public void k(String str) {
        e("OAn", str);
    }

    public void l(boolean z10) {
        e("nha", Boolean.valueOf(z10));
    }

    public String m() {
        return (String) b("Cjc", null);
    }

    public void n(String str) {
        e("FhE", str);
    }

    public int o() {
        return ((Integer) b("EQf", 0)).intValue();
    }

    public void p(String str) {
        e("NsG", str);
    }

    public String q() {
        return (String) b("xPF", null);
    }

    public String r() {
        return (String) b("pEs", null);
    }

    public String s() {
        return (String) b("OAn", null);
    }

    public String t() {
        return (String) b("FhE", null);
    }

    public Integer u() {
        return (Integer) b("jb4", null);
    }

    public String v() {
        return (String) b("NsG", null);
    }

    public Integer w() {
        return (Integer) b("dNd", null);
    }
}
