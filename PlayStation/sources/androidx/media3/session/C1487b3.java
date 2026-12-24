package androidx.media3.session;

import T8.AbstractC1093y;
import android.os.RemoteException;
import androidx.media3.session.legacy.MediaSessionCompat;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.media3.session.b3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaLibrarySessionImpl.java */
/* JADX INFO: loaded from: classes.dex */
class C1487b3 extends L3 {
    private com.google.common.util.concurrent.q<C1603q<AbstractC1093y<Z0.A>>> f1(C1575m3.g gVar, J2 j10) {
        com.google.common.util.concurrent.x.I();
        if (k0()) {
        }
        throw null;
    }

    @Override // androidx.media3.session.L3
    public void L0(C1575m3.g gVar) {
        throw null;
    }

    @Override // androidx.media3.session.L3
    protected Z4 M(MediaSessionCompat.j jVar) {
        ServiceC1479a3 serviceC1479a3 = new ServiceC1479a3(this);
        serviceC1479a3.y(jVar);
        return serviceC1479a3;
    }

    @Override // androidx.media3.session.L3
    protected void R(L3.f fVar) {
        super.R(fVar);
        ServiceC1479a3 serviceC1479a3E1 = e1();
        if (serviceC1479a3E1 != null) {
            try {
                fVar.a(serviceC1479a3E1.T(), 0);
            } catch (RemoteException e10) {
                p037c1.r.e("MediaSessionImpl", "Exception in using media1 API", e10);
            }
        }
    }

    protected ServiceC1479a3 e1() {
        return (ServiceC1479a3) super.X();
    }

    public com.google.common.util.concurrent.q<C1603q<AbstractC1093y<Z0.A>>> g1(C1575m3.g gVar, String str, int i10, int i11, J2 j10) {
        if (!Objects.equals(str, "androidx.media3.session.recent.root")) {
            X0(gVar);
            throw null;
        }
        if (J()) {
            return a0().b() == 1 ? f1(gVar, j10) : com.google.common.util.concurrent.k.d(C1603q.f(AbstractC1093y.A(new Z0.A.c().c("androidx.media3.session.recent.item").d(new Z0.G.b().c0(Boolean.FALSE).d0(Boolean.TRUE).I()).a()), j10));
        }
        return com.google.common.util.concurrent.k.d(C1603q.c(-6));
    }

    public com.google.common.util.concurrent.q<C1603q<Z0.A>> h1(C1575m3.g gVar, String str) {
        X0(gVar);
        throw null;
    }

    @Override // androidx.media3.session.L3
    public boolean i0(C1575m3.g gVar) {
        if (super.i0(gVar)) {
            return true;
        }
        ServiceC1479a3 serviceC1479a3E1 = e1();
        return serviceC1479a3E1 != null && serviceC1479a3E1.w().n(gVar);
    }

    public com.google.common.util.concurrent.q<C1603q<Z0.A>> i1(C1575m3.g gVar, J2 j10) {
        if (j10 != null && j10.f18429b && m0(gVar)) {
            return !J() ? com.google.common.util.concurrent.k.d(C1603q.c(-6)) : com.google.common.util.concurrent.k.d(C1603q.e(new Z0.A.c().c("androidx.media3.session.recent.root").d(new Z0.G.b().c0(Boolean.TRUE).d0(Boolean.FALSE).I()).a(), j10));
        }
        X0(gVar);
        throw null;
    }

    public com.google.common.util.concurrent.q<C1603q<AbstractC1093y<Z0.A>>> j1(C1575m3.g gVar, String str, int i10, int i11, J2 j10) {
        X0(gVar);
        throw null;
    }

    public com.google.common.util.concurrent.q<C1603q<Void>> k1(C1575m3.g gVar, String str, J2 j10) {
        X0(gVar);
        throw null;
    }

    public com.google.common.util.concurrent.q<C1603q<Void>> l1(C1575m3.g gVar, String str, J2 j10) {
        throw null;
    }

    public com.google.common.util.concurrent.q<C1603q<Void>> m1(C1575m3.g gVar, String str) {
        X0(gVar);
        throw null;
    }
}
