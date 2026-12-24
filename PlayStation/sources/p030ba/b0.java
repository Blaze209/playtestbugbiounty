package p030ba;

/* JADX INFO: compiled from: WebSocketThread.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class b0 extends Thread {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final P f22233q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final N f22234u;

    b0(String str, P p10, N n10) {
        super(str);
        this.f22233q = p10;
        this.f22234u = n10;
    }

    public void a() {
        C1759t c1759tR = this.f22233q.r();
        if (c1759tR != null) {
            c1759tR.A(this.f22234u, this);
        }
    }

    protected abstract void b();

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        C1759t c1759tR = this.f22233q.r();
        if (c1759tR != null) {
            c1759tR.B(this.f22234u, this);
        }
        b();
        if (c1759tR != null) {
            c1759tR.C(this.f22234u, this);
        }
    }
}
