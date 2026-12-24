package S8;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: AbstractIterator.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class a<T> implements Iterator<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private EnumC0117a f7939q = EnumC0117a.NOT_READY;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private T f7940u;

    /* JADX INFO: renamed from: S8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractIterator.java */
    private enum EnumC0117a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected a() {
    }

    private boolean d() {
        this.f7939q = EnumC0117a.FAILED;
        this.f7940u = a();
        if (this.f7939q == EnumC0117a.DONE) {
            return false;
        }
        this.f7939q = EnumC0117a.READY;
        return true;
    }

    protected abstract T a();

    protected final T c() {
        this.f7939q = EnumC0117a.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        n.p(this.f7939q != EnumC0117a.FAILED);
        int iOrdinal = this.f7939q.ordinal();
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
        this.f7939q = EnumC0117a.NOT_READY;
        T t10 = (T) i.a(this.f7940u);
        this.f7940u = null;
        return t10;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
