package p049cd;

import Vc.InterfaceC1166e;
import Vc.O;
import kotlin.jvm.internal.l;
import p065dd.b;
import p065dd.c;
import p323ud.f;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final void a(c cVar, b from, InterfaceC1166e scopeOwner, f name) {
        l.g(cVar, "<this>");
        l.g(from, "from");
        l.g(scopeOwner, "scopeOwner");
        l.g(name, "name");
        if (cVar == c.a.f31202a) {
            return;
        }
        from.b();
    }

    public static final void b(c cVar, b from, O scopeOwner, f name) {
        l.g(cVar, "<this>");
        l.g(from, "from");
        l.g(scopeOwner, "scopeOwner");
        l.g(name, "name");
        String strB = scopeOwner.d().b();
        l.f(strB, "asString(...)");
        String strD = name.d();
        l.f(strD, "asString(...)");
        c(cVar, from, strB, strD);
    }

    public static final void c(c cVar, b from, String packageFqName, String name) {
        l.g(cVar, "<this>");
        l.g(from, "from");
        l.g(packageFqName, "packageFqName");
        l.g(name, "name");
        if (cVar == c.a.f31202a) {
            return;
        }
        from.b();
    }
}
