package p158jd;

import Md.L0;
import Vc.n0;
import kotlin.jvm.internal.l;
import p277rc.Q;

/* JADX INFO: compiled from: JavaTypeAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final a a(L0 l10, boolean z10, boolean z11, n0 n0Var) {
        l.g(l10, "<this>");
        return new a(l10, null, z11, z10, n0Var != null ? Q.c(n0Var) : null, null, 34, null);
    }

    public static /* synthetic */ a b(L0 l10, boolean z10, boolean z11, n0 n0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            n0Var = null;
        }
        return a(l10, z10, z11, n0Var);
    }
}
