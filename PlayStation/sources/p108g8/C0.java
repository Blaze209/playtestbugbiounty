package p108g8;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
abstract class C0 implements Iterator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Iterator f34087q;

    C0(Iterator it) {
        it.getClass();
        this.f34087q = it;
    }

    abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f34087q.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f34087q.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f34087q.remove();
    }
}
