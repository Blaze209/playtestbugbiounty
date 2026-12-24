package com.facebook.imagepipeline.producers;

import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: LocalFetchProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class M implements e0<O5.j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f23859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O4.i f23860b;

    /* JADX INFO: compiled from: LocalFetchProducer.java */
    class a extends n0<O5.j> {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ f0 f23861A;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ U5.b f23863y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ h0 f23864z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC1882n interfaceC1882n, h0 h0Var, f0 f0Var, String str, U5.b bVar, h0 h0Var2, f0 f0Var2) {
            super(interfaceC1882n, h0Var, f0Var, str);
            this.f23863y = bVar;
            this.f23864z = h0Var2;
            this.f23861A = f0Var2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // J4.h
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(O5.j jVar) {
            O5.j.p(jVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // J4.h
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public O5.j c() {
            O5.j jVarD = M.this.d(this.f23863y);
            if (jVarD == null) {
                this.f23864z.c(this.f23861A, M.this.f(), false);
                this.f23861A.D("local", "fetch");
                return null;
            }
            jVarD.b1();
            this.f23864z.c(this.f23861A, M.this.f(), true);
            this.f23861A.D("local", "fetch");
            this.f23861A.e0("image_color_space", jVarD.I());
            return jVarD;
        }
    }

    /* JADX INFO: compiled from: LocalFetchProducer.java */
    class b extends C1874f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0 f23865a;

        b(n0 n0Var) {
            this.f23865a = n0Var;
        }

        @Override // com.facebook.imagepipeline.producers.g0
        public void a() {
            this.f23865a.a();
        }
    }

    protected M(Executor executor, O4.i iVar) {
        this.f23859a = executor;
        this.f23860b = iVar;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        h0 h0VarJ0 = f0Var.j0();
        U5.b bVarP = f0Var.p();
        f0Var.D("local", "fetch");
        a aVar = new a(interfaceC1882n, h0VarJ0, f0Var, f(), bVarP, h0VarJ0, f0Var);
        f0Var.t(new b(aVar));
        this.f23859a.execute(aVar);
    }

    protected O5.j c(InputStream inputStream, int i10) {
        P4.a aVarT0 = null;
        try {
            aVarT0 = i10 <= 0 ? P4.a.T0(this.f23860b.c(inputStream)) : P4.a.T0(this.f23860b.d(inputStream, i10));
            O5.j jVar = new O5.j((P4.a<O4.h>) aVarT0);
            L4.b.b(inputStream);
            P4.a.i0(aVarT0);
            return jVar;
        } catch (Throwable th) {
            L4.b.b(inputStream);
            P4.a.i0(aVarT0);
            throw th;
        }
    }

    protected abstract O5.j d(U5.b bVar);

    protected O5.j e(InputStream inputStream, int i10) {
        return c(inputStream, i10);
    }

    protected abstract String f();
}
