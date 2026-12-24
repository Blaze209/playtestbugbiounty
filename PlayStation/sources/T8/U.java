package T8;

import java.util.Objects;

/* JADX INFO: compiled from: RegularImmutableList.java */
/* JADX INFO: loaded from: classes2.dex */
class U<E> extends AbstractC1093y<E> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final AbstractC1093y<Object> f8649x = new U(new Object[0], 0);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final transient Object[] f8650v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient int f8651w;

    U(Object[] objArr, int i10) {
        this.f8650v = objArr;
        this.f8651w = i10;
    }

    @Override // T8.AbstractC1093y, T8.AbstractC1091w
    int c(Object[] objArr, int i10) {
        System.arraycopy(this.f8650v, 0, objArr, i10, this.f8651w);
        return i10 + this.f8651w;
    }

    @Override // T8.AbstractC1091w
    Object[] f() {
        return this.f8650v;
    }

    @Override // java.util.List
    public E get(int i10) {
        S8.n.h(i10, this.f8651w);
        E e10 = (E) this.f8650v[i10];
        Objects.requireNonNull(e10);
        return e10;
    }

    @Override // T8.AbstractC1091w
    int m() {
        return this.f8651w;
    }

    @Override // T8.AbstractC1091w
    int n() {
        return 0;
    }

    @Override // T8.AbstractC1091w
    boolean o() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f8651w;
    }
}
