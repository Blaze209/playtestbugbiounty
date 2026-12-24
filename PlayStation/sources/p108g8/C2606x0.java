package p108g8;

import java.util.Iterator;

/* JADX INFO: renamed from: g8.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2606x0 extends AbstractC2442i0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final transient AbstractC2431h0 f35280v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient AbstractC2407f0 f35281w;

    C2606x0(AbstractC2431h0 abstractC2431h0, AbstractC2407f0 abstractC2407f0) {
        this.f35280v = abstractC2431h0;
        this.f35281w = abstractC2407f0;
    }

    @Override // p108g8.AbstractC2347a0
    final int b(Object[] objArr, int i10) {
        return this.f35281w.b(objArr, i10);
    }

    @Override // p108g8.AbstractC2347a0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f35280v.get(obj) != null;
    }

    @Override // p108g8.AbstractC2347a0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.f35281w.listIterator(0);
    }

    @Override // p108g8.AbstractC2347a0
    /* JADX INFO: renamed from: m */
    public final D0 iterator() {
        return this.f35281w.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }
}
