package p037c1;

/* JADX INFO: renamed from: c1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConditionVariable.java */
/* JADX INFO: loaded from: classes.dex */
public class C1781h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1778e f22475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22476b;

    public C1781h() {
        this(InterfaceC1778e.f22468a);
    }

    public synchronized void a() {
        while (!this.f22476b) {
            wait();
        }
    }

    public synchronized void b() {
        boolean z10 = false;
        while (!this.f22476b) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z10 = true;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean c() {
        boolean z10;
        z10 = this.f22476b;
        this.f22476b = false;
        return z10;
    }

    public synchronized boolean d() {
        return this.f22476b;
    }

    public synchronized boolean e() {
        if (this.f22476b) {
            return false;
        }
        this.f22476b = true;
        notifyAll();
        return true;
    }

    public C1781h(InterfaceC1778e interfaceC1778e) {
        this.f22475a = interfaceC1778e;
    }
}
