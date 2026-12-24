package O5;

/* JADX INFO: compiled from: CloseableAnimatedImage.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends g {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private C5.e f6588w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f6589x;

    public c(C5.e eVar, boolean z10) {
        this.f6588w = eVar;
        this.f6589x = z10;
    }

    public synchronized C5.c B0() {
        C5.e eVar;
        eVar = this.f6588w;
        return eVar == null ? null : eVar.d();
    }

    @Override // O5.a, O5.e
    public boolean E1() {
        return this.f6589x;
    }

    public synchronized C5.e L0() {
        return this.f6588w;
    }

    @Override // O5.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                C5.e eVar = this.f6588w;
                if (eVar == null) {
                    return;
                }
                this.f6588w = null;
                eVar.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O5.e, O5.l
    public synchronized int getHeight() {
        C5.e eVar;
        eVar = this.f6588w;
        return eVar == null ? 0 : eVar.d().getHeight();
    }

    @Override // O5.e, O5.l
    public synchronized int getWidth() {
        C5.e eVar;
        eVar = this.f6588w;
        return eVar == null ? 0 : eVar.d().getWidth();
    }

    @Override // O5.e
    /* JADX INFO: renamed from: isClosed */
    public synchronized boolean getClosed() {
        return this.f6588w == null;
    }

    @Override // O5.e
    public synchronized int q() {
        C5.e eVar;
        eVar = this.f6588w;
        return eVar == null ? 0 : eVar.d().q();
    }
}
