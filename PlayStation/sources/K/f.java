package K;

import A.A;
import A.EnumC0640t;
import A.EnumC0644v;
import A.EnumC0648x;
import A.InterfaceC0652z;
import androidx.camera.core.n;
import p354x.Z;

/* JADX INFO: compiled from: ZslRingBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends a<n> {
    public f(int i10, c.a<n> aVar) {
        super(i10, aVar);
    }

    private boolean d(Z z10) {
        InterfaceC0652z interfaceC0652zA = A.a(z10);
        return (interfaceC0652zA.l() == EnumC0644v.LOCKED_FOCUSED || interfaceC0652zA.l() == EnumC0644v.PASSIVE_FOCUSED) && interfaceC0652zA.i() == EnumC0640t.CONVERGED && interfaceC0652zA.e() == EnumC0648x.CONVERGED;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // K.a, K.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void b(n nVar) {
        if (d(nVar.l())) {
            super.b(nVar);
        } else {
            this.f4498d.a((T) nVar);
        }
    }
}
