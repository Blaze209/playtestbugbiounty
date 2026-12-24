package p220o0;

import p205n0.d;

/* JADX INFO: compiled from: Optimizer.java */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean[] f41492a = new boolean[3];

    static void a(f fVar, d dVar, e eVar) {
        eVar.f41381j = -1;
        eVar.f41383k = -1;
        e.b bVar = fVar.f41349M[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.f41349M[0] == e.b.MATCH_PARENT) {
            int i10 = eVar.f41338B.f41322e;
            int iP = fVar.P() - eVar.f41340D.f41322e;
            d dVar2 = eVar.f41338B;
            dVar2.f41324g = dVar.q(dVar2);
            d dVar3 = eVar.f41340D;
            dVar3.f41324g = dVar.q(dVar3);
            dVar.f(eVar.f41338B.f41324g, i10);
            dVar.f(eVar.f41340D.f41324g, iP);
            eVar.f41381j = 2;
            eVar.k0(i10, iP);
        }
        if (fVar.f41349M[1] == bVar2 || eVar.f41349M[1] != e.b.MATCH_PARENT) {
            return;
        }
        int i11 = eVar.f41339C.f41322e;
        int iV = fVar.v() - eVar.f41341E.f41322e;
        d dVar4 = eVar.f41339C;
        dVar4.f41324g = dVar.q(dVar4);
        d dVar5 = eVar.f41341E;
        dVar5.f41324g = dVar.q(dVar5);
        dVar.f(eVar.f41339C.f41324g, i11);
        dVar.f(eVar.f41341E.f41324g, iV);
        if (eVar.f41361Y > 0 || eVar.O() == 8) {
            d dVar6 = eVar.f41342F;
            dVar6.f41324g = dVar.q(dVar6);
            dVar.f(eVar.f41342F.f41324g, eVar.f41361Y + i11);
        }
        eVar.f41383k = 2;
        eVar.z0(i11, iV);
    }

    public static final boolean b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
