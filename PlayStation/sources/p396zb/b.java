package p396zb;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: AuthCodeResponse.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h.a<b> f50762b = new a();

    @Override // p396zb.h
    public Bundle d() {
        Bundle bundleD = super.d();
        bundleD.putBoolean("booleanResult", true);
        bundleD.putString("3Rc", j());
        bundleD.putString("authAccount", i());
        bundleD.putString("pl1", h());
        HashMap<String, Object> mapK = k();
        if (mapK != null) {
            bundleD.putBundle("XA2", Ob.b.b(mapK));
        }
        return bundleD;
    }

    public void f(String str) {
        e("APz", str);
    }

    public void g(HashMap<String, ArrayList<Object>> map) {
        e("0bk", map);
    }

    public String h() {
        return (String) b("5Xn", null);
    }

    public String i() {
        return (String) b("bxq", null);
    }

    public String j() {
        return (String) b("APz", null);
    }

    public HashMap<String, Object> k() {
        return (HashMap) b("0bk", null);
    }
}
