package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: compiled from: NetworkFetchProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class X implements e0<O5.j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final O4.i f23903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O4.a f23904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Y f23905c;

    /* JADX INFO: compiled from: NetworkFetchProducer.java */
    class a implements Y.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ D f23906a;

        a(D d10) {
            this.f23906a = d10;
        }

        @Override // com.facebook.imagepipeline.producers.Y.a
        public void a(Throwable th) {
            X.this.l(this.f23906a, th);
        }

        @Override // com.facebook.imagepipeline.producers.Y.a
        public void b() {
            X.this.k(this.f23906a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: X */
        @Override // com.facebook.imagepipeline.producers.Y.a
        public void c(InputStream inputStream, int i10) throws X {
            if (V5.b.d()) {
                V5.b.a("NetworkFetcher->onResponse");
            }
            X.this.m(this.f23906a, inputStream, i10);
            if (V5.b.d()) {
                V5.b.b();
            }
        }
    }

    public X(O4.i iVar, O4.a aVar, Y y10) {
        this.f23903a = iVar;
        this.f23904b = aVar;
        this.f23905c = y10;
    }

    protected static float e(int i10, int i11) {
        return i11 > 0 ? i10 / i11 : 1.0f - ((float) Math.exp(((double) (-i10)) / 50000.0d));
    }

    private Map<String, String> f(D d10, int i10) {
        if (d10.d().g(d10.b(), "NetworkFetchProducer")) {
            return this.f23905c.c(d10, i10);
        }
        return null;
    }

    protected static void j(O4.k kVar, int i10, J5.b bVar, InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) throws Throwable {
        P4.a aVarT0 = P4.a.T0(kVar.b());
        O5.j jVar = null;
        try {
            O5.j jVar2 = new O5.j((P4.a<O4.h>) aVarT0);
            try {
                jVar2.u1(bVar);
                jVar2.b1();
                interfaceC1882n.d(jVar2, i10);
                O5.j.p(jVar2);
                P4.a.i0(aVarT0);
            } catch (Throwable th) {
                th = th;
                jVar = jVar2;
                O5.j.p(jVar);
                P4.a.i0(aVarT0);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(D d10) {
        d10.d().d(d10.b(), "NetworkFetchProducer", null);
        d10.a().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(D d10, Throwable th) {
        d10.d().k(d10.b(), "NetworkFetchProducer", th, null);
        d10.d().c(d10.b(), "NetworkFetchProducer", false);
        d10.b().i0("network");
        d10.a().a(th);
    }

    private boolean n(D d10, f0 f0Var) {
        M5.f progressiveJpegConfig = f0Var.A().getProgressiveJpegConfig();
        if (progressiveJpegConfig != null && progressiveJpegConfig.c() && d10.b().m0()) {
            return this.f23905c.b(d10);
        }
        return false;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        f0Var.j0().e(f0Var, "NetworkFetchProducer");
        D dE = this.f23905c.e(interfaceC1882n, f0Var);
        this.f23905c.d(dE, new a(dE));
    }

    protected long g() {
        return SystemClock.uptimeMillis();
    }

    protected void h(O4.k kVar, D d10) throws Throwable {
        Map<String, String> mapF = f(d10, kVar.getCount());
        h0 h0VarD = d10.d();
        h0VarD.j(d10.b(), "NetworkFetchProducer", mapF);
        h0VarD.c(d10.b(), "NetworkFetchProducer", true);
        d10.b().i0("network");
        j(kVar, d10.e() | 1, d10.f(), d10.a(), d10.b());
    }

    protected void i(O4.k kVar, D d10) throws Throwable {
        if (n(d10, d10.b())) {
            long jG = g();
            if (jG - d10.c() >= 100) {
                d10.h(jG);
                d10.d().a(d10.b(), "NetworkFetchProducer", "intermediate_result");
                j(kVar, d10.e(), d10.f(), d10.a(), d10.b());
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    protected void m(D d10, InputStream inputStream, int i10) throws X {
        O4.k kVarE = i10 > 0 ? this.f23903a.e(i10) : this.f23903a.a();
        byte[] bArr = this.f23904b.get(16384);
        while (true) {
            try {
                int i11 = inputStream.read(bArr);
                if (i11 < 0) {
                    this.f23905c.a(d10, kVarE.getCount());
                    h(kVarE, d10);
                    this.f23904b.a(bArr);
                    kVarE.close();
                    return;
                }
                if (i11 > 0) {
                    kVarE.write(bArr, 0, i11);
                    i(kVarE, d10);
                    d10.a().c(e(kVarE.getCount(), i10));
                }
            } catch (Throwable th) {
                this.f23904b.a(bArr);
                kVarE.close();
                throw th;
            }
        }
    }
}
