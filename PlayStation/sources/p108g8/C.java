package p108g8;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C extends A implements ListIterator {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final /* synthetic */ D f34086w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C(D d10) {
        super(d10);
        this.f34086w = d10;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        boolean zIsEmpty = this.f34086w.isEmpty();
        a();
        ((ListIterator) this.f34058q).add(obj);
        this.f34086w.f34097y.f34121w++;
        if (zIsEmpty) {
            this.f34086w.b();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return ((ListIterator) this.f34058q).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        a();
        return ((ListIterator) this.f34058q).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        return ((ListIterator) this.f34058q).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        a();
        return ((ListIterator) this.f34058q).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        ((ListIterator) this.f34058q).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(D d10, int i10) {
        super(d10, ((List) d10.f34078u).listIterator(i10));
        this.f34086w = d10;
    }
}
