package p323ud;

import Zd.j;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: NameUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f47558a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j f47559b = new j("[^\\p{L}\\p{Digit}]");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f47560c = "$context_receiver";

    private g() {
    }

    public static final f a(int i10) {
        f fVarJ = f.j(f47560c + '_' + i10);
        l.f(fVarJ, "identifier(...)");
        return fVarJ;
    }

    public static final String b(String name) {
        l.g(name, "name");
        return f47559b.c(name, "_");
    }
}
