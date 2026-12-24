package androidx.work.impl;

/* JADX INFO: compiled from: OperationImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class o implements G2.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.p018lifecycle.w<G2.l.b> f21383c = new androidx.p018lifecycle.w<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.work.impl.utils.futures.c<G2.l.b.c> f21384d = androidx.work.impl.utils.futures.c.t();

    public o() {
        a(G2.l.f2954b);
    }

    public void a(G2.l.b bVar) {
        this.f21383c.m(bVar);
        if (bVar instanceof G2.l.b.c) {
            this.f21384d.p((G2.l.b.c) bVar);
        } else if (bVar instanceof G2.l.b.a) {
            this.f21384d.q(((G2.l.b.a) bVar).a());
        }
    }
}
