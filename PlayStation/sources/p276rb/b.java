package p276rb;

import Nb.c;
import Ob.o;
import java.util.HashMap;
import p079eb.a;

/* JADX INFO: compiled from: AaLibDelegateImpl.java */
/* JADX INFO: loaded from: classes2.dex */
class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f45765a = p126hb.b.c().a();

    private b() {
    }

    public static b c() {
        return new b();
    }

    @Override // Nb.c
    public void a(String str, HashMap<String, Object> map) {
        o.o("AA(client)", "action=%s, contextData=%s", str, map);
        a aVar = this.f45765a;
        if (aVar != null) {
            aVar.a(str, map);
        }
    }

    @Override // Nb.c
    public void b(String str, HashMap<String, Object> map) {
        o.o("AA(client)", "state=%s, contextData=%s", str, map);
        a aVar = this.f45765a;
        if (aVar != null) {
            aVar.b(str, map);
        }
    }
}
