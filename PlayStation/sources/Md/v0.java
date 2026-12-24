package Md;

/* JADX INFO: compiled from: TypeAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class v0 {
    public static final u0 a(u0 u0Var, Wc.h newAnnotations) {
        u0 u0VarT;
        kotlin.jvm.internal.l.g(u0Var, "<this>");
        kotlin.jvm.internal.l.g(newAnnotations, "newAnnotations");
        if (C0906u.a(u0Var) == newAnnotations) {
            return u0Var;
        }
        C0905t c0905tB = C0906u.b(u0Var);
        if (c0905tB != null && (u0VarT = u0Var.t(c0905tB)) != null) {
            u0Var = u0VarT;
        }
        return (newAnnotations.iterator().hasNext() || !newAnnotations.isEmpty()) ? u0Var.s(new C0905t(newAnnotations)) : u0Var;
    }

    public static final u0 b(Wc.h hVar) {
        kotlin.jvm.internal.l.g(hVar, "<this>");
        return t0.a.a(C0910y.f6217a, hVar, null, null, 6, null);
    }
}
