package p108g8;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: g8.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC2550s extends E0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f35181q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f35182u;

    protected AbstractC2550s(int i10, int i11) {
        C2529q.b(i11, i10, "index");
        this.f35181q = i10;
        this.f35182u = i11;
    }

    protected abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f35182u < this.f35181q;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f35182u > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f35182u;
        this.f35182u = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f35182u;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f35182u - 1;
        this.f35182u = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f35182u - 1;
    }
}
