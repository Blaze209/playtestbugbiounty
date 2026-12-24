package p030ba;

/* JADX INFO: compiled from: StateManager.java */
/* JADX INFO: loaded from: classes2.dex */
class L {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f22110b = a.NONE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a0 f22109a = a0.CREATED;

    /* JADX INFO: compiled from: StateManager.java */
    enum a {
        NONE,
        SERVER,
        CLIENT
    }

    public void a(a aVar) {
        this.f22109a = a0.CLOSING;
        if (this.f22110b == a.NONE) {
            this.f22110b = aVar;
        }
    }

    public boolean b() {
        return this.f22110b == a.SERVER;
    }

    public a0 c() {
        return this.f22109a;
    }

    public void d(a0 a0Var) {
        this.f22109a = a0Var;
    }
}
