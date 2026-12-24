package T8;

/* JADX INFO: compiled from: RegularImmutableSet.java */
/* JADX INFO: loaded from: classes2.dex */
final class W<E> extends C<E> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final Object[] f8666A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    static final W<Object> f8667B;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final transient Object[] f8668v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient int f8669w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final transient Object[] f8670x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final transient int f8671y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final transient int f8672z;

    static {
        Object[] objArr = new Object[0];
        f8666A = objArr;
        f8667B = new W<>(objArr, 0, objArr, 0, 0);
    }

    W(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f8668v = objArr;
        this.f8669w = i10;
        this.f8670x = objArr2;
        this.f8671y = i11;
        this.f8672z = i12;
    }

    @Override // T8.AbstractC1091w
    int c(Object[] objArr, int i10) {
        System.arraycopy(this.f8668v, 0, objArr, i10, this.f8672z);
        return i10 + this.f8672z;
    }

    @Override // T8.AbstractC1091w, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        Object[] objArr = this.f8670x;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iC = C1089u.c(obj);
        while (true) {
            int i10 = iC & this.f8671y;
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iC = i10 + 1;
        }
    }

    @Override // T8.AbstractC1091w
    Object[] f() {
        return this.f8668v;
    }

    @Override // T8.C, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f8669w;
    }

    @Override // T8.AbstractC1091w
    int m() {
        return this.f8672z;
    }

    @Override // T8.AbstractC1091w
    int n() {
        return 0;
    }

    @Override // T8.AbstractC1091w
    boolean o() {
        return false;
    }

    @Override // T8.C, T8.AbstractC1091w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: p */
    public e0<E> iterator() {
        return b().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f8672z;
    }

    @Override // T8.C
    AbstractC1093y<E> w() {
        return AbstractC1093y.r(this.f8668v, this.f8672z);
    }

    @Override // T8.C
    boolean x() {
        return true;
    }
}
