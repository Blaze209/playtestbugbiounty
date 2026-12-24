package T8;

/* JADX INFO: compiled from: SingletonImmutableSet.java */
/* JADX INFO: loaded from: classes2.dex */
final class b0<E> extends C<E> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final transient E f8688v;

    b0(E e10) {
        this.f8688v = (E) S8.n.j(e10);
    }

    @Override // T8.C, T8.AbstractC1091w
    public AbstractC1093y<E> b() {
        return AbstractC1093y.A(this.f8688v);
    }

    @Override // T8.AbstractC1091w
    int c(Object[] objArr, int i10) {
        objArr[i10] = this.f8688v;
        return i10 + 1;
    }

    @Override // T8.AbstractC1091w, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f8688v.equals(obj);
    }

    @Override // T8.C, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f8688v.hashCode();
    }

    @Override // T8.AbstractC1091w
    boolean o() {
        return false;
    }

    @Override // T8.C, T8.AbstractC1091w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: p */
    public e0<E> iterator() {
        return E.s(this.f8688v);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f8688v.toString() + ']';
    }
}
