package Md;

/* JADX INFO: renamed from: Md.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractStrictEqualityTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0875d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0875d f6131a = new C0875d();

    private C0875d() {
    }

    private final boolean a(Qd.o oVar, Qd.j jVar, Qd.j jVar2) {
        if (oVar.p0(jVar) == oVar.p0(jVar2) && oVar.f0(jVar) == oVar.f0(jVar2)) {
            if ((oVar.F0(jVar) == null) == (oVar.F0(jVar2) == null) && oVar.D(oVar.e(jVar), oVar.e(jVar2))) {
                if (oVar.w0(jVar, jVar2)) {
                    return true;
                }
                int iP0 = oVar.p0(jVar);
                for (int i10 = 0; i10 < iP0; i10++) {
                    Qd.l lVarO = oVar.o(jVar, i10);
                    Qd.l lVarO2 = oVar.o(jVar2, i10);
                    if (oVar.Z(lVarO) != oVar.Z(lVarO2)) {
                        return false;
                    }
                    if (!oVar.Z(lVarO) && (oVar.z(lVarO) != oVar.z(lVarO2) || !c(oVar, oVar.x(lVarO), oVar.x(lVarO2)))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    private final boolean c(Qd.o oVar, Qd.i iVar, Qd.i iVar2) {
        if (iVar == iVar2) {
            return true;
        }
        Qd.j jVarD = oVar.d(iVar);
        Qd.j jVarD2 = oVar.d(iVar2);
        if (jVarD != null && jVarD2 != null) {
            return a(oVar, jVarD, jVarD2);
        }
        Qd.g gVarI0 = oVar.i0(iVar);
        Qd.g gVarI1 = oVar.i0(iVar2);
        if (gVarI0 == null || gVarI1 == null) {
            return false;
        }
        return a(oVar, oVar.a(gVarI0), oVar.a(gVarI1)) && a(oVar, oVar.b(gVarI0), oVar.b(gVarI1));
    }

    public final boolean b(Qd.o context, Qd.i a10, Qd.i b10) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(a10, "a");
        kotlin.jvm.internal.l.g(b10, "b");
        return c(context, a10, b10);
    }
}
