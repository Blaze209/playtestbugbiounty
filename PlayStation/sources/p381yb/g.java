package p381yb;

import android.os.Bundle;
import java.util.HashMap;
import p336vb.b;

/* JADX INFO: compiled from: Request.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, Object> f50062a = new HashMap<>();

    /* JADX INFO: compiled from: Request.java */
    public interface a<T> {
        T a(Bundle bundle);
    }

    public <T> T a(String str, T t10) {
        return this.f50062a.containsKey(str) ? (T) this.f50062a.get(str) : t10;
    }

    public String b() {
        return (String) a("CYe", null);
    }

    void c(int i10) {
        f("mdm", Integer.valueOf(i10));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    public void d(Bundle bundle) {
        String string;
        if (b.c().f()) {
            string = bundle != null ? bundle.getString("Pdw", null) : null;
            if (string == null) {
                string = "np";
            }
        } else {
            string = "np";
        }
        f("CYe", string);
        if (bundle != null) {
            f("dPi", Integer.valueOf(p321ub.a.d(bundle)));
            f("b44", Boolean.valueOf(bundle.getBoolean("m5p", false)));
        }
    }

    void e(String str) {
        f("ANA", str);
    }

    public <T> void f(String str, T t10) {
        this.f50062a.put(str, t10);
    }
}
