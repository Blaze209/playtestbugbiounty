package p356x1;

import Z0.A;
import Z0.Y;
import p085f1.H;

/* JADX INFO: compiled from: WrappingMediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class o0 extends AbstractC3268h<Void> {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final Void f49124E = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    protected final D f49125D;

    protected o0(D d10) {
        this.f49125D = d10;
    }

    @Override // p356x1.AbstractC3268h, p356x1.AbstractC3261a
    protected final void D(H h10) {
        super.D(h10);
        W();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p356x1.AbstractC3268h
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final D.b H(Void r10, D.b bVar) {
        return O(bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p356x1.AbstractC3268h
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final long I(Void r10, long j10, D.b bVar) {
        return P(j10, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p356x1.AbstractC3268h
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final int J(Void r10, int i10) {
        return R(i10);
    }

    protected abstract void T(Y y10);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p356x1.AbstractC3268h
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final void K(Void r10, D d10, Y y10) {
        T(y10);
    }

    protected final void V() {
        M(f49124E, this.f49125D);
    }

    protected void W() {
        V();
    }

    @Override // p356x1.D
    public A l() {
        return this.f49125D.l();
    }

    @Override // p356x1.D
    public boolean n() {
        return this.f49125D.n();
    }

    @Override // p356x1.D
    public Y o() {
        return this.f49125D.o();
    }

    @Override // p356x1.D
    public void u(A a10) {
        this.f49125D.u(a10);
    }

    protected D.b O(D.b bVar) {
        return bVar;
    }

    protected int R(int i10) {
        return i10;
    }

    protected long P(long j10, D.b bVar) {
        return j10;
    }
}
