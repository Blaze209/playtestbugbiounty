package com.facebook.imagepipeline.producers;

/* JADX INFO: compiled from: ThumbnailBranchProducer.java */
/* JADX INFO: loaded from: classes2.dex */
public class u0 implements e0<O5.j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v0<O5.j>[] f24083a;

    /* JADX INFO: compiled from: ThumbnailBranchProducer.java */
    private class a extends AbstractC1888u<O5.j, O5.j> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f0 f24084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f24085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final J5.f f24086e;

        public a(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var, int i10) {
            super(interfaceC1882n);
            this.f24084c = f0Var;
            this.f24085d = i10;
            this.f24086e = f0Var.p().r();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1888u, com.facebook.imagepipeline.producers.AbstractC1871c
        protected void h(Throwable th) {
            if (u0.this.e(this.f24085d + 1, p(), this.f24084c)) {
                return;
            }
            p().a(th);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1871c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(O5.j jVar, int i10) {
            if (jVar != null && (AbstractC1871c.f(i10) || w0.c(jVar, this.f24086e))) {
                p().d(jVar, i10);
            } else if (AbstractC1871c.e(i10)) {
                O5.j.p(jVar);
                if (u0.this.e(this.f24085d + 1, p(), this.f24084c)) {
                    return;
                }
                p().d(null, 1);
            }
        }
    }

    public u0(v0<O5.j>... v0VarArr) {
        v0<O5.j>[] v0VarArr2 = (v0[]) L4.k.g(v0VarArr);
        this.f24083a = v0VarArr2;
        L4.k.e(0, v0VarArr2.length);
    }

    private int d(int i10, J5.f fVar) {
        while (true) {
            v0<O5.j>[] v0VarArr = this.f24083a;
            if (i10 >= v0VarArr.length) {
                return -1;
            }
            if (v0VarArr[i10].a(fVar)) {
                return i10;
            }
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(int i10, InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        int iD = d(i10, f0Var.p().r());
        if (iD == -1) {
            return false;
        }
        this.f24083a[iD].b(new a(interfaceC1882n, f0Var, iD), f0Var);
        return true;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(InterfaceC1882n<O5.j> interfaceC1882n, f0 f0Var) {
        if (f0Var.p().r() == null) {
            interfaceC1882n.d(null, 1);
        } else {
            if (e(0, interfaceC1882n, f0Var)) {
                return;
            }
            interfaceC1882n.d(null, 1);
        }
    }
}
