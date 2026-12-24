package p079eb;

import com.scee.psxandroid.BuildConfig;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: SsoClientAttribute.java */
/* JADX INFO: loaded from: classes2.dex */
public class k {
    public a a() {
        return null;
    }

    public Map<String, String> b() {
        return new HashMap();
    }

    public String c() {
        return BuildConfig.APPLICATION_ID;
    }

    public SSLSocketFactory d(String str) {
        return null;
    }

    public String e() {
        return "com.sony.snei.np.android.sso.service.ACTION_SERVICE";
    }

    public String f() {
        return "com.sony.snei.np.android.sso.service.SsoService";
    }

    public Set<String> g() {
        return new HashSet();
    }
}
