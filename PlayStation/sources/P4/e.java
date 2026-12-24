package P4;

/* JADX INFO: compiled from: NoOpCloseableReference.java */
/* JADX INFO: loaded from: classes.dex */
public class e<T> extends a<T> {
    e(T t10) {
        super(t10, null, null, null, false);
    }

    @Override // P4.a
    public boolean B0() {
        return true;
    }

    @Override // P4.a
    /* JADX INFO: renamed from: S */
    public a<T> clone() {
        return this;
    }

    @Override // P4.a
    public a<T> T() {
        return this;
    }

    @Override // P4.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
