package com.facebook.imagepipeline.producers;

import K5.InterfaceC0776c;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: PartialDiskCacheProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class Z implements e0<O5.j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L4.n<InterfaceC0776c> f23908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I5.k f23909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O4.i f23910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final O4.a f23911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e0<O5.j> f23912e;

    /* JADX INFO: compiled from: PartialDiskCacheProducer.java */
    class a implements S2.d<O5.j, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0 f23913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f0 f23914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC1882n f23915c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ F4.d f23916d;

        a(h0 h0Var, f0 f0Var, InterfaceC1882n interfaceC1882n, F4.d dVar) {
            this.f23913a = h0Var;
            this.f23914b = f0Var;
            this.f23915c = interfaceC1882n;
            this.f23916d = dVar;
        }

        @Override // S2.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(S2.f<O5.j> fVar) {
            if (Z.g(fVar)) {
                this.f23913a.d(this.f23914b, "PartialDiskCacheProducer", null);
                this.f23915c.b();
            } else if (fVar.n()) {
                this.f23913a.k(this.f23914b, "PartialDiskCacheProducer", fVar.i(), null);
                Z.this.i(this.f23915c, this.f23914b, this.f23916d, null);
            } else {
                O5.j jVarJ = fVar.j();
                if (jVarJ != null) {
                    h0 h0Var = this.f23913a;
                    f0 f0Var = this.f23914b;
                    h0Var.j(f0Var, "PartialDiskCacheProducer", Z.f(h0Var, f0Var, true, jVarJ.j0()));
                    J5.b bVarG = J5.b.g(jVarJ.j0() - 1);
                    jVarJ.u1(bVarG);
                    int iJ0 = jVarJ.j0();
                    U5.b bVarP = this.f23914b.p();
                    if (bVarG.c(bVarP.b())) {
                        this.f23914b.D("disk", "partial");
                        this.f23913a.c(this.f23914b, "PartialDiskCacheProducer", true);
                        this.f23915c.d(jVarJ, 9);
                    } else {
                        this.f23915c.d(jVarJ, 8);
                        Z.this.i(this.f23915c, new m0(U5.c.b(bVarP).z(J5.b.d(iJ0 - 1)).a(), this.f23914b), this.f23916d, jVarJ);
                    }
                } else {
                    h0 h0Var2 = this.f23913a;
                    f0 f0Var2 = this.f23914b;
                    h0Var2.j(f0Var2, "PartialDiskCacheProducer", Z.f(h0Var2, f0Var2, false, 0));
                    Z.this.i(this.f23915c, this.f23914b, this.f23916d, jVarJ);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: PartialDiskCacheProducer.java */
    class b extends C1874f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f23918a;

        b(AtomicBoolean atomicBoolean) {
            this.f23918a = atomicBoolean;
        }

        @Override // com.facebook.imagepipeline.producers.g0
        public void a() {
            this.f23918a.set(true);
        }
    }

    /* JADX INFO: compiled from: PartialDiskCacheProducer.java */
    private static class c extends AbstractC1888u<O5.j, O5.j> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final L4.n<InterfaceC0776c> f23920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final F4.d f23921d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final O4.i f23922e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final O4.a f23923f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final O5.j f23924g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f23925h;

        private void q(InputStream inputStream, OutputStream outputStream, int i10) throws IOException {
            byte[] bArr = this.f23923f.get(16384);
            int i11 = i10;
            while (i11 > 0) {
                try {
                    int i12 = inputStream.read(bArr, 0, Math.min(16384, i11));
                    if (i12 < 0) {
                        break;
                    } else if (i12 > 0) {
                        outputStream.write(bArr, 0, i12);
                        i11 -= i12;
                    }
                } catch (Throwable th) {
                    this.f23923f.a(bArr);
                    throw th;
                }
            }
            this.f23923f.a(bArr);
            if (i11 > 0) {
                throw new IOException(String.format(null, "Failed to read %d bytes - finished %d short", Integer.valueOf(i10), Integer.valueOf(i11)));
            }
        }

        private O4.k r(O5.j jVar, O5.j jVar2) throws IOException {
            int i10 = ((J5.b) L4.k.g(jVar2.D())).from;
            O4.k kVarE = this.f23922e.e(jVar2.j0() + i10);
            q(jVar.e0(), kVarE, i10);
            q(jVar2.e0(), kVarE, jVar2.j0());
            return kVarE;
        }

        private void t(O4.k kVar) throws Throwable {
            O5.j jVar;
            Throwable th;
            P4.a aVarT0 = P4.a.T0(kVar.b());
            try {
                jVar = new O5.j((P4.a<O4.h>) aVarT0);
                try {
                    jVar.b1();
                    p().d(jVar, 1);
                    O5.j.p(jVar);
                    P4.a.i0(aVarT0);
                } catch (Throwable th2) {
                    th = th2;
                    O5.j.p(jVar);
                    P4.a.i0(aVarT0);
                    throw th;
                }
            } catch (Throwable th3) {
                jVar = null;
                th = th3;
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void i(O5.j jVar, int i10) {
            if (AbstractC1871c.f(i10)) {
                return;
            }
            if (this.f23924g == null || jVar == null || jVar.D() == null) {
                if (!this.f23925h || !AbstractC1871c.n(i10, 8) || !AbstractC1871c.e(i10) || jVar == null || jVar.T() == B5.c.f970d) {
                    p().d(jVar, i10);
                    return;
                } else {
                    this.f23920c.get().c().p(this.f23921d, jVar);
                    p().d(jVar, i10);
                    return;
                }
            }
            try {
                try {
                    t(r(this.f23924g, jVar));
                } catch (IOException e10) {
                    M4.a.n("PartialDiskCacheProducer", "Error while merging image data", e10);
                    p().a(e10);
                }
                jVar.close();
                this.f23924g.close();
                this.f23920c.get().c().s(this.f23921d);
            } catch (Throwable th) {
                jVar.close();
                this.f23924g.close();
                throw th;
            }
        }

        private c(InterfaceC1882n<O5.j> interfaceC1882n, L4.n<InterfaceC0776c> nVar, F4.d dVar, O4.i iVar, O4.a aVar, O5.j jVar, boolean z10) {
            super(interfaceC1882n);
            this.f23920c = nVar;
            this.f23921d = dVar;
            this.f23922e = iVar;
            this.f23923f = aVar;
            this.f23924g = jVar;
            this.f23925h = z10;
        }
    }

    public Z(L4.n<InterfaceC0776c> nVar, I5.k kVar, O4.i iVar, O4.a aVar, e0<O5.j> e0Var) {
        this.f23908a = nVar;
        this.f23909b = kVar;
        this.f23910c = iVar;
        this.f23911d = aVar;
        this.f23912e = e0Var;
    }

    private static Uri e(U5.b bVar) {
        return bVar.v().buildUpon().appendQueryParameter("fresco_partial", "true").build();
    }

    static Map<String, String> f(h0 h0Var, f0 f0Var, boolean z10, int i10) {
        if (h0Var.g(f0Var, "PartialDiskCacheProducer")) {
            return z10 ? L4.g.of("cached_value_found", String.valueOf(z10), "encodedImageSize", String.valueOf(i10)) : L4.g.of("cached_value_found", String.valueOf(z10));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean g(S2.f<?> fVar) {
        return fVar.l() || (fVar.n() && (fVar.i() instanceof CancellationException));
    }

    private S2.d<O5.j, Void> h(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var, F4.d dVar) {
        return new a(f0Var.j0(), f0Var, interfaceC1882n, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var, F4.d dVar, O5.j jVar) {
        this.f23912e.b(new c(interfaceC1882n, this.f23908a, dVar, this.f23910c, this.f23911d, jVar, f0Var.p().y(32)), f0Var);
    }

    private void j(AtomicBoolean atomicBoolean, f0 f0Var) {
        f0Var.t(new b(atomicBoolean));
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        U5.b bVarP = f0Var.p();
        boolean zY = f0Var.p().y(16);
        boolean zY2 = f0Var.p().y(32);
        if (!zY && !zY2) {
            this.f23912e.b(interfaceC1882n, f0Var);
            return;
        }
        h0 h0VarJ0 = f0Var.j0();
        h0VarJ0.e(f0Var, "PartialDiskCacheProducer");
        F4.d dVarD = this.f23909b.d(bVarP, e(bVarP), f0Var.c());
        if (!zY) {
            h0VarJ0.j(f0Var, "PartialDiskCacheProducer", f(h0VarJ0, f0Var, false, 0));
            i(interfaceC1882n, f0Var, dVarD, null);
        } else {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            this.f23908a.get().c().m(dVarD, atomicBoolean).e(h(interfaceC1882n, f0Var, dVarD));
            j(atomicBoolean, f0Var);
        }
    }
}
