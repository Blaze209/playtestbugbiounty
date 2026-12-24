package p398zd;

import Ld.f;
import Ld.n;
import Md.A;
import Md.C0870a0;
import Md.E0;
import Md.G0;
import Md.H0;
import Md.O;
import Md.Q0;
import Md.U;
import Vc.InterfaceC1169h;
import Vc.n0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: CapturedTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: compiled from: CapturedTypeConstructor.kt */
    public static final class a extends A {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f50783d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(H0 h10, boolean z10) {
            super(h10);
            this.f50783d = z10;
        }

        @Override // Md.H0
        public boolean b() {
            return this.f50783d;
        }

        @Override // Md.A, Md.H0
        public E0 e(U key) {
            l.g(key, "key");
            E0 e0E = super.e(key);
            if (e0E == null) {
                return null;
            }
            InterfaceC1169h interfaceC1169hT = key.N0().t();
            return e.c(e0E, interfaceC1169hT instanceof n0 ? (n0) interfaceC1169hT : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E0 c(E0 e10, n0 n0Var) {
        if (n0Var == null || e10.a() == Q0.INVARIANT) {
            return e10;
        }
        if (n0Var.p() != e10.a()) {
            return new G0(e(e10));
        }
        if (!e10.b()) {
            return new G0(e10.getType());
        }
        n NO_LOCKS = f.f5673e;
        l.f(NO_LOCKS, "NO_LOCKS");
        return new G0(new C0870a0(NO_LOCKS, new d(e10)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U d(E0 e10) {
        U type = e10.getType();
        l.f(type, "getType(...)");
        return type;
    }

    public static final U e(E0 typeProjection) {
        l.g(typeProjection, "typeProjection");
        return new p398zd.a(typeProjection, null, false, null, 14, null);
    }

    public static final boolean f(U u10) {
        l.g(u10, "<this>");
        return u10.N0() instanceof b;
    }

    public static final H0 g(H0 h10, boolean z10) {
        l.g(h10, "<this>");
        if (!(h10 instanceof O)) {
            return new a(h10, z10);
        }
        O o10 = (O) h10;
        n0[] n0VarArrJ = o10.j();
        List<p262qc.n> listF0 = C3175i.F0(o10.i(), o10.j());
        ArrayList arrayList = new ArrayList(C3181o.w(listF0, 10));
        for (p262qc.n nVar : listF0) {
            arrayList.add(c((E0) nVar.c(), (n0) nVar.d()));
        }
        return new O(n0VarArrJ, (E0[]) arrayList.toArray(new E0[0]), z10);
    }

    public static /* synthetic */ H0 h(H0 h10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return g(h10, z10);
    }
}
