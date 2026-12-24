package p396zb;

import android.os.Bundle;

/* JADX INFO: compiled from: DigestResponse.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h.a<e> f50765b = new a();

    @Override // p396zb.h
    public Bundle d() {
        Bundle bundleD = super.d();
        bundleD.putBoolean("booleanResult", true);
        bundleD.putString("authtoken", g());
        return bundleD;
    }

    public void f(String str) {
        e("5Xn", str);
    }

    public String g() {
        return (String) b("5Xn", null);
    }
}
