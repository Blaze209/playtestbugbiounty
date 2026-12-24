package p396zb;

import android.os.Bundle;

/* JADX INFO: compiled from: StoredSsoTokenResponse.java */
/* JADX INFO: loaded from: classes2.dex */
public class k extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h.a<k> f50771b = new a();

    @Override // p396zb.h
    public Bundle d() {
        Bundle bundleD = super.d();
        bundleD.putBoolean("booleanResult", true);
        bundleD.putString("T8a", i());
        bundleD.putString("DaR", h());
        return bundleD;
    }

    public void f(String str) {
        e("DaR", str);
    }

    public void g(String str) {
        e("b2K", str);
    }

    public String h() {
        return (String) b("DaR", null);
    }

    public String i() {
        return (String) b("b2K", null);
    }
}
