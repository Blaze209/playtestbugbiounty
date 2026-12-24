package p030ba;

/* JADX INFO: renamed from: ba.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectThread.java */
/* JADX INFO: loaded from: classes2.dex */
class C1744d extends b0 {
    public C1744d(P p10) {
        super("ConnectThread", p10, N.CONNECT_THREAD);
    }

    private void c(T t10) {
        C1759t c1759tR = this.f22233q.r();
        c1759tR.j(t10);
        c1759tR.f(t10);
    }

    @Override // p030ba.b0
    public void b() {
        try {
            this.f22233q.f();
        } catch (T e10) {
            c(e10);
        }
    }
}
