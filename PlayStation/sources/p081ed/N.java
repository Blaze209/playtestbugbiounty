package p081ed;

import Ud.a;
import java.util.List;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p323ud.f;

/* JADX INFO: compiled from: propertiesConventionUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class N {
    public static final List<f> a(f name) {
        l.g(name, "name");
        String strD = name.d();
        l.f(strD, "asString(...)");
        if (H.c(strD)) {
            return C3181o.p(b(name));
        }
        return H.d(strD) ? f(name) : C2146j.f32244a.b(name);
    }

    public static final f b(f methodName) {
        l.g(methodName, "methodName");
        f fVarE = e(methodName, "get", false, null, 12, null);
        return fVarE == null ? e(methodName, "is", false, null, 8, null) : fVarE;
    }

    public static final f c(f methodName, boolean z10) {
        l.g(methodName, "methodName");
        return e(methodName, "set", false, z10 ? "is" : null, 4, null);
    }

    private static final f d(f fVar, String str, boolean z10, String str2) {
        if (fVar.k()) {
            return null;
        }
        String strF = fVar.f();
        l.f(strF, "getIdentifier(...)");
        if (!Zd.l.H(strF, str, false, 2, null) || strF.length() == str.length()) {
            return null;
        }
        char cCharAt = strF.charAt(str.length());
        if ('a' <= cCharAt && cCharAt < '{') {
            return null;
        }
        if (str2 != null) {
            return f.j(str2 + Zd.l.q0(strF, str));
        }
        if (!z10) {
            return fVar;
        }
        String strC = a.c(Zd.l.q0(strF, str), true);
        if (f.l(strC)) {
            return f.j(strC);
        }
        return null;
    }

    static /* synthetic */ f e(f fVar, String str, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        return d(fVar, str, z10, str2);
    }

    public static final List<f> f(f methodName) {
        l.g(methodName, "methodName");
        return C3181o.q(c(methodName, false), c(methodName, true));
    }
}
