package Oa;

import com.scee.psxandroid.BuildConfig;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: SsoServiceConfigurator.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: compiled from: SsoServiceConfigurator.java */
    private static final class a implements com.sony.snei.np.android.sso.service.a {
        private a() {
        }

        @Override // com.sony.snei.np.android.sso.service.a
        public void a(String str, Map<String, Object> map) {
        }

        @Override // com.sony.snei.np.android.sso.service.a
        public void b(String str, Map<String, Object> map) {
        }
    }

    /* JADX INFO: compiled from: SsoServiceConfigurator.java */
    private static final class b extends com.sony.snei.np.android.sso.service.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Map<String, Set<String>> f6673d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f6675c = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.sony.snei.np.android.sso.service.c f6674b = h();

        static {
            HashMap map = new HashMap();
            f6673d = map;
            map.put(BuildConfig.APPLICATION_ID, g("AC8E2694519FD54D3A3F92086B629DCA8FDFFE89"));
            map.put("com.playstation.mobile2ndscreen", g("AC8E2694519FD54D3A3F92086B629DCA8FDFFE89"));
            map.put("com.playstation.remoteplay", g("E99957023163A76C7FF9E01E355661D75BCBCC34"));
        }

        private static Set<String> g(String... strArr) {
            HashSet hashSet = new HashSet();
            for (String str : strArr) {
                hashSet.add(str);
            }
            return hashSet;
        }

        private static com.sony.snei.np.android.sso.service.c h() {
            Set<String> setKeySet = f6673d.keySet();
            com.sony.snei.np.android.sso.service.c cVar = new com.sony.snei.np.android.sso.service.c();
            for (String str : setKeySet) {
                cVar.a(str, f6673d.get(str));
            }
            return cVar;
        }

        @Override // com.sony.snei.np.android.sso.service.b
        public com.sony.snei.np.android.sso.service.a a() {
            return this.f6675c;
        }

        @Override // com.sony.snei.np.android.sso.service.b
        public SSLSocketFactory d(String str) {
            return p344w4.a.b().d(str);
        }

        @Override // com.sony.snei.np.android.sso.service.b
        public com.sony.snei.np.android.sso.service.c e() {
            return this.f6674b;
        }

        @Override // com.sony.snei.np.android.sso.service.b
        public boolean f() {
            return false;
        }
    }

    public static void a() {
        com.sony.snei.np.android.sso.service.d.b(new b());
    }
}
