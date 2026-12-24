package p249q;

import A.L0;
import A.X;
import A.Z;
import A.q1;
import p234p.a;

/* JADX INFO: renamed from: q.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CaptureOptionUnpacker.java */
/* JADX INFO: loaded from: classes.dex */
class C3062a0 implements X.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C3062a0 f44248a = new C3062a0();

    C3062a0() {
    }

    @Override // A.X.b
    public void a(q1<?> q1Var, X.a aVar) {
        X xQ = q1Var.q(null);
        Z zC0 = L0.c0();
        int iK = X.b().k();
        if (xQ != null) {
            iK = xQ.k();
            aVar.a(xQ.c());
            zC0 = xQ.g();
        }
        aVar.s(zC0);
        a aVar2 = new a(q1Var);
        aVar.v(aVar2.d0(iK));
        aVar.c(X0.f(aVar2.g0(Z.c())));
        aVar.e(aVar2.c0());
    }
}
