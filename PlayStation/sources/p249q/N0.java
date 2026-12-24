package p249q;

import A.G0;
import A.L0;
import A.O0;
import A.Z;
import A.Z0;
import A.q1;
import android.util.Size;
import p234p.a;
import p309u.o;

/* JADX INFO: compiled from: Camera2SessionOptionUnpacker.java */
/* JADX INFO: loaded from: classes.dex */
final class N0 implements Z0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final N0 f44052a = new N0();

    N0() {
    }

    @Override // A.Z0.e
    public void a(Size size, q1<?> q1Var, Z0.b bVar) {
        Z0 z0Z = q1Var.z(null);
        Z zC0 = L0.c0();
        int iP = Z0.b().p();
        if (z0Z != null) {
            iP = z0Z.p();
            bVar.b(z0Z.c());
            bVar.d(z0Z.l());
            bVar.c(z0Z.j());
            zC0 = z0Z.f();
        }
        bVar.v(zC0);
        if (q1Var instanceof O0) {
            o.b(size, bVar);
        }
        a aVar = new a(q1Var);
        bVar.z(aVar.d0(iP));
        bVar.f(aVar.e0(R0.b()));
        bVar.k(aVar.h0(Q0.b()));
        bVar.e(X0.f(aVar.g0(Z.c())));
        bVar.A(q1Var.G());
        bVar.y(q1Var.P());
        G0 g0F0 = G0.f0();
        g0F0.W(a.f42170R, aVar.f0(null));
        g0F0.W(a.f42165M, Long.valueOf(aVar.i0(-1L)));
        bVar.g(g0F0);
        bVar.g(aVar.c0());
    }
}
