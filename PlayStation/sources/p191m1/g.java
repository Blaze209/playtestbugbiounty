package p191m1;

import C1.n;
import android.net.Uri;
import java.util.Map;
import p085f1.InterfaceC2176g;
import p085f1.o;
import p206n1.c;
import p206n1.d;
import p206n1.i;
import p206n1.j;

/* JADX INFO: compiled from: DashUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static o a(j jVar, String str, i iVar, int i10, Map<String, String> map) {
        return new o.b().i(iVar.b(str)).h(iVar.f40559a).g(iVar.f40560b).f(c(jVar, iVar)).b(i10).e(map).a();
    }

    public static c b(InterfaceC2176g interfaceC2176g, Uri uri) {
        return (c) n.g(interfaceC2176g, new d(), uri, 4);
    }

    public static String c(j jVar, i iVar) {
        String strK = jVar.k();
        return strK != null ? strK : iVar.b(jVar.f40565c.get(0).f40510a).toString();
    }
}
