package p381yb;

import Ob.b;
import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: compiled from: OAuthRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends c {
    @Override // p381yb.c, p381yb.g
    public void d(Bundle bundle) {
        super.d(bundle);
        if (bundle != null) {
            f("1L9", bundle.getString("lFo"));
            f("w7a", bundle.getString("uRs"));
            f("VA9", bundle.getString("nzD"));
            f("xBv", bundle.getString("RLN"));
            f("un0", bundle.getString("DRm"));
            f("Yqa", bundle.getString("QVd"));
            f("Nf0", b.a(bundle.getBundle("3OC")));
            f("6X7", b.a(bundle.getBundle("k0m")));
            f("pps", bundle.getString("adh"));
            f("9xG", bundle.getString("3Rc"));
            f("PpH", bundle.getString("pl1"));
            f("K9D", Boolean.valueOf(bundle.getBoolean("zqq")));
            f("AUv", bundle.getString("AuF"));
        }
    }

    public String i() {
        return (String) a("PpH", null);
    }

    public String j() {
        return (String) a("AUv", null);
    }

    public HashMap<String, String> k() {
        return (HashMap) a("Nf0", null);
    }

    public Jb.b l() {
        return new Jb.b((String) a("1L9", null), (String) a("w7a", null), (String) a("VA9", null), (String) a("xBv", null));
    }

    public Lb.d m() {
        Lb.d dVar = new Lb.d();
        dVar.o(n());
        dVar.r(q());
        dVar.m(k());
        dVar.t(r());
        dVar.n(g());
        dVar.k(j());
        return dVar;
    }

    public String n() {
        return (String) a("un0", null);
    }

    public String o() {
        return (String) a("9xG", null);
    }

    public String p() {
        return (String) a("pps", null);
    }

    public String q() {
        return (String) a("Yqa", null);
    }

    public HashMap<String, String> r() {
        return (HashMap) a("6X7", null);
    }

    public boolean s() {
        return ((Boolean) a("K9D", Boolean.FALSE)).booleanValue();
    }
}
