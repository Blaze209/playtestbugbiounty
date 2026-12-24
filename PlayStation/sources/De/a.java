package De;

/* JADX INFO: compiled from: AsyncPoster.java */
/* JADX INFO: loaded from: classes3.dex */
class a implements Runnable, l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final k f1673q = new k();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final c f1674u;

    a(c cVar) {
        this.f1674u = cVar;
    }

    @Override // De.l
    public void a(q qVar, Object obj) {
        this.f1673q.a(j.a(qVar, obj));
        this.f1674u.d().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVarB = this.f1673q.b();
        if (jVarB == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f1674u.g(jVarB);
    }
}
