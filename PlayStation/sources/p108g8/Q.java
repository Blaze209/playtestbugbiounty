package p108g8;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
abstract class Q implements Iterator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f34396q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f34397u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f34398v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final /* synthetic */ V f34399w;

    /* synthetic */ Q(V v10, P p10) {
        this.f34399w = v10;
        this.f34396q = v10.f34548x;
        this.f34397u = v10.i();
    }

    private final void c() {
        if (this.f34399w.f34548x != this.f34396q) {
            throw new ConcurrentModificationException();
        }
    }

    abstract Object a(int i10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f34397u >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f34397u;
        this.f34398v = i10;
        Object objA = a(i10);
        this.f34397u = this.f34399w.j(this.f34397u);
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        c();
        C2529q.e(this.f34398v >= 0, "no calls to next() since the last call to remove()");
        this.f34396q += 32;
        int i10 = this.f34398v;
        V v10 = this.f34399w;
        v10.remove(V.k(v10, i10));
        this.f34397u--;
        this.f34398v = -1;
    }
}
