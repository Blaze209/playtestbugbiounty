package T8;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: T8.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractIterator.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1071b<T> extends e0<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f8681q = a.NOT_READY;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private T f8682u;

    /* JADX INFO: renamed from: T8.b$a */
    /* JADX INFO: compiled from: AbstractIterator.java */
    private enum a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected AbstractC1071b() {
    }

    private boolean d() {
        this.f8681q = a.FAILED;
        this.f8682u = a();
        if (this.f8681q == a.DONE) {
            return false;
        }
        this.f8681q = a.READY;
        return true;
    }

    protected abstract T a();

    protected final T c() {
        this.f8681q = a.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        S8.n.p(this.f8681q != a.FAILED);
        int iOrdinal = this.f8681q.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return d();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f8681q = a.NOT_READY;
        T t10 = (T) O.a(this.f8682u);
        this.f8682u = null;
        return t10;
    }
}
