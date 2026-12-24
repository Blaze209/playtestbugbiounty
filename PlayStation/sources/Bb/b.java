package Bb;

import Nb.c;
import Ob.o;
import java.util.HashMap;

/* JADX INFO: compiled from: AaLibDelegateImpl.java */
/* JADX INFO: loaded from: classes2.dex */
class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.sony.snei.np.android.sso.service.a f1073a = p336vb.b.c().a();

    private b() {
    }

    public static b c() {
        return new b();
    }

    @Override // Nb.c
    public void a(String str, HashMap<String, Object> map) {
        o.o("AA(service)", "action=%s, contextData=%s", str, map);
        com.sony.snei.np.android.sso.service.a aVar = this.f1073a;
        if (aVar != null) {
            aVar.a(str, map);
        }
    }

    @Override // Nb.c
    public void b(String str, HashMap<String, Object> map) {
        o.o("AA(service)", "state=%s, contextData=%s", str, map);
        com.sony.snei.np.android.sso.service.a aVar = this.f1073a;
        if (aVar != null) {
            aVar.b(str, map);
        }
    }
}
