package p044c8;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: c8.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1829s extends AbstractC1801d0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f22736q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f22737u;

    protected AbstractC1829s(int i10, int i11) {
        C1826q.b(i11, i10, "index");
        this.f22736q = i10;
        this.f22737u = i11;
    }

    protected abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f22737u < this.f22736q;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f22737u > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f22737u;
        this.f22737u = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f22737u;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f22737u - 1;
        this.f22737u = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f22737u - 1;
    }
}
