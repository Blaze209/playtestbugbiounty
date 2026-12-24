package p076e8;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:language-id@@17.0.6 */
/* JADX INFO: loaded from: classes2.dex */
abstract class e extends l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f32028q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f32029u;

    protected e(int i10, int i11) {
        c.b(i11, i10, "index");
        this.f32028q = i10;
        this.f32029u = i11;
    }

    protected abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f32029u < this.f32028q;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f32029u > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f32029u;
        this.f32029u = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f32029u;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f32029u - 1;
        this.f32029u = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f32029u - 1;
    }
}
