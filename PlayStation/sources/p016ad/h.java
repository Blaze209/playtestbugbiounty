package p016ad;

import kotlin.jvm.internal.l;
import p323ud.b;

/* JADX INFO: compiled from: ReflectKotlinClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(b bVar) {
        String strB = bVar.g().b();
        l.f(strB, "asString(...)");
        String strA = Zd.l.A(strB, '.', '$', false, 4, null);
        if (bVar.f().d()) {
            return strA;
        }
        return bVar.f() + '.' + strA;
    }
}
