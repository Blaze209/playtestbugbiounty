package p108g8;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
class D extends B implements List {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final /* synthetic */ E f34097y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    D(E e10, Object obj, List list, B b10) {
        super(e10, obj, list, b10);
        this.f34097y = e10;
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        c();
        boolean zIsEmpty = this.f34078u.isEmpty();
        ((List) this.f34078u).add(i10, obj);
        this.f34097y.f34121w++;
        if (zIsEmpty) {
            b();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f34078u).addAll(i10, collection);
        if (!zAddAll) {
            return zAddAll;
        }
        int size2 = this.f34078u.size();
        this.f34097y.f34121w += size2 - size;
        if (size != 0) {
            return zAddAll;
        }
        b();
        return true;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        c();
        return ((List) this.f34078u).get(i10);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        c();
        return ((List) this.f34078u).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        c();
        return ((List) this.f34078u).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        c();
        return new C(this);
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        c();
        Object objRemove = ((List) this.f34078u).remove(i10);
        this.f34097y.f34121w--;
        f();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        c();
        return ((List) this.f34078u).set(i10, obj);
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        c();
        List listSubList = ((List) this.f34078u).subList(i10, i11);
        B b10 = this.f34079v;
        if (b10 == null) {
            b10 = this;
        }
        return this.f34097y.i(this.f34077q, listSubList, b10);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        c();
        return new C(this, i10);
    }
}
