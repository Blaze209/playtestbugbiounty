package P4;

/* JADX INFO: compiled from: FinalizerCloseableReference.java */
/* JADX INFO: loaded from: classes.dex */
public class c<T> extends a<T> {
    c(T t10, h<T> hVar, a.c cVar, Throwable th) {
        super(t10, hVar, cVar, th, true);
    }

    protected void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.f7114q) {
                    super.finalize();
                    return;
                }
                T tF = this.f7115u.f();
                M4.a.L("FinalizerCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f7115u)), tF == null ? null : tF.getClass().getName());
                this.f7115u.d();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    @Override // P4.a
    /* JADX INFO: renamed from: S */
    public a<T> clone() {
        return this;
    }

    @Override // P4.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
